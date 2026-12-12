package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class J0 extends e60.i0 {
    public static volatile /* synthetic */ int[] q;
    public final U50.H0 n;
    public boolean o;
    public U50.C0386e0 p;

    public J0(U50.H0 h0, e60.InterfaceC0783b0 interfaceC0783b0) {
        super(interfaceC0783b0);
        this.n = h0;
    }

    public static /* synthetic */ int[] P() {
        int[] iArr = q;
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
        q = iArr2;
        return iArr2;
    }

    @Override // e60.i0
    public boolean K(boolean z) throws java.io.IOException {
        this.o = z;
        e60.InterfaceC0783b0 interfaceC0783b0M = m();
        if (z) {
            interfaceC0783b0M = interfaceC0783b0M.g();
        }
        java.lang.String name = interfaceC0783b0M.getName();
        U50.C0386e0 c0386e0 = new U50.C0386e0(this.n.O(name));
        this.p = c0386e0;
        if (!c0386e0.l()) {
            return false;
        }
        e60.InterfaceC0783b0 interfaceC0783b0H = this.n.h(name);
        G(interfaceC0783b0H != null ? interfaceC0783b0H.a() : null);
        return true;
    }

    @Override // e60.i0
    public void L() {
        U50.C0386e0 c0386e0 = this.p;
        if (c0386e0 != null) {
            c0386e0.s();
            this.p = null;
        }
    }

    @Override // e60.i0
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public U50.H0 n() {
        return this.n;
    }

    public final java.lang.String R(e60.i0.c cVar) {
        int i = P()[cVar.ordinal()];
        if (i == 4) {
            return e60.k0.T3;
        }
        if (i == 5) {
            return e60.k0.V3;
        }
        if (i != 6) {
            return null;
        }
        return e60.k0.U3;
    }

    @Override // e60.i0
    public e60.i0.c d(e60.i0.c cVar) throws java.io.IOException {
        if (m().c() != e60.InterfaceC0783b0.a.NEW) {
            this.n.K(this);
        }
        return cVar;
    }

    @Override // e60.i0
    public e60.i0.c e(java.lang.String str) throws java.lang.Throwable {
        this.p.p(((U50.Z0) this.n.S().z().l(U50.Z0.d)).d());
        this.p.r(true);
        this.p.w(e60.C0805v.b(U50.H0.q + str + '\n'));
        java.lang.String strP = p();
        if (strP != null) {
            this.n.c0(t(), this, strP, false);
        }
        if (!this.p.c()) {
            return e60.i0.c.LOCK_FAILURE;
        }
        this.n.z0(this, this.p.h(), str);
        return m().c() == e60.InterfaceC0783b0.a.NEW ? e60.i0.c.NEW : e60.i0.c.FORCED;
    }

    @Override // e60.i0
    public e60.i0.c f(e60.i0.c cVar) throws java.lang.Throwable {
        java.lang.String strR;
        this.p.p(((U50.Z0) this.n.S().z().l(U50.Z0.d)).d());
        this.p.r(true);
        this.p.v(j());
        java.lang.String strP = p();
        if (strP != null) {
            if (v() && (strR = R(cVar)) != null) {
                if (strP.length() > 0) {
                    strP = strP + ": " + strR;
                } else {
                    strP = strR;
                }
            }
            this.n.c0(t(), this, strP, this.o);
        }
        if (!this.p.c()) {
            return e60.i0.c.LOCK_FAILURE;
        }
        this.n.y0(this, this.p.h());
        return cVar;
    }

    @Override // e60.i0
    public e60.n0 q() {
        return this.n.S();
    }
}
