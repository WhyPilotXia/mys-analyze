package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e0 extends B50.C<j60.C1055f> {
    public m60.J c;
    public java.lang.String d;

    public e0(e60.n0 n0Var) {
        super(n0Var);
        this.d = e60.C0805v.F;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public j60.C1055f call() throws C50.AbstractC0228i {
        a();
        j60.C1057h c1057hK = j60.C1057h.k();
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g(this.d);
                if (interfaceC0783b0G != null) {
                    c1057hK = j60.C1057h.m(o.c1(), o.D2(interfaceC0783b0G.a()));
                }
                j60.C1055f c1055fG = c1057hK.g(this.c);
                o.close();
                return c1055fG;
            } catch (java.lang.Throwable th2) {
                o.close();
                throw th2;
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

    public B50.e0 f(java.lang.String str) {
        a();
        this.d = str;
        return this;
    }

    public B50.e0 g(m60.J j) {
        a();
        this.c = j;
        return this;
    }
}
