package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class O {
    public static final int d = 1024;
    public static final int e = 1048576;
    public int a;
    public int b;
    public int c;

    public O() {
        e(10485760);
        f(52428800);
    }

    public T50.O a(e60.r rVar) {
        e(rVar.t(e60.C0802s.a, e60.C0802s.e, e60.C0802s.P, b()));
        f((int) java.lang.Math.min(java.lang.Math.min(rVar.v(e60.C0802s.a, e60.C0802s.e, e60.C0802s.R, c()), java.lang.Runtime.getRuntime().maxMemory() / 4), 2147483647L));
        g(rVar.t(e60.C0802s.a, e60.C0802s.e, e60.C0802s.N0, d()));
        return this;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public T50.O e(int i) {
        this.a = java.lang.Math.max(0, i);
        return this;
    }

    public T50.O f(int i) {
        this.b = java.lang.Math.max(0, i);
        return this;
    }

    public T50.O g(int i) {
        this.c = java.lang.Math.max(0, i);
        return this;
    }
}
