package o60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final int i = 1024;
    public static final int j = 1048576;
    public int a = 128;
    public long b = 10485760;
    public boolean c = false;
    public int d = 8192;
    public boolean e = false;
    public int f = 10485760;
    public int g = 52428800;
    public boolean h = true;

    public o60.c a(e60.r rVar) {
        p(rVar.p(e60.C0802s.a, e60.C0802s.W, j()));
        o(rVar.t(e60.C0802s.a, null, e60.C0802s.V, e()));
        m(rVar.v(e60.C0802s.a, null, e60.C0802s.U, d()));
        q(rVar.t(e60.C0802s.a, null, e60.C0802s.T, f()));
        n(rVar.o(e60.C0802s.a, null, e60.C0802s.S, i()));
        k(rVar.t(e60.C0802s.a, null, e60.C0802s.P, b()));
        r((int) java.lang.Math.min(java.lang.Math.min(rVar.v(e60.C0802s.a, null, e60.C0802s.R, g()), java.lang.Runtime.getRuntime().maxMemory() / 4), 2147483647L));
        return this;
    }

    public int b() {
        return this.f;
    }

    public boolean c() {
        return this.h;
    }

    public long d() {
        return this.b;
    }

    public int e() {
        return this.a;
    }

    public int f() {
        return this.d;
    }

    public int g() {
        return this.g;
    }

    public void h() {
        U50.R0.y(this);
    }

    public boolean i() {
        return this.e;
    }

    public boolean j() {
        return this.c;
    }

    public void k(int i2) {
        this.f = i2;
    }

    public void l(boolean z) {
        this.h = z;
    }

    public void m(long j2) {
        this.b = j2;
    }

    public void n(boolean z) {
        this.e = z;
    }

    public void o(int i2) {
        this.a = i2;
    }

    public void p(boolean z) {
        this.c = z;
    }

    public void q(int i2) {
        this.d = i2;
    }

    public void r(int i2) {
        this.g = i2;
    }
}
