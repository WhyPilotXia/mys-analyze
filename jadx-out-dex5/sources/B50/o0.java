package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o0 extends B50.C<java.util.Collection<java.lang.String>> {
    public final java.util.Collection<java.lang.String> c;

    public o0(e60.n0 n0Var) {
        super(n0Var);
        this.c = new java.util.ArrayList();
    }

    public B50.o0 e(java.lang.String str) {
        this.c.add(str);
        return this;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.util.Collection<java.lang.String> call() throws C50.AbstractC0228i {
        a();
        java.lang.Throwable th = null;
        try {
            q60.C1462d c1462dB = q60.C1462d.b(this.a);
            try {
                if (!this.c.isEmpty()) {
                    c1462dB.R0(u60.i.c(this.c));
                }
                e60.u0 u0VarZ = this.a.z();
                java.util.ArrayList arrayList = new java.util.ArrayList();
                while (c1462dB.F0()) {
                    if (c1462dB.g() == null) {
                        java.lang.String path = c1462dB.getPath();
                        java.lang.String strS = c1462dB.s();
                        java.lang.String strR = c1462dB.R();
                        java.lang.String strB = c1462dB.B();
                        if (strR != null) {
                            u0VarZ.Z(e60.C0802s.j, strS, "url", strR);
                        }
                        if (strB != null) {
                            u0VarZ.Z(e60.C0802s.j, strS, e60.C0802s.o0, strB);
                        }
                        if (strR != null || strB != null) {
                            arrayList.add(path);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    u0VarZ.j0();
                }
                c1462dB.close();
                return arrayList;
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
}
