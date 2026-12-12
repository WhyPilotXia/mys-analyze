package h30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements b30.k {
    public static final java.lang.String d = java.lang.System.getProperty("line.separator");
    public final int a;
    public final int b;
    public final java.util.List<h30.h> c;

    public g(int i, int i2, java.util.List<h30.h> list) {
        this.a = i;
        this.b = i2;
        this.c = java.util.Collections.unmodifiableList(new java.util.ArrayList(list));
    }

    @Override // b30.k
    public java.lang.String a(java.lang.String str) {
        if (str == null) {
            str = "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(java.lang.String.format("%sGIF metadata:", str));
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(this.a);
        java.lang.String str2 = d;
        sb.append(java.lang.String.format("%sWidth: %d%s", str, numValueOf, str2));
        sb.append(java.lang.String.format("%sHeight: %d%s", str, java.lang.Integer.valueOf(this.b), str2));
        sb.append(str2);
        sb.append(java.lang.String.format("%sImages:", str));
        for (h30.h hVar : this.c) {
            sb.append(d);
            sb.append(hVar.a(str));
        }
        return sb.toString();
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    @Override // b30.k
    public java.util.List<h30.h> getItems() {
        return java.util.Collections.unmodifiableList(this.c);
    }
}
