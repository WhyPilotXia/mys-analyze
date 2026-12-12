package v50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class L1 {
    public static final java.lang.Object a = new java.lang.Object();
    public static final int b = 0;
    public static int c;

    public static void a(java.lang.StringBuilder builder) {
        builder.append(" Cronet/");
        builder.append(org.chromium.net.impl.ImplVersion.getCronetVersion());
    }

    public static java.lang.String b(android.content.Context context) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(context.getPackageName());
        sb.append('/');
        sb.append(d(context));
        sb.append(" (Linux; U; Android ");
        sb.append(android.os.Build.VERSION.RELEASE);
        sb.append(F60.c.b);
        sb.append(java.util.Locale.getDefault().toString());
        java.lang.String str = android.os.Build.MODEL;
        if (str.length() > 0) {
            sb.append(F60.c.b);
            sb.append(str);
        }
        java.lang.String str2 = android.os.Build.ID;
        if (str2.length() > 0) {
            sb.append("; Build/");
            sb.append(str2);
        }
        sb.append(";");
        a(sb);
        sb.append(')');
        return sb.toString();
    }

    public static java.lang.String c(android.content.Context context) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(context.getPackageName());
        a(sb);
        return sb.toString();
    }

    public static int d(android.content.Context context) {
        int i;
        synchronized (a) {
            if (c == 0) {
                try {
                    c = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
                    throw new java.lang.IllegalStateException("Cannot determine package version");
                }
            }
            i = c;
        }
        return i;
    }
}
