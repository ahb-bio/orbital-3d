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
   public boolean shouldOverrideUrlLoading(WebView w,WebResourceRequest r){return true;}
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
  if(code==8&&files!=null){Uri u=result==RESULT_OK&&data!=null?data.getData():null;files.onReceiveValue(u!=null&&"content".equals(u.getScheme())?new Uri[]{u}:null);files=null;}
 }
 public void onBackPressed(){web.evaluateJavascript("window.backOrbital && window.backOrbital()",s->{if(!"true".equals(s))finish();});}
 protected void onStop(){web.evaluateJavascript("window.pauseOrbital && window.pauseOrbital()",null);super.onStop();}
 protected void onDestroy(){web.destroy();super.onDestroy();}
}
