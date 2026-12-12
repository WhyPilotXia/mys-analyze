package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m0 extends B50.C<java.util.Collection<B50.n0>> {
    public static volatile /* synthetic */ int[] e;
    public final java.util.Collection<java.lang.String> c;
    public boolean d;

    public static class a extends C50.AbstractC0228i {
        public static final long b = 1;

        public a(java.lang.String str) {
            super(java.text.MessageFormat.format(P50.a.d().V7, str));
        }
    }

    public enum b {
        ALREADY_DEINITIALIZED,
        SUCCESS,
        FORCED,
        DIRTY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.m0.b[] valuesCustom() {
            B50.m0.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            B50.m0.b[] bVarArr = new B50.m0.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public m0(e60.n0 n0Var) {
        super(n0Var);
        this.c = new java.util.ArrayList();
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = e;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[B50.m0.b.valuesCustom().length];
        try {
            iArr2[B50.m0.b.ALREADY_DEINITIALIZED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[B50.m0.b.DIRTY.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[B50.m0.b.FORCED.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[B50.m0.b.SUCCESS.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        e = iArr2;
        return iArr2;
    }

    public B50.m0 f(java.lang.String str) {
        this.c.add(str);
        return this;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Throwable] */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public java.util.Collection<B50.n0> call() throws java.lang.Throwable {
        a();
        try {
            if (this.c.isEmpty()) {
                return java.util.Collections.emptyList();
            }
            for (java.lang.String str : this.c) {
                if (!k(str)) {
                    throw new B50.m0.a(str);
                }
            }
            java.util.ArrayList arrayList = new java.util.ArrayList(this.c.size());
            java.lang.Throwable th = 0;
            th = 0;
            th = 0;
            th = 0;
            th = 0;
            try {
                m60.O o = new m60.O(this.a);
                try {
                    q60.C1462d c1462dB = q60.C1462d.b(this.a);
                    try {
                        c1462dB.R0(u60.i.c(this.c));
                        e60.u0 u0VarZ = this.a.z();
                        while (c1462dB.F0()) {
                            java.lang.String path = c1462dB.getPath();
                            java.lang.String strS = c1462dB.s();
                            B50.m0.b bVarH = h(o, path);
                            int i = e()[bVarH.ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    i(path);
                                } else {
                                    if (i != 4) {
                                        th = java.text.MessageFormat.format(P50.a.d().Oc, bVarH);
                                        throw new C50.p(th);
                                    }
                                    if (this.d) {
                                        i(path);
                                        bVarH = B50.m0.b.FORCED;
                                    }
                                }
                            }
                            u0VarZ.h0(e60.C0802s.j, strS);
                            arrayList.add(new B50.n0(path, bVarH));
                        }
                        c1462dB.close();
                        o.close();
                        return arrayList;
                    } catch (java.lang.Throwable th2) {
                        if (c1462dB == null) {
                            throw th2;
                        }
                        c1462dB.close();
                        throw th2;
                    }
                } catch (java.lang.Throwable th3) {
                    if (th == 0) {
                        th = th3;
                    } else if (th != th3) {
                        th.addSuppressed(th3);
                    }
                    o.close();
                    throw th;
                }
            } catch (java.lang.Throwable th4) {
                if (th == 0) {
                    throw th4;
                }
                if (th != th4) {
                    th.addSuppressed(th4);
                }
                throw th;
            }
        } catch (H50.C0246g e2) {
            throw new C50.j(e2.getMessage(), e2);
        } catch (java.io.IOException e3) {
            throw new C50.p(e3.getMessage(), e3);
        }
    }

    public final B50.m0.b h(m60.O o, java.lang.String str) throws C50.AbstractC0228i, java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g("HEAD");
        if (interfaceC0783b0G == null) {
            throw new C50.s(P50.a.d().C6);
        }
        m60.N nZ1 = o.D2(interfaceC0783b0G.a()).z1();
        java.lang.Throwable th = null;
        try {
            q60.C1462d c1462dC = q60.C1462d.c(this.a, nZ1, str);
            try {
                e60.M mO = c1462dC.o();
                if (mO == null) {
                    B50.m0.b bVar = B50.m0.b.ALREADY_DEINITIALIZED;
                    c1462dC.close();
                    return bVar;
                }
                if (!mO.w(c1462dC.Q())) {
                    B50.m0.b bVar2 = B50.m0.b.DIRTY;
                    c1462dC.close();
                    return bVar2;
                }
                c1462dC.close();
                try {
                    q60.C1462d c1462dB = q60.C1462d.b(this.a);
                    try {
                        if (!c1462dB.F0()) {
                            B50.m0.b bVar3 = B50.m0.b.DIRTY;
                            c1462dB.close();
                            return bVar3;
                        }
                        if (!mO.w(c1462dB.Q())) {
                            B50.m0.b bVar4 = B50.m0.b.DIRTY;
                            c1462dB.close();
                            return bVar4;
                        }
                        try {
                            e60.n0 n0VarV = c1462dB.V();
                            try {
                                B50.m0.b bVar5 = B50.B.w2(n0VarV).H1().call().m() ? B50.m0.b.SUCCESS : B50.m0.b.DIRTY;
                                if (n0VarV != null) {
                                    n0VarV.close();
                                }
                                c1462dB.close();
                                return bVar5;
                            } catch (java.lang.Throwable th2) {
                                if (n0VarV != null) {
                                    n0VarV.close();
                                }
                                throw th2;
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
            if (0 == 0) {
                throw th;
            }
            if (null != th) {
                th.addSuppressed(th);
            }
        }
    }

    public final void i(java.lang.String str) throws java.io.IOException {
        java.io.File file = new java.io.File(this.a.I0(), str);
        if (!file.isDirectory()) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().r4, str));
        }
        java.io.File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (java.io.File file2 : fileArrListFiles) {
                v60.C1758t.h(file2, 1);
            }
        }
    }

    public B50.m0 j(boolean z) {
        this.d = z;
        return this;
    }

    public final boolean k(java.lang.String str) throws java.io.IOException {
        u60.h hVarG = u60.h.g(str);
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
