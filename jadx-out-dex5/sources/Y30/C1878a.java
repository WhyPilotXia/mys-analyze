package y30;

/* renamed from: y30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1878a {
    public final java.io.InputStream a;

    public C1878a(java.io.InputStream inputStream) {
        this.a = inputStream;
    }

    public final char a() throws java.io.IOException {
        int i = this.a.read();
        if (i >= 0) {
            return (char) i;
        }
        throw new java.io.IOException("HDR: Unexpected EOF");
    }

    public java.lang.String b() throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            char cA = a();
            if (cA == '\n') {
                return sb.toString();
            }
            sb.append(cA);
        }
    }
}
