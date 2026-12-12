package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends T20.e {
    public java.lang.String[] A;
    public int[] B;
    public java.lang.String[] C;
    public final java.util.Map D;
    public final java.util.Map E;
    public final java.util.Map F;
    public final java.util.Map G;
    public final java.util.Map H;
    public final java.util.Map I;
    public final java.util.Map J;
    public final java.util.Map K;
    public java.util.Map L;
    public java.util.Map M;
    public java.util.Map N;
    public java.util.Map O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final T20.r c;
    public java.lang.String[] d;
    public int[] e;
    public int[] f;
    public int[] g;
    public java.lang.String[] h;
    public double[] i;
    public java.lang.String[] j;
    public java.lang.String[] k;
    public int[] l;
    public int[] m;
    public float[] n;
    public java.lang.String[] o;
    public java.lang.String[] p;
    public int[] q;
    public int[] r;
    public int[] s;
    public long[] t;
    public java.lang.String[] u;
    public java.lang.String[] v;
    public int[] w;
    public int[] x;
    public java.lang.String[] y;
    public int[] z;

    public h(T20.q qVar) {
        super(qVar);
        this.c = new T20.r(this);
        this.D = new java.util.HashMap();
        this.E = new java.util.HashMap();
        this.F = new java.util.HashMap();
        this.G = new java.util.HashMap();
        this.H = new java.util.HashMap();
        this.I = new java.util.HashMap();
        this.J = new java.util.HashMap();
        this.K = new java.util.HashMap();
    }

    public U20.C0363f B(int i) {
        java.lang.String str = this.d[i];
        int i2 = this.e[i];
        int i3 = this.U + i;
        U20.C0363f c0363f = (U20.C0363f) this.I.get(str);
        if (c0363f != null) {
            return c0363f;
        }
        U20.C0363f c0363f2 = new U20.C0363f(O(i2), i3);
        this.I.put(str, c0363f2);
        return c0363f2;
    }

    public U20.C0363f C(java.lang.String str) {
        U20.C0363f c0363f = (U20.C0363f) this.I.get(str);
        if (c0363f != null) {
            return c0363f;
        }
        java.lang.Integer num = (java.lang.Integer) this.L.get(str);
        if (num != null) {
            return B(num.intValue());
        }
        U20.C0363f c0363f2 = new U20.C0363f(Q(str, false), -1);
        this.I.put(str, c0363f2);
        return c0363f2;
    }

    public U20.C0366i D(int i) {
        java.lang.Double dValueOf = java.lang.Double.valueOf(this.i[i]);
        U20.C0366i c0366i = (U20.C0366i) this.J.get(dValueOf);
        if (c0366i != null) {
            return c0366i;
        }
        U20.C0366i c0366i2 = new U20.C0366i(dValueOf, i + this.S);
        this.J.put(dValueOf, c0366i2);
        return c0366i2;
    }

    public U20.C0368k E(int i) {
        return new U20.C0368k(B(this.l[i]), K(this.m[i]), i + this.X);
    }

    public U20.C0369l F(int i) {
        java.lang.Float fValueOf = java.lang.Float.valueOf(this.n[i]);
        U20.C0369l c0369l = (U20.C0369l) this.H.get(fValueOf);
        if (c0369l != null) {
            return c0369l;
        }
        U20.C0369l c0369l2 = new U20.C0369l(fValueOf, i + this.Q);
        this.H.put(fValueOf, c0369l2);
        return c0369l2;
    }

    public U20.C0371n G(int i) {
        return new U20.C0371n(B(this.q[i]), K(this.r[i]), i + this.Z);
    }

    public U20.C0370m H(int i) {
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(this.s[i]);
        U20.C0370m c0370m = (U20.C0370m) this.G.get(numValueOf);
        if (c0370m != null) {
            return c0370m;
        }
        U20.C0370m c0370m2 = new U20.C0370m(numValueOf, i + this.P);
        this.G.put(numValueOf, c0370m2);
        return c0370m2;
    }

    public U20.C0372o I(int i) {
        java.lang.Long lValueOf = java.lang.Long.valueOf(this.t[i]);
        U20.C0372o c0372o = (U20.C0372o) this.F.get(lValueOf);
        if (c0372o != null) {
            return c0372o;
        }
        U20.C0372o c0372o2 = new U20.C0372o(lValueOf, i + this.R);
        this.F.put(lValueOf, c0372o2);
        return c0372o2;
    }

    public U20.r J(int i) {
        return new U20.r(B(this.w[i]), K(this.x[i]), i + this.Y);
    }

    public U20.C0375s K(int i) {
        java.lang.String str = this.h[i];
        U20.C0375s c0375s = (U20.C0375s) this.K.get(str);
        if (c0375s != null) {
            return c0375s;
        }
        U20.C0375s c0375s2 = new U20.C0375s(O(this.f[i]), M(this.g[i]), i + this.W);
        this.K.put(str, c0375s2);
        return c0375s2;
    }

    public U20.C0375s L(java.lang.String str) {
        U20.C0375s c0375s = (U20.C0375s) this.K.get(str);
        if (c0375s != null) {
            return c0375s;
        }
        java.lang.Integer num = (java.lang.Integer) this.M.get(str);
        if (num != null) {
            return K(num.intValue());
        }
        int iIndexOf = str.indexOf(58);
        U20.C0375s c0375s2 = new U20.C0375s(Q(str.substring(0, iIndexOf), true), Q(str.substring(iIndexOf + 1), true), this.W - 1);
        this.K.put(str, c0375s2);
        return c0375s2;
    }

    public U20.v M(int i) {
        int i2 = this.z[i];
        if (i2 == -1) {
            i2 = this.V + i;
        }
        java.lang.String str = this.y[i];
        U20.v vVar = (U20.v) this.D.get(str);
        if (vVar != null) {
            return vVar;
        }
        U20.v vVar2 = new U20.v(str, i2);
        this.D.put(str, vVar2);
        return vVar2;
    }

    public U20.u N(int i) {
        java.lang.String str = this.A[i];
        int i2 = this.B[i];
        int i3 = this.T + i;
        U20.u uVar = (U20.u) this.E.get(str);
        if (uVar != null) {
            return uVar;
        }
        U20.u uVar2 = new U20.u(O(i2), i3);
        this.E.put(str, uVar2);
        return uVar2;
    }

    public U20.v O(int i) {
        java.lang.String str = this.C[i];
        U20.v vVar = (U20.v) this.D.get(str);
        if (vVar == null) {
            U20.v vVar2 = new U20.v(str, i);
            this.D.put(str, vVar2);
            return vVar2;
        }
        if (vVar.f() <= i) {
            return vVar;
        }
        vVar.j(i);
        return vVar;
    }

    public U20.v P(java.lang.String str) {
        return Q(str, true);
    }

    public U20.v Q(java.lang.String str, boolean z) {
        U20.v vVar = (U20.v) this.D.get(str);
        if (vVar != null) {
            return vVar;
        }
        java.lang.Integer num = z ? (java.lang.Integer) this.N.get(str) : null;
        if (num != null) {
            return O(num.intValue());
        }
        if (z) {
            num = (java.lang.Integer) this.O.get(str);
        }
        if (num != null) {
            return M(num.intValue());
        }
        U20.v vVar2 = new U20.v(str, -1);
        this.D.put(str, vVar2);
        return vVar2;
    }

    public T20.r R() {
        return this.c;
    }

    public java.lang.String[] S() {
        return this.d;
    }

    public java.lang.String[] T() {
        return this.h;
    }

    public int[] U() {
        return this.f;
    }

    public int[] V() {
        return this.g;
    }

    public java.lang.String[] W() {
        return this.j;
    }

    public java.lang.String[] X() {
        return this.o;
    }

    public int[] Y() {
        return this.s;
    }

    public long[] Z() {
        return this.t;
    }

    public java.lang.String[] a0() {
        return this.u;
    }

    public java.lang.String[] b0() {
        return this.v;
    }

    public java.lang.String[] c0() {
        return this.y;
    }

    public java.lang.String[] d0() {
        return this.C;
    }

    public final void e0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iJ = this.b.j();
        this.e = a("cp_Class", inputStream, S20.u.i, iJ);
        this.d = new java.lang.String[iJ];
        this.L = new java.util.HashMap(iJ);
        for (int i = 0; i < iJ; i++) {
            java.lang.String[] strArr = this.d;
            java.lang.String str = this.C[this.e[i]];
            strArr[i] = str;
            this.L.put(str, java.lang.Integer.valueOf(i));
        }
    }

    public final void f0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iK = this.b.k();
        this.f = a("cp_Descr_name", inputStream, S20.u.f, iK);
        this.g = a("cp_Descr_type", inputStream, S20.u.i, iK);
        java.lang.String[] strArrC = c(this.f, this.C);
        java.lang.String[] strArrC2 = c(this.g, this.y);
        this.h = new java.lang.String[iK];
        this.M = new java.util.HashMap(iK);
        for (int i = 0; i < iK; i++) {
            this.h[i] = strArrC[i] + ":" + strArrC2[i];
            this.M.put(this.h[i], java.lang.Integer.valueOf(i));
        }
    }

    public final void g0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        long[] jArrS = s("cp_Double", inputStream, this.b.l(), S20.u.i, S20.u.f);
        this.i = new double[jArrS.length];
        for (int i = 0; i < jArrS.length; i++) {
            this.i[i] = java.lang.Double.longBitsToDouble(jArrS[i]);
        }
    }

    public final void h0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iM = this.b.m();
        this.l = a("cp_Field_class", inputStream, S20.u.f, iM);
        this.m = a("cp_Field_desc", inputStream, S20.u.i, iM);
        this.j = new java.lang.String[iM];
        this.k = new java.lang.String[iM];
        for (int i = 0; i < iM; i++) {
            this.j[i] = this.d[this.l[i]];
            this.k[i] = this.h[this.m[i]];
        }
    }

    public final void i0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iN = this.b.n();
        this.n = new float[iN];
        int[] iArrA = a("cp_Float", inputStream, S20.u.i, iN);
        for (int i = 0; i < iN; i++) {
            this.n[i] = java.lang.Float.intBitsToFloat(iArrA[i]);
        }
    }

    public final void j0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iO = this.b.o();
        this.q = a("cp_Imethod_class", inputStream, S20.u.f, iO);
        this.r = a("cp_Imethod_desc", inputStream, S20.u.i, iO);
        this.o = new java.lang.String[iO];
        this.p = new java.lang.String[iO];
        for (int i = 0; i < iO; i++) {
            this.o[i] = this.d[this.q[i]];
            this.p[i] = this.h[this.r[i]];
        }
    }

    public final void k0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        this.s = a("cpInt", inputStream, S20.u.i, this.b.p());
    }

    public final void l0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        this.t = s("cp_Long", inputStream, this.b.q(), S20.u.i, S20.u.f);
    }

    public final void m0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iR = this.b.r();
        this.w = a("cp_Method_class", inputStream, S20.u.f, iR);
        this.x = a("cp_Method_desc", inputStream, S20.u.i, iR);
        this.u = new java.lang.String[iR];
        this.v = new java.lang.String[iR];
        for (int i = 0; i < iR; i++) {
            this.u[i] = this.d[this.w[i]];
            this.v[i] = this.h[this.x[i]];
        }
    }

    public final void n0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iS = this.b.s();
        int[] iArrA = a("cp_Signature_form", inputStream, S20.u.f, iS);
        this.z = iArrA;
        java.lang.String[] strArrC = c(iArrA, this.C);
        this.y = new java.lang.String[iS];
        this.O = new java.util.HashMap();
        int i = 0;
        for (int i2 = 0; i2 < iS; i2++) {
            for (char c : strArrC[i2].toCharArray()) {
                if (c == 'L') {
                    this.z[i2] = -1;
                    i++;
                }
            }
        }
        java.lang.String[] strArrW = w("cp_Signature_classes", inputStream, S20.u.i, i, this.d);
        int i3 = 0;
        for (int i4 = 0; i4 < iS; i4++) {
            java.lang.String str = strArrC[i4];
            int length = str.length();
            java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer(64);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt = str.charAt(i5);
                stringBuffer.append(cCharAt);
                if (cCharAt == 'L') {
                    java.lang.String str2 = strArrW[i3];
                    arrayList.add(str2);
                    stringBuffer.append(str2);
                    i3++;
                }
            }
            this.y[i4] = stringBuffer.toString();
            this.O.put(stringBuffer.toString(), java.lang.Integer.valueOf(i4));
        }
    }

    public final void o0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iT = this.b.t();
        this.B = a("cp_String", inputStream, S20.u.i, iT);
        this.A = new java.lang.String[iT];
        for (int i = 0; i < iT; i++) {
            this.A[i] = this.C[this.B[i]];
        }
    }

    public final void p0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int iU = this.b.u();
        this.C = new java.lang.String[iU];
        java.util.HashMap map = new java.util.HashMap(iU + 1);
        this.N = map;
        this.C[0] = "";
        map.put("", 0);
        int[] iArrA = a("cpUTF8Prefix", inputStream, S20.u.f, iU - 2);
        int[] iArrA2 = a("cpUTF8Suffix", inputStream, S20.u.j, iU - 1);
        int i = 0;
        int i2 = 0;
        for (int i3 : iArrA2) {
            if (i3 == 0) {
                i2++;
            } else {
                i += i3;
            }
        }
        char[] cArr = new char[i];
        int[] iArrA3 = a("cp_Utf8_chars", inputStream, S20.u.e, i);
        for (int i4 = 0; i4 < i; i4++) {
            cArr[i4] = (char) iArrA3[i4];
        }
        int[] iArrA4 = a("cp_Utf8_big_suffix", inputStream, S20.u.f, i2);
        int[][] iArr = new int[i2][];
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[i5] = a("cp_Utf8_big_chars " + i5, inputStream, S20.u.f, iArrA4[i5]);
        }
        char[][] cArr2 = new char[i2][];
        for (int i6 = 0; i6 < i2; i6++) {
            cArr2[i6] = new char[iArr[i6].length];
            int i7 = 0;
            while (true) {
                int[] iArr2 = iArr[i6];
                if (i7 < iArr2.length) {
                    cArr2[i6][i7] = (char) iArr2[i7];
                    i7++;
                }
            }
        }
        int i8 = 0;
        int i9 = 0;
        int i10 = 1;
        while (i10 < iU) {
            java.lang.String[] strArr = this.C;
            int i11 = i10 - 1;
            java.lang.String str = strArr[i11];
            if (iArrA2[i11] == 0) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append(str.substring(0, i10 > 1 ? iArrA[i10 - 2] : 0));
                sb.append(new java.lang.String(cArr2[i9]));
                strArr[i10] = sb.toString();
                this.N.put(this.C[i10], java.lang.Integer.valueOf(i10));
                i9++;
            } else {
                java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                sb2.append(str.substring(0, i10 > 1 ? iArrA[i10 - 2] : 0));
                sb2.append(new java.lang.String(cArr, i8, iArrA2[i11]));
                strArr[i10] = sb2.toString();
                i8 += iArrA2[i11];
                this.N.put(this.C[i10], java.lang.Integer.valueOf(i10));
            }
            i10++;
        }
    }

    @Override // T20.e
    public void y(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        p0(inputStream);
        k0(inputStream);
        i0(inputStream);
        l0(inputStream);
        g0(inputStream);
        o0(inputStream);
        e0(inputStream);
        n0(inputStream);
        f0(inputStream);
        h0(inputStream);
        m0(inputStream);
        j0(inputStream);
        int length = this.C.length;
        this.P = length;
        int length2 = length + this.s.length;
        this.Q = length2;
        int length3 = length2 + this.n.length;
        this.R = length3;
        int length4 = length3 + this.t.length;
        this.S = length4;
        int length5 = length4 + this.i.length;
        this.T = length5;
        int length6 = length5 + this.A.length;
        this.U = length6;
        int length7 = length6 + this.d.length;
        this.V = length7;
        int length8 = length7 + this.y.length;
        this.W = length8;
        int length9 = length8 + this.h.length;
        this.X = length9;
        int length10 = length9 + this.j.length;
        this.Y = length10;
        this.Z = length10 + this.u.length;
    }

    @Override // T20.e
    public void z() {
    }
}
