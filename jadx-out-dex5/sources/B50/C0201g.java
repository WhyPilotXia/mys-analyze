package B50;

/* renamed from: B50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0201g extends B50.C<e60.InterfaceC0783b0> {
    public static volatile /* synthetic */ int[] q;
    public java.lang.String c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public B50.C0209o.a h;
    public java.lang.String i;
    public m60.F j;
    public B50.C0201g.c k;
    public B50.C0202h l;
    public java.util.List<java.lang.String> m;
    public boolean n;
    public java.util.Set<java.lang.String> o;
    public e60.Y p;

    /* renamed from: B50.g$a */
    public class a extends G50.i.c {
        public final /* synthetic */ e60.V d;
        public final /* synthetic */ e60.C0807x.d e;
        public final /* synthetic */ java.lang.String f;
        public final /* synthetic */ java.lang.String g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(java.lang.String str, e60.V v, e60.C0807x.d dVar, java.lang.String str2, java.lang.String str3) {
            super(str);
            this.d = v;
            this.e = dVar;
            this.f = str2;
            this.g = str3;
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            int iS = jVar.s();
            if (iS <= 0) {
                B50.C0201g.this.m(jVar, this.d, new G50.g.a(this.e, this.f));
                B50.C0201g.this.o.add(this.g);
            } else {
                if (B50.C0201g.this.k == null) {
                    H50.U u = new H50.U(jVar);
                    throw new C50.p(u.getMessage(), u);
                }
                if (iS == B50.C0201g.this.k.number) {
                    B50.C0201g.this.m(jVar, this.d, new G50.g.a(this.e, this.f));
                    B50.C0201g.this.o.add(this.g);
                }
            }
        }
    }

    /* renamed from: B50.g$b */
    public class b extends G50.i.c {
        public final /* synthetic */ e60.M d;
        public final /* synthetic */ e60.AbstractC0773A e;
        public final /* synthetic */ e60.V f;
        public final /* synthetic */ e60.C0807x.d g;
        public final /* synthetic */ java.lang.String h;
        public final /* synthetic */ java.lang.String i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(java.lang.String str, e60.M m, e60.AbstractC0773A abstractC0773A, e60.V v, e60.C0807x.d dVar, java.lang.String str2, java.lang.String str3) {
            super(str);
            this.d = m;
            this.e = abstractC0773A;
            this.f = v;
            this.g = dVar;
            this.h = str2;
            this.i = str3;
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            if (jVar.s() != 0) {
                jVar.P(0);
            }
            jVar.N(this.d);
            jVar.I(this.e);
            B50.C0201g.this.m(jVar, this.f, new G50.g.a(this.g, this.h));
            B50.C0201g.this.o.add(this.i);
        }
    }

    /* renamed from: B50.g$c */
    public enum c {
        BASE(1),
        OURS(2),
        THEIRS(3);

        private final int number;

        c(int i) {
            this.number = i;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.C0201g.c[] valuesCustom() {
            B50.C0201g.c[] cVarArrValuesCustom = values();
            int length = cVarArrValuesCustom.length;
            B50.C0201g.c[] cVarArr = new B50.C0201g.c[length];
            java.lang.System.arraycopy(cVarArrValuesCustom, 0, cVarArr, 0, length);
            return cVarArr;
        }
    }

    public C0201g(e60.n0 n0Var) {
        super(n0Var);
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = false;
        this.i = null;
        this.k = null;
        this.p = e60.J.b;
        this.m = new java.util.LinkedList();
    }

    public static /* synthetic */ int[] e() {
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

    public B50.C0201g A(boolean z) {
        a();
        this.e = z;
        return this;
    }

    public B50.C0201g B(java.lang.String str) {
        a();
        this.c = str;
        return this;
    }

    public B50.C0201g C(boolean z) {
        a();
        this.g = z;
        return this;
    }

    public B50.C0201g D(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.p = y;
        return this;
    }

    public B50.C0201g E(B50.C0201g.c cVar) {
        a();
        this.k = cVar;
        l();
        return this;
    }

    public B50.C0201g F(java.lang.String str) {
        a();
        this.i = str;
        this.j = null;
        l();
        return this;
    }

    public B50.C0201g G(m60.F f) {
        a();
        this.j = f;
        this.i = null;
        l();
        return this;
    }

    public B50.C0201g H(B50.C0209o.a aVar) {
        a();
        this.h = aVar;
        return this;
    }

    public B50.C0201g i(java.lang.String str) {
        a();
        this.m.add(str);
        return this;
    }

    public B50.C0201g j(java.util.List<java.lang.String> list) {
        a();
        this.m.addAll(list);
        return this;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public e60.InterfaceC0783b0 call() throws C50.AbstractC0228i {
        e60.M mA2;
        e60.i0.c cVarG;
        a();
        try {
            try {
                v();
                java.lang.Object[] objArr = null;
                java.lang.Object[] objArr2 = 0;
                e60.InterfaceC0783b0 interfaceC0783b0G = null;
                java.lang.Object[] objArr3 = 0;
                java.lang.Object[] objArr4 = 0;
                java.lang.Throwable th = null;
                if (!this.n && this.m.isEmpty()) {
                    if (this.f) {
                        try {
                            B50.B b2 = new B50.B(this.a);
                            try {
                                B50.C0209o c0209oE = b2.e();
                                c0209oE.l(this.c);
                                m60.F f = this.j;
                                if (f != null) {
                                    c0209oE.n(f);
                                } else {
                                    c0209oE.m(this.i);
                                }
                                B50.C0209o.a aVar = this.h;
                                if (aVar != null) {
                                    c0209oE.o(aVar);
                                }
                                c0209oE.call();
                                b2.close();
                            } catch (java.lang.Throwable th2) {
                                b2.close();
                                throw th2;
                            }
                        } finally {
                        }
                    }
                    e60.InterfaceC0783b0 interfaceC0783b0G2 = this.a.g("HEAD");
                    if (interfaceC0783b0G2 == null) {
                        throw new java.lang.UnsupportedOperationException(P50.a.d().a0);
                    }
                    java.lang.String str = U50.C0391h.c + s(interfaceC0783b0G2);
                    if (!this.g) {
                        mA2 = this.a.A2(this.c);
                        if (mA2 == null) {
                            throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, this.c));
                        }
                    } else {
                        if (this.i == null && this.j == null) {
                            e60.i0.c cVarW = this.a.M2("HEAD").w(q());
                            if (!java.util.EnumSet.of(e60.i0.c.NEW, e60.i0.c.FORCED).contains(cVarW)) {
                                throw new C50.p(java.text.MessageFormat.format(P50.a.d().m1, cVarW.name()));
                            }
                            this.l = B50.C0202h.g;
                            e60.InterfaceC0783b0 interfaceC0783b0G3 = this.a.g("HEAD");
                            if (this.l == null) {
                                this.l = B50.C0202h.f;
                            }
                            return interfaceC0783b0G3;
                        }
                        mA2 = t();
                    }
                    try {
                        m60.O o = new m60.O(this.a);
                        try {
                            e60.M mA = interfaceC0783b0G2.a();
                            m60.F fD2 = mA == null ? null : o.D2(mA);
                            m60.F fD22 = o.D2(mA2);
                            o.close();
                            m60.N nZ1 = fD2 == null ? null : fD2.z1();
                            G50.d dVarG1 = this.a.g1();
                            try {
                                G50.g gVar = new G50.g(this.a, nZ1, dVarG1, fD22.z1());
                                boolean z = true;
                                gVar.F(true);
                                gVar.G(this.e);
                                if (this.e) {
                                    gVar.F(false);
                                }
                                gVar.H(this.p);
                                try {
                                    gVar.d();
                                    dVarG1.O();
                                    e60.InterfaceC0783b0 interfaceC0783b0J = this.a.j(this.c);
                                    if (interfaceC0783b0J == null || interfaceC0783b0J.getName().startsWith(e60.C0805v.B)) {
                                        interfaceC0783b0G = interfaceC0783b0J;
                                    }
                                    java.lang.String strI2 = e60.n0.I2(this.c);
                                    e60.n0 n0Var = this.a;
                                    if (interfaceC0783b0G != null) {
                                        z = false;
                                    }
                                    e60.i0 i0VarN2 = n0Var.N2("HEAD", z);
                                    i0VarN2.E(this.d);
                                    i0VarN2.J(java.lang.String.valueOf(str) + " to " + strI2, false);
                                    if (interfaceC0783b0G != null) {
                                        cVarG = i0VarN2.w(interfaceC0783b0G.getName());
                                    } else if (this.g) {
                                        e60.i0.c cVarW2 = i0VarN2.w(q());
                                        interfaceC0783b0G = this.a.g("HEAD");
                                        cVarG = cVarW2;
                                    } else {
                                        i0VarN2.F(fD22);
                                        cVarG = i0VarN2.g();
                                    }
                                    c(false);
                                    int i = e()[cVarG.ordinal()];
                                    if (i != 3 && i != 4 && i != 5 && i != 6) {
                                        throw new C50.p(java.text.MessageFormat.format(P50.a.d().m1, cVarG.name()));
                                    }
                                    if (gVar.p().isEmpty()) {
                                        this.l = new B50.C0202h(new java.util.ArrayList(gVar.q().keySet()), gVar.o());
                                    } else {
                                        this.l = new B50.C0202h(B50.C0202h.a.NONDELETED, gVar.p(), new java.util.ArrayList(gVar.q().keySet()), gVar.o());
                                    }
                                    if (this.l == null) {
                                        this.l = B50.C0202h.f;
                                    }
                                    return interfaceC0783b0G;
                                } catch (H50.C0243d e) {
                                    this.l = new B50.C0202h(B50.C0202h.a.CONFLICTS, gVar.m());
                                    throw new C50.C0223d(gVar.m(), e);
                                }
                            } catch (java.lang.Throwable th3) {
                                dVarG1.O();
                                throw th3;
                            }
                        } catch (java.lang.Throwable th4) {
                            o.close();
                            throw th4;
                        }
                    } catch (java.lang.Throwable th5) {
                        if (0 == 0) {
                            throw th5;
                        }
                        if (null != th5) {
                            (objArr3 == true ? 1 : 0).addSuppressed(th5);
                        }
                        throw null;
                    }
                }
                n();
                this.l = new B50.C0202h(B50.C0202h.a.OK, this.m);
                c(false);
                if (this.l == null) {
                    this.l = B50.C0202h.f;
                }
                return null;
            } catch (java.io.IOException e2) {
                throw new C50.p(e2.getMessage(), e2);
            }
        } catch (java.lang.Throwable th6) {
            if (this.l == null) {
                this.l = B50.C0202h.f;
            }
            throw th6;
        }
    }

    public final void l() {
        if (this.k != null && !u()) {
            throw new java.lang.IllegalStateException(P50.a.d().b0);
        }
    }

    public final void m(G50.j jVar, e60.V v, G50.g.a aVar) {
        try {
            G50.g.f(this.a, jVar, v, true, aVar);
        } catch (java.io.IOException e) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().k1, jVar.p()), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public B50.C0201g n() throws java.lang.Throwable {
        java.lang.Throwable th;
        this.o = new java.util.HashSet();
        G50.d dVarG1 = this.a.g1();
        try {
            m60.O o = new m60.O(this.a);
            try {
                t60.C1601g c1601g = new t60.C1601g(this.a, o.c1());
                try {
                    c1601g.f2(true);
                    if (!this.n) {
                        c1601g.Q1(u60.i.c(this.m));
                    }
                    if (u()) {
                        p(c1601g, dVarG1);
                    } else {
                        o(c1601g, dVarG1, o.D2(t()));
                    }
                    c1601g.close();
                    o.close();
                    try {
                        dVarG1.O();
                        return this;
                    } finally {
                        I50.k kVar = new I50.k(this.o, null);
                        this.o = null;
                        if (!kVar.h()) {
                            this.a.o(kVar);
                        }
                    }
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    try {
                        c1601g.close();
                        throw th;
                    } catch (java.lang.Throwable th3) {
                        th = th3;
                        if (th != null) {
                            if (th != th) {
                                try {
                                    th.addSuppressed(th);
                                } catch (java.lang.Throwable th4) {
                                    th = th4;
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (th != th) {
                                        try {
                                            th.addSuppressed(th);
                                        } catch (java.lang.Throwable th5) {
                                            try {
                                                dVarG1.O();
                                                I50.k kVar2 = new I50.k(this.o, null);
                                                this.o = null;
                                                if (!kVar2.h()) {
                                                    this.a.o(kVar2);
                                                }
                                                throw th5;
                                            } finally {
                                                I50.k kVar3 = new I50.k(this.o, null);
                                                this.o = null;
                                                if (!kVar3.h()) {
                                                    this.a.o(kVar3);
                                                }
                                            }
                                        }
                                    }
                                    throw th;
                                }
                            }
                            th = th;
                            o.close();
                            throw th;
                        }
                        try {
                            o.close();
                            throw th;
                        } catch (java.lang.Throwable th6) {
                            th = th6;
                            th = th;
                            if (th == null) {
                            }
                        }
                        if (th == null) {
                        }
                    }
                }
            } catch (java.lang.Throwable th7) {
                th = th7;
                th = null;
            }
        } catch (java.lang.Throwable th8) {
            th = th8;
            th = null;
        }
    }

    public final void o(t60.C1601g c1601g, G50.d dVar, m60.F f) throws java.io.IOException {
        c1601g.a(f.z1());
        e60.V vA0 = c1601g.a0();
        G50.i iVarI = dVar.i();
        while (c1601g.k1()) {
            e60.M mV = c1601g.V(0);
            e60.AbstractC0773A abstractC0773AZ = c1601g.z(0);
            e60.C0807x.d dVarW = c1601g.w(t60.C1601g.a.CHECKOUT_OP);
            java.lang.String strP = c1601g.P(e60.C0805v.r0);
            java.lang.String strM0 = c1601g.m0();
            iVarI.l(new B50.C0201g.b(strM0, mV, abstractC0773AZ, vA0, dVarW, strP, strM0));
        }
        iVarI.b();
    }

    public final void p(t60.C1601g c1601g, G50.d dVar) throws java.io.IOException {
        c1601g.b(new G50.k(dVar));
        e60.V vA0 = c1601g.a0();
        G50.i iVarI = dVar.i();
        java.lang.Object obj = null;
        while (c1601g.k1()) {
            java.lang.String strM0 = c1601g.m0();
            if (!strM0.equals(obj)) {
                iVarI.l(new B50.C0201g.a(strM0, vA0, c1601g.w(t60.C1601g.a.CHECKOUT_OP), c1601g.P(e60.C0805v.r0), strM0));
                obj = strM0;
            }
        }
        iVarI.b();
    }

    public final java.lang.String q() {
        if (this.c.startsWith(e60.C0805v.G)) {
            return this.c;
        }
        return e60.C0805v.B + this.c;
    }

    public B50.C0202h r() {
        B50.C0202h c0202h = this.l;
        return c0202h == null ? B50.C0202h.g : c0202h;
    }

    public final java.lang.String s(e60.InterfaceC0783b0 interfaceC0783b0) {
        if (interfaceC0783b0.i()) {
            return e60.n0.I2(interfaceC0783b0.getTarget().getName());
        }
        e60.M mA = interfaceC0783b0.a();
        mA.getClass();
        return mA.getName();
    }

    public final e60.M t() throws H50.J, C50.z, java.io.IOException {
        m60.F f = this.j;
        if (f != null) {
            return f.U0();
        }
        java.lang.String str = this.i;
        if (str == null) {
            str = "HEAD";
        }
        e60.M mA2 = this.a.A2(str);
        if (mA2 != null) {
            return mA2;
        }
        throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, str));
    }

    public final boolean u() {
        return this.j == null && this.i == null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (e60.n0.c1(e60.C0805v.B + r3.c) == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() throws C50.x, C50.m, java.io.IOException {
        if ((!this.n && this.m.isEmpty()) || this.g) {
            if (this.c != null) {
            }
            java.lang.String str = P50.a.d().S;
            java.lang.String str2 = this.c;
            if (str2 == null) {
                str2 = "<null>";
            }
            throw new C50.m(java.text.MessageFormat.format(str, str2));
        }
        if (this.g && this.a.g(q()) != null) {
            throw new C50.x(java.text.MessageFormat.format(P50.a.d().L9, this.c));
        }
    }

    public B50.C0201g w(boolean z) {
        this.n = z;
        return this;
    }

    public B50.C0201g x(boolean z) {
        a();
        this.f = z;
        return this;
    }

    @java.lang.Deprecated
    public B50.C0201g y(boolean z) {
        return z(z);
    }

    public B50.C0201g z(boolean z) {
        a();
        this.d = z;
        return this;
    }
}
