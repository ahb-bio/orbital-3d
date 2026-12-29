package br.orbital.lab;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
import android.content.pm.PackageManager;
import android.Manifest;
import java.io.*;
import java.util.*;
public final class Orbital extends Activity {
 private final String host="appassets.androidplatform.net";
 private WebView web;
 private PermissionRequest pending;
 private ValueCallback<Uri[]> files;
 public void onCreate(Bundle state){
  super.onCreate(state);
  web=new WebView(this);web.setBackgroundColor(0xff0a1929);if(android.os.Build.VERSION.SDK_INT>=30)getWindow().setDecorFitsSystemWindows(false);
  android.widget.FrameLayout safe=new android.widget.FrameLayout(this);safe.setBackgroundColor(0xff08131e);safe.addView(web,new android.widget.FrameLayout.LayoutParams(-1,-1));setContentView(safe);
  safe.setOnApplyWindowInsetsListener((view,in)->{
   if(android.os.Build.VERSION.SDK_INT>=30){
    android.graphics.Insets b=in.getInsets(android.view.WindowInsets.Type.systemBars()|android.view.WindowInsets.Type.displayCutout());
    view.setPadding(b.left,b.top,b.right,b.bottom);return android.view.WindowInsets.CONSUMED;
   }
   return in;
  });
  WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);
  s.setAllowFileAccess(false);s.setAllowContentAccess(false);s.setMediaPlaybackRequiresUserGesture(false);
  web.setWebViewClient(new WebViewClient(){
   public boolean shouldOverrideUrlLoading(WebView w,WebResourceRequest r){
    if(r.isForMainFrame()&&r.hasGesture()&&("https://"+host+"/check-updates").equals(r.getUrl().toString()))checkUpdates(true);
    return true;}
   public WebResourceResponse shouldInterceptRequest(WebView w,WebResourceRequest req){
    Uri u=req.getUrl();String path=u.getPath();
    if(host.equals(u.getHost())&&"https".equals(u.getScheme())&&path!=null&&!path.contains("..")){
     String mime=path.endsWith(".html")?"text/html":path.endsWith(".js")||path.endsWith(".mjs")?"text/javascript":path.endsWith(".wasm")?"application/wasm":"application/octet-stream";
     try{return new WebResourceResponse(mime,mime.startsWith("text/")?"UTF-8":null,200,"OK",Collections.singletonMap("Cache-Control","no-cache"),getAssets().open(path.substring(1)));}catch(IOException e){}
    }
    return new WebResourceResponse("text/plain","UTF-8",404,"Unavailable",null,new ByteArrayInputStream(new byte[0]));
   }
  });
  web.setWebChromeClient(new WebChromeClient(){
   public void onPermissionRequest(PermissionRequest p){
    if(!host.equals(p.getOrigin().getHost())||!"https".equals(p.getOrigin().getScheme())||!Arrays.asList(p.getResources()).contains(PermissionRequest.RESOURCE_VIDEO_CAPTURE)||pending!=null){p.deny();return;}
    if(checkSelfPermission(Manifest.permission.CAMERA)==PackageManager.PERMISSION_GRANTED)p.grant(new String[]{PermissionRequest.RESOURCE_VIDEO_CAPTURE});
    else{pending=p;requestPermissions(new String[]{Manifest.permission.CAMERA},7);}
   }
   public void onPermissionRequestCanceled(PermissionRequest p){if(pending==p)pending=null;}
   public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams args){
    if(files!=null)files.onReceiveValue(null);files=cb;
    Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("*/*");
    try{startActivityForResult(i,8);return true;}catch(Exception e){files=null;return false;}
   }
  });
  web.loadUrl("https://"+host+"/index.html");
 }
 public void onRequestPermissionsResult(int code,String[] names,int[] result){
  super.onRequestPermissionsResult(code,names,result);
  if(code==7&&pending!=null){if(result.length>0&&result[0]==0)pending.grant(new String[]{PermissionRequest.RESOURCE_VIDEO_CAPTURE});else pending.deny();pending=null;}
 }
 protected void onActivityResult(int code,int result,Intent data){
  super.onActivityResult(code,result,data);
  if(code==38){waiting=false;if(offer!=null&&getPackageManager().canRequestPackageInstalls())prepareInstall();else toast("Instalação não autorizada.");return;}
  if(code==8&&files!=null){Uri u=result==RESULT_OK&&data!=null?data.getData():null;files.onReceiveValue(u!=null&&"content".equals(u.getScheme())?new Uri[]{u}:null);files=null;}
 }
 public void onBackPressed(){web.evaluateJavascript("window.backOrbital && window.backOrbital()",s->{if(!"true".equals(s))finish();});}
 protected void onStop(){web.evaluateJavascript("window.pauseOrbital && window.pauseOrbital()",null);super.onStop();}
 protected void onResume(){super.onResume();web.postDelayed(()->{if(active()&&hasWindowFocus()&&!checking&&!waiting)checkUpdates(false);},1500);}
 protected void onDestroy(){canceled=true;if(progress!=null)progress.dismiss();web.destroy();super.onDestroy();}
 private static final String REPO="ahb-bio/orbital-3d";
 private static final String LATEST="https://api.github.com/repos/"+REPO+"/releases/latest";
 private static final String RELEASE="https://github.com/"+REPO+"/releases/download/";
 private static final long LIMIT=100L*1024*1024;
 private boolean checking,waiting;
 private Offer offer;
 private android.app.ProgressDialog progress;
 private volatile boolean canceled;
 private boolean active(){return !isDestroyed()&&!isFinishing();}
 private void toast(String text){android.widget.Toast.makeText(this,text,android.widget.Toast.LENGTH_LONG).show();}
 private File updateFile(){return new File(getCacheDir(),"orbital-update.apk");}
 private static final class Offer{
  final String version,url,hash;
  final long size;
  Offer(String v,String u,String h,long n){version=v;url=u;hash=h;size=n;}
 }
 static int compare(String a,String b){
  String[] x=a.split("[.]"),y=b.split("[.]");
  for(int i=0;i<Math.max(x.length,y.length);i++){
   int d=Integer.compare(i<x.length?Integer.parseInt(x[i]):0,i<y.length?Integer.parseInt(y[i]):0);
   if(d!=0)return d;
  }
  return 0;
 }
 static Offer parseRelease(org.json.JSONObject release,String installed)throws Exception{
  if(release.optBoolean("draft")||release.optBoolean("prerelease"))return null;
  String tag=release.getString("tag_name");
  if(!tag.matches("v[0-9]{1,6}[.][0-9]{1,6}([.][0-9]{1,6})?"))throw new IOException();
  String version=tag.substring(1);if(compare(version,installed)<=0)return null;
  String name="Orbital-"+version+"-Android.apk";
  org.json.JSONArray assets=release.getJSONArray("assets");
  for(int i=0;i<assets.length();i++){
   org.json.JSONObject a=assets.getJSONObject(i);
   if(!name.equals(a.optString("name"))||!"uploaded".equals(a.optString("state")))continue;
   String url=a.getString("browser_download_url"),hash=a.getString("digest");long size=a.getLong("size");
   if(!url.equals(RELEASE+tag+"/"+name)||!hash.matches("sha256:[a-f0-9]{64}")||size<1||size>LIMIT)throw new IOException();
   return new Offer(version,url,hash.substring(7),size);
  }
  throw new IOException();
 }
 private static java.net.HttpURLConnection request(String url,boolean api)throws Exception{
  for(int i=0;i<5;i++){
   java.net.URL u=new java.net.URL(url);String host=u.getHost();
   if(!u.getProtocol().equals("https")||!(host.equals("api.github.com")||host.equals("github.com")||host.endsWith(".githubusercontent.com")))throw new IOException();
   java.net.HttpURLConnection c=(java.net.HttpURLConnection)u.openConnection();
   c.setInstanceFollowRedirects(false);c.setConnectTimeout(12000);c.setReadTimeout(25000);c.setUseCaches(false);
   c.setRequestProperty("User-Agent","Orbital-Android");c.setRequestProperty("Accept",api?"application/vnd.github+json":"application/octet-stream");
   int code=c.getResponseCode();if(code==200)return c;
   String next=c.getHeaderField("Location");c.disconnect();
   if(code<300||code>=400||next==null)throw new IOException();
   url=new java.net.URL(u,next).toString();
  }
  throw new IOException();
 }
 private android.content.pm.PackageInfo current()throws Exception{
  return getPackageManager().getPackageInfo(getPackageName(),PackageManager.GET_SIGNATURES);
 }
 private void checkUpdates(boolean manual){
  if(checking||waiting){if(manual)toast("Atualização já em andamento.");return;}
  android.content.SharedPreferences prefs=getSharedPreferences("updates",MODE_PRIVATE);
  long elapsed=System.currentTimeMillis()-prefs.getLong("checked",0);
  if(!manual&&elapsed>=0&&elapsed<21600000L)return;
  checking=true;if(manual)toast("Consultando as Releases do GitHub…");
  new Thread(()->{
   try{
    java.net.HttpURLConnection c=request(LATEST,true);ByteArrayOutputStream out=new ByteArrayOutputStream();
    try(InputStream in=c.getInputStream()){
     byte[] block=new byte[8192];int n;
     while((n=in.read(block))!=-1){if(out.size()+n>2097152)throw new IOException();out.write(block,0,n);}
    }finally{c.disconnect();}
    Offer found=parseRelease(new org.json.JSONObject(out.toString("UTF-8")),current().versionName);
    runOnUiThread(()->{
     checking=false;if(!active()||(!manual&&!hasWindowFocus()&&found!=null))return;
     prefs.edit().putLong("checked",System.currentTimeMillis()).apply();
     if(found==null){if(manual)toast("O Orbital já está atualizado.");return;}
     new android.app.AlertDialog.Builder(this).setTitle("Orbital "+found.version+" disponível")
       .setMessage("Baixar do GitHub ("+String.format(Locale.getDefault(),"%.1f",found.size/1048576.0)+" MB)? A instalação reinicia o aplicativo. O Android vai pedir confirmação.")
       .setNegativeButton("Mais tarde",null).setPositiveButton("Baixar",(d,w)->downloadUpdate(found)).show();
    });
   }catch(Exception error){runOnUiThread(()->{checking=false;if(manual&&active())toast("Não foi possível verificar a versão. Confira a conexão e tente mais tarde.");});}
  },"OrbitalRelease").start();
 }
 private static String digest(byte[] data){
  StringBuilder s=new StringBuilder();for(byte b:data)s.append(String.format(Locale.ROOT,"%02x",b&255));return s.toString();
 }
 private void validateApk(File file,Offer next)throws Exception{
  if(file.length()!=next.size)throw new IOException();
  java.security.MessageDigest sha=java.security.MessageDigest.getInstance("SHA-256");
  try(InputStream in=new FileInputStream(file)){byte[] buf=new byte[65536];int n;while((n=in.read(buf))!=-1)sha.update(buf,0,n);}
  if(!next.hash.equals(digest(sha.digest())))throw new IOException();
  android.content.pm.PackageInfo old=current(),apk=getPackageManager().getPackageArchiveInfo(file.getPath(),PackageManager.GET_SIGNATURES);
  if(apk==null||!old.packageName.equals(apk.packageName)||!next.version.equals(apk.versionName)||apk.versionCode<=old.versionCode||
    old.signatures==null||old.signatures.length!=1||!Arrays.equals(old.signatures,apk.signatures))throw new IOException();
 }
 private void downloadUpdate(Offer next){
  if(checking)return;checking=true;canceled=false;
  progress=new android.app.ProgressDialog(this);progress.setTitle("Baixando Orbital "+next.version);
  progress.setProgressStyle(android.app.ProgressDialog.STYLE_HORIZONTAL);progress.setMax(100);
  progress.setCancelable(true);progress.setOnCancelListener(d->canceled=true);progress.show();
  new Thread(()->{
   File part=new File(getCacheDir(),"orbital.part");
   try{
    java.net.HttpURLConnection c=request(next.url,false);
    try(InputStream in=c.getInputStream();FileOutputStream out=new FileOutputStream(part)){
     byte[] buf=new byte[65536];int n,last=-1;long count=0;
     while((n=in.read(buf))!=-1){
      count+=n;if(canceled||count>next.size)throw new IOException();out.write(buf,0,n);
      int pct=(int)(count*100/next.size);
      if(pct!=last){last=pct;runOnUiThread(()->{if(active()&&progress!=null)progress.setProgress(pct);});}
     }
    }finally{c.disconnect();}
    if(canceled||!part.renameTo(updateFile()))throw new IOException();
    validateApk(updateFile(),next);
    runOnUiThread(()->{finishDownload();if(active()&&!canceled){offer=next;prepareInstall();}});
   }catch(Exception e){part.delete();runOnUiThread(()->{finishDownload();if(active()&&!canceled)toast("Download ou validação falhou. A versão instalada foi mantida.");});}
  },"OrbitalDownload").start();
 }
 private void finishDownload(){checking=false;if(progress!=null&&active())progress.dismiss();progress=null;}
 private void prepareInstall(){
  if(!getPackageManager().canRequestPackageInstalls()){
   new android.app.AlertDialog.Builder(this).setTitle("Permitir atualização")
    .setMessage("O Android exige autorização para o Orbital abrir o instalador. Você pode removê-la depois em Configurações.")
    .setNegativeButton("Cancelar",null).setPositiveButton("Abrir ajustes",(d,w)->{
     try{waiting=true;startActivityForResult(new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,Uri.parse("package:"+getPackageName())),38);}
     catch(Exception e){waiting=false;toast("Não foi possível abrir os ajustes de instalação.");}
    }).show();return;
  }
  try{
   Intent i=new Intent(Intent.ACTION_VIEW).setDataAndType(Uri.parse("content://"+getPackageName()+".updates/update.apk"),"application/vnd.android.package-archive");
   i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);startActivity(i);
  }catch(Exception e){toast("O instalador do Android não está disponível.");}
 }
 public static final class UpdateProvider extends android.content.ContentProvider{
  public boolean onCreate(){return true;}
  public String getType(Uri uri){return "application/vnd.android.package-archive";}
  private File file(){return new File(getContext().getCacheDir(),"orbital-update.apk");}
  public android.os.ParcelFileDescriptor openFile(Uri uri,String mode)throws FileNotFoundException{
   if(!"r".equals(mode)||!"/update.apk".equals(uri.getPath()))throw new FileNotFoundException();
   return android.os.ParcelFileDescriptor.open(file(),android.os.ParcelFileDescriptor.MODE_READ_ONLY);
  }
  public android.database.Cursor query(Uri uri,String[] projection,String selection,String[] args,String sort){
   android.database.MatrixCursor c=new android.database.MatrixCursor(new String[]{"_display_name","_size"});
   c.addRow(new Object[]{"Orbital.apk",file().length()});return c;
  }
  public Uri insert(Uri u,android.content.ContentValues v){throw new UnsupportedOperationException();}
  public int update(Uri u,android.content.ContentValues v,String s,String[] a){throw new UnsupportedOperationException();}
  public int delete(Uri u,String s,String[] a){throw new UnsupportedOperationException();}
 }

}