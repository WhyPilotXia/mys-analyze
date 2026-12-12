package B50;

/* renamed from: B50.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0196b extends B50.C<j60.C1055f> {
    public m60.J c;
    public java.lang.String d;
    public java.lang.String e;

    public C0196b(e60.n0 n0Var) {
        super(n0Var);
        this.e = e60.C0805v.F;
    }

    public static void f(e60.n0 n0Var, java.lang.String str, m60.O o, j60.C1057h c1057h, m60.F f, e60.T t, java.lang.String str2) throws java.io.IOException {
        e60.C0801q c0801q = new e60.C0801q();
        c0801q.t(c1057h.u(t));
        c0801q.j(new e60.X(n0Var));
        c0801q.k(c0801q.c());
        c0801q.o(str2);
        if (f != null) {
            c0801q.s(f);
        }
        e60.M mR = t.r(c0801q);
        t.flush();
        e60.i0 i0VarM2 = n0Var.M2(str);
        if (f != null) {
            i0VarM2.C(f);
        } else {
            i0VarM2.C(e60.M.P0());
        }
        i0VarM2.F(mR);
        i0VarM2.N(o);
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public j60.C1055f call() throws C50.AbstractC0228i {
        m60.F f;
        a();
        j60.C1057h c1057hK = j60.C1057h.k();
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                e60.T tK1 = this.a.k1();
                try {
                    e60.InterfaceC0783b0 interfaceC0783b0J = this.a.j(this.e);
                    if (interfaceC0783b0J != null) {
                        m60.F fD2 = o.D2(interfaceC0783b0J.a());
                        f = fD2;
                        c1057hK = j60.C1057h.m(o.c1(), fD2);
                    } else {
                        f = null;
                    }
                    c1057hK.r(this.c, this.d, tK1);
                    f(this.a, this.e, o, c1057hK, f, tK1, "Notes added by 'git notes add'");
                    j60.C1055f c1055fG = c1057hK.g(this.c);
                    if (tK1 != null) {
                        tK1.close();
                    }
                    o.close();
                    return c1055fG;
                } finally {
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    th = th2;
                } else if (null != th2) {
                    th.addSuppressed(th2);
                }
                o.close();
                throw th;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (java.io.IOException e) {
                    throw new C50.p(e.getMessage(), e);
                }
            }
            throw null;
        }
    }

    public B50.C0196b g(java.lang.String str) {
        a();
        this.d = str;
        return this;
    }

    public B50.C0196b h(java.lang.String str) {
        a();
        this.e = str;
        return this;
    }

    public B50.C0196b i(m60.J j) {
        a();
        this.c = j;
        return this;
    }
}
