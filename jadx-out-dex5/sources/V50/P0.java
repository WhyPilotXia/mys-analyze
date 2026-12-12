package v50;

@i.Z(extension = 31, version = 7)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class P0 extends org.chromium.net.E0 {
    public final android.net.http.UrlResponseInfo a;
    public final java.lang.String b;

    public P0(android.net.http.UrlResponseInfo backend, java.lang.String proxyServerCompat) {
        this.a = backend;
        this.b = proxyServerCompat;
    }

    public static v50.P0 k(android.net.http.UrlResponseInfo backend) {
        if (m(backend)) {
            return null;
        }
        return new v50.P0(backend, null);
    }

    public static v50.P0 l(android.net.http.UrlResponseInfo backend) {
        if (m(backend)) {
            return null;
        }
        return new v50.P0(backend, ":0");
    }

    public static boolean m(android.net.http.UrlResponseInfo backend) {
        if (backend == null) {
            return true;
        }
        try {
            K3.E.a(backend);
            return false;
        } catch (java.lang.NullPointerException unused) {
            return true;
        }
    }

    @Override // org.chromium.net.E0
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> a() {
        return K3.B.a(K3.F.a(this.a));
    }

    @Override // org.chromium.net.E0
    public java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> b() {
        return K3.G.a(K3.F.a(this.a));
    }

    @Override // org.chromium.net.E0
    public int c() {
        return K3.y.a(this.a);
    }

    @Override // org.chromium.net.E0
    public java.lang.String d() {
        return K3.D.a(this.a);
    }

    @Override // org.chromium.net.E0
    public java.lang.String e() {
        return this.a.getNegotiatedProtocol();
    }

    @Override // org.chromium.net.E0
    public java.lang.String f() {
        return this.b;
    }

    @Override // org.chromium.net.E0
    public long g() {
        return this.a.getReceivedByteCount();
    }

    @Override // org.chromium.net.E0
    public java.lang.String h() {
        return K3.E.a(this.a);
    }

    @Override // org.chromium.net.E0
    public java.util.List<java.lang.String> i() {
        return this.a.getUrlChain();
    }

    @Override // org.chromium.net.E0
    public boolean j() {
        return this.a.wasCached();
    }
}
