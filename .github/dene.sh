P=app.okur.android
adb shell getprop ro.product.cpu.abilist
adb install -r yeni.apk
cek(){ adb exec-out screencap -p > e.png; convert e.png -resize 300x -quality 55 e.jpg; echo "RESIM $1 $(base64 -w0 e.jpg)"; }
for i in 1 2 3; do
  adb logcat -c; adb shell am start -W -n $P/.MainActivity; sleep 25
  echo "TUR $i pid=$(adb shell pidof $P)"
  adb logcat -d | grep -E "AndroidRuntime|FATAL|chromium|libc  |DEBUG|OnnxR|$P" | grep -v "Compat\|OpenGL" | tail -40 | cut -c1-300 | sed 's/^/LOG /'
  cek $i; adb shell am force-stop $P; sleep 2
done
