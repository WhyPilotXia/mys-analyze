package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class q0 extends B50.C<java.util.Map<java.lang.String, java.lang.String>> {
    public final java.util.Collection<java.lang.String> c;

    public q0(e60.n0 n0Var) {
        super(n0Var);
        this.c = new java.util.ArrayList();
    }

    public B50.q0 e(java.lang.String str) {
        this.c.add(str);
        return this;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public java.util.Map<java.lang.String, java.lang.String> call() throws C50.AbstractC0228i {
        a();
        java.lang.Throwable th = null;
        try {
            q60.C1462d c1462dB = q60.C1462d.b(this.a);
            try {
                if (!this.c.isEmpty()) {
                    c1462dB.R0(u60.i.c(this.c));
                }
                java.util.HashMap map = new java.util.HashMap();
                e60.u0 u0VarZ = this.a.z();
                while (c1462dB.F0()) {
                    java.lang.String strR = c1462dB.R();
                    if (strR != null) {
                        java.lang.String path = c1462dB.getPath();
                        u0VarZ.Z(e60.C0802s.j, path, "url", strR);
                        map.put(path, strR);
                        try {
                            e60.n0 n0VarV = c1462dB.V();
                            if (n0VarV != null) {
                                try {
                                    e60.u0 u0VarZ2 = n0VarV.z();
                                    java.lang.String strG = g(n0VarV);
                                    java.lang.String strG2 = strG != null ? u0VarZ2.G(e60.C0802s.b, strG, "remote") : null;
                                    if (strG2 == null) {
                                        strG2 = e60.C0805v.j0;
                                    }
                                    u0VarZ2.Z("remote", strG2, "url", strR);
                                    u0VarZ2.j0();
                                } catch (java.lang.Throwable th2) {
                                    th = th2;
                                    n0VarV.close();
                                    throw th;
                                }
                            } else if (n0VarV != null) {
                            }
                            n0VarV.close();
                        } finally {
                        }
                    }
                }
                if (!map.isEmpty()) {
                    u0VarZ.j0();
                }
                c1462dB.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public java.lang.String g(e60.n0 n0Var) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = n0Var.g("HEAD");
        if (interfaceC0783b0G == null || !interfaceC0783b0G.i()) {
            return null;
        }
        return e60.n0.I2(interfaceC0783b0G.g().getName());
    }
}
