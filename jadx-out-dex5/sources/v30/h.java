package V30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends V30.c {
    public static final java.lang.String i = "POST";

    public h() {
    }

    @Override // V30.j, V30.l
    public java.lang.String getMethod() {
        return "POST";
    }

    public h(java.net.URI uri) {
        G(uri);
    }

    public h(java.lang.String str) {
        G(java.net.URI.create(str));
    }
}
