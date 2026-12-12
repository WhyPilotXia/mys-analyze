package V30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends V30.j {
    public static final java.lang.String h = "HEAD";

    public e() {
    }

    @Override // V30.j, V30.l
    public java.lang.String getMethod() {
        return "HEAD";
    }

    public e(java.net.URI uri) {
        G(uri);
    }

    public e(java.lang.String str) {
        G(java.net.URI.create(str));
    }
}
