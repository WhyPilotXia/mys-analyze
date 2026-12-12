package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M0 {
    public static volatile /* synthetic */ int[] o;
    public static volatile /* synthetic */ int[] p;
    public final e60.M a;
    public final java.lang.String b;
    public final e60.M c;
    public final java.lang.String d;
    public final java.lang.String e;
    public org.eclipse.jgit.transport.M0.b f;
    public boolean g;
    public e60.InterfaceC0783b0 h;
    public org.eclipse.jgit.transport.M0.a i = org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED;
    public java.lang.String j;
    public boolean k;
    public java.lang.String l;
    public boolean m;
    public java.lang.Boolean n;

    public enum a {
        NOT_ATTEMPTED,
        REJECTED_NOCREATE,
        REJECTED_NODELETE,
        REJECTED_NONFASTFORWARD,
        REJECTED_CURRENT_BRANCH,
        REJECTED_MISSING_OBJECT,
        REJECTED_OTHER_REASON,
        LOCK_FAILURE,
        OK;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.M0.a[] valuesCustom() {
            org.eclipse.jgit.transport.M0.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            org.eclipse.jgit.transport.M0.a[] aVarArr = new org.eclipse.jgit.transport.M0.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public enum b {
        CREATE,
        UPDATE,
        UPDATE_NONFASTFORWARD,
        DELETE;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.M0.b[] valuesCustom() {
            org.eclipse.jgit.transport.M0.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            org.eclipse.jgit.transport.M0.b[] bVarArr = new org.eclipse.jgit.transport.M0.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }
    }

    public M0(e60.M m, e60.M m2, java.lang.String str) {
        if (m == null) {
            throw new java.lang.IllegalArgumentException(P50.a.d().r8);
        }
        if (m2 == null) {
            throw new java.lang.IllegalArgumentException(P50.a.d().G7);
        }
        if (str == null || str.isEmpty()) {
            throw new java.lang.IllegalArgumentException(P50.a.d().E7);
        }
        this.a = m;
        this.b = null;
        this.c = m2;
        this.d = null;
        this.e = str;
        this.f = org.eclipse.jgit.transport.M0.b.UPDATE;
        if (e60.M.P0().w(m)) {
            this.f = org.eclipse.jgit.transport.M0.b.CREATE;
        }
        if (e60.M.P0().w(m2)) {
            this.f = org.eclipse.jgit.transport.M0.b.DELETE;
        }
    }

    public static org.eclipse.jgit.transport.M0 H(@A50.a java.lang.String str, @A50.a e60.M m, @A50.a java.lang.String str2) {
        return new org.eclipse.jgit.transport.M0(str, m, str2);
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = p;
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
        p = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] b() {
        int[] iArr = o;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[org.eclipse.jgit.transport.M0.b.valuesCustom().length];
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.CREATE.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.DELETE.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.UPDATE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        o = iArr2;
        return iArr2;
    }

    public static void c(java.lang.Iterable<org.eclipse.jgit.transport.M0> iterable) {
        for (org.eclipse.jgit.transport.M0 m0 : iterable) {
            if (m0.p() == org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED) {
                m0.E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().Rb);
            }
        }
    }

    public static java.util.List<org.eclipse.jgit.transport.M0> f(java.lang.Iterable<org.eclipse.jgit.transport.M0> iterable, org.eclipse.jgit.transport.M0.a aVar) {
        java.util.ArrayList arrayList = iterable instanceof java.util.Collection ? new java.util.ArrayList(((java.util.Collection) iterable).size()) : new java.util.ArrayList();
        for (org.eclipse.jgit.transport.M0 m0 : iterable) {
            if (m0.p() == aVar) {
                arrayList.add(m0);
            }
        }
        return arrayList;
    }

    public static java.util.List<org.eclipse.jgit.transport.M0> g(java.util.List<org.eclipse.jgit.transport.M0> list, org.eclipse.jgit.transport.M0.a aVar) {
        return f(list, aVar);
    }

    public static boolean v(org.eclipse.jgit.transport.M0 m0) {
        return m0.p() == org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON && m0.h().equals(P50.a.d().Rb);
    }

    public static org.eclipse.jgit.transport.M0 w(@A50.a e60.M m, @A50.a java.lang.String str, @A50.a java.lang.String str2) {
        return new org.eclipse.jgit.transport.M0(m, str, str2);
    }

    public static org.eclipse.jgit.transport.M0 x(@A50.b java.lang.String str, @A50.a java.lang.String str2, @A50.a java.lang.String str3) {
        return new org.eclipse.jgit.transport.M0(str, str2, str3);
    }

    public void A(e60.InterfaceC0783b0 interfaceC0783b0) {
        this.h = interfaceC0783b0;
    }

    public void B(java.lang.String str, boolean z) {
        this.k = true;
        if (str == null && !z) {
            d();
            return;
        }
        if (str == null && z) {
            this.l = "";
            this.m = true;
        } else {
            this.l = str;
            this.m = z;
        }
    }

    public void C(e60.i0.c cVar) {
        switch (a()[cVar.ordinal()]) {
            case 1:
                D(org.eclipse.jgit.transport.M0.a.NOT_ATTEMPTED);
                break;
            case 2:
            case 9:
                D(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                D(org.eclipse.jgit.transport.M0.a.OK);
                break;
            case 7:
                D(org.eclipse.jgit.transport.M0.a.REJECTED_NONFASTFORWARD);
                break;
            case 8:
                D(org.eclipse.jgit.transport.M0.a.REJECTED_CURRENT_BRANCH);
                break;
            case 10:
            default:
                E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, cVar.name());
                break;
            case 11:
                D(org.eclipse.jgit.transport.M0.a.REJECTED_MISSING_OBJECT);
                break;
            case 12:
                D(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON);
                break;
        }
    }

    public void D(org.eclipse.jgit.transport.M0.a aVar) {
        E(aVar, null);
    }

    public void E(org.eclipse.jgit.transport.M0.a aVar, java.lang.String str) {
        this.i = aVar;
        this.j = str;
    }

    public void F(org.eclipse.jgit.transport.M0.b bVar) {
        this.f = bVar;
    }

    public void G() {
        this.f = org.eclipse.jgit.transport.M0.b.UPDATE;
        this.g = true;
    }

    public void I(m60.O o2) throws java.io.IOException {
        if (this.g) {
            return;
        }
        if (this.f == org.eclipse.jgit.transport.M0.b.UPDATE && !e60.AbstractC0782b.C(this.a, this.c)) {
            m60.J jB2 = o2.B2(this.a);
            m60.J jB22 = o2.B2(this.c);
            if (!(jB2 instanceof m60.F) || !(jB22 instanceof m60.F) || !o2.F1((m60.F) jB2, (m60.F) jB22)) {
                F(org.eclipse.jgit.transport.M0.b.UPDATE_NONFASTFORWARD);
            }
        }
        this.g = true;
    }

    public void d() {
        this.k = true;
        this.l = null;
        this.m = false;
    }

    public void e(org.eclipse.jgit.transport.P0 p0) {
        try {
            java.lang.String strL = l();
            e60.i0 i0VarN2 = p0.K().N2(o(), j() != null || (this.f == org.eclipse.jgit.transport.M0.b.DELETE && strL != null));
            if (strL != null && (!i0VarN2.m().i() || !i0VarN2.m().getTarget().getName().equals(strL))) {
                D(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE);
                return;
            }
            i0VarN2.I(p0.J());
            i0VarN2.J(this.l, this.m);
            int i = b()[q().ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i != 4) {
                    return;
                }
                if (!e60.M.P0().w(k())) {
                    i0VarN2.C(k());
                }
                i0VarN2.E(true);
                C(i0VarN2.b(p0.L()));
                return;
            }
            i0VarN2.E(p0.V());
            i0VarN2.C(k());
            i0VarN2.J(org.eclipse.jgit.transport.W0.p, true);
            if (j() != null) {
                C(i0VarN2.w(j()));
            } else {
                i0VarN2.F(i());
                C(i0VarN2.N(p0.L()));
            }
        } catch (java.io.IOException e) {
            y(e);
        }
    }

    public java.lang.String h() {
        return this.j;
    }

    public e60.M i() {
        return this.c;
    }

    @A50.b
    public java.lang.String j() {
        return this.d;
    }

    public e60.M k() {
        return this.a;
    }

    @A50.b
    public java.lang.String l() {
        return this.b;
    }

    public e60.InterfaceC0783b0 m() {
        return this.h;
    }

    @A50.b
    public java.lang.String n() {
        return this.l;
    }

    public java.lang.String o() {
        return this.e;
    }

    public org.eclipse.jgit.transport.M0.a p() {
        return this.i;
    }

    public org.eclipse.jgit.transport.M0.b q() {
        return this.f;
    }

    public boolean r() {
        return this.k;
    }

    @A50.b
    public java.lang.Boolean s() {
        return this.n;
    }

    public boolean t() {
        return this.l == null;
    }

    public java.lang.String toString() {
        return java.lang.String.valueOf(q().name()) + ": " + k().Q() + org.eclipse.jgit.transport.M.c + i().Q() + org.eclipse.jgit.transport.M.c + o();
    }

    public boolean u() {
        return this.m;
    }

    public void y(java.io.IOException iOException) {
        E(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, java.text.MessageFormat.format(P50.a.d().T6, iOException.getMessage()));
    }

    public void z(boolean z) {
        this.n = java.lang.Boolean.valueOf(z);
    }

    public M0(e60.M m, e60.M m2, java.lang.String str, org.eclipse.jgit.transport.M0.b bVar) {
        if (m == null) {
            throw new java.lang.IllegalArgumentException(P50.a.d().r8);
        }
        if (m2 != null) {
            if (str != null && !str.isEmpty()) {
                this.a = m;
                this.b = null;
                this.c = m2;
                this.d = null;
                this.e = str;
                int i = b()[bVar.ordinal()];
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        if (e60.M.P0().w(m2) || e60.M.P0().w(m)) {
                            throw new java.lang.IllegalArgumentException(P50.a.d().ud);
                        }
                    } else if (i == 4) {
                        if (!e60.M.P0().w(m2)) {
                            throw new java.lang.IllegalArgumentException(P50.a.d().h3);
                        }
                    } else {
                        throw new java.lang.IllegalStateException(P50.a.d().K3);
                    }
                } else if (!e60.M.P0().w(m)) {
                    throw new java.lang.IllegalArgumentException(P50.a.d().W2);
                }
                this.f = bVar;
                return;
            }
            throw new java.lang.IllegalArgumentException(P50.a.d().E7);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().G7);
    }

    public M0(e60.M m, java.lang.String str, java.lang.String str2) {
        if (m != null) {
            if (str2 != null && !str2.isEmpty()) {
                this.a = m;
                this.b = null;
                this.c = e60.M.P0();
                this.d = str;
                this.e = str2;
                if (e60.AbstractC0782b.C(e60.M.P0(), m)) {
                    this.f = org.eclipse.jgit.transport.M0.b.CREATE;
                } else if (str != null) {
                    this.f = org.eclipse.jgit.transport.M0.b.UPDATE;
                } else {
                    this.f = org.eclipse.jgit.transport.M0.b.DELETE;
                }
                this.g = true;
                return;
            }
            throw new java.lang.IllegalArgumentException(P50.a.d().E7);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().r8);
    }

    public M0(java.lang.String str, e60.M m, java.lang.String str2) {
        if (m != null) {
            if (str2 != null && !str2.isEmpty()) {
                this.a = e60.M.P0();
                this.b = str;
                this.c = m;
                this.d = null;
                this.e = str2;
                if (str == null) {
                    this.f = org.eclipse.jgit.transport.M0.b.CREATE;
                } else if (!e60.AbstractC0782b.C(e60.M.P0(), m)) {
                    this.f = org.eclipse.jgit.transport.M0.b.UPDATE;
                } else {
                    this.f = org.eclipse.jgit.transport.M0.b.DELETE;
                }
                this.g = true;
                return;
            }
            throw new java.lang.IllegalArgumentException(P50.a.d().E7);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().G7);
    }

    public M0(@A50.b java.lang.String str, java.lang.String str2, java.lang.String str3) {
        if (str3 != null && !str3.isEmpty()) {
            this.a = e60.M.P0();
            this.b = str;
            this.c = e60.M.P0();
            this.d = str2;
            this.e = str3;
            if (str == null) {
                if (str2 != null) {
                    this.f = org.eclipse.jgit.transport.M0.b.CREATE;
                } else {
                    throw new java.lang.IllegalArgumentException(P50.a.d().R);
                }
            } else if (str2 != null) {
                this.f = org.eclipse.jgit.transport.M0.b.UPDATE;
            } else {
                this.f = org.eclipse.jgit.transport.M0.b.DELETE;
            }
            this.g = true;
            return;
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().E7);
    }
}
