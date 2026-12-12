package u30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n {
    public final java.io.InputStream a;

    public n(java.io.InputStream inputStream) {
        this.a = inputStream;
    }

    public char a() throws java.io.IOException {
        char cB = b();
        if (cB == '#') {
            while (cB != '\n' && cB != '\r') {
                cB = b();
            }
        }
        return cB;
    }

    public final char b() throws java.io.IOException {
        int i = this.a.read();
        if (i >= 0) {
            return (char) i;
        }
        throw new java.io.IOException("PNM: Unexpected EOF");
    }

    public java.lang.String c() throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            char cB = b();
            if (cB == '\n' || cB == '\r') {
                break;
            }
            sb.append(cB);
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    public java.lang.String d() throws java.io.IOException {
        char cA = a();
        while (java.lang.Character.isWhitespace(cA)) {
            cA = a();
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (!java.lang.Character.isWhitespace(cA)) {
            sb.append(cA);
            cA = a();
        }
        return sb.toString();
    }
}
