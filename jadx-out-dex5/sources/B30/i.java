package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i implements b30.k {
    public static final java.lang.String b = java.lang.System.getProperty("line.separator");
    public final java.util.List<b30.k.a> a = new java.util.ArrayList();

    public static class a implements b30.k.a {
        public final java.lang.String a;
        public final java.lang.String b;

        public a(java.lang.String str, java.lang.String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // b30.k.a
        public java.lang.String a(java.lang.String str) {
            java.lang.String str2 = this.a + ": " + this.b;
            if (str == null) {
                return str2;
            }
            return str + str2;
        }

        public java.lang.String b() {
            return this.a;
        }

        public java.lang.String c() {
            return this.b;
        }

        @Override // b30.k.a
        public java.lang.String toString() {
            return a(null);
        }
    }

    @Override // b30.k
    public java.lang.String a(java.lang.String str) {
        if (str == null) {
            str = "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; i < this.a.size(); i++) {
            if (i > 0) {
                sb.append(b);
            }
            sb.append(this.a.get(i).a(str + b60.C0535b.g));
        }
        return sb.toString();
    }

    public void b(b30.k.a aVar) {
        this.a.add(aVar);
    }

    public void c(java.lang.String str, java.lang.String str2) {
        b(new b30.i.a(str, str2));
    }

    @Override // b30.k
    public java.util.List<? extends b30.k.a> getItems() {
        return new java.util.ArrayList(this.a);
    }

    public java.lang.String toString() {
        return a(null);
    }
}
