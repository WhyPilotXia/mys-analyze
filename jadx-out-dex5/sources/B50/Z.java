package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Z extends B50.C<j60.C1055f> {
    public m60.J c;
    public java.lang.String d;

    public Z(e60.n0 n0Var) {
        super(n0Var);
        this.d = e60.C0805v.F;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public j60.C1055f call() throws C50.AbstractC0228i {
        m60.F f;
        j60.C1057h c1057hM;
        a();
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                e60.T tK1 = this.a.k1();
                try {
                    j60.C1057h c1057hK = j60.C1057h.k();
                    e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g(this.d);
                    if (interfaceC0783b0G != null) {
                        m60.F fD2 = o.D2(interfaceC0783b0G.a());
                        f = fD2;
                        c1057hM = j60.C1057h.m(o.c1(), fD2);
                    } else {
                        f = null;
                        c1057hM = c1057hK;
                    }
                    c1057hM.r(this.c, null, tK1);
                    B50.C0196b.f(this.a, this.d, o, c1057hM, f, tK1, "Notes removed by 'git notes remove'");
                    j60.C1055f c1055fG = c1057hM.g(this.c);
                    if (tK1 != null) {
                        tK1.close();
                    }
                    o.close();
                    return c1055fG;
                } catch (java.lang.Throwable th2) {
                    if (tK1 != null) {
                        tK1.close();
                    }
                    throw th2;
                }
            } catch (java.lang.Throwable th3) {
                if (0 == 0) {
                    th = th3;
                } else if (null != th3) {
                    th.addSuppressed(th3);
                }
                o.close();
                throw th;
            }
        } catch (java.lang.Throwable th4) {
            if (0 == 0) {
                throw th4;
            }
            if (null == th4) {
                throw null;
            }
            try {
                th.addSuppressed(th4);
                throw null;
            } catch (java.io.IOException e) {
                throw new C50.p(e.getMessage(), e);
            }
            throw new C50.p(e.getMessage(), e);
        }
    }

    public B50.Z f(java.lang.String str) {
        a();
        this.d = str;
        return this;
    }

    public B50.Z g(m60.J j) {
        a();
        this.c = j;
        return this;
    }
}
