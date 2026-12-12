package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q {
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public q() {
        this.a = 4096;
        this.e = true;
        this.f = true;
    }

    public void a(e60.r rVar) {
        this.a = rVar.s("reftable", e60.C0802s.N, this.a);
        this.b = rVar.s("reftable", "logBlockSize", this.b);
        this.c = rVar.s("reftable", "restartInterval", this.c);
        this.d = rVar.s("reftable", "indexLevels", this.d);
        this.e = rVar.p("reftable", "alignBlocks", this.e);
        this.f = rVar.p("reftable", "indexObjects", this.f);
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.a;
    }

    public int e() {
        return this.c;
    }

    public boolean f() {
        return this.e;
    }

    public boolean g() {
        return this.f;
    }

    public void h(boolean z) {
        this.e = z;
    }

    public void i(boolean z) {
        this.f = z;
    }

    public void j(int i) {
        if (i > 16777215) {
            throw new java.lang.IllegalArgumentException();
        }
        this.b = java.lang.Math.max(0, i);
    }

    public void k(int i) {
        this.d = java.lang.Math.max(0, i);
    }

    public void l(int i) {
        if (i > 16777215) {
            throw new java.lang.IllegalArgumentException();
        }
        this.a = java.lang.Math.max(0, i);
    }

    public void m(int i) {
        this.c = java.lang.Math.max(0, i);
    }

    public q(e60.n0 n0Var) {
        this.a = 4096;
        this.e = true;
        this.f = true;
        a(n0Var.z());
    }

    public q(e60.r rVar) {
        this.a = 4096;
        this.e = true;
        this.f = true;
        a(rVar);
    }

    public q(X50.q qVar) {
        this.a = 4096;
        this.e = true;
        this.f = true;
        this.a = qVar.a;
        this.b = qVar.b;
        this.c = qVar.c;
        this.d = qVar.d;
        this.e = qVar.e;
        this.f = qVar.f;
    }
}
