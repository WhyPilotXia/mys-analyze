package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z {
    public static final int b = 256;
    public final q40.y a;

    public z(q40.y yVar) {
        this.a = yVar;
    }

    public void a(java.io.Reader reader) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.io.BufferedReader bufferedReader = new java.io.BufferedReader(reader);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(256);
        boolean zB = true;
        while (zB) {
            zB = b(bufferedReader, sb);
            java.lang.String string = sb.toString();
            if (string.length() != 0 && !string.startsWith("//")) {
                if (string.startsWith(".")) {
                    string = string.substring(1);
                }
                boolean zStartsWith = string.startsWith("!");
                if (zStartsWith) {
                    string = string.substring(1);
                }
                if (zStartsWith) {
                    arrayList2.add(string);
                } else {
                    arrayList.add(string);
                }
            }
        }
        this.a.f(arrayList);
        this.a.e(arrayList2);
    }

    public final boolean b(java.io.Reader reader, java.lang.StringBuilder sb) throws java.io.IOException {
        char c;
        sb.setLength(0);
        boolean z = false;
        do {
            int i = reader.read();
            if (i == -1 || (c = (char) i) == '\n') {
                return i != -1;
            }
            if (java.lang.Character.isWhitespace(c)) {
                z = true;
            }
            if (!z) {
                sb.append(c);
            }
        } while (sb.length() <= 256);
        throw new java.io.IOException("Line too long");
    }
}
