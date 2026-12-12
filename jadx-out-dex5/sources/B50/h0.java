package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h0 extends B50.C<e60.M> {
    public static volatile /* synthetic */ int[] e;
    public int c;
    public boolean d;

    public h0(e60.n0 n0Var) {
        super(n0Var);
        if (!(n0Var.m0() instanceof U50.H0)) {
            throw new java.lang.UnsupportedOperationException(P50.a.d().zb);
        }
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = e;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.i0.c.valuesCustom().length];
        try {
            iArr2[e60.i0.c.FAST_FORWARD.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.i0.c.FORCED.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.i0.c.IO_FAILURE.ordinal()] = 9;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[e60.i0.c.LOCK_FAILURE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[e60.i0.c.NEW.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[e60.i0.c.NOT_ATTEMPTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[e60.i0.c.NO_CHANGE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        try {
            iArr2[e60.i0.c.REJECTED.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused8) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_CURRENT_BRANCH.ordinal()] = 8;
        } catch (java.lang.NoSuchFieldError unused9) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_MISSING_OBJECT.ordinal()] = 11;
        } catch (java.lang.NoSuchFieldError unused10) {
        }
        try {
            iArr2[e60.i0.c.REJECTED_OTHER_REASON.ordinal()] = 12;
        } catch (java.lang.NoSuchFieldError unused11) {
        }
        try {
            iArr2[e60.i0.c.RENAMED.ordinal()] = 10;
        } catch (java.lang.NoSuchFieldError unused12) {
        }
        e = iArr2;
        return iArr2;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public e60.M call() throws C50.AbstractC0228i {
        a();
        e60.InterfaceC0783b0 interfaceC0783b0I = i();
        if (interfaceC0783b0I == null) {
            return null;
        }
        if (this.d) {
            h(interfaceC0783b0I);
            return null;
        }
        try {
            e60.l0 l0VarO0 = this.a.o0(e60.C0805v.H);
            if (l0VarO0 == null) {
                throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, interfaceC0783b0I));
            }
            java.util.List<e60.k0> listD = l0VarO0.d();
            if (this.c >= listD.size()) {
                throw new C50.p(P50.a.d().yb);
            }
            if (listD.size() == 1) {
                h(interfaceC0783b0I);
                return null;
            }
            U50.H0 h0 = (U50.H0) this.a.m0();
            U50.M0 m0 = new U50.M0(h0, true);
            java.lang.String strI = U50.M0.i(e60.C0805v.H);
            java.io.File fileD0 = h0.d0(strI);
            java.io.File fileD02 = h0.d0(e60.C0805v.H);
            if (fileD0.exists()) {
                throw new C50.p(P50.a.d().xb, new H50.C0258t(fileD02));
            }
            listD.remove(this.c);
            try {
                e60.M mP0 = e60.M.P0();
                int size = listD.size() - 1;
                while (size >= 0) {
                    e60.k0 k0Var = listD.get(size);
                    int i = size;
                    m0.f(strI, mP0, k0Var.d(), k0Var.f(), k0Var.c());
                    mP0 = k0Var.d();
                    size = i - 1;
                }
                try {
                    v60.C1758t.I(fileD0, fileD02, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
                    l(interfaceC0783b0I, mP0);
                    try {
                        e60.InterfaceC0783b0 interfaceC0783b0G = this.a.g(e60.C0805v.H);
                        if (interfaceC0783b0G != null) {
                            return interfaceC0783b0G.a();
                        }
                        return null;
                    } catch (java.io.IOException e2) {
                        throw new C50.m(java.text.MessageFormat.format(P50.a.d().M0, e60.C0805v.H), e2);
                    }
                } catch (java.io.IOException e3) {
                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().ca, fileD0.getPath(), fileD02.getPath()), e3);
                }
            } catch (java.io.IOException e4) {
                throw new C50.p(P50.a.d().xb, e4);
            }
        } catch (java.io.IOException e5) {
            throw new C50.p(P50.a.d().xb, e5);
        }
    }

    public final e60.i0 g(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        e60.i0 i0VarM2 = this.a.M2(e60.C0805v.H);
        i0VarM2.c();
        i0VarM2.C(interfaceC0783b0.a());
        i0VarM2.E(true);
        return i0VarM2;
    }

    public final void h(e60.InterfaceC0783b0 interfaceC0783b0) {
        try {
            e60.i0.c cVarA = g(interfaceC0783b0).a();
            if (e60.i0.c.FORCED == cVarA) {
            } else {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().wb, cVarA));
            }
        } catch (java.io.IOException e2) {
            throw new C50.p(P50.a.d().xb, e2);
        }
    }

    public final e60.InterfaceC0783b0 i() throws C50.AbstractC0228i {
        try {
            return this.a.g(e60.C0805v.H);
        } catch (java.io.IOException e2) {
            throw new C50.m(java.text.MessageFormat.format(P50.a.d().M0, e60.C0805v.H), e2);
        }
    }

    public B50.h0 j(boolean z) {
        this.d = z;
        return this;
    }

    public B50.h0 k(int i) {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException();
        }
        this.c = i;
        return this;
    }

    public final void l(e60.InterfaceC0783b0 interfaceC0783b0, e60.M m) {
        try {
            e60.i0 i0VarG = g(interfaceC0783b0);
            i0VarG.F(m);
            e60.i0.c cVarM = i0VarG.M();
            int i = e()[cVarM.ordinal()];
            if (i != 3 && i != 4 && i != 5) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().xd, e60.C0805v.H, m, cVarM));
            }
        } catch (java.io.IOException e2) {
            throw new C50.p(P50.a.d().xb, e2);
        }
    }
}
