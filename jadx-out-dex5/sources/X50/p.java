package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p {
    public final X50.y a;
    public boolean c;
    public long f;
    public X50.y.d g;
    public final java.util.ArrayDeque<X50.u> b = new java.util.ArrayDeque<>();
    public long d = 0;
    public long e = Long.MAX_VALUE;

    public p(java.io.OutputStream outputStream) {
        this.a = new X50.y(outputStream);
    }

    public void a(java.util.List<X50.u> list) throws java.io.IOException {
        java.util.Iterator<X50.u> it = list.iterator();
        while (it.hasNext()) {
            this.b.add(it.next());
        }
    }

    public void b() throws java.io.IOException {
        X50.f fVar = new X50.f(new java.util.ArrayList(this.b));
        fVar.R(this.c);
        this.a.E(fVar.r());
        this.a.F(fVar.s());
        this.a.p();
        e(fVar);
        d(fVar);
        this.a.u();
        this.g = this.a.y();
    }

    public X50.y.d c() {
        return this.g;
    }

    public final void d(X50.f fVar) throws java.io.IOException {
        if (this.f == Long.MAX_VALUE) {
            return;
        }
        try {
            X50.e eVarA = fVar.a();
            while (eVarA.d()) {
                try {
                    long jC = eVarA.c();
                    if (jC <= this.e && jC >= this.d) {
                        java.lang.String strA = eVarA.a();
                        e60.k0 k0VarB = eVarA.b();
                        if (k0VarB != null) {
                            e60.X xF = k0VarB.f();
                            if (xF.g().getTime() >= this.f) {
                                this.a.N(strA, jC, xF, k0VarB.e(), k0VarB.d(), k0VarB.c());
                            }
                        } else if (this.c) {
                            this.a.r(strA, jC);
                        }
                    }
                } catch (java.lang.Throwable th) {
                    if (eVarA != null) {
                        eVarA.close();
                    }
                    throw th;
                }
            }
            eVarA.close();
        } finally {
        }
    }

    public final void e(X50.f fVar) throws java.io.IOException {
        try {
            X50.i iVarB = fVar.b();
            while (iVarB.b()) {
                try {
                    this.a.Q(iVarB.a(), iVarB.a().h());
                } catch (java.lang.Throwable th) {
                    if (iVarB != null) {
                        iVarB.close();
                    }
                    throw th;
                }
            }
            iVarB.close();
        } finally {
        }
    }

    public X50.p f(X50.q qVar) {
        this.a.D(qVar);
        return this;
    }

    public X50.p g(boolean z) {
        this.c = z;
        return this;
    }

    public X50.p h(long j) {
        this.e = j;
        return this;
    }

    public X50.p i(long j) {
        this.d = j;
        return this;
    }

    public X50.p j(long j) {
        this.f = j;
        return this;
    }
}
