package V30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends V30.c {
    public static final java.lang.String i = "PUT";

    public i() {
    }

    @Override // V30.j, V30.l
    public java.lang.String getMethod() {
        return "PUT";
    }

    public i(java.net.URI uri) {
        G(uri);
    }

    public i(java.lang.String str) {
        G(java.net.URI.create(str));
    }
}
