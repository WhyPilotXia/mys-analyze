package h30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h implements b30.k.a {
    public static final java.lang.String e = java.lang.System.getProperty("line.separator");
    public final int a;
    public final int b;
    public final int c;
    public final h30.EnumC0982a d;

    public h(int i, int i2, int i3, h30.EnumC0982a enumC0982a) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = enumC0982a;
    }

    @Override // b30.k.a
    public java.lang.String a(java.lang.String str) {
        if (str == null) {
            str = "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(this.a);
        java.lang.String str2 = e;
        sb.append(java.lang.String.format("%sDelay: %d%s", str, numValueOf, str2));
        sb.append(java.lang.String.format("%sLeft position: %d%s", str, java.lang.Integer.valueOf(this.b), str2));
        sb.append(java.lang.String.format("%sTop position: %d%s", str, java.lang.Integer.valueOf(this.c), str2));
        sb.append(java.lang.String.format("%sDisposal method: %s%s", str, this.d, str2));
        return sb.toString();
    }

    public int b() {
        return this.a;
    }

    public h30.EnumC0982a c() {
        return this.d;
    }

    public int d() {
        return this.b;
    }

    public int e() {
        return this.c;
    }
}
