package N50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public final java.util.List<N50.a> a;

    public enum a {
        NOT_IGNORED,
        IGNORED,
        CHECK_PARENT,
        CHECK_PARENT_NEGATE_FIRST_MATCH;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static N50.c.a[] valuesCustom() {
            N50.c.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            N50.c.a[] aVarArr = new N50.c.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public c() {
        this.a = new java.util.ArrayList();
    }

    public static java.io.BufferedReader a(java.io.InputStream inputStream) {
        return new java.io.BufferedReader(new java.io.InputStreamReader(inputStream, java.nio.charset.StandardCharsets.UTF_8));
    }

    public java.lang.Boolean b(java.lang.String str, boolean z) {
        for (int size = this.a.size() - 1; size > -1; size--) {
            N50.a aVar = this.a.get(size);
            if (aVar.g(str, z, true)) {
                return java.lang.Boolean.valueOf(aVar.d());
            }
        }
        return null;
    }

    public java.util.List<N50.a> c() {
        return java.util.Collections.unmodifiableList(this.a);
    }

    public N50.c.a d(java.lang.String str, boolean z) {
        java.lang.Boolean boolB = b(str, z);
        return boolB == null ? N50.c.a.CHECK_PARENT : boolB.booleanValue() ? N50.c.a.IGNORED : N50.c.a.NOT_IGNORED;
    }

    public void e(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.BufferedReader bufferedReaderA = a(inputStream);
        while (true) {
            java.lang.String line = bufferedReaderA.readLine();
            if (line == null) {
                return;
            }
            if (line.length() > 0 && !line.startsWith("#") && !line.equals(K50.c.r)) {
                N50.a aVar = new N50.a(line);
                if (!aVar.e()) {
                    this.a.add(aVar);
                }
            }
        }
    }

    public java.lang.String toString() {
        return this.a.toString();
    }

    public c(java.util.List<N50.a> list) {
        this.a = list;
    }
}
