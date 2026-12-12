package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s0 extends B50.C<e60.InterfaceC0783b0> {
    public static volatile /* synthetic */ int[] j;
    public m60.J c;
    public java.lang.String d;
    public java.lang.String e;
    public e60.X f;
    public boolean g;
    public boolean h;
    public boolean i;

    public s0(e60.n0 n0Var) {
        super(n0Var);
        this.i = true;
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = j;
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
        j = iArr2;
        return iArr2;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public e60.InterfaceC0783b0 call() throws C50.AbstractC0228i {
        a();
        n(this.a.w0());
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                if (this.c == null) {
                    e60.M mA2 = this.a.A2("HEAD^{commit}");
                    if (mA2 == null) {
                        throw new C50.s(P50.a.d().Pb);
                    }
                    this.c = o.D2(mA2);
                }
                if (!this.i) {
                    if (this.e != null || this.f != null) {
                        throw new C50.p(P50.a.d().j7);
                    }
                    e60.InterfaceC0783b0 interfaceC0783b0V = v(this.c, o, this.d, "SimpleTag[" + this.d + " : " + this.c + "]");
                    o.close();
                    return interfaceC0783b0V;
                }
                e60.x0 x0Var = new e60.x0();
                x0Var.j(this.d);
                x0Var.g(this.e);
                x0Var.k(this.f);
                x0Var.i(this.c);
                try {
                    e60.T tK1 = this.a.k1();
                    try {
                        e60.M mS = tK1.s(x0Var);
                        tK1.flush();
                        e60.InterfaceC0783b0 interfaceC0783b0V2 = v(mS, o, x0Var.e(), x0Var.toString());
                        tK1.close();
                        o.close();
                        return interfaceC0783b0V2;
                    } catch (java.lang.Throwable th2) {
                        if (tK1 != null) {
                            tK1.close();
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
                o.close();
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
            } catch (java.io.IOException e) {
                throw new C50.p(P50.a.d().h4, e);
            }
            throw new C50.p(P50.a.d().h4, e);
        }
    }

    public java.lang.String g() {
        return this.e;
    }

    public java.lang.String h() {
        return this.d;
    }

    public m60.J i() {
        return this.c;
    }

    public e60.X j() {
        return this.f;
    }

    public boolean k() {
        return this.i;
    }

    public boolean l() {
        return this.h;
    }

    public boolean m() {
        return this.g;
    }

    public final void n(e60.t0 t0Var) throws C50.o {
        if (this.f == null && this.i) {
            this.f = new e60.X(this.a);
        }
        if (this.d != null) {
            if (e60.n0.c1(e60.C0805v.D + this.d)) {
                if (this.g) {
                    throw new java.lang.UnsupportedOperationException(P50.a.d().Ua);
                }
                return;
            }
        }
        java.lang.String str = P50.a.d().Ob;
        java.lang.String str2 = this.d;
        if (str2 == null) {
            str2 = "<null>";
        }
        throw new C50.o(java.text.MessageFormat.format(str, str2));
    }

    public B50.s0 o(boolean z) {
        this.i = z;
        return this;
    }

    public B50.s0 p(boolean z) {
        this.h = z;
        return this;
    }

    public B50.s0 q(java.lang.String str) {
        a();
        this.e = str;
        return this;
    }

    public B50.s0 r(java.lang.String str) {
        a();
        this.d = str;
        return this;
    }

    public B50.s0 s(m60.J j2) {
        this.c = j2;
        return this;
    }

    public B50.s0 t(boolean z) {
        this.g = z;
        return this;
    }

    public B50.s0 u(e60.X x) {
        this.f = x;
        return this;
    }

    public final e60.InterfaceC0783b0 v(e60.M m, m60.O o, java.lang.String str, java.lang.String str2) throws C50.x, java.io.IOException, C50.C0224e {
        java.lang.String str3 = e60.C0805v.D + str;
        e60.i0 i0VarM2 = this.a.M2(str3);
        i0VarM2.F(m);
        i0VarM2.E(this.h);
        i0VarM2.J("tagged " + this.d, false);
        e60.i0.c cVarN = i0VarM2.N(o);
        int i = e()[cVarN.ordinal()];
        if (i == 2) {
            throw new C50.C0224e(P50.a.d().L2, i0VarM2.m(), cVarN);
        }
        if (i == 7) {
            throw new C50.x(java.text.MessageFormat.format(P50.a.d().Nb, str2));
        }
        if (i == 4 || i == 5) {
            return this.a.g(str3);
        }
        throw new C50.p(java.text.MessageFormat.format(P50.a.d().xd, str3, str2, cVarN));
    }
}
