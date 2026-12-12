package D50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public final java.util.List<D50.g> a;

    public d() {
        this.a = new java.util.ArrayList();
    }

    public static java.io.BufferedReader a(java.io.InputStream inputStream) {
        return new java.io.BufferedReader(new java.io.InputStreamReader(inputStream, java.nio.charset.StandardCharsets.UTF_8));
    }

    public java.util.List<D50.g> b() {
        return java.util.Collections.unmodifiableList(this.a);
    }

    public void c(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.BufferedReader bufferedReaderA = a(inputStream);
        while (true) {
            java.lang.String line = bufferedReaderA.readLine();
            if (line == null) {
                return;
            }
            java.lang.String strTrim = line.trim();
            if (strTrim.length() > 0 && !strTrim.startsWith("#") && !strTrim.startsWith("!")) {
                int iIndexOf = strTrim.indexOf(32);
                int iIndexOf2 = strTrim.indexOf(9);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = java.lang.Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf > -1) {
                    this.a.add(new D50.g(strTrim.substring(0, iIndexOf), strTrim.substring(iIndexOf + 1).trim()));
                }
            }
        }
    }

    public d(java.util.List<D50.g> list) {
        this.a = list;
    }
}
