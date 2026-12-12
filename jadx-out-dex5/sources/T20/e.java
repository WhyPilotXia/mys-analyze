package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class e {
    public T20.q a;
    public T20.t b;

    public e(T20.q qVar) {
        this.a = qVar;
        this.b = qVar.h();
    }

    public void A(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        y(inputStream);
        z();
    }

    public int[] a(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        int[] iArrD;
        S20.u uVar;
        if (c0320c.l() == 1 || i == 0) {
            return c0320c.c(i, inputStream);
        }
        int[] iArrC = c0320c.c(1, inputStream);
        if (iArrC.length == 0) {
            return iArrC;
        }
        int i2 = iArrC[0];
        if (c0320c.q() && i2 >= -256 && i2 <= -1) {
            S20.u uVarB = S20.v.b((-1) - i2, this.b.g(), c0320c);
            iArrD = uVarB.c(i, inputStream);
            uVar = uVarB;
        } else if (c0320c.q() || i2 < c0320c.n() || i2 > c0320c.n() + 255) {
            iArrD = c0320c.d(i - 1, inputStream, i2);
            uVar = c0320c;
        } else {
            S20.u uVarB2 = S20.v.b(i2 - c0320c.n(), this.b.g(), c0320c);
            iArrD = uVarB2.c(i, inputStream);
            uVar = uVarB2;
        }
        if (uVar instanceof S20.L) {
            S20.L l = (S20.L) uVar;
            int[] iArr = (int[]) l.i().clone();
            java.util.Arrays.sort(iArr);
            for (int i3 = 0; i3 < iArrD.length; i3++) {
                S20.u uVarJ = java.util.Arrays.binarySearch(iArr, iArrD[i3]) > -1 ? l.j() : l.l();
                if (uVarJ instanceof S20.C0320c) {
                    S20.C0320c c0320c2 = (S20.C0320c) uVarJ;
                    if (c0320c2.p()) {
                        long j = c0320c2.j();
                        while (iArrD[i3] > c0320c2.r()) {
                            iArrD[i3] = (int) (iArrD[i3] - j);
                        }
                        while (iArrD[i3] < c0320c2.s()) {
                            iArrD[i3] = (int) (iArrD[i3] + j);
                        }
                    }
                }
            }
        }
        return iArrD;
    }

    public int[][] b(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int[] iArr) throws S20.G, java.io.IOException {
        int length = iArr.length;
        int[][] iArr2 = new int[length][];
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        int[] iArrA = a(str, inputStream, c0320c, i);
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            iArr2[i4] = new int[iArr[i4]];
            int i5 = 0;
            while (true) {
                int[] iArr3 = iArr2[i4];
                if (i5 < iArr3.length) {
                    iArr3[i5] = iArrA[i3];
                    i3++;
                    i5++;
                }
            }
        }
        return iArr2;
    }

    public java.lang.String[] c(int[] iArr, java.lang.String[] strArr) {
        int length = iArr.length;
        java.lang.String[] strArr2 = new java.lang.String[length];
        for (int i = 0; i < length; i++) {
            strArr2[i] = strArr[iArr[i]];
        }
        return strArr2;
    }

    public java.lang.String[][] d(int[][] iArr, java.lang.String[] strArr) {
        int length = iArr.length;
        java.lang.String[][] strArr2 = new java.lang.String[length][];
        for (int i = 0; i < length; i++) {
            strArr2[i] = new java.lang.String[iArr[i].length];
            int i2 = 0;
            while (true) {
                java.lang.String[] strArr3 = strArr2[i];
                if (i2 < strArr3.length) {
                    strArr3[i2] = strArr[iArr[i][i2]];
                    i2++;
                }
            }
        }
        return strArr2;
    }

    public U20.C0363f[] e(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.C0363f[] c0363fArr = new U20.C0363f[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            c0363fArr[i2] = this.a.f().B(iArrA[i2]);
        }
        return c0363fArr;
    }

    public U20.C0375s[] f(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        T20.h hVarF = this.a.f();
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.C0375s[] c0375sArr = new U20.C0375s[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            c0375sArr[i2] = hVarF.K(iArrA[i2]);
        }
        return c0375sArr;
    }

    public U20.C0366i[] g(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.C0366i[] c0366iArr = new U20.C0366i[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            c0366iArr[i2] = this.a.f().D(iArrA[i2]);
        }
        return c0366iArr;
    }

    public U20.C0368k[] h(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        T20.h hVarF = this.a.f();
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.C0368k[] c0368kArr = new U20.C0368k[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            c0368kArr[i2] = hVarF.E(iArrA[i2]);
        }
        return c0368kArr;
    }

    public U20.C0369l[] i(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.C0369l[] c0369lArr = new U20.C0369l[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            c0369lArr[i2] = this.a.f().F(iArrA[i2]);
        }
        return c0369lArr;
    }

    public U20.C0370m[] j(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        int[] iArrY = this.a.f().Y();
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.C0370m[] c0370mArr = new U20.C0370m[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArrA[i2];
            if (i3 < 0 || i3 >= iArrY.length) {
                throw new S20.G("Something has gone wrong during parsing references, index = " + i3 + ", array size = " + iArrY.length);
            }
            c0370mArr[i2] = this.a.f().H(i3);
        }
        return c0370mArr;
    }

    public U20.C0371n[] k(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        T20.h hVarF = this.a.f();
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.C0371n[] c0371nArr = new U20.C0371n[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            c0371nArr[i2] = hVarF.G(iArrA[i2]);
        }
        return c0371nArr;
    }

    public U20.C0372o[] l(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        long[] jArrZ = this.a.f().Z();
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.C0372o[] c0372oArr = new U20.C0372o[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArrA[i2];
            if (i3 < 0 || i3 >= jArrZ.length) {
                throw new S20.G("Something has gone wrong during parsing references, index = " + i3 + ", array size = " + jArrZ.length);
            }
            c0372oArr[i2] = this.a.f().I(i3);
        }
        return c0372oArr;
    }

    public U20.r[] m(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        T20.h hVarF = this.a.f();
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.r[] rVarArr = new U20.r[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            rVarArr[i2] = hVarF.J(iArrA[i2]);
        }
        return rVarArr;
    }

    public U20.v[] n(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.v[] vVarArr = new U20.v[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            vVarArr[i2] = this.a.f().M(iArrA[i2]);
        }
        return vVarArr;
    }

    public U20.v[][] o(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int[] iArr) throws S20.G, java.io.IOException {
        U20.v[][] vVarArr = new U20.v[iArr.length][];
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            vVarArr[i2] = new U20.v[i3];
            i += i3;
        }
        U20.v[] vVarArr2 = new U20.v[i];
        int[] iArrA = a(str, inputStream, c0320c, i);
        for (int i4 = 0; i4 < i; i4++) {
            vVarArr2[i4] = this.a.f().M(iArrA[i4]);
        }
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            U20.v[] vVarArr3 = new U20.v[i7];
            vVarArr[i6] = vVarArr3;
            java.lang.System.arraycopy(vVarArr2, i5, vVarArr3, 0, i7);
            i5 += i7;
        }
        return vVarArr;
    }

    public U20.u[] p(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.u[] uVarArr = new U20.u[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            uVarArr[i2] = this.a.f().N(iArrA[i2]);
        }
        return uVarArr;
    }

    public U20.v[] q(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i) throws S20.G, java.io.IOException {
        int[] iArrA = a(str, inputStream, c0320c, i);
        U20.v[] vVarArr = new U20.v[iArrA.length];
        for (int i2 = 0; i2 < i; i2++) {
            vVarArr[i2] = this.a.f().O(iArrA[i2]);
        }
        return vVarArr;
    }

    public U20.v[][] r(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int[] iArr) throws S20.G, java.io.IOException {
        U20.v[][] vVarArr = new U20.v[iArr.length][];
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int i3 = iArr[i2];
            vVarArr[i2] = new U20.v[i3];
            i += i3;
        }
        U20.v[] vVarArr2 = new U20.v[i];
        int[] iArrA = a(str, inputStream, c0320c, i);
        for (int i4 = 0; i4 < i; i4++) {
            vVarArr2[i4] = this.a.f().O(iArrA[i4]);
        }
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            U20.v[] vVarArr3 = new U20.v[i7];
            vVarArr[i6] = vVarArr3;
            java.lang.System.arraycopy(vVarArr2, i5, vVarArr3, 0, i7);
            i5 += i7;
        }
        return vVarArr;
    }

    public long[] s(java.lang.String str, java.io.InputStream inputStream, int i, S20.C0320c c0320c, S20.C0320c c0320c2) throws S20.G, java.io.IOException {
        return u(str, inputStream, new int[]{i}, c0320c, c0320c2)[0];
    }

    public long[] t(java.lang.String str, java.io.InputStream inputStream, int i, S20.C0320c c0320c, boolean z) throws S20.G, java.io.IOException {
        return u(str, inputStream, new int[]{i}, z ? c0320c : null, c0320c)[0];
    }

    public long[][] u(java.lang.String str, java.io.InputStream inputStream, int[] iArr, S20.C0320c c0320c, S20.C0320c c0320c2) throws S20.G, java.io.IOException {
        int[] iArrA;
        int[] iArrA2;
        int length = iArr.length;
        if (length == 0) {
            return new long[][]{new long[0]};
        }
        long[][] jArr = new long[length][];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            jArr[i2] = new long[i3];
            i += i3;
        }
        if (c0320c != null) {
            iArrA2 = a(str, inputStream, c0320c, i);
            iArrA = a(str, inputStream, c0320c2, i);
        } else {
            iArrA = a(str, inputStream, c0320c2, i);
            iArrA2 = null;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = 0;
            while (true) {
                long[] jArr2 = jArr[i5];
                if (i6 < jArr2.length) {
                    if (iArrA2 != null) {
                        jArr2[i6] = (iArrA2[i4] << 32) | (iArrA[i4] & 4294967295L);
                    } else {
                        jArr2[i6] = iArrA[i4];
                    }
                    i4++;
                    i6++;
                }
            }
        }
        return jArr;
    }

    public long[][] v(java.lang.String str, java.io.InputStream inputStream, int[] iArr, S20.C0320c c0320c, boolean z) throws S20.G, java.io.IOException {
        return u(str, inputStream, iArr, z ? c0320c : null, c0320c);
    }

    public java.lang.String[] w(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int i, java.lang.String[] strArr) throws S20.G, java.io.IOException {
        return x(str, inputStream, c0320c, new int[]{i}, strArr)[0];
    }

    public java.lang.String[][] x(java.lang.String str, java.io.InputStream inputStream, S20.C0320c c0320c, int[] iArr, java.lang.String[] strArr) throws S20.G, java.io.IOException {
        int length = iArr.length;
        if (length == 0) {
            return new java.lang.String[][]{new java.lang.String[0]};
        }
        java.lang.String[][] strArr2 = new java.lang.String[length][];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            strArr2[i2] = new java.lang.String[i3];
            i += i3;
        }
        java.lang.String[] strArr3 = new java.lang.String[i];
        int[] iArrA = a(str, inputStream, c0320c, i);
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = iArrA[i4];
            if (i5 < 0 || i5 >= strArr.length) {
                throw new S20.G("Something has gone wrong during parsing references, index = " + i5 + ", array size = " + strArr.length);
            }
            strArr3[i4] = strArr[i5];
        }
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = iArr[i7];
            java.lang.String[] strArr4 = new java.lang.String[i8];
            strArr2[i7] = strArr4;
            java.lang.System.arraycopy(strArr3, i6, strArr4, 0, i8);
            i6 += i8;
        }
        return strArr2;
    }

    public abstract void y(java.io.InputStream inputStream) throws S20.G, java.io.IOException;

    public abstract void z() throws S20.G, java.io.IOException;
}
