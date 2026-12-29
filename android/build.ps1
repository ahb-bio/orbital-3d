$ErrorActionPreference='Stop'
$PSNativeCommandUseErrorActionPreference=$true
Set-Location $PSScriptRoot
foreach($name in 'JAVA_HOME','ANDROID_HOME','ORBITAL_KEYSTORE','ORBITAL_ALIAS','ORBITAL_PASSWORD'){
 if(![Environment]::GetEnvironmentVariable($name)){throw "Configure $name"}
}
$jdk="$env:JAVA_HOME/bin"
$tools="$env:ANDROID_HOME/build-tools/35.0.0"
$lib="$env:ANDROID_HOME/platforms/android-35/android.jar"
$dir="build/$([guid]::NewGuid())"
New-Item -ItemType Directory -Force "$dir/classes","$dir/dex","build/assets" | Out-Null
node assets.cjs
Copy-Item index.html build/assets/index.html -Force
& "$jdk/javac.exe" -encoding UTF-8 --release 8 -classpath $lib -d "$dir/classes" Orbital.java
& "$jdk/jar.exe" cf "$dir/classes.jar" -C "$dir/classes" .
& "$jdk/java.exe" -cp "$tools/lib/d8.jar" com.android.tools.r8.D8 --lib $lib --min-api 26 --output "$dir/dex" "$dir/classes.jar"
& "$tools/aapt2.exe" compile --dir res -o "$dir/res.zip"
& "$tools/aapt2.exe" link -I $lib --manifest AndroidManifest.xml -o "$dir/base.apk" "$dir/res.zip"
& "$jdk/jar.exe" uf "$dir/base.apk" -C "$dir/dex" classes.dex -C build assets
& "$tools/zipalign.exe" -f 4 "$dir/base.apk" "$dir/aligned.apk"
& "$jdk/java.exe" -jar "$tools/lib/apksigner.jar" sign --v4-signing-enabled false --ks $env:ORBITAL_KEYSTORE --ks-key-alias $env:ORBITAL_ALIAS --ks-pass env:ORBITAL_PASSWORD --out build/Orbital.apk "$dir/aligned.apk"
& "$jdk/java.exe" -jar "$tools/lib/apksigner.jar" verify --verbose build/Orbital.apk
