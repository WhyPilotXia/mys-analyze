package B60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class e {
    public static final java.util.concurrent.atomic.AtomicReference a = new java.util.concurrent.atomic.AtomicReference(B60.e.b.Unreported);

    public class a implements java.lang.Runnable {
        @Override // java.lang.Runnable
        public void run() {
            B60.e.f();
        }
    }

    public enum b {
        Unreported,
        Reporting,
        Reported
    }

    public static boolean b(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        boolean z = false;
        try {
            javax.net.ssl.HttpsURLConnection httpsURLConnection = (javax.net.ssl.HttpsURLConnection) new java.net.URL("https://otheve.beacon.qq.com/analytics/v2_upload").openConnection();
            httpsURLConnection.setConnectTimeout(2000);
            httpsURLConnection.setReadTimeout(5000);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            java.io.OutputStreamWriter outputStreamWriter = new java.io.OutputStreamWriter(httpsURLConnection.getOutputStream(), "UTF-8");
            java.io.BufferedWriter bufferedWriter = new java.io.BufferedWriter(outputStreamWriter);
            bufferedWriter.write(d(str, str2, str3, str4));
            bufferedWriter.flush();
            bufferedWriter.close();
            outputStreamWriter.close();
            httpsURLConnection.connect();
            if (httpsURLConnection.getResponseCode() == 200) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                java.io.InputStreamReader inputStreamReader = new java.io.InputStreamReader(httpsURLConnection.getInputStream(), "UTF-8");
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(inputStreamReader);
                while (true) {
                    java.lang.String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                bufferedReader.close();
                inputStreamReader.close();
                if (new org.json.JSONObject(sb.toString()).optInt(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT) == 200) {
                    z = true;
                }
            }
            httpsURLConnection.disconnect();
        } catch (java.lang.Throwable unused) {
        }
        return z;
    }

    public static java.lang.String c() {
        return new java.text.SimpleDateFormat("yyyy-MM").format(new java.util.Date());
    }

    public static java.lang.String d(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        return "{\"appVersion\":\"\",\"sdkId\":\"\",\"sdkVersion\":\"" + str + "\",\"mainAppKey\":\"0DOU0K0WD05SLYU3\",\"platformId\":\"\",\"common\":{\"A2\":\"pag_sdk_report\"},\"events\":[{\"eventCode\":\"pag_sdk_report\",\"eventTime\":\"" + java.lang.System.currentTimeMillis() + "\",\"mapValue\":{\"appName\":\"" + str2 + "\",\"appID\":\"" + str3 + "\",\"appPlatform\":\"Android\",\"previousSDKVersion\":\"" + str4 + "\"}}]}";
    }

    public static void e() {
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor;
        java.lang.Throwable th;
        java.util.concurrent.atomic.AtomicReference atomicReference = a;
        if (atomicReference.get() != B60.e.b.Unreported) {
            return;
        }
        atomicReference.set(B60.e.b.Reporting);
        try {
            threadPoolExecutor = new java.util.concurrent.ThreadPoolExecutor(2, 4, 1L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.ArrayBlockingQueue(2));
        } catch (java.lang.Throwable th2) {
            threadPoolExecutor = null;
            th = th2;
        }
        try {
            threadPoolExecutor.execute(new B60.e.a());
        } catch (java.lang.Throwable th3) {
            th = th3;
            try {
                th.printStackTrace();
            } finally {
                threadPoolExecutor.shutdown();
            }
        }
    }

    public static void f() {
        android.content.Context contextA = B60.a.a();
        if (contextA == null) {
            a.set(B60.e.b.Unreported);
            return;
        }
        java.lang.String strSDKVersion = org.libpag.PAG.SDKVersion();
        if (android.text.TextUtils.isEmpty(strSDKVersion)) {
            a.set(B60.e.b.Unreported);
            return;
        }
        android.content.SharedPreferences sharedPreferences = contextA.getSharedPreferences("pag_reporter", 0);
        java.lang.String string = "";
        java.lang.String string2 = sharedPreferences.getString("last_pag_version", "");
        java.lang.String string3 = sharedPreferences.getString("pag_report_time", "");
        java.lang.String strC = c();
        if (strSDKVersion.equals(string2) && strC.equals(string3)) {
            a.set(B60.e.b.Reported);
            return;
        }
        java.lang.String packageName = contextA.getPackageName();
        if (android.text.TextUtils.isEmpty(packageName)) {
            a.set(B60.e.b.Unreported);
            return;
        }
        android.content.pm.PackageManager packageManager = contextA.getPackageManager();
        try {
            string = packageManager.getPackageInfo(packageName, 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (java.lang.Throwable unused) {
        }
        if (packageManager.checkPermission("android.permission.INTERNET", packageName) != 0) {
            a.set(B60.e.b.Unreported);
        } else {
            if (!b(strSDKVersion, string, packageName, string2)) {
                a.set(B60.e.b.Unreported);
                return;
            }
            sharedPreferences.edit().putString("last_pag_version", strSDKVersion).apply();
            sharedPreferences.edit().putString("pag_report_time", strC).apply();
            a.set(B60.e.b.Reported);
        }
    }
}
