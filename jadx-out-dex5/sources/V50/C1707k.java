package v50;

@i.Z(extension = 31, version = 7)
/* renamed from: v50.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1707k extends org.chromium.net.E0.a {
    public final android.net.http.HeaderBlock a;

    public C1707k(android.net.http.HeaderBlock backend) {
        this.a = backend;
    }

    @Override // org.chromium.net.E0.a
    public java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> a() {
        return K3.G.a(this.a);
    }

    @Override // org.chromium.net.E0.a
    public java.util.Map<java.lang.String, java.util.List<java.lang.String>> b() {
        return K3.B.a(this.a);
    }
}
