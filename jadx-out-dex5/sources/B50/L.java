package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L extends B50.C<B50.M> {
    public static volatile /* synthetic */ int[] k;
    public h60.AbstractC0997i c;
    public java.util.List<e60.InterfaceC0783b0> d;
    public java.lang.Boolean e;
    public B50.L.a f;
    public java.lang.String g;
    public boolean h;
    public e60.Y i;
    public java.lang.Boolean j;

    public enum a implements e60.r.a {
        FF,
        NO_FF,
        FF_ONLY;

        private static volatile /* synthetic */ int[] $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode$Merge;

        /* renamed from: B50.L$a$a, reason: collision with other inner class name */
        public enum EnumC0004a {
            TRUE,
            FALSE,
            ONLY;

            private static volatile /* synthetic */ int[] $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode;

            public static /* synthetic */ int[] $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode() {
                int[] iArr = $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode;
                if (iArr != null) {
                    return iArr;
                }
                int[] iArr2 = new int[B50.L.a.valuesCustom().length];
                try {
                    iArr2[B50.L.a.FF.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr2[B50.L.a.FF_ONLY.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr2[B50.L.a.NO_FF.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode = iArr2;
                return iArr2;
            }

            /* renamed from: values, reason: to resolve conflict with enum method */
            public static B50.L.a.EnumC0004a[] valuesCustom() {
                B50.L.a.EnumC0004a[] enumC0004aArrValuesCustom = values();
                int length = enumC0004aArrValuesCustom.length;
                B50.L.a.EnumC0004a[] enumC0004aArr = new B50.L.a.EnumC0004a[length];
                java.lang.System.arraycopy(enumC0004aArrValuesCustom, 0, enumC0004aArr, 0, length);
                return enumC0004aArr;
            }

            public static B50.L.a.EnumC0004a valueOf(B50.L.a aVar) {
                int i = $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode()[aVar.ordinal()];
                return i != 2 ? i != 3 ? TRUE : ONLY : FALSE;
            }
        }

        public static /* synthetic */ int[] $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode$Merge() {
            int[] iArr = $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode$Merge;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[B50.L.a.EnumC0004a.valuesCustom().length];
            try {
                iArr2[B50.L.a.EnumC0004a.FALSE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr2[B50.L.a.EnumC0004a.ONLY.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr2[B50.L.a.EnumC0004a.TRUE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode$Merge = iArr2;
            return iArr2;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.L.a[] valuesCustom() {
            B50.L.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            B50.L.a[] aVarArr = new B50.L.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }

        @Override // e60.r.a
        public boolean matchConfigValue(java.lang.String str) {
            if (!v60.e0.e(str) && str.startsWith("--")) {
                return name().equalsIgnoreCase(str.substring(2).replace(Y30.f.h, '_'));
            }
            return false;
        }

        @Override // e60.r.a
        public java.lang.String toConfigValue() {
            return "--" + name().toLowerCase(java.util.Locale.ROOT).replace('_', Y30.f.h);
        }

        public static B50.L.a valueOf(B50.L.a.EnumC0004a enumC0004a) {
            int i = $SWITCH_TABLE$org$eclipse$jgit$api$MergeCommand$FastForwardMode$Merge()[enumC0004a.ordinal()];
            return i != 2 ? i != 3 ? FF : FF_ONLY : NO_FF;
        }
    }

    public L(e60.n0 n0Var) {
        super(n0Var);
        this.c = h60.AbstractC0997i.e;
        this.d = new java.util.LinkedList();
        this.i = e60.J.b;
    }

    public static /* synthetic */ int[] e() {
        int[] iArr = k;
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
        k = iArr2;
        return iArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r28v0, types: [B50.C, B50.L] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [G50.g] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public B50.M call() throws java.lang.Throwable {
        m60.O o;
        e60.InterfaceC0783b0 interfaceC0783b0G;
        boolean zG;
        java.util.List<java.lang.String> listH;
        java.util.Map<java.lang.String, h60.C0996h<? extends F50.t>> map;
        java.util.Map<java.lang.String, h60.C1000l.a> map2;
        B50.M.a aVar;
        e60.M mU0;
        B50.M.a aVar2;
        e60.M mU02;
        java.lang.String str;
        java.lang.Throwable th;
        java.lang.String str2;
        B50.M.a aVar3;
        e60.M m;
        ?? r2 = 1;
        ?? r22 = 1;
        a();
        h();
        g();
        java.lang.Throwable th2 = null;
        try {
            o = new m60.O(this.a);
            try {
                interfaceC0783b0G = this.a.g("HEAD");
                try {
                } catch (java.lang.Throwable th3) {
                    th = th3;
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                r2 = 0;
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
            r22 = 0;
        }
        if (interfaceC0783b0G == null) {
            throw new C50.s(P50.a.d().w1);
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("merge ");
        e60.InterfaceC0783b0 interfaceC0783b0 = this.d.get(0);
        sb.append(interfaceC0783b0.getName());
        e60.InterfaceC0783b0 interfaceC0783b0C = this.a.m0().C(interfaceC0783b0);
        e60.M mD = interfaceC0783b0C.d();
        if (mD == null) {
            mD = interfaceC0783b0C.a();
        }
        m60.F fB2 = o.b2(mD);
        e60.M mA = interfaceC0783b0G.a();
        try {
            if (mA == null) {
                o.E2(fB2);
                e60.n0 n0Var = this.a;
                G50.g gVar = new G50.g(n0Var, n0Var.g1(), fB2.z1());
                gVar.F(true);
                gVar.H(this.i);
                gVar.d();
                e60.i0 i0VarM2 = this.a.M2(interfaceC0783b0G.getTarget().getName());
                i0VarM2.F(mD);
                i0VarM2.C(null);
                i0VarM2.J("initial pull", false);
                if (i0VarM2.M() != e60.i0.c.NEW) {
                    throw new C50.s(P50.a.d().w1);
                }
                c(false);
                e60.M[] mArr = new e60.M[2];
                mArr[1] = fB2;
                B50.M m2 = new B50.M(fB2, fB2, mArr, B50.M.a.FAST_FORWARD, this.c, null, null);
                try {
                    o.close();
                    return m2;
                } catch (java.lang.Throwable th6) {
                    th = th6;
                    r22 = gVar;
                }
            } else {
                m60.F fB22 = o.b2(mA);
                if (o.F1(fB2, fB22)) {
                    c(false);
                    B50.M m3 = new B50.M(fB22, fB2, new e60.M[]{fB22, fB2}, B50.M.a.ALREADY_UP_TO_DATE, this.c, null, null);
                    o.close();
                    return m3;
                }
                if (o.F1(fB22, fB2)) {
                    try {
                        if (this.f != B50.L.a.NO_FF) {
                            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(": ");
                            B50.M.a aVar4 = B50.M.a.FAST_FORWARD;
                            sb2.append(aVar4);
                            sb.append(sb2.toString());
                            G50.g gVar2 = new G50.g(this.a, fB22.z1(), this.a.g1(), fB2.z1());
                            gVar2.H(this.i);
                            gVar2.F(true);
                            gVar2.d();
                            if (this.e.booleanValue()) {
                                java.lang.String str3 = P50.a.d().eb;
                                B50.M.a aVar5 = B50.M.a.FAST_FORWARD_SQUASHED;
                                this.a.X2(new h60.C1001m().a(m60.P.b(o, fB2, fB22), interfaceC0783b0G));
                                str2 = str3;
                                aVar3 = aVar5;
                                m = mA;
                            } else {
                                s(sb, fB2, mA);
                                aVar3 = aVar4;
                                m = fB2;
                                str2 = null;
                            }
                            c(false);
                            B50.M m4 = new B50.M(m, m, new e60.M[]{fB22, fB2}, aVar3, this.c, null, str2);
                            try {
                                o.close();
                                return m4;
                            } catch (java.lang.Throwable th7) {
                                th = th7;
                                r22 = gVar2;
                            }
                        } else {
                            try {
                                if (this.f == B50.L.a.FF_ONLY) {
                                    B50.M m5 = new B50.M(fB22, fB2, new e60.M[]{fB22, fB2}, B50.M.a.ABORTED, this.c, null, null);
                                    try {
                                        o.close();
                                        return m5;
                                    } catch (java.lang.Throwable th8) {
                                        th = th8;
                                        r22 = 0;
                                    }
                                } else {
                                    java.lang.String strB = "";
                                    if (this.e.booleanValue()) {
                                        this.a.X2(new h60.C1001m().a(m60.P.b(o, fB2, fB22), interfaceC0783b0G));
                                    } else {
                                        strB = this.g;
                                        if (strB == null) {
                                            strB = new h60.C0995g().b(this.d, interfaceC0783b0G);
                                        }
                                        this.a.S2(strB);
                                        this.a.T2(java.util.Arrays.asList(interfaceC0783b0C.a()));
                                    }
                                    h60.AbstractC0998j abstractC0998jE = this.c.e(this.a);
                                    abstractC0998jE.l(this.i);
                                    if (abstractC0998jE instanceof h60.C1000l) {
                                        h60.C1000l c1000l = (h60.C1000l) abstractC0998jE;
                                        c1000l.S(new java.lang.String[]{"BASE", "HEAD", interfaceC0783b0C.getName()});
                                        c1000l.U(new t60.C1598d(this.a));
                                        zG = abstractC0998jE.g(fB22, fB2);
                                        java.util.Map<java.lang.String, h60.C0996h<? extends F50.t>> mapD = c1000l.D();
                                        java.util.Map<java.lang.String, h60.C1000l.a> mapA = c1000l.A();
                                        listH = c1000l.H();
                                        if (!c1000l.E().isEmpty()) {
                                            this.a.o(new I50.k(c1000l.E(), null));
                                        }
                                        map = mapD;
                                        map2 = mapA;
                                    } else {
                                        zG = abstractC0998jE.g(fB22, fB2);
                                        listH = null;
                                        map = null;
                                        map2 = null;
                                    }
                                    sb.append(": Merge made by ");
                                    if (o.F1(fB22, fB2)) {
                                        sb.append("recursive");
                                    } else {
                                        sb.append(this.c.c());
                                    }
                                    sb.append('.');
                                    if (zG) {
                                        G50.g gVar3 = new G50.g(this.a, fB22.z1(), this.a.g1(), abstractC0998jE.e());
                                        try {
                                            gVar3.F(true);
                                            gVar3.H(this.i);
                                            gVar3.d();
                                            B50.M.a aVar6 = (this.j.booleanValue() || !this.e.booleanValue()) ? null : B50.M.a.MERGED_SQUASHED_NOT_COMMITTED;
                                            if (!this.j.booleanValue() && !this.e.booleanValue()) {
                                                aVar6 = B50.M.a.MERGED_NOT_COMMITTED;
                                            }
                                            if (!this.j.booleanValue() || this.e.booleanValue()) {
                                                aVar = aVar6;
                                                mU0 = null;
                                            } else {
                                                try {
                                                    B50.B b = new B50.B(b());
                                                    try {
                                                        mU0 = b.x().E(sb.toString()).A(this.h).call().U0();
                                                        b.close();
                                                        aVar = B50.M.a.MERGED;
                                                        b().b(this.i);
                                                    } catch (java.lang.Throwable th9) {
                                                        th = th9;
                                                        try {
                                                            b.close();
                                                            throw th;
                                                        } catch (java.lang.Throwable th10) {
                                                            th = th10;
                                                            if (th == null) {
                                                                throw th;
                                                            }
                                                            if (th == th) {
                                                                throw th;
                                                            }
                                                            th.addSuppressed(th);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (java.lang.Throwable th11) {
                                                    th = th11;
                                                    th = null;
                                                }
                                            }
                                            if (this.j.booleanValue() && this.e.booleanValue()) {
                                                java.lang.String str4 = P50.a.d().eb;
                                                mU02 = fB22.U0();
                                                aVar2 = B50.M.a.MERGED_SQUASHED;
                                                str = str4;
                                            } else {
                                                aVar2 = aVar;
                                                mU02 = mU0;
                                                str = null;
                                            }
                                            B50.M m6 = new B50.M(mU02, null, new e60.M[]{fB22.U0(), fB2.U0()}, aVar2, this.c, null, str);
                                            try {
                                                o.close();
                                                return m6;
                                            } catch (java.lang.Throwable th12) {
                                                th = th12;
                                                r22 = gVar3;
                                            }
                                        } catch (java.lang.Throwable th13) {
                                            th2 = th13;
                                            r22 = gVar3;
                                            try {
                                                o.close();
                                                throw th2;
                                            } catch (java.lang.Throwable th14) {
                                                th = th14;
                                            }
                                        }
                                    } else {
                                        try {
                                            if (map2 == null) {
                                                this.a.S2(new h60.C0995g().c(strB, listH));
                                                B50.M m7 = new B50.M(null, abstractC0998jE.b(), new e60.M[]{fB22.U0(), fB2.U0()}, B50.M.a.CONFLICTING, this.c, map, null);
                                                o.close();
                                                return m7;
                                            }
                                            this.a.S2(null);
                                            this.a.T2(null);
                                            B50.M m8 = new B50.M(null, abstractC0998jE.b(), new e60.M[]{fB22.U0(), fB2.U0()}, B50.M.a.FAILED, this.c, map, map2, null);
                                            o.close();
                                            return m8;
                                        } catch (java.lang.Throwable th15) {
                                            th = th15;
                                            th2 = 1;
                                        }
                                    }
                                }
                            } catch (java.lang.Throwable th16) {
                                th = th16;
                                r2 = 0;
                                th2 = th;
                                r22 = r2;
                                o.close();
                                throw th2;
                            }
                        }
                    } catch (java.lang.Throwable th17) {
                        th2 = th17;
                        r22 = 0;
                        o.close();
                        throw th2;
                    }
                    th2 = null;
                }
            }
        } catch (java.lang.Throwable th18) {
            th2 = th18;
            r22 = "HEAD";
        }
        if (th2 == null) {
            throw th;
        }
        if (th2 == th) {
            throw th2;
        }
        try {
            th2.addSuppressed(th);
            throw th2;
        } catch (H50.C0243d e) {
            throw new C50.C0223d(r22 == 0 ? java.util.Collections.emptyList() : r22.m(), e);
        } catch (java.io.IOException e2) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().b4, e2), e2);
        }
    }

    public final void g() throws C50.k {
        if (this.e.booleanValue() && this.f == B50.L.a.NO_FF) {
            throw new C50.p(P50.a.d().c0);
        }
        if (this.d.size() != 1) {
            throw new C50.k(this.d.isEmpty() ? P50.a.d().P7 : java.text.MessageFormat.format(P50.a.d().f7, this.c.c(), java.lang.Integer.valueOf(this.d.size())));
        }
    }

    public final void h() {
        h60.C0992d c0992dA = h60.C0992d.a(this.a);
        if (this.e == null) {
            this.e = java.lang.Boolean.valueOf(c0992dA.h());
        }
        if (this.j == null) {
            this.j = java.lang.Boolean.valueOf(c0992dA.f());
        }
        if (this.f == null) {
            this.f = c0992dA.b();
        }
    }

    public B50.L i(e60.AbstractC0782b abstractC0782b) {
        return k(abstractC0782b.getName(), abstractC0782b);
    }

    public B50.L j(e60.InterfaceC0783b0 interfaceC0783b0) {
        a();
        this.d.add(interfaceC0783b0);
        return this;
    }

    public B50.L k(java.lang.String str, e60.AbstractC0782b abstractC0782b) {
        return j(new e60.O.c(e60.InterfaceC0783b0.a.LOOSE, str, abstractC0782b.e()));
    }

    public B50.L l(boolean z) {
        this.j = java.lang.Boolean.valueOf(z);
        return this;
    }

    public B50.L m(@A50.b B50.L.a aVar) {
        a();
        this.f = aVar;
        return this;
    }

    public B50.L n(boolean z) {
        a();
        this.h = z;
        return this;
    }

    public B50.L o(java.lang.String str) {
        this.g = str;
        return this;
    }

    public B50.L p(e60.Y y) {
        if (y == null) {
            y = e60.J.b;
        }
        this.i = y;
        return this;
    }

    public B50.L q(boolean z) {
        a();
        this.e = java.lang.Boolean.valueOf(z);
        return this;
    }

    public B50.L r(h60.AbstractC0997i abstractC0997i) {
        a();
        this.c = abstractC0997i;
        return this;
    }

    public final void s(java.lang.StringBuilder sb, e60.M m, e60.M m2) throws java.io.IOException, C50.C0224e {
        e60.i0 i0VarM2 = this.a.M2("HEAD");
        i0VarM2.F(m);
        i0VarM2.J(sb.toString(), false);
        i0VarM2.C(m2);
        e60.i0.c cVarM = i0VarM2.M();
        int i = e()[cVarM.ordinal()];
        if (i != 2) {
            if (i == 4 || i == 6) {
                return;
            }
            if (i != 7) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().xd, "HEAD", m.toString(), cVarM));
            }
        }
        throw new C50.C0224e(P50.a.d().L2, i0VarM2.m(), cVarM);
    }
}
