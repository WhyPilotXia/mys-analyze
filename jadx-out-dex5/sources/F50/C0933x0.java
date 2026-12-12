package f50;

@Lw.m
/* renamed from: f50.x0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0933x0 {
    public static final java.lang.String a = "PackageUtils";
    public static final char[] b = org.eclipse.jgit.transport.L.b.toCharArray();
    public static final java.lang.String c = "assistant";
    public static final /* synthetic */ boolean d = false;

    @i.n0
    public static java.lang.String a(byte[] byteArray) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder((byteArray.length * 3) - 1);
        for (int i = 0; i < byteArray.length; i++) {
            char[] cArr = b;
            sb.append(cArr[(byteArray[i] & 240) >>> 4]);
            sb.append(cArr[byteArray[i] & 15]);
            if (i < byteArray.length - 1) {
                sb.append(f40.C0860a.d);
            }
        }
        return sb.toString();
    }

    public static java.lang.String b(java.lang.String packageName) {
        android.content.pm.SigningInfo signingInfo;
        android.content.pm.Signature[] signingCertificateHistory;
        android.content.pm.PackageInfo packageInfoF = f(packageName, x60.c.B);
        if (packageInfoF != null && (signingInfo = packageInfoF.signingInfo) != null && (signingCertificateHistory = signingInfo.getSigningCertificateHistory()) != null && signingCertificateHistory.length != 0) {
            try {
                return a(java.security.MessageDigest.getInstance("SHA-256").digest(signingCertificateHistory[signingCertificateHistory.length - 1].toByteArray()));
            } catch (java.security.NoSuchAlgorithmException e) {
                f50.C0909l0.Y(a, "Unable to hash host app signature", e);
            }
        }
        return null;
    }

    public static android.content.pm.PackageInfo c(int flags) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        if (!org.chromium.base.ApkInfo.h().equals(org.chromium.base.ApkInfo.d())) {
            i();
        }
        return f(org.chromium.base.ApkInfo.h(), flags);
    }

    @android.annotation.SuppressLint({"PackageManagerGetSignatures"})
    public static java.util.List<java.lang.String> d(java.lang.String packageName) {
        android.content.pm.PackageInfo packageInfoF = f(packageName, 64);
        if (packageInfoF == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(packageInfoF.signatures.length);
        for (android.content.pm.Signature signature : packageInfoF.signatures) {
            try {
                arrayList.add(a(java.security.MessageDigest.getInstance("SHA256").digest(((java.security.cert.X509Certificate) java.security.cert.CertificateFactory.getInstance("X509").generateCertificate(new java.io.ByteArrayInputStream(signature.toByteArray()))).getEncoded())));
            } catch (java.security.NoSuchAlgorithmException | java.security.cert.CertificateException e) {
                f50.C0909l0.Y(a, "Exception", e);
                return null;
            }
        }
        return arrayList;
    }

    public static java.lang.String e(android.content.Context context) {
        java.lang.String string = android.provider.Settings.Secure.getString(context.getContentResolver(), c);
        if (string != null && !f50.C0931w0.a(string)) {
            java.lang.String[] strArrSplit = string.split(K50.c.r);
            if (strArrSplit.length > 1 && !f50.C0931w0.a(strArrSplit[0])) {
                return strArrSplit[0];
            }
        }
        return null;
    }

    public static android.content.pm.PackageInfo f(java.lang.String packageName, int flags) {
        try {
            return f50.C0869I.f().getPackageManager().getPackageInfo(packageName, flags);
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static int g(java.lang.String packageName) {
        android.content.pm.PackageInfo packageInfoF = f(packageName, 0);
        if (packageInfoF != null) {
            return packageInfoF.versionCode;
        }
        return -1;
    }

    public static boolean h(java.lang.String packageName) {
        return f(packageName, 0) != null;
    }

    public static void i() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        int i = android.os.Build.VERSION.SDK_INT;
        if (i < 30 || i >= 34) {
            return;
        }
        try {
            java.lang.Class.forName("android.webkit.WebViewUpdateService").getDeclaredMethod("getCurrentWebViewPackageName", null).invoke(null, null);
        } catch (java.lang.Exception e) {
            f50.C0909l0.Y(a, "maybeWorkAroundWebViewPackageVisibility failed", e);
        }
    }

    public static long j(android.content.pm.PackageInfo pi) {
        return pi.getLongVersionCode();
    }
}
