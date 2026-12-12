package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class K extends B50.t0<B50.K, java.util.Collection<e60.InterfaceC0783b0>> {
    public java.lang.String f;
    public boolean g;
    public boolean h;
    public java.lang.String i;

    public K(e60.n0 n0Var) {
        super(n0Var);
        this.f = e60.C0805v.j0;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public java.util.Collection<e60.InterfaceC0783b0> call() throws C50.AbstractC0228i {
        return m().values();
    }

    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> l() throws C50.AbstractC0228i {
        return java.util.Collections.unmodifiableMap(m());
    }

    public final java.util.Map<java.lang.String, e60.InterfaceC0783b0> m() throws C50.AbstractC0228i {
        a();
        java.lang.Throwable th = null;
        try {
            e60.n0 n0Var = this.a;
            org.eclipse.jgit.transport.AbstractC1365r1 abstractC1365r1R0 = n0Var != null ? org.eclipse.jgit.transport.AbstractC1365r1.R0(n0Var, this.f) : org.eclipse.jgit.transport.AbstractC1365r1.g1(new org.eclipse.jgit.transport.G1(this.f));
            try {
                abstractC1365r1R0.y2(this.i);
                f(abstractC1365r1R0);
                java.util.ArrayList arrayList = new java.util.ArrayList(1);
                if (this.h) {
                    arrayList.add(new org.eclipse.jgit.transport.V0("refs/tags/*:refs/remotes/origin/tags/*"));
                }
                if (this.g) {
                    arrayList.add(new org.eclipse.jgit.transport.V0("refs/heads/*:refs/remotes/origin/*"));
                }
                java.util.HashMap map = new java.util.HashMap();
                try {
                    org.eclipse.jgit.transport.B bB1 = abstractC1365r1R0.B1();
                    try {
                        java.util.Collection<e60.InterfaceC0783b0> collectionB1 = bB1.b1();
                        if (arrayList.isEmpty()) {
                            for (e60.InterfaceC0783b0 interfaceC0783b0 : collectionB1) {
                                map.put(interfaceC0783b0.getName(), interfaceC0783b0);
                            }
                        } else {
                            for (e60.InterfaceC0783b0 interfaceC0783b02 : collectionB1) {
                                java.util.Iterator it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((org.eclipse.jgit.transport.V0) it.next()).s(interfaceC0783b02)) {
                                            map.put(interfaceC0783b02.getName(), interfaceC0783b02);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        bB1.close();
                        abstractC1365r1R0.close();
                        return map;
                    } catch (java.lang.Throwable th2) {
                        if (bB1 != null) {
                            bB1.close();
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
                    th.addSuppressed(th3);
                    throw null;
                }
            } catch (java.lang.Throwable th4) {
                if (abstractC1365r1R0 != null) {
                    abstractC1365r1R0.close();
                }
                throw th4;
            }
        } catch (java.lang.Throwable th5) {
            if (0 == 0) {
                throw th5;
            }
            if (null == th5) {
                throw null;
            }
            try {
                th.addSuppressed(th5);
                throw null;
            } catch (H50.B e) {
                throw new C50.p(P50.a.d().a4, e);
            } catch (H50.T e2) {
                throw new C50.E(e2.getMessage(), e2);
            } catch (java.net.URISyntaxException e3) {
                throw new C50.n(java.text.MessageFormat.format(P50.a.d().p6, this.f), e3);
            }
        }
    }

    public B50.K n(boolean z) {
        this.g = z;
        return this;
    }

    public B50.K o(java.lang.String str) {
        a();
        this.f = str;
        return this;
    }

    public B50.K p(boolean z) {
        this.h = z;
        return this;
    }

    public B50.K q(java.lang.String str) {
        this.i = str;
        return this;
    }
}
