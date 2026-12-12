package org.chromium.net.impl;

@i.n0
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class m {

    @i.n0
    public static final java.lang.String a = "android.net.http.MetaDataHolder";

    @i.n0
    public static final java.lang.String b = "android.net.http.EnableTelemetry";

    @i.n0
    public static final java.lang.String c = "android.net.http.ReadHttpFlags";

    @i.n0
    public static final java.lang.String d = "android.net.http.UsePerfetto";
    public static final java.lang.Object e = new java.lang.Object();

    @android.annotation.SuppressLint({"StaticFieldLeak"})
    public static android.content.Context f;
    public static android.os.Bundle g;
    public static final /* synthetic */ boolean h = false;

    public static android.os.Bundle a(android.content.Context context) {
        android.os.Bundle bundle;
        android.content.pm.ServiceInfo serviceInfo;
        android.os.Bundle bundle2;
        android.content.Context applicationContext = context.getApplicationContext();
        synchronized (e) {
            if (applicationContext != f) {
                i50.C1030i c1030iA = i50.C1030i.a("CronetManifest#getMetaData fetching info");
                try {
                    try {
                        serviceInfo = applicationContext.getPackageManager().getServiceInfo(new android.content.ComponentName(applicationContext, a), 787072);
                    } finally {
                    }
                } catch (android.content.pm.PackageManager.NameNotFoundException | java.lang.NullPointerException unused) {
                    serviceInfo = null;
                }
                if (serviceInfo == null || (bundle2 = serviceInfo.metaData) == null) {
                    bundle2 = new android.os.Bundle();
                }
                g = bundle2;
                f = applicationContext;
                if (c1030iA != null) {
                    c1030iA.close();
                }
            }
            bundle = g;
        }
        return bundle;
    }

    public static boolean b(android.content.Context context) throws java.lang.ClassNotFoundException {
        boolean z = false;
        try {
            java.lang.Class.forName("org.chromium.net.impl.u", false, org.chromium.net.impl.m.class.getClassLoader());
            z = true;
        } catch (java.lang.ClassNotFoundException unused) {
        }
        return a(context).getBoolean(b, !z);
    }

    public static boolean c(android.content.Context context, org.chromium.net.impl.k.d source) {
        return a(context).getBoolean(b, source == org.chromium.net.impl.k.d.CRONET_SOURCE_PLATFORM || source == org.chromium.net.impl.k.d.CRONET_SOURCE_PLAY_SERVICES);
    }

    @i.n0
    public static void d() {
        g = null;
        f = null;
    }

    public static boolean e(android.content.Context context) {
        return a(context).getBoolean(c, true);
    }

    public static boolean f(android.content.Context context) {
        return a(context).getBoolean(d, true);
    }
}
