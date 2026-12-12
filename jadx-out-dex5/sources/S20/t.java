package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class t extends S20.AbstractC0322e {
    public final int[] A;
    public boolean A0;
    public final S20.C0331n[][] B;
    public boolean B0;
    public final long[][] C;
    public final S20.N C0;
    public int[] D;
    public final java.util.Map D0;
    public final java.util.List E;
    public final boolean E0;
    public final S20.A F;
    public int F0;
    public final java.util.List G;
    public int G0;
    public int[] H;
    public int[] H0;
    public final S20.A I;
    public S20.C0324g[] I0;
    public final S20.A J;
    public int[] J0;
    public final S20.A K;
    public java.util.List K0;
    public final java.util.List L;
    public java.util.List L0;
    public final java.util.List M;
    public final java.util.List N;
    public final java.util.List O;
    public final java.util.List P;
    public int[] Q;
    public final S20.A R;
    public final java.util.List S;
    public final S20.A T;
    public final S20.A U;
    public final java.util.List V;
    public final java.util.List W;
    public final java.util.List X;
    public final java.util.List Y;
    public final S20.A Z;
    public final S20.A a0;
    public final java.util.List b0;
    public final java.util.List c0;
    public final java.util.List d0;
    public final java.util.List e0;
    public final S20.x f;
    public final S20.A f0;
    public final S20.C0319b g;
    public final S20.B g0;
    public final S20.C0324g[] h;
    public final S20.B h0;
    public final S20.C0324g[] i;
    public final S20.B i0;
    public final S20.C0324g[][] j;
    public final S20.B j0;
    public final int[] k;
    public final S20.B k0;
    public final int[] l;
    public final S20.B l0;
    public final long[] m;
    public final S20.B m0;
    public int[] n;
    public final S20.B n0;
    public final java.util.List o;
    public final S20.B o0;
    public final java.util.List p;
    public final java.util.List p0;
    public final java.util.List q;
    public final java.util.List q0;
    public final java.util.List r;
    public final java.util.List r0;
    public final S20.A s;
    public final java.util.List s0;
    public final S20.A t;
    public final java.util.List t0;
    public final int[] u;
    public final java.util.List u0;
    public final S20.C0331n[][] v;
    public final java.util.List v0;
    public final long[][] w;
    public final java.util.List w0;
    public int[] x;
    public S20.t.a x0;
    public final java.util.List y;
    public S20.t.a y0;
    public final java.util.List z;
    public boolean z0;

    public static class a {
        public int a;
        public int[] b;
        public S20.A c = new S20.A();
        public java.util.List d = new java.util.ArrayList();
        public java.util.List e = new java.util.ArrayList();
        public java.util.List f = new java.util.ArrayList();
        public java.util.List g = new java.util.ArrayList();
        public java.util.List h = new java.util.ArrayList();
        public java.util.List i = new java.util.ArrayList();
        public java.util.List j = new java.util.ArrayList();
        public java.util.List k = new java.util.ArrayList();

        public a(int i) {
            this.a = i;
            this.b = new int[i];
        }

        public void a(int i, java.lang.String str, java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4, java.util.List list5, java.util.List list6, java.util.List list7) {
            int[] iArr = this.b;
            iArr[i] = iArr[i] + 1;
            this.d.add(str);
            this.c.b(list.size());
            this.e.addAll(list);
            this.f.addAll(list2);
            this.g.addAll(list3);
            this.h.addAll(list4);
            this.i.addAll(list5);
            this.j.addAll(list6);
            this.k.addAll(list7);
        }
    }

    public t(S20.N n, int i, int i2, boolean z) throws java.io.IOException {
        super(i2, n.m());
        this.o = new java.util.ArrayList();
        this.p = new java.util.ArrayList();
        this.q = new java.util.ArrayList();
        this.r = new java.util.ArrayList();
        this.s = new S20.A();
        this.t = new S20.A();
        this.y = new java.util.ArrayList();
        this.z = new java.util.ArrayList();
        this.E = new java.util.ArrayList();
        this.F = new S20.A();
        this.G = new java.util.ArrayList();
        this.I = new S20.A();
        this.J = new S20.A();
        this.K = new S20.A();
        this.L = new java.util.ArrayList();
        this.M = new java.util.ArrayList();
        this.N = new java.util.ArrayList();
        this.O = new java.util.ArrayList();
        this.P = new java.util.ArrayList();
        this.R = new S20.A();
        this.S = new java.util.ArrayList();
        this.T = new S20.A();
        this.U = new S20.A();
        this.V = new java.util.ArrayList();
        this.W = new java.util.ArrayList();
        this.X = new java.util.ArrayList();
        this.Y = new java.util.ArrayList();
        this.Z = new S20.A();
        this.a0 = new S20.A();
        this.b0 = new java.util.ArrayList();
        this.c0 = new java.util.ArrayList();
        this.d0 = new java.util.ArrayList();
        this.e0 = new java.util.ArrayList();
        this.f0 = new S20.A();
        this.p0 = new java.util.ArrayList();
        this.q0 = new java.util.ArrayList();
        this.r0 = new java.util.ArrayList();
        this.s0 = new java.util.ArrayList();
        this.t0 = new java.util.ArrayList();
        this.u0 = new java.util.ArrayList();
        this.v0 = new java.util.ArrayList();
        this.w0 = new java.util.ArrayList();
        this.z0 = false;
        this.A0 = false;
        this.B0 = false;
        this.D0 = new java.util.HashMap();
        this.F0 = 0;
        this.G0 = 0;
        this.E0 = z;
        this.C0 = n;
        this.f = n.j();
        this.g = n.h();
        this.h = new S20.C0324g[i];
        this.i = new S20.C0324g[i];
        this.k = new int[i];
        this.j = new S20.C0324g[i][];
        this.u = new int[i];
        this.A = new int[i];
        this.v = new S20.C0331n[i][];
        this.w = new long[i][];
        this.B = new S20.C0331n[i][];
        this.C = new long[i][];
        for (int i3 = 0; i3 < i; i3++) {
            this.w[i3] = new long[0];
            this.C[i3] = new long[0];
        }
        this.l = new int[i];
        this.m = new long[i];
        this.g0 = new S20.B("RVA", 0, this.f, this.a, i2);
        this.h0 = new S20.B("RIA", 0, this.f, this.a, i2);
        this.i0 = new S20.B("RVA", 1, this.f, this.a, i2);
        this.j0 = new S20.B("RIA", 1, this.f, this.a, i2);
        this.k0 = new S20.B("RVA", 2, this.f, this.a, i2);
        this.l0 = new S20.B("RIA", 2, this.f, this.a, i2);
        this.m0 = new S20.B("RVPA", 2, this.f, this.a, i2);
        this.n0 = new S20.B("RIPA", 2, this.f, this.a, i2);
        this.o0 = new S20.B("AD", 2, this.f, this.a, i2);
        K();
    }

    public static int J(java.lang.String str) {
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(41);
        if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf2 < iIndexOf) {
            throw new java.lang.IllegalArgumentException("No arguments");
        }
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = iIndexOf + 1; i2 < iIndexOf2; i2++) {
            char cCharAt = str.charAt(i2);
            if (z && cCharAt == ';') {
                z = false;
                z2 = false;
            } else if (!z && cCharAt == 'L') {
                i++;
                z = true;
            } else if (cCharAt == '[') {
                z2 = true;
            } else if (!z) {
                if (z2) {
                    i++;
                    z2 = false;
                } else {
                    i = (cCharAt == 'D' || cCharAt == 'J') ? i + 2 : i + 1;
                }
            }
        }
        return i;
    }

    public static /* synthetic */ int W(java.lang.Object obj, java.lang.Object obj2) {
        return ((S20.D) obj).z() - ((S20.D) obj2).z();
    }

    public void A(S20.C c) {
        java.lang.String str = c.type;
        for (S20.D d : this.r0) {
            if (d.x().equals(str)) {
                d.w(c);
                int iZ = d.z();
                java.util.List list = this.t0;
                this.t0.add(java.lang.Long.valueOf(((java.lang.Long) list.remove(list.size() - 1)).longValue() | (1 << iZ)));
                return;
            }
        }
        throw new java.lang.RuntimeException("No suitable definition for " + str);
    }

    public void B(org.objectweb.asm.Label label, org.objectweb.asm.Label label2, org.objectweb.asm.Label label3, java.lang.String str) {
        this.K.b(this.K.k(r0.l() - 1) + 1);
        this.L.add(label);
        this.M.add(label2);
        this.N.add(label3);
        this.O.add(str == null ? null : this.f.x(str));
    }

    public void C(int i, org.objectweb.asm.Label label) {
        java.util.List list = this.P;
        if ((((java.lang.Long) list.get(list.size() - 1)).intValue() & 2) == 0) {
            java.util.List list2 = this.P;
            list2.remove(list2.size() - 1);
            this.P.add(java.lang.Long.valueOf(r0.intValue() | 2));
            this.R.b(1);
        } else {
            S20.A a2 = this.R;
            a2.i(a2.l() - 1);
        }
        this.T.b(i);
        this.S.add(label);
    }

    public void D(java.lang.String str, java.lang.String str2, java.lang.String str3, org.objectweb.asm.Label label, org.objectweb.asm.Label label2, int i) {
        if (str3 != null) {
            java.util.List list = this.P;
            if ((((java.lang.Long) list.get(list.size() - 1)).intValue() & 8) == 0) {
                java.util.List list2 = this.P;
                list2.remove(list2.size() - 1);
                this.P.add(java.lang.Long.valueOf(r1.intValue() | 8));
                this.a0.b(1);
            } else {
                S20.A a2 = this.a0;
                a2.i(a2.l() - 1);
            }
            this.b0.add(label);
            this.c0.add(label2);
            this.d0.add(this.f.G(str));
            this.e0.add(this.f.F(str3));
            this.f0.b(i);
        }
        S20.A a3 = this.U;
        a3.i(a3.l() - 1);
        this.V.add(label);
        this.W.add(label2);
        this.X.add(this.f.G(str));
        this.Y.add(this.f.F(str2));
        this.Z.b(i);
    }

    public void E(int i, int i2) {
        long jIntValue = ((java.lang.Long) this.v0.remove(r0.size() - 1)).intValue() | 131072;
        this.v0.add(java.lang.Long.valueOf(jIntValue));
        this.I.b(i);
        if ((jIntValue & 8) == 0) {
            i2--;
        }
        this.J.b(i2 - this.G0);
    }

    public void F(int i, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String[] strArr) {
        this.w0.add(this.f.E(str, str2));
        if (str3 != null) {
            this.E.add(this.f.F(str3));
            i |= 524288;
        }
        if (strArr != null) {
            this.F.b(strArr.length);
            for (java.lang.String str4 : strArr) {
                this.G.add(this.f.x(str4));
            }
            i |= x60.c.s;
        }
        if ((131072 & i) != 0) {
            i = (i & (-131073)) | 1048576;
        }
        this.v0.add(java.lang.Long.valueOf(i));
        this.G0 = J(str2);
        if (this.B0 || (i & 4096) == 0 || !this.C0.k().b()) {
            return;
        }
        this.f.s("Synthetic");
        this.B0 = true;
    }

    public void G(S20.C c) {
        java.lang.String str = c.type;
        for (S20.D d : this.q0) {
            if (d.x().equals(str)) {
                d.w(c);
                int iZ = d.z();
                java.util.List list = this.v0;
                this.v0.add(java.lang.Long.valueOf(((java.lang.Long) list.remove(list.size() - 1)).longValue() | (1 << iZ)));
                return;
            }
        }
        throw new java.lang.RuntimeException("No suitable definition for " + str);
    }

    public void H(int i, java.lang.String str, boolean z, java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4, java.util.List list5, java.util.List list6, java.util.List list7) {
        if (z) {
            if (this.x0 == null) {
                S20.t.a aVar = new S20.t.a(this.G0);
                this.x0 = aVar;
                aVar.a(i, str, list, list2, list3, list4, list5, list6, list7);
            }
            this.v0.add(java.lang.Long.valueOf(((java.lang.Long) this.v0.remove(r1.size() - 1)).longValue() | 8388608));
            return;
        }
        if (this.y0 == null) {
            S20.t.a aVar2 = new S20.t.a(this.G0);
            this.y0 = aVar2;
            aVar2.a(i, str, list, list2, list3, list4, list5, list6, list7);
        }
        this.v0.add(java.lang.Long.valueOf(((java.lang.Long) this.v0.remove(r1.size() - 1)).longValue() | 16777216));
    }

    public void I(java.lang.String str) {
        java.lang.String string = this.h[this.F0].toString();
        if (string.indexOf(36) != -1) {
            string = string.substring(0, string.indexOf(36));
        }
        if (str.equals(string.substring(string.lastIndexOf(47) + 1) + ".java")) {
            this.o.add(null);
        } else {
            this.o.add(this.f.G(str));
        }
        long[] jArr = this.m;
        int i = this.F0;
        jArr[i] = jArr[i] | 131072;
    }

    public final void K() throws java.io.IOException {
        java.util.Iterator it = this.g.v().iterator();
        while (it.hasNext()) {
            this.p0.add(new S20.D(this.b, this.f, this.C0.m(), (S20.C0319b.a) it.next()));
        }
        java.util.Iterator it2 = this.g.y().iterator();
        while (it2.hasNext()) {
            this.q0.add(new S20.D(this.b, this.f, this.C0.m(), (S20.C0319b.a) it2.next()));
        }
        java.util.Iterator it3 = this.g.x().iterator();
        while (it3.hasNext()) {
            this.r0.add(new S20.D(this.b, this.f, this.C0.m(), (S20.C0319b.a) it3.next()));
        }
        java.util.Iterator it4 = this.g.w().iterator();
        while (it4.hasNext()) {
            this.s0.add(new S20.D(this.b, this.f, this.C0.m(), (S20.C0319b.a) it4.next()));
        }
    }

    public void L(S20.C0324g c0324g) {
        S20.C0324g c0324g2;
        int i = this.F0;
        S20.C0324g[] c0324gArr = this.h;
        if (i >= c0324gArr.length || (c0324g2 = c0324gArr[i]) == null || c0324g2.equals(c0324g) || V(c0324g2.toString(), c0324g)) {
            return;
        }
        java.util.Set hashSet = (java.util.Set) this.D0.get(c0324g2);
        if (hashSet == null) {
            hashSet = new java.util.HashSet();
            this.D0.put(c0324g2, hashSet);
        }
        hashSet.add(c0324g);
    }

    public void M(S20.A a2, java.util.Map map) {
        Z(this.S, a2, map);
        Z(this.V, a2, map);
        b0(this.V, this.W, a2, map);
        Z(this.b0, a2, map);
        b0(this.b0, this.c0, a2, map);
        Z(this.L, a2, map);
        b0(this.L, this.M, a2, map);
        a0(this.L, this.M, this.N, a2, map);
        java.util.Iterator it = this.p0.iterator();
        while (it.hasNext()) {
            ((S20.D) it.next()).L(a2, map);
        }
        java.util.Iterator it2 = this.q0.iterator();
        while (it2.hasNext()) {
            ((S20.D) it2.next()).L(a2, map);
        }
        java.util.Iterator it3 = this.r0.iterator();
        while (it3.hasNext()) {
            ((S20.D) it3.next()).L(a2, map);
        }
        java.util.Iterator it4 = this.s0.iterator();
        while (it4.hasNext()) {
            ((S20.D) it4.next()).L(a2, map);
        }
    }

    public void N() {
        int size = this.u0.size();
        int[] iArr = this.u;
        int i = this.F0;
        iArr[i] = size;
        this.v[i] = new S20.C0331n[size];
        this.w[i] = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            this.v[this.F0][i2] = (S20.C0331n) this.u0.get(i2);
            this.w[this.F0][i2] = ((java.lang.Long) this.t0.get(i2)).longValue();
        }
        int size2 = this.w0.size();
        int[] iArr2 = this.A;
        int i3 = this.F0;
        iArr2[i3] = size2;
        this.B[i3] = new S20.C0331n[size2];
        this.C[i3] = new long[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            this.B[this.F0][i4] = (S20.C0331n) this.w0.get(i4);
            this.C[this.F0][i4] = ((java.lang.Long) this.v0.get(i4)).longValue();
        }
        this.u0.clear();
        this.t0.clear();
        this.w0.clear();
        this.v0.clear();
        this.F0++;
    }

    public void O() {
        S20.t.a aVar = this.x0;
        if (aVar != null) {
            this.m0.s(aVar.a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, aVar.g, aVar.h, aVar.i, aVar.j, aVar.k);
            this.x0 = null;
        }
        S20.t.a aVar2 = this.y0;
        if (aVar2 != null) {
            this.n0.s(aVar2.a, aVar2.b, aVar2.c, aVar2.d, aVar2.e, aVar2.f, aVar2.g, aVar2.h, aVar2.i, aVar2.j, aVar2.k);
            this.y0 = null;
        }
        if (this.P.size() > 0) {
            long jLongValue = ((java.lang.Long) this.P.get(r0.size() - 1)).longValue();
            int iE = this.U.e(r2.l() - 1);
            if (jLongValue == 4 && iE == 0) {
                this.U.k(r0.l() - 1);
                this.P.remove(r0.size() - 1);
                this.P.add(0);
            }
        }
    }

    public void P() {
        int i;
        int iV = this.a.v();
        int i2 = 0;
        while (true) {
            long[] jArr = this.m;
            if (i2 >= jArr.length) {
                break;
            }
            int i3 = this.l[i2];
            if (i3 != iV) {
                jArr[i2] = jArr[i2] | 16777216;
                this.t.b(i3);
                this.s.b(0);
            }
            i2++;
        }
        this.H = new int[this.K.l()];
        int i4 = 0;
        for (int i5 = 0; i5 < this.H.length; i5++) {
            int i6 = i5 - i4;
            int iE = this.K.e(i6);
            int iE2 = this.J.e(i6);
            int iE3 = this.I.e(i6);
            if (iE == 0) {
                int i7 = (iE2 * 12) + iE3 + 1;
                if (i7 < 145 && iE3 < 12) {
                    this.H[i5] = i7;
                }
            } else if (iE == 1) {
                int i8 = (iE2 * 8) + iE3 + 145;
                if (i8 < 209 && iE3 < 8) {
                    this.H[i5] = i8;
                }
            } else if (iE == 2 && (i = (iE2 * 7) + iE3 + 209) < 256 && iE3 < 7) {
                this.H[i5] = i;
            }
            if (this.H[i5] != 0) {
                this.K.k(i6);
                this.J.k(i6);
                this.I.k(i6);
                i4++;
            } else if (!this.C0.m().w()) {
                this.P.add(0L);
            }
        }
        S20.A a2 = new S20.A();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i9 = 0;
        while (true) {
            S20.C0324g[] c0324gArr = this.h;
            if (i9 >= c0324gArr.length) {
                break;
            }
            S20.C0324g c0324g = c0324gArr[i9];
            java.util.Set set = (java.util.Set) this.D0.get(c0324g);
            if (set != null) {
                java.util.List listV = this.C0.l().v(c0324g.toString());
                if (listV != null) {
                    java.util.Iterator it = listV.iterator();
                    while (it.hasNext()) {
                        set.remove(((S20.z.a) it.next()).a);
                    }
                }
                java.util.Iterator it2 = set.iterator();
                int i10 = 0;
                while (it2.hasNext()) {
                    S20.z.a aVarU = this.C0.l().u((S20.C0324g) it2.next());
                    if (aVarU != null && !aVarU.a()) {
                        arrayList.add(aVarU);
                        i10++;
                    }
                }
                if (i10 != 0) {
                    a2.b(i10);
                    long[] jArr2 = this.m;
                    jArr2[i9] = jArr2[i9] | 8388608;
                }
            }
            i9++;
        }
        this.H0 = a2.m();
        this.I0 = new S20.C0324g[arrayList.size()];
        this.J0 = new int[arrayList.size()];
        this.K0 = new java.util.ArrayList();
        this.L0 = new java.util.ArrayList();
        for (int i11 = 0; i11 < this.I0.length; i11++) {
            S20.z.a aVar = (S20.z.a) arrayList.get(i11);
            this.I0[i11] = aVar.a;
            S20.C0324g c0324g2 = aVar.c;
            if (c0324g2 == null && aVar.d == null) {
                this.J0[i11] = 0;
            } else {
                int i12 = aVar.b;
                if (i12 == 0) {
                    this.J0[i11] = 65536;
                } else {
                    this.J0[i11] = i12;
                }
                this.K0.add(c0324g2);
                this.L0.add(aVar.d);
            }
        }
        S20.A a3 = new S20.A();
        S20.A a4 = new S20.A();
        S20.A a5 = new S20.A();
        S20.A a6 = new S20.A();
        if (this.g0.t()) {
            a3.b(this.g0.w());
        }
        if (this.h0.t()) {
            a3.b(this.h0.w());
        }
        if (this.i0.t()) {
            a4.b(this.i0.w());
        }
        if (this.j0.t()) {
            a4.b(this.j0.w());
        }
        if (this.k0.t()) {
            a5.b(this.k0.w());
        }
        if (this.l0.t()) {
            a5.b(this.l0.w());
        }
        if (this.m0.t()) {
            a5.b(this.m0.w());
        }
        if (this.n0.t()) {
            a5.b(this.n0.w());
        }
        if (this.o0.t()) {
            a5.b(this.o0.w());
        }
        java.util.Comparator comparator = new java.util.Comparator() { // from class: S20.s
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return S20.t.W(obj, obj2);
            }
        };
        java.util.Collections.sort(this.p0, comparator);
        java.util.Collections.sort(this.q0, comparator);
        java.util.Collections.sort(this.r0, comparator);
        java.util.Collections.sort(this.s0, comparator);
        for (S20.D d : this.p0) {
            if (d.B()) {
                for (int i13 : d.C()) {
                    a3.b(i13);
                }
            }
        }
        for (S20.D d2 : this.q0) {
            if (d2.B()) {
                for (int i14 : d2.C()) {
                    a5.b(i14);
                }
            }
        }
        for (S20.D d3 : this.r0) {
            if (d3.B()) {
                for (int i15 : d3.C()) {
                    a4.b(i15);
                }
            }
        }
        for (S20.D d4 : this.s0) {
            if (d4.B()) {
                for (int i16 : d4.C()) {
                    a6.b(i16);
                }
            }
        }
        this.n = a3.m();
        this.x = a4.m();
        this.D = a5.m();
        this.Q = a6.m();
    }

    public final int[] Q(S20.C0324g[] c0324gArr) {
        int length = c0324gArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            S20.C0324g c0324g = c0324gArr[i];
            if (c0324g != null) {
                iArr[i] = c0324g.a();
            }
        }
        return iArr;
    }

    public boolean R() {
        return this.z0;
    }

    public boolean S() {
        return this.A0;
    }

    public boolean T() {
        return this.B0;
    }

    public final boolean U(java.lang.String str) {
        return str.indexOf(36) != -1;
    }

    public final boolean V(java.lang.String str, S20.C0324g c0324g) {
        if (!U(str)) {
            return false;
        }
        java.lang.String strSubstring = str.substring(0, str.lastIndexOf(36));
        if (strSubstring.equals(c0324g.toString())) {
            return true;
        }
        return V(strSubstring, c0324g);
    }

    public int X() {
        return this.F0;
    }

    public void Y() {
        long j = 131072;
        if ((this.m[this.F0] & 131072) != 0) {
            this.o.remove(r1.size() - 1);
        }
        if ((this.m[this.F0] & 262144) != 0) {
            this.p.remove(r1.size() - 1);
            this.q.remove(r1.size() - 1);
        }
        long j2 = 524288;
        if ((this.m[this.F0] & 524288) != 0) {
            this.r.remove(r1.size() - 1);
        }
        if ((this.m[this.F0] & 2097152) != 0) {
            this.g0.x();
        }
        if ((this.m[this.F0] & 4194304) != 0) {
            this.h0.x();
        }
        java.util.Iterator it = this.t0.iterator();
        while (it.hasNext()) {
            long jLongValue = ((java.lang.Long) it.next()).longValue();
            if ((jLongValue & 524288) != 0) {
                this.z.remove(r2.size() - 1);
            }
            if ((jLongValue & 131072) != 0) {
                this.y.remove(r2.size() - 1);
            }
            if ((jLongValue & 2097152) != 0) {
                this.i0.x();
            }
            if ((jLongValue & 4194304) != 0) {
                this.j0.x();
            }
        }
        java.util.Iterator it2 = this.v0.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            long jLongValue2 = ((java.lang.Long) it2.next()).longValue();
            if ((jLongValue2 & j2) != 0) {
                this.E.remove(r2.size() - 1);
            }
            if ((jLongValue2 & 262144) != 0) {
                int iK = this.F.k(r2.l() - 1);
                for (int i = 0; i < iK; i++) {
                    this.G.remove(r9.size() - 1);
                }
            }
            if ((jLongValue2 & j) != 0) {
                this.J.k(r2.l() - 1);
                this.I.k(r2.l() - 1);
                int iK2 = this.K.k(r2.l() - 1);
                for (int i2 = 0; i2 < iK2; i2++) {
                    int size = this.L.size() - 1;
                    this.L.remove(size);
                    this.M.remove(size);
                    this.N.remove(size);
                    this.O.remove(size);
                }
                if (!this.E0) {
                    long jLongValue3 = ((java.lang.Long) this.P.remove(r2.size() - 1)).longValue();
                    int iK3 = this.U.k(r2.l() - 1);
                    for (int i3 = 0; i3 < iK3; i3++) {
                        int size2 = this.V.size() - 1;
                        this.V.remove(size2);
                        this.W.remove(size2);
                        this.X.remove(size2);
                        this.Y.remove(size2);
                        this.Z.k(size2);
                    }
                    if ((8 & jLongValue3) != 0) {
                        int iK4 = this.a0.k(r2.l() - 1);
                        for (int i4 = 0; i4 < iK4; i4++) {
                            int size3 = this.b0.size() - 1;
                            this.b0.remove(size3);
                            this.c0.remove(size3);
                            this.d0.remove(size3);
                            this.e0.remove(size3);
                            this.f0.k(size3);
                        }
                    }
                    if ((2 & jLongValue3) != 0) {
                        int iK5 = this.R.k(r2.l() - 1);
                        for (int i5 = 0; i5 < iK5; i5++) {
                            int size4 = this.S.size() - 1;
                            this.S.remove(size4);
                            this.T.k(size4);
                        }
                    }
                }
            }
            if ((jLongValue2 & 2097152) != 0) {
                this.k0.x();
            }
            if ((jLongValue2 & 4194304) != 0) {
                this.l0.x();
            }
            if ((8388608 & jLongValue2) != 0) {
                this.m0.x();
            }
            if ((16777216 & jLongValue2) != 0) {
                this.n0.x();
            }
            if ((33554432 & jLongValue2) != 0) {
                this.o0.x();
            }
            j = 131072;
            j2 = 524288;
        }
        S20.C0324g[] c0324gArr = this.h;
        int i6 = this.F0;
        c0324gArr[i6] = null;
        this.i[i6] = null;
        this.k[i6] = 0;
        this.j[i6] = null;
        this.l[i6] = 0;
        this.m[i6] = 0;
        this.u0.clear();
        this.t0.clear();
        this.w0.clear();
        this.v0.clear();
        int i7 = this.F0;
        if (i7 > 0) {
            this.F0 = i7 - 1;
        }
    }

    public final void Z(java.util.List list, S20.A a2, java.util.Map map) {
        for (int size = list.size() - 1; size >= 0; size--) {
            java.lang.Object obj = list.get(size);
            if (obj instanceof java.lang.Integer) {
                return;
            }
            if (obj instanceof org.objectweb.asm.Label) {
                list.remove(size);
                list.add(size, java.lang.Integer.valueOf(a2.e(((java.lang.Integer) map.get(obj)).intValue())));
            }
        }
    }

    public final void a0(java.util.List list, java.util.List list2, java.util.List list3, S20.A a2, java.util.Map map) {
        for (int size = list3.size() - 1; size >= 0; size--) {
            java.lang.Object obj = list3.get(size);
            if (obj instanceof java.lang.Integer) {
                return;
            }
            if (obj instanceof org.objectweb.asm.Label) {
                list3.remove(size);
                list3.add(size, java.lang.Integer.valueOf((a2.e(((java.lang.Integer) map.get(obj)).intValue()) - ((java.lang.Integer) list.get(size)).intValue()) - ((java.lang.Integer) list2.get(size)).intValue()));
            }
        }
    }

    public final void b0(java.util.List list, java.util.List list2, S20.A a2, java.util.Map map) {
        for (int size = list2.size() - 1; size >= 0; size--) {
            java.lang.Object obj = list2.get(size);
            if (obj instanceof java.lang.Integer) {
                return;
            }
            if (obj instanceof org.objectweb.asm.Label) {
                list2.remove(size);
                list2.add(size, java.lang.Integer.valueOf(a2.e(((java.lang.Integer) map.get(obj)).intValue()) - ((java.lang.Integer) list.get(size)).intValue()));
            }
        }
    }

    public final int c0(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        return i;
    }

    public final void d0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        long[] jArr = this.m;
        S20.C0320c c0320c = S20.u.j;
        byte[] bArrF = f("class_flags", jArr, c0320c, c0320c, this.a.x());
        outputStream.write(bArrF);
        S20.K.h("Wrote " + bArrF.length + " bytes from class_flags[" + this.m.length + "]");
        byte[] bArrE = e("class_attr_calls", this.n, c0320c);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from class_attr_calls[" + this.n.length + "]");
        byte[] bArrE2 = e("classSourceFile", d(this.o), c0320c);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from classSourceFile[" + this.o.size() + "]");
        byte[] bArrE3 = e("class_enclosing_method_RC", c(this.p), c0320c);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from class_enclosing_method_RC[" + this.p.size() + "]");
        byte[] bArrE4 = e("class_EnclosingMethod_RDN", d(this.q), c0320c);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from class_EnclosingMethod_RDN[" + this.q.size() + "]");
        byte[] bArrE5 = e("class_Signature_RS", c(this.r), c0320c);
        outputStream.write(bArrE5);
        S20.K.h("Wrote " + bArrE5.length + " bytes from class_Signature_RS[" + this.r.size() + "]");
        this.g0.o(outputStream);
        this.h0.o(outputStream);
        byte[] bArrE6 = e("class_InnerClasses_N", this.H0, c0320c);
        outputStream.write(bArrE6);
        S20.K.h("Wrote " + bArrE6.length + " bytes from class_InnerClasses_N[" + this.H0.length + "]");
        byte[] bArrE7 = e("class_InnerClasses_RC", Q(this.I0), c0320c);
        outputStream.write(bArrE7);
        S20.K.h("Wrote " + bArrE7.length + " bytes from class_InnerClasses_RC[" + this.I0.length + "]");
        byte[] bArrE8 = e("class_InnerClasses_F", this.J0, c0320c);
        outputStream.write(bArrE8);
        S20.K.h("Wrote " + bArrE8.length + " bytes from class_InnerClasses_F[" + this.J0.length + "]");
        byte[] bArrE9 = e("class_InnerClasses_outer_RCN", d(this.K0), c0320c);
        outputStream.write(bArrE9);
        S20.K.h("Wrote " + bArrE9.length + " bytes from class_InnerClasses_outer_RCN[" + this.K0.size() + "]");
        byte[] bArrE10 = e("class_InnerClasses_name_RUN", d(this.L0), c0320c);
        outputStream.write(bArrE10);
        S20.K.h("Wrote " + bArrE10.length + " bytes from class_InnerClasses_name_RUN[" + this.L0.size() + "]");
        byte[] bArrE11 = e("classFileVersionMinor", this.s.m(), c0320c);
        outputStream.write(bArrE11);
        S20.K.h("Wrote " + bArrE11.length + " bytes from classFileVersionMinor[" + this.s.l() + "]");
        byte[] bArrE12 = e("classFileVersionMajor", this.t.m(), c0320c);
        outputStream.write(bArrE12);
        S20.K.h("Wrote " + bArrE12.length + " bytes from classFileVersionMajor[" + this.t.l() + "]");
        java.util.Iterator it = this.p0.iterator();
        while (it.hasNext()) {
            ((S20.D) it.next()).o(outputStream);
        }
    }

    public final void e0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        long[] jArrN = n(this.P);
        S20.C0320c c0320c = S20.u.j;
        byte[] bArrF = f("codeFlags", jArrN, c0320c, c0320c, this.a.y());
        outputStream.write(bArrF);
        S20.K.h("Wrote " + bArrF.length + " bytes from codeFlags[" + this.P.size() + "]");
        byte[] bArrE = e("code_attr_calls", this.Q, c0320c);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from code_attr_calls[" + this.Q.length + "]");
        byte[] bArrE2 = e("code_LineNumberTable_N", this.R.m(), c0320c);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from code_LineNumberTable_N[" + this.R.l() + "]");
        int[] iArrL = l(this.S);
        S20.C0320c c0320c2 = S20.u.b;
        byte[] bArrE3 = e("code_LineNumberTable_bci_P", iArrL, c0320c2);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from code_LineNumberTable_bci_P[" + this.S.size() + "]");
        byte[] bArrE4 = e("code_LineNumberTable_line", this.T.m(), c0320c);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from code_LineNumberTable_line[" + this.T.l() + "]");
        byte[] bArrE5 = e("code_LocalVariableTable_N", this.U.m(), c0320c);
        outputStream.write(bArrE5);
        S20.K.h("Wrote " + bArrE5.length + " bytes from code_LocalVariableTable_N[" + this.U.l() + "]");
        byte[] bArrE6 = e("code_LocalVariableTable_bci_P", l(this.V), c0320c2);
        outputStream.write(bArrE6);
        S20.K.h("Wrote " + bArrE6.length + " bytes from code_LocalVariableTable_bci_P[" + this.V.size() + "]");
        int[] iArrL2 = l(this.W);
        S20.C0320c c0320c3 = S20.u.c;
        byte[] bArrE7 = e("code_LocalVariableTable_span_O", iArrL2, c0320c3);
        outputStream.write(bArrE7);
        S20.K.h("Wrote " + bArrE7.length + " bytes from code_LocalVariableTable_span_O[" + this.W.size() + "]");
        byte[] bArrE8 = e("code_LocalVariableTable_name_RU", c(this.X), c0320c);
        outputStream.write(bArrE8);
        S20.K.h("Wrote " + bArrE8.length + " bytes from code_LocalVariableTable_name_RU[" + this.X.size() + "]");
        byte[] bArrE9 = e("code_LocalVariableTable_type_RS", c(this.Y), c0320c);
        outputStream.write(bArrE9);
        S20.K.h("Wrote " + bArrE9.length + " bytes from code_LocalVariableTable_type_RS[" + this.Y.size() + "]");
        byte[] bArrE10 = e("code_LocalVariableTable_slot", this.Z.m(), c0320c);
        outputStream.write(bArrE10);
        S20.K.h("Wrote " + bArrE10.length + " bytes from code_LocalVariableTable_slot[" + this.Z.l() + "]");
        byte[] bArrE11 = e("code_LocalVariableTypeTable_N", this.a0.m(), c0320c);
        outputStream.write(bArrE11);
        S20.K.h("Wrote " + bArrE11.length + " bytes from code_LocalVariableTypeTable_N[" + this.a0.l() + "]");
        byte[] bArrE12 = e("code_LocalVariableTypeTable_bci_P", l(this.b0), c0320c2);
        outputStream.write(bArrE12);
        S20.K.h("Wrote " + bArrE12.length + " bytes from code_LocalVariableTypeTable_bci_P[" + this.b0.size() + "]");
        byte[] bArrE13 = e("code_LocalVariableTypeTable_span_O", l(this.c0), c0320c3);
        outputStream.write(bArrE13);
        S20.K.h("Wrote " + bArrE13.length + " bytes from code_LocalVariableTypeTable_span_O[" + this.c0.size() + "]");
        byte[] bArrE14 = e("code_LocalVariableTypeTable_name_RU", c(this.d0), c0320c);
        outputStream.write(bArrE14);
        S20.K.h("Wrote " + bArrE14.length + " bytes from code_LocalVariableTypeTable_name_RU[" + this.d0.size() + "]");
        byte[] bArrE15 = e("code_LocalVariableTypeTable_type_RS", c(this.e0), c0320c);
        outputStream.write(bArrE15);
        S20.K.h("Wrote " + bArrE15.length + " bytes from code_LocalVariableTypeTable_type_RS[" + this.e0.size() + "]");
        byte[] bArrE16 = e("code_LocalVariableTypeTable_slot", this.f0.m(), c0320c);
        outputStream.write(bArrE16);
        S20.K.h("Wrote " + bArrE16.length + " bytes from code_LocalVariableTypeTable_slot[" + this.f0.l() + "]");
        java.util.Iterator it = this.s0.iterator();
        while (it.hasNext()) {
            ((S20.D) it.next()).o(outputStream);
        }
    }

    public final void f0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        byte[] bArrE = e("codeHeaders", this.H, S20.u.d);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from codeHeaders[" + this.H.length + "]");
        int[] iArrM = this.I.m();
        S20.C0320c c0320c = S20.u.j;
        byte[] bArrE2 = e("codeMaxStack", iArrM, c0320c);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from codeMaxStack[" + this.I.l() + "]");
        byte[] bArrE3 = e("codeMaxLocals", this.J.m(), c0320c);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from codeMaxLocals[" + this.J.l() + "]");
        byte[] bArrE4 = e("codeHandlerCount", this.K.m(), c0320c);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from codeHandlerCount[" + this.K.l() + "]");
        byte[] bArrE5 = e("codeHandlerStartP", l(this.L), S20.u.b);
        outputStream.write(bArrE5);
        S20.K.h("Wrote " + bArrE5.length + " bytes from codeHandlerStartP[" + this.L.size() + "]");
        int[] iArrL = l(this.M);
        S20.C0320c c0320c2 = S20.u.c;
        byte[] bArrE6 = e("codeHandlerEndPO", iArrL, c0320c2);
        outputStream.write(bArrE6);
        S20.K.h("Wrote " + bArrE6.length + " bytes from codeHandlerEndPO[" + this.M.size() + "]");
        byte[] bArrE7 = e("codeHandlerCatchPO", l(this.N), c0320c2);
        outputStream.write(bArrE7);
        S20.K.h("Wrote " + bArrE7.length + " bytes from codeHandlerCatchPO[" + this.N.size() + "]");
        byte[] bArrE8 = e("codeHandlerClass", d(this.O), c0320c);
        outputStream.write(bArrE8);
        S20.K.h("Wrote " + bArrE8.length + " bytes from codeHandlerClass[" + this.O.size() + "]");
        e0(outputStream);
    }

    public final void g0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        long[][] jArr = this.w;
        S20.C0320c c0320c = S20.u.j;
        byte[] bArrG = g("field_flags", jArr, c0320c, c0320c, this.a.z());
        outputStream.write(bArrG);
        S20.K.h("Wrote " + bArrG.length + " bytes from field_flags[" + this.w.length + "]");
        byte[] bArrE = e("field_attr_calls", this.x, c0320c);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from field_attr_calls[" + this.x.length + "]");
        byte[] bArrE2 = e("fieldConstantValueKQ", c(this.y), c0320c);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from fieldConstantValueKQ[" + this.y.size() + "]");
        byte[] bArrE3 = e("fieldSignature", c(this.z), c0320c);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from fieldSignature[" + this.z.size() + "]");
        this.i0.o(outputStream);
        this.j0.o(outputStream);
        java.util.Iterator it = this.r0.iterator();
        while (it.hasNext()) {
            ((S20.D) it.next()).o(outputStream);
        }
    }

    public final void h0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        long[][] jArr = this.C;
        S20.C0320c c0320c = S20.u.j;
        byte[] bArrG = g("method_flags", jArr, c0320c, c0320c, this.a.D());
        outputStream.write(bArrG);
        S20.K.h("Wrote " + bArrG.length + " bytes from method_flags[" + this.C.length + "]");
        byte[] bArrE = e("method_attr_calls", this.D, c0320c);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from method_attr_calls[" + this.D.length + "]");
        byte[] bArrE2 = e("methodExceptionNumber", this.F.m(), c0320c);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from methodExceptionNumber[" + this.F.l() + "]");
        byte[] bArrE3 = e("methodExceptionClasses", c(this.G), c0320c);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from methodExceptionClasses[" + this.G.size() + "]");
        byte[] bArrE4 = e("methodSignature", c(this.E), c0320c);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from methodSignature[" + this.E.size() + "]");
        this.k0.o(outputStream);
        this.l0.o(outputStream);
        this.m0.o(outputStream);
        this.n0.o(outputStream);
        this.o0.o(outputStream);
        java.util.Iterator it = this.q0.iterator();
        while (it.hasNext()) {
            ((S20.D) it.next()).o(outputStream);
        }
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        S20.K.h("Writing class bands...");
        int[] iArrQ = Q(this.h);
        S20.C0320c c0320c = S20.u.f;
        byte[] bArrE = e("class_this", iArrQ, c0320c);
        outputStream.write(bArrE);
        S20.K.h("Wrote " + bArrE.length + " bytes from class_this[" + this.h.length + "]");
        byte[] bArrE2 = e("class_super", Q(this.i), c0320c);
        outputStream.write(bArrE2);
        S20.K.h("Wrote " + bArrE2.length + " bytes from class_super[" + this.i.length + "]");
        byte[] bArrE3 = e("class_interface_count", this.k, c0320c);
        outputStream.write(bArrE3);
        S20.K.h("Wrote " + bArrE3.length + " bytes from class_interface_count[" + this.k.length + "]");
        int iC0 = c0(this.k);
        int[] iArr = new int[iC0];
        int i = 0;
        int i2 = 0;
        while (true) {
            S20.C0324g[][] c0324gArr = this.j;
            if (i >= c0324gArr.length) {
                break;
            }
            if (c0324gArr[i] != null) {
                int i3 = 0;
                while (true) {
                    S20.C0324g[] c0324gArr2 = this.j[i];
                    if (i3 < c0324gArr2.length) {
                        iArr[i2] = c0324gArr2[i3].a();
                        i2++;
                        i3++;
                    }
                }
            }
            i++;
        }
        S20.C0320c c0320c2 = S20.u.f;
        byte[] bArrE4 = e("class_interface", iArr, c0320c2);
        outputStream.write(bArrE4);
        S20.K.h("Wrote " + bArrE4.length + " bytes from class_interface[" + iC0 + "]");
        byte[] bArrE5 = e("class_field_count", this.u, c0320c2);
        outputStream.write(bArrE5);
        S20.K.h("Wrote " + bArrE5.length + " bytes from class_field_count[" + this.u.length + "]");
        byte[] bArrE6 = e("class_method_count", this.A, c0320c2);
        outputStream.write(bArrE6);
        S20.K.h("Wrote " + bArrE6.length + " bytes from class_method_count[" + this.A.length + "]");
        int iC02 = c0(this.u);
        int[] iArr2 = new int[iC02];
        int i4 = 0;
        for (int i5 = 0; i5 < this.F0; i5++) {
            int i6 = 0;
            while (true) {
                S20.C0331n[] c0331nArr = this.v[i5];
                if (i6 < c0331nArr.length) {
                    iArr2[i4] = c0331nArr[i6].a();
                    i4++;
                    i6++;
                }
            }
        }
        byte[] bArrE7 = e("field_descr", iArr2, S20.u.f);
        outputStream.write(bArrE7);
        S20.K.h("Wrote " + bArrE7.length + " bytes from field_descr[" + iC02 + "]");
        g0(outputStream);
        int iC03 = c0(this.A);
        int[] iArr3 = new int[iC03];
        int i7 = 0;
        for (int i8 = 0; i8 < this.F0; i8++) {
            int i9 = 0;
            while (true) {
                S20.C0331n[] c0331nArr2 = this.B[i8];
                if (i9 < c0331nArr2.length) {
                    iArr3[i7] = c0331nArr2[i9].a();
                    i7++;
                    i9++;
                }
            }
        }
        byte[] bArrE8 = e("method_descr", iArr3, S20.u.g);
        outputStream.write(bArrE8);
        S20.K.h("Wrote " + bArrE8.length + " bytes from method_descr[" + iC03 + "]");
        h0(outputStream);
        d0(outputStream);
        f0(outputStream);
    }

    public void s(int i, java.lang.String str, boolean z, java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4, java.util.List list5, java.util.List list6, java.util.List list7) {
        if (i == 0) {
            if (z) {
                this.g0.r(str, list, list2, list3, list4, list5, list6, list7);
                if ((this.m[this.F0] & 2097152) != 0) {
                    this.g0.u();
                    return;
                }
                this.g0.v();
                long[] jArr = this.m;
                int i2 = this.F0;
                jArr[i2] = jArr[i2] | 2097152;
                return;
            }
            this.h0.r(str, list, list2, list3, list4, list5, list6, list7);
            if ((this.m[this.F0] & 4194304) != 0) {
                this.h0.u();
                return;
            }
            this.h0.v();
            long[] jArr2 = this.m;
            int i3 = this.F0;
            jArr2[i3] = jArr2[i3] | 4194304;
            return;
        }
        if (i == 1) {
            if (z) {
                this.i0.r(str, list, list2, list3, list4, list5, list6, list7);
                java.util.List list8 = this.t0;
                if ((((java.lang.Long) list8.remove(list8.size() - 1)).intValue() & 2097152) != 0) {
                    this.i0.u();
                } else {
                    this.i0.v();
                }
                this.t0.add(java.lang.Long.valueOf(r1.intValue() | 2097152));
                return;
            }
            this.j0.r(str, list, list2, list3, list4, list5, list6, list7);
            java.util.List list9 = this.t0;
            if ((((java.lang.Long) list9.remove(list9.size() - 1)).intValue() & x60.c.w) != 0) {
                this.j0.u();
            } else {
                this.j0.v();
            }
            this.t0.add(java.lang.Long.valueOf(r1.intValue() | x60.c.w));
            return;
        }
        if (i != 2) {
            return;
        }
        if (z) {
            this.k0.r(str, list, list2, list3, list4, list5, list6, list7);
            java.util.List list10 = this.v0;
            if ((((java.lang.Long) list10.remove(list10.size() - 1)).intValue() & 2097152) != 0) {
                this.k0.u();
            } else {
                this.k0.v();
            }
            this.v0.add(java.lang.Long.valueOf(r1.intValue() | 2097152));
            return;
        }
        this.l0.r(str, list, list2, list3, list4, list5, list6, list7);
        java.util.List list11 = this.v0;
        if ((((java.lang.Long) list11.remove(list11.size() - 1)).intValue() & x60.c.w) != 0) {
            this.l0.u();
        } else {
            this.l0.v();
        }
        this.v0.add(java.lang.Long.valueOf(r1.intValue() | x60.c.w));
    }

    public void t(java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4, java.util.List list5, java.util.List list6, java.util.List list7) {
        this.o0.r(null, list, list2, list3, list4, list5, list6, list7);
        this.v0.add(java.lang.Long.valueOf(((java.lang.Long) this.v0.remove(r1.size() - 1)).longValue() | 33554432));
    }

    public void u(int i, int i2, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String[] strArr) {
        this.h[this.F0] = this.f.x(str);
        this.i[this.F0] = this.f.x(str3);
        int[] iArr = this.k;
        int i3 = this.F0;
        iArr[i3] = strArr.length;
        this.j[i3] = new S20.C0324g[strArr.length];
        for (int i4 = 0; i4 < strArr.length; i4++) {
            this.j[this.F0][i4] = this.f.x(strArr[i4]);
        }
        int[] iArr2 = this.l;
        int i5 = this.F0;
        iArr2[i5] = i;
        this.m[i5] = i2;
        if (!this.z0 && (i2 & 4096) != 0 && this.C0.k().b()) {
            this.f.s("Synthetic");
            this.z0 = true;
        }
        if (str2 != null) {
            long[] jArr = this.m;
            int i6 = this.F0;
            jArr[i6] = jArr[i6] | 524288;
            this.r.add(this.f.F(str2));
        }
    }

    public void v(S20.C c) {
        java.lang.String str = c.type;
        for (S20.D d : this.p0) {
            if (d.x().equals(str)) {
                d.w(c);
                int iZ = d.z();
                long[] jArr = this.m;
                int i = this.F0;
                jArr[i] = jArr[i] | (1 << iZ);
                return;
            }
        }
        throw new java.lang.RuntimeException("No suitable definition for " + str);
    }

    public void w() {
        this.K.b(0);
        if (this.E0) {
            return;
        }
        this.P.add(4L);
        this.U.b(0);
    }

    public void x(S20.C c) {
        java.lang.String str = c.type;
        for (S20.D d : this.s0) {
            if (d.x().equals(str)) {
                d.w(c);
                int iZ = d.z();
                java.util.List list = this.P;
                this.P.add(java.lang.Long.valueOf(((java.lang.Long) list.remove(list.size() - 1)).longValue() | (1 << iZ)));
                return;
            }
        }
        throw new java.lang.RuntimeException("No suitable definition for " + str);
    }

    public void y(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        long[] jArr = this.m;
        int i = this.F0;
        jArr[i] = jArr[i] | 262144;
        this.p.add(this.f.x(str));
        this.q.add(str2 == null ? null : this.f.E(str2, str3));
    }

    public void z(int i, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.Object obj) {
        int i2 = i & 65535;
        this.u0.add(this.f.E(str, str2));
        if (str3 != null) {
            this.z.add(this.f.F(str3));
            i2 |= 524288;
        }
        if (obj != null) {
            this.y.add(this.f.H(obj));
            i2 |= 131072;
        }
        if (!this.A0 && (i2 & 4096) != 0 && this.C0.k().b()) {
            this.f.s("Synthetic");
            this.A0 = true;
        }
        this.t0.add(java.lang.Long.valueOf(i2));
    }
}
