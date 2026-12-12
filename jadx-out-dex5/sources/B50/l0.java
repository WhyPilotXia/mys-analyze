package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l0 extends B50.t0<B50.l0, e60.n0> {
    public java.lang.String f;
    public java.lang.String g;
    public java.lang.String h;
    public e60.Y i;

    public l0(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public e60.n0 call() throws java.lang.Throwable {
        a();
        java.lang.String str = this.g;
        if (str == null || str.length() == 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().X8);
        }
        java.lang.String str2 = this.h;
        if (str2 == null || str2.length() == 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().zd);
        }
        java.lang.String str3 = this.f;
        if (str3 == null || str3.length() == 0) {
            this.f = this.g;
        }
        try {
            Z50.a.b(this.f);
            Z50.a.c(this.g);
            Z50.a.d(this.h);
            try {
                if (p()) {
                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().Gb, this.g));
                }
                try {
                    java.lang.String strA0 = q60.C1462d.a0(this.a, this.h);
                    java.io.File fileX = q60.C1462d.X(this.a, this.g);
                    B50.C0207m c0207mW = B50.B.w();
                    e(c0207mW);
                    c0207mW.F(fileX);
                    c0207mW.I(new java.io.File(new java.io.File(this.a.B(), e60.C0805v.x0), this.g));
                    c0207mW.P(strA0);
                    e60.Y y = this.i;
                    if (y != null) {
                        c0207mW.M(y);
                    }
                    try {
                        B50.B bCall = c0207mW.call();
                        try {
                            e60.n0 n0VarR = bCall.R();
                            n0VarR.R0();
                            bCall.close();
                            e60.u0 u0VarZ = this.a.z();
                            u0VarZ.Z(e60.C0802s.j, this.f, "url", strA0);
                            try {
                                u0VarZ.j0();
                                o60.C1253a c1253a = new o60.C1253a(new java.io.File(this.a.I0(), e60.C0805v.u0), this.a.P());
                                try {
                                    c1253a.i0();
                                    c1253a.Z(e60.C0802s.j, this.f, "path", this.g);
                                    c1253a.Z(e60.C0802s.j, this.f, "url", this.h);
                                    c1253a.j0();
                                    B50.C0195a c0195a = new B50.C0195a(this.a);
                                    c0195a.e(e60.C0805v.u0);
                                    c0195a.e(this.g);
                                    try {
                                        c0195a.call();
                                        return n0VarR;
                                    } catch (C50.r e) {
                                        throw new C50.p(e.getMessage(), e);
                                    }
                                } catch (H50.C0246g | java.io.IOException e2) {
                                    throw new C50.p(e2.getMessage(), e2);
                                }
                            } catch (java.io.IOException e3) {
                                throw new C50.p(e3.getMessage(), e3);
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (java.io.IOException e4) {
                    throw new C50.p(e4.getMessage(), e4);
                }
            } catch (java.io.IOException e5) {
                throw new C50.p(e5.getMessage(), e5);
            }
        } catch (Z50.a.C0082a e6) {
            throw new java.lang.IllegalArgumentException(e6.getMessage());
        }
    }

    public B50.l0 l(java.lang.String str) {
        this.f = str;
        return this;
    }

    public B50.l0 m(java.lang.String str) {
        this.g = str;
        return this;
    }

    public B50.l0 n(e60.Y y) {
        this.i = y;
        return this;
    }

    public B50.l0 o(java.lang.String str) {
        this.h = str;
        return this;
    }

    public boolean p() throws java.io.IOException {
        u60.h hVarG = u60.h.g(this.g);
        try {
            q60.C1462d c1462dB = q60.C1462d.b(this.a);
            try {
                boolean zF0 = c1462dB.R0(hVarG).F0();
                c1462dB.close();
                return zF0;
            } finally {
            }
        } finally {
        }
    }
}
