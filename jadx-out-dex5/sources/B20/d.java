package B20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d {
    public final java.util.List<java.lang.String> a = new java.util.ArrayList();
    public final java.util.List<java.lang.String> b = new java.util.ArrayList();
    public final java.util.List<java.lang.String> c = new java.util.ArrayList();

    public void a(java.lang.String str) {
        this.a.add(str);
    }

    public void b(java.lang.String str) {
        this.b.add(str);
    }

    public void c(java.lang.String str) {
        this.c.add(str);
    }

    public java.util.List<java.lang.String> d() {
        return this.a;
    }

    public java.util.List<java.lang.String> e() {
        return this.b;
    }

    public java.util.List<java.lang.String> f() {
        return this.c;
    }

    public boolean g(java.lang.String str) {
        return this.a.contains(str) || this.b.contains(str);
    }
}
