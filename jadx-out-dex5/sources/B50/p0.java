package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p0 extends B50.C<java.util.Map<java.lang.String, q60.C1460b>> {
    public final java.util.Collection<java.lang.String> c;

    public p0(e60.n0 n0Var) {
        super(n0Var);
        this.c = new java.util.ArrayList();
    }

    public B50.p0 e(java.lang.String str) {
        this.c.add(str);
        return this;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.util.Map<java.lang.String, q60.C1460b> call() throws C50.AbstractC0228i {
        a();
        java.lang.Throwable th = null;
        try {
            q60.C1462d c1462dB = q60.C1462d.b(this.a);
            try {
                if (!this.c.isEmpty()) {
                    c1462dB.R0(u60.i.c(this.c));
                }
                java.util.HashMap map = new java.util.HashMap();
                while (c1462dB.F0()) {
                    q60.C1460b c1460bG = g(c1462dB);
                    map.put(c1460bG.c(), c1460bG);
                }
                c1462dB.close();
                return map;
            } catch (java.lang.Throwable th2) {
                if (c1462dB != null) {
                    c1462dB.close();
                }
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
                throw null;
            } catch (H50.C0246g e) {
                e = e;
                throw new C50.p(e.getMessage(), e);
            } catch (java.io.IOException e2) {
                e = e2;
                throw new C50.p(e.getMessage(), e);
            }
        }
    }

    public final q60.C1460b g(q60.C1462d c1462d) throws H50.C0246g, java.io.IOException {
        e60.M mQ = c1462d.Q();
        java.lang.String path = c1462d.getPath();
        if (c1462d.z() == null) {
            return new q60.C1460b(q60.EnumC1461c.MISSING, path, mQ);
        }
        if (c1462d.g() == null) {
            return new q60.C1460b(q60.EnumC1461c.UNINITIALIZED, path, mQ);
        }
        try {
            e60.n0 n0VarV = c1462d.V();
            try {
                if (n0VarV != null) {
                    e60.M mA2 = n0VarV.A2("HEAD");
                    n0VarV.close();
                    return mA2 == null ? new q60.C1460b(q60.EnumC1461c.UNINITIALIZED, path, mQ, mA2) : !mA2.w(mQ) ? new q60.C1460b(q60.EnumC1461c.REV_CHECKED_OUT, path, mQ, mA2) : new q60.C1460b(q60.EnumC1461c.INITIALIZED, path, mQ, mA2);
                }
                q60.C1460b c1460b = new q60.C1460b(q60.EnumC1461c.UNINITIALIZED, path, mQ);
                if (n0VarV != null) {
                    n0VarV.close();
                }
                return c1460b;
            } finally {
            }
        } finally {
        }
    }
}
