package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class HttpEngineNativeProvider extends org.chromium.net.AbstractC1307u {
    public static final java.lang.String j = "HttpEngine-Native-Provider";
    public static final int k = 31;
    public static final int l = 7;

    public HttpEngineNativeProvider(android.content.Context context) {
        super(context);
    }

    public static boolean j() {
        return android.os.Build.VERSION.SDK_INT >= 30 && h.d.a(31) >= 7;
    }

    @Override // org.chromium.net.AbstractC1307u
    @i.Z(extension = 31, version = 7)
    public org.chromium.net.AbstractC1305s.a c() {
        i50.C1030i c1030iA = i50.C1030i.a("HttpEngineNativeProvider#createBuilder");
        try {
            v50.t1.a();
            org.chromium.net.AbstractC1311y.a aVar = new org.chromium.net.AbstractC1311y.a(new v50.Z(v50.s1.a(this.a)));
            if (c1030iA != null) {
                c1030iA.close();
            }
            return aVar;
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // org.chromium.net.AbstractC1307u
    public java.lang.String f() {
        return j;
    }

    @Override // org.chromium.net.AbstractC1307u
    @i.Z(extension = 31, version = 7)
    public java.lang.String g() {
        return android.net.http.HttpEngine.getVersionString();
    }

    @Override // org.chromium.net.AbstractC1307u
    public boolean h() {
        return j();
    }
}
