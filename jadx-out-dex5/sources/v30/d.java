package V30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends V30.j {
    public static final java.lang.String h = "GET";

    public d() {
    }

    @Override // V30.j, V30.l
    public java.lang.String getMethod() {
        return "GET";
    }

    public d(java.net.URI uri) {
        G(uri);
    }

    public d(java.lang.String str) {
        G(java.net.URI.create(str));
    }
}
