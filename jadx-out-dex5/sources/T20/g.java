package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends T20.e {
    public long[][] A;
    public long[][] B;
    public final T20.d C;
    public final T20.h D;
    public final T20.u E;
    public final int F;
    public int[] G;
    public int[][] H;
    public int[][] I;
    public int[][] J;
    public int[][] K;
    public boolean[] L;
    public int[] c;
    public long[] d;
    public long[] e;
    public int[][] f;
    public int[] g;
    public int[] h;
    public java.lang.String[] i;
    public int[] j;
    public java.util.ArrayList[] k;
    public int[] l;
    public int[] m;
    public T20.m[][] n;
    public java.util.List[] o;
    public int[] p;
    public int[] q;
    public int[] r;
    public java.util.ArrayList[][] s;
    public java.lang.String[][] t;
    public int[][] u;
    public long[][] v;
    public long[][] w;
    public java.util.ArrayList[][] x;
    public java.lang.String[][] y;
    public int[][] z;

    public g(T20.q qVar) {
        super(qVar);
        this.C = qVar.c().B();
        this.D = qVar.f();
        this.F = this.b.i();
        this.E = this.b.z();
    }

    public final int B(int[][] iArr, long[][] jArr, int i) throws S20.G {
        int iK = 0;
        for (int[] iArr2 : iArr) {
            int i2 = 0;
            while (true) {
                if (i2 < iArr2.length) {
                    iK += this.C.e(iArr2[i2], i).k();
                    i2++;
                }
            }
        }
        int i3 = 0;
        for (long[] jArr2 : jArr) {
            int i4 = 0;
            while (true) {
                if (i4 < jArr2.length) {
                    i3 = (int) (i3 | jArr2[i4]);
                    i4++;
                }
            }
        }
        for (int i5 = 0; i5 < 26; i5++) {
            if (((1 << i5) & i3) != 0) {
                iK += this.C.e(i5, i).k();
            }
        }
        return iK;
    }

    public java.util.ArrayList[] C() {
        return this.k;
    }

    public int[] D() {
        return this.c;
    }

    public long[] E() throws S20.G {
        if (this.e == null) {
            int i = 0;
            long j = 32767;
            for (int i2 = 0; i2 < 16; i2++) {
                T20.c cVarE = this.C.e(i2, 0);
                if (cVarE != null && !cVarE.j()) {
                    j &= ~(1 << i2);
                }
            }
            this.e = new long[this.d.length];
            while (true) {
                long[] jArr = this.d;
                if (i >= jArr.length) {
                    break;
                }
                this.e[i] = jArr[i] & j;
                i++;
            }
        }
        return this.e;
    }

    public int[][] F() {
        return this.f;
    }

    public int[] G() {
        return this.g;
    }

    public int[] H() {
        return this.h;
    }

    public int[] I() {
        return this.j;
    }

    public int[] J() {
        return this.l;
    }

    public int[] K() {
        return this.m;
    }

    public int[][] L() {
        return this.J;
    }

    public int[][] M() {
        return this.K;
    }

    public int[] N() {
        return this.p;
    }

    public int[][] O() {
        return this.I;
    }

    public int[][] P() {
        return this.H;
    }

    public boolean[] Q() {
        return this.L;
    }

    public int[] R() {
        return this.q;
    }

    public int[] S() {
        return this.r;
    }

    public java.util.ArrayList[][] T() {
        return this.s;
    }

    public int[][] U() {
        return this.u;
    }

    public long[][] V() throws S20.G {
        if (this.w == null) {
            long j = 32767;
            for (int i = 0; i < 16; i++) {
                T20.c cVarE = this.C.e(i, 1);
                if (cVarE != null && !cVarE.j()) {
                    j &= ~(1 << i);
                }
            }
            this.w = new long[this.v.length][];
            int i2 = 0;
            while (true) {
                long[][] jArr = this.v;
                if (i2 >= jArr.length) {
                    break;
                }
                this.w[i2] = new long[jArr[i2].length];
                int i3 = 0;
                while (true) {
                    long[] jArr2 = this.v[i2];
                    if (i3 < jArr2.length) {
                        this.w[i2][i3] = jArr2[i3] & j;
                        i3++;
                    }
                }
                i2++;
            }
        }
        return this.w;
    }

    public T20.m[][] W() {
        return this.n;
    }

    public java.util.ArrayList[][] X() {
        return this.x;
    }

    public java.lang.String[][] Y() {
        return this.y;
    }

    public int[][] Z() {
        return this.z;
    }

    public long[][] a0() throws S20.G {
        if (this.B == null) {
            long j = 32767;
            for (int i = 0; i < 16; i++) {
                T20.c cVarE = this.C.e(i, 2);
                if (cVarE != null && !cVarE.j()) {
                    j &= ~(1 << i);
                }
            }
            this.B = new long[this.A.length][];
            int i2 = 0;
            while (true) {
                long[][] jArr = this.A;
                if (i2 >= jArr.length) {
                    break;
                }
                this.B[i2] = new long[jArr[i2].length];
                int i3 = 0;
                while (true) {
                    long[] jArr2 = this.A[i2];
                    if (i3 < jArr2.length) {
                        this.B[i2][i3] = jArr2[i3] & j;
                        i3++;
                    }
                }
                i2++;
            }
        }
        return this.B;
    }

    public java.util.ArrayList b0() {
        java.util.ArrayList arrayList = new java.util.ArrayList(this.o.length);
        for (int i = 0; i < this.o.length; i++) {
            java.util.ArrayList arrayList2 = new java.util.ArrayList(this.o[i].size());
            for (int i2 = 0; i2 < this.o[i].size(); i2++) {
                arrayList2.add((U20.AbstractC0360c) this.o[i].get(i2));
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public long[] c0() {
        return this.d;
    }

    public final void d0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int i;
        T20.c cVar;
        T20.c cVar2;
        int i2;
        int i3;
        int i4;
        T20.c cVar3;
        T20.c cVar4;
        int i5;
        T20.c cVar5;
        int i6;
        int[] iArr;
        int i7;
        T20.c cVar6;
        T20.c cVar7;
        int i8;
        java.lang.String str;
        java.lang.String strF;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr2;
        int[][] iArr3;
        java.io.InputStream inputStream2 = inputStream;
        java.lang.String[] strArrD0 = this.D.d0();
        java.lang.String[] strArrS = this.D.S();
        this.k = new java.util.ArrayList[this.F];
        int i13 = 0;
        while (true) {
            i = this.F;
            if (i13 >= i) {
                break;
            }
            this.k[i13] = new java.util.ArrayList();
            i13++;
        }
        S20.C0320c c0320c = S20.u.j;
        long[] jArrT = t("class_flags", inputStream, i, c0320c, this.E.d());
        this.d = jArrT;
        int[] iArrA = a("class_attr_calls", inputStream2, c0320c, B(b("class_attr_indexes", inputStream2, c0320c, a("class_attr_count", inputStream2, c0320c, T20.v.d(jArrT))), new long[][]{this.d}, 0));
        T20.c cVarF = this.C.f(T20.c.A, 0);
        T20.c cVarF2 = this.C.f(T20.c.M, 0);
        int[] iArrA2 = a("class_SourceFile_RUN", inputStream2, c0320c, T20.v.g(this.d, cVarF2));
        T20.c cVarF3 = this.C.f(T20.c.B, 0);
        int iG = T20.v.g(this.d, cVarF3);
        int[] iArrA3 = a("class_EnclosingMethod_RC", inputStream2, c0320c, iG);
        int[] iArrA4 = a("class_EnclosingMethod_RDN", inputStream2, c0320c, iG);
        T20.c cVarF4 = this.C.f(T20.c.L, 0);
        int[] iArrA5 = a("class_Signature_RS", inputStream2, c0320c, T20.v.g(this.d, cVarF4));
        int iE0 = e0(inputStream2, iArrA);
        T20.c cVarF5 = this.C.f(T20.c.D, 0);
        int[] iArrA6 = a("class_InnerClasses_N", inputStream2, c0320c, T20.v.g(this.d, cVarF5));
        int[][] iArrB = b("class_InnerClasses_RC", inputStream2, c0320c, iArrA6);
        int[][] iArrB2 = b("class_InnerClasses_F", inputStream2, c0320c, iArrA6);
        int i14 = 0;
        int i15 = 0;
        while (i14 < iArrB2.length) {
            T20.c cVar8 = cVarF5;
            int i16 = 0;
            while (true) {
                int[] iArr4 = iArrB2[i14];
                iArr3 = iArrB2;
                if (i16 < iArr4.length) {
                    if (iArr4[i16] != 0) {
                        i15++;
                    }
                    i16++;
                    iArrB2 = iArr3;
                }
            }
            i14++;
            cVarF5 = cVar8;
            iArrB2 = iArr3;
        }
        T20.c cVar9 = cVarF5;
        int[][] iArr5 = iArrB2;
        S20.C0320c c0320c2 = S20.u.j;
        int[] iArrA7 = a("class_InnerClasses_outer_RCN", inputStream2, c0320c2, i15);
        int[] iArrA8 = a("class_InnerClasses_name_RUN", inputStream2, c0320c2, i15);
        T20.c cVarF6 = this.C.f(T20.c.x, 0);
        int iG2 = T20.v.g(this.d, cVarF6);
        int[] iArrA9 = a("class_file_version_minor_H", inputStream2, c0320c2, iG2);
        int[] iArrA10 = a("class_file_version_major_H", inputStream2, c0320c2, iG2);
        if (iG2 > 0) {
            int i17 = this.F;
            this.l = new int[i17];
            this.m = new int[i17];
        }
        int iV = this.b.v();
        int iW = this.b.w();
        int i18 = this.E.d() ? 62 : 31;
        int i19 = i18 + 1;
        T20.c[] cVarArr = new T20.c[i19];
        T20.c cVar10 = cVarF6;
        int[] iArr6 = new int[i19];
        java.util.List[] listArr = new java.util.List[i19];
        int i20 = 0;
        while (i20 < i18) {
            int i21 = i18;
            T20.c cVar11 = cVarF4;
            T20.c cVarE = this.C.e(i20, 0);
            if (cVarE != null && !cVarE.j()) {
                cVarArr[i20] = cVarE;
                iArr6[i20] = T20.v.g(this.d, cVarE);
            }
            i20++;
            i18 = i21;
            cVarF4 = cVar11;
        }
        T20.c cVar12 = cVarF4;
        int i22 = iE0;
        int i23 = 0;
        while (i23 < i19) {
            if (iArr6[i23] > 0) {
                i12 = i19;
                T20.o oVarD = this.C.d(cVarArr[i23]);
                listArr[i23] = oVarD.H(inputStream2, iArr6[i23]);
                int iK = cVarArr[i23].k();
                if (iK > 0) {
                    int[] iArr7 = new int[iK];
                    iArr2 = iArr6;
                    java.lang.System.arraycopy(iArrA, i22, iArr7, 0, iK);
                    oVarD.R(iArr7);
                    i22 += iK;
                }
                i23++;
                inputStream2 = inputStream;
                i19 = i12;
                iArr6 = iArr2;
            } else {
                i12 = i19;
            }
            iArr2 = iArr6;
            i23++;
            inputStream2 = inputStream;
            i19 = i12;
            iArr6 = iArr2;
        }
        int i24 = i19;
        this.n = new T20.m[this.F][];
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i31 = 0;
        int i32 = 0;
        while (i28 < this.F) {
            T20.c[] cVarArr2 = cVarArr;
            java.util.List[] listArr2 = listArr;
            long j = this.d[i28];
            if (cVarF.a(j)) {
                cVar = cVarF;
                this.k[i28].add(new U20.F());
            } else {
                cVar = cVarF;
            }
            if (cVarF2.a(j)) {
                i2 = i31;
                i3 = i32;
                U20.B bG = cVarF2.g(iArrA2[i26], this.D.R());
                if (bG == null) {
                    java.lang.String str2 = this.i[i28];
                    java.lang.String strSubstring = str2.substring(str2.lastIndexOf(47) + 1);
                    java.lang.String strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(46) + 1);
                    char[] charArray = strSubstring2.toCharArray();
                    int i33 = 0;
                    while (true) {
                        if (i33 >= charArray.length) {
                            cVar2 = cVarF2;
                            i11 = -1;
                            i33 = -1;
                            break;
                        } else {
                            cVar2 = cVarF2;
                            if (charArray[i33] <= '-') {
                                i11 = -1;
                                break;
                            } else {
                                i33++;
                                cVarF2 = cVar2;
                            }
                        }
                    }
                    if (i33 > i11) {
                        strSubstring2 = strSubstring2.substring(0, i33);
                    }
                    bG = this.D.Q(strSubstring2 + ".java", true);
                } else {
                    cVar2 = cVarF2;
                }
                this.k[i28].add(new U20.T((U20.v) bG));
                i26++;
            } else {
                cVar2 = cVarF2;
                i2 = i31;
                i3 = i32;
            }
            if (cVarF3.a(j)) {
                U20.C0363f c0363fB = this.D.B(iArrA3[i27]);
                int i34 = iArrA4[i27];
                this.k[i28].add(new U20.G(c0363fB, i34 != 0 ? this.D.K(i34 - 1) : null));
                i27++;
            }
            T20.c cVar13 = cVar12;
            if (cVar13.a(j)) {
                this.k[i28].add(new U20.S((U20.v) cVar13.g(iArrA5[i29], this.D.R())));
                i29++;
            }
            T20.c cVar14 = cVar9;
            if (cVar14.a(j)) {
                this.n[i28] = new T20.m[iArrA6[i2]];
                i5 = i25;
                int i35 = 0;
                while (i35 < this.n[i28].length) {
                    int i36 = iArrB[i2][i35];
                    java.lang.String str3 = strArrS[i36];
                    int i37 = iArr5[i2][i35];
                    if (i37 != 0) {
                        int i38 = iArrA7[i5];
                        int i39 = iArrA8[i5];
                        i5++;
                        cVar6 = cVar13;
                        cVar7 = cVar14;
                        i9 = i38;
                        i10 = i39;
                        str = strArrS[i38];
                        strF = strArrD0[i39];
                        i7 = i26;
                        i8 = i37;
                    } else {
                        i7 = i26;
                        T20.m[] mVarArrC = this.a.g().C();
                        cVar6 = cVar13;
                        cVar7 = cVar14;
                        int i41 = 0;
                        while (true) {
                            if (i41 >= mVarArrC.length) {
                                i8 = i37;
                                str = null;
                                strF = null;
                                break;
                            } else {
                                if (mVarArrC[i41].c().equals(str3)) {
                                    int iE = mVarArrC[i41].e();
                                    java.lang.String strD = mVarArrC[i41].d();
                                    strF = mVarArrC[i41].f();
                                    i8 = iE;
                                    str = strD;
                                    break;
                                }
                                i41++;
                            }
                        }
                        i9 = -1;
                        i10 = -1;
                    }
                    this.n[i28][i35] = new T20.m(str3, i8, str, strF, i36, i9, i10, i35);
                    i35++;
                    i26 = i7;
                    cVar13 = cVar6;
                    cVar14 = cVar7;
                }
                i4 = i26;
                cVar3 = cVar13;
                cVar4 = cVar14;
                i31 = i2 + 1;
                cVar5 = cVar10;
            } else {
                i4 = i26;
                cVar3 = cVar13;
                cVar4 = cVar14;
                i5 = i25;
                cVar5 = cVar10;
                i31 = i2;
            }
            if (cVar5.a(j)) {
                this.l[i28] = iArrA10[i3];
                this.m[i28] = iArrA9[i3];
                i32 = i3 + 1;
            } else {
                int[] iArr8 = this.l;
                if (iArr8 != null) {
                    iArr8[i28] = iV;
                    this.m[i28] = iW;
                }
                i32 = i3;
            }
            int i42 = i24;
            int i43 = 0;
            while (i43 < i42) {
                T20.c cVar15 = cVar5;
                T20.c cVar16 = cVarArr2[i43];
                if (cVar16 == null || !cVar16.a(j)) {
                    i6 = i42;
                    iArr = iArrA2;
                } else {
                    i6 = i42;
                    iArr = iArrA2;
                    this.k[i28].add(listArr2[i43].get(0));
                    listArr2[i43].remove(0);
                }
                i43++;
                i42 = i6;
                iArrA2 = iArr;
                cVar5 = cVar15;
            }
            cVar10 = cVar5;
            i24 = i42;
            i28++;
            i25 = i5;
            iArrA2 = iArrA2;
            cVarArr = cVarArr2;
            listArr = listArr2;
            cVarF = cVar;
            i26 = i4;
            cVarF2 = cVar2;
            cVar12 = cVar3;
            cVar9 = cVar4;
        }
    }

    public final int e0(java.io.InputStream inputStream, int[] iArr) throws S20.G, java.io.IOException {
        int i;
        java.lang.String[] strArr = {"RVA", "RIA"};
        int i2 = 0;
        T20.c cVarF = this.C.f(T20.c.J, 0);
        T20.c cVarF2 = this.C.f(T20.c.H, 0);
        int iG = T20.v.g(this.d, cVarF);
        int iG2 = T20.v.g(this.d, cVarF2);
        int[] iArr2 = {iG, iG2};
        int[] iArr3 = {0, 0};
        if (iG > 0) {
            iArr3[0] = iArr[0];
            if (iG2 > 0) {
                iArr3[1] = iArr[1];
                i = 2;
            } else {
                i = 1;
            }
        } else if (iG2 > 0) {
            iArr3[1] = iArr[0];
            i = 1;
        } else {
            i = 0;
        }
        T20.n[] nVarArrK0 = k0(inputStream, strArr, iArr2, iArr3, "class");
        java.util.List listC = nVarArrK0[0].c();
        java.util.List listC2 = nVarArrK0[1].c();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            long[] jArr = this.d;
            if (i2 >= jArr.length) {
                return i;
            }
            if (cVarF.a(jArr[i2])) {
                this.k[i2].add(listC.get(i3));
                i3++;
            }
            if (cVarF2.a(this.d[i2])) {
                this.k[i2].add(listC2.get(i4));
                i4++;
            }
            i2++;
        }
    }

    public final void f0(java.io.InputStream inputStream, int i) throws S20.G, java.io.IOException {
        T20.c cVar;
        int[] iArr;
        int i2;
        int[] iArr2;
        java.io.InputStream inputStream2 = inputStream;
        S20.C0320c c0320c = S20.u.j;
        long[] jArrT = t("code_flags", inputStream, i, c0320c, this.a.h().z().e());
        int iK = 0;
        for (int[] iArr3 : b("code_attr_indexes", inputStream2, c0320c, a("code_attr_count", inputStream2, c0320c, T20.v.d(jArrT)))) {
            int i3 = 0;
            while (true) {
                if (i3 < iArr3.length) {
                    iK += this.C.e(iArr3[i3], 3).k();
                    i3++;
                }
            }
        }
        S20.C0320c c0320c2 = S20.u.j;
        int[] iArrA = a("code_attr_calls", inputStream2, c0320c2, iK);
        T20.c cVarF = this.C.f(T20.c.E, 3);
        int[] iArrA2 = a("code_LineNumberTable_N", inputStream2, c0320c2, T20.v.g(jArrT, cVarF));
        S20.C0320c c0320c3 = S20.u.b;
        int[][] iArrB = b("code_LineNumberTable_bci_P", inputStream2, c0320c3, iArrA2);
        int[][] iArrB2 = b("code_LineNumberTable_line", inputStream2, c0320c2, iArrA2);
        T20.c cVarF2 = this.C.f(T20.c.F, 3);
        T20.c cVarF3 = this.C.f(T20.c.G, 3);
        int[] iArrA3 = a("code_LocalVariableTable_N", inputStream2, c0320c2, T20.v.g(jArrT, cVarF2));
        int[][] iArrB3 = b("code_LocalVariableTable_bci_P", inputStream2, c0320c3, iArrA3);
        S20.C0320c c0320c4 = S20.u.c;
        int[][] iArrB4 = b("code_LocalVariableTable_span_O", inputStream2, c0320c4, iArrA3);
        U20.v[][] vVarArrR = r("code_LocalVariableTable_name_RU", inputStream2, c0320c2, iArrA3);
        U20.v[][] vVarArrO = o("code_LocalVariableTable_type_RS", inputStream2, c0320c2, iArrA3);
        int[][] iArrB5 = b("code_LocalVariableTable_slot", inputStream2, c0320c2, iArrA3);
        T20.c cVar2 = cVarF3;
        int[] iArrA4 = a("code_LocalVariableTypeTable_N", inputStream2, c0320c2, T20.v.g(jArrT, cVarF3));
        int[][] iArrB6 = b("code_LocalVariableTypeTable_bci_P", inputStream2, c0320c3, iArrA4);
        int[][] iArrB7 = b("code_LocalVariableTypeTable_span_O", inputStream2, c0320c4, iArrA4);
        U20.v[][] vVarArrR2 = r("code_LocalVariableTypeTable_name_RU", inputStream2, c0320c2, iArrA4);
        U20.v[][] vVarArrO2 = o("code_LocalVariableTypeTable_type_RS", inputStream2, c0320c2, iArrA4);
        int[][] iArrB8 = b("code_LocalVariableTypeTable_slot", inputStream2, c0320c2, iArrA4);
        int i4 = this.E.e() ? 62 : 31;
        int i5 = i4 + 1;
        T20.c[] cVarArr = new T20.c[i5];
        int[] iArr4 = new int[i5];
        java.util.List[] listArr = new java.util.List[i5];
        int i6 = 0;
        while (i6 < i4) {
            int i7 = i4;
            int[] iArr5 = iArrA3;
            T20.c cVarE = this.C.e(i6, 3);
            if (cVarE != null && !cVarE.j()) {
                cVarArr[i6] = cVarE;
                iArr4[i6] = T20.v.g(jArrT, cVarE);
            }
            i6++;
            i4 = i7;
            iArrA3 = iArr5;
        }
        int[] iArr6 = iArrA3;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i5) {
            if (iArr4[i8] > 0) {
                i2 = i5;
                T20.o oVarD = this.C.d(cVarArr[i8]);
                listArr[i8] = oVarD.H(inputStream2, iArr4[i8]);
                int iK2 = cVarArr[i8].k();
                if (iK2 > 0) {
                    int[] iArr7 = new int[iK2];
                    iArr2 = iArr4;
                    java.lang.System.arraycopy(iArrA, i9, iArr7, 0, iK2);
                    oVarD.R(iArr7);
                    i9 += iK2;
                }
                i8++;
                inputStream2 = inputStream;
                i5 = i2;
                iArr4 = iArr2;
            } else {
                i2 = i5;
            }
            iArr2 = iArr4;
            i8++;
            inputStream2 = inputStream;
            i5 = i2;
            iArr4 = iArr2;
        }
        int i10 = i5;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i14 < i) {
            if (cVarF.a(jArrT[i14])) {
                cVar = cVarF;
                iArr = iArrA2;
                U20.K k = new U20.K(iArrA2[i11], iArrB[i11], iArrB2[i11]);
                i11++;
                this.o[i14].add(k);
            } else {
                cVar = cVarF;
                iArr = iArrA2;
            }
            if (cVarF2.a(jArrT[i14])) {
                U20.L l = new U20.L(iArr6[i12], iArrB3[i12], iArrB4[i12], vVarArrR[i12], vVarArrO[i12], iArrB5[i12]);
                i12++;
                this.o[i14].add(l);
            }
            T20.c cVar3 = cVar2;
            if (cVar3.a(jArrT[i14])) {
                U20.M m = new U20.M(iArrA4[i13], iArrB6[i13], iArrB7[i13], vVarArrR2[i13], vVarArrO2[i13], iArrB8[i13]);
                i13++;
                this.o[i14].add(m);
            }
            int i15 = i10;
            int i16 = 0;
            while (i16 < i15) {
                T20.c cVar4 = cVarArr[i16];
                int i17 = i11;
                T20.c[] cVarArr2 = cVarArr;
                if (cVar4 != null && cVar4.a(jArrT[i14])) {
                    this.o[i14].add(listArr[i16].get(0));
                    listArr[i16].remove(0);
                }
                i16++;
                i11 = i17;
                cVarArr = cVarArr2;
            }
            i14++;
            cVar2 = cVar3;
            cVarF = cVar;
            i10 = i15;
            iArrA2 = iArr;
        }
    }

    public final void g0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        char c;
        char c2 = 2;
        int iH = T20.v.h(this.A, this.C.f(T20.c.y, 2));
        int[] iArrA = a("code_headers", inputStream, S20.u.d, iH);
        boolean zA = this.a.h().z().a();
        if (!zA) {
            this.L = new boolean[iH];
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < iH; i3++) {
            if (iArrA[i3] == 0) {
                i2++;
                if (!zA) {
                    this.L[i3] = true;
                }
            }
        }
        S20.C0320c c0320c = S20.u.j;
        int[] iArrA2 = a("code_max_stack", inputStream, c0320c, i2);
        int[] iArrA3 = a("code_max_na_locals", inputStream, c0320c, i2);
        int[] iArrA4 = a("code_handler_count", inputStream, c0320c, i2);
        this.r = new int[iH];
        this.q = new int[iH];
        this.p = new int[iH];
        int i4 = 0;
        int i5 = 0;
        while (i4 < iH) {
            int i6 = iArrA[i4] & 255;
            if (i6 < 0) {
                throw new java.lang.IllegalStateException("Shouldn't get here");
            }
            if (i6 == 0) {
                this.r[i4] = iArrA2[i5];
                this.q[i4] = iArrA3[i5];
                this.p[i4] = iArrA4[i5];
                i5++;
                c = c2;
            } else {
                if (i6 <= 144) {
                    int i7 = i6 - 1;
                    this.r[i4] = i7 % 12;
                    this.q[i4] = i7 / 12;
                    this.p[i4] = 0;
                } else if (i6 <= 208) {
                    int[] iArr = this.r;
                    int i8 = i6 + org.chromium.net.M.T4;
                    iArr[i4] = i8 % 8;
                    this.q[i4] = i8 / 8;
                    this.p[i4] = 1;
                } else {
                    if (i6 > 255) {
                        throw new java.lang.IllegalStateException("Shouldn't get here either");
                    }
                    int i9 = i6 - 209;
                    this.r[i4] = i9 % 7;
                    this.q[i4] = i9 / 7;
                    c = 2;
                    this.p[i4] = 2;
                }
                c = 2;
            }
            i4++;
            c2 = c;
        }
        this.H = b("code_handler_start_P", inputStream, S20.u.b, this.p);
        S20.C0320c c0320c2 = S20.u.c;
        this.I = b("code_handler_end_PO", inputStream, c0320c2, this.p);
        this.J = b("code_handler_catch_PO", inputStream, c0320c2, this.p);
        this.K = b("code_handler_class_RCN", inputStream, S20.u.j, this.p);
        if (!zA) {
            iH = i2;
        }
        this.o = new java.util.List[iH];
        while (true) {
            java.util.List[] listArr = this.o;
            if (i >= listArr.length) {
                f0(inputStream, iH);
                return;
            } else {
                listArr[i] = new java.util.ArrayList();
                i++;
            }
        }
    }

    public final void h0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int i;
        int[] iArr;
        T20.c cVar;
        T20.c cVar2;
        int[] iArr2 = this.c;
        S20.C0320c c0320c = S20.u.j;
        long[][] jArrV = v("field_flags", inputStream, iArr2, c0320c, this.E.f());
        this.v = jArrV;
        int[] iArrA = a("field_attr_calls", inputStream, c0320c, B(b("field_attr_indexes", inputStream, c0320c, a("field_attr_count", inputStream, c0320c, T20.v.e(jArrV))), this.v, 1));
        this.s = new java.util.ArrayList[this.F][];
        for (int i2 = 0; i2 < this.F; i2++) {
            this.s[i2] = new java.util.ArrayList[this.v[i2].length];
            for (int i3 = 0; i3 < this.v[i2].length; i3++) {
                this.s[i2][i3] = new java.util.ArrayList();
            }
        }
        T20.c cVarF = this.C.f(T20.c.z, 1);
        int iH = T20.v.h(this.v, cVarF);
        S20.C0320c c0320c2 = S20.u.j;
        int[] iArrA2 = a("field_ConstantValue_KQ", inputStream, c0320c2, iH);
        T20.c cVarF2 = this.C.f(T20.c.L, 1);
        int[] iArrA3 = a("field_Signature_RS", inputStream, c0320c2, T20.v.h(this.v, cVarF2));
        T20.c cVarF3 = this.C.f(T20.c.A, 1);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < this.F) {
            int i7 = 0;
            while (true) {
                long[] jArr = this.v[i4];
                if (i7 < jArr.length) {
                    long j = jArr[i7];
                    if (cVarF3.a(j)) {
                        this.s[i4][i7].add(new U20.F());
                    }
                    if (cVarF.a(j)) {
                        T20.c cVar3 = cVarF;
                        long j2 = iArrA2[i5];
                        java.lang.String str = this.t[i4][i7];
                        iArr = iArrA2;
                        cVar = cVarF3;
                        java.lang.String strSubstring = str.substring(str.indexOf(58) + 1);
                        if (strSubstring.equals("B") || strSubstring.equals("S") || strSubstring.equals("C") || strSubstring.equals("Z")) {
                            strSubstring = "I";
                        }
                        cVar2 = cVar3;
                        this.s[i4][i7].add(new U20.E(cVar2.h(j2, strSubstring, this.D.R())));
                        i5++;
                    } else {
                        iArr = iArrA2;
                        cVar = cVarF3;
                        cVar2 = cVarF;
                    }
                    if (cVarF2.a(j)) {
                        long j3 = iArrA3[i6];
                        java.lang.String str2 = this.t[i4][i7];
                        this.s[i4][i7].add(new U20.S((U20.v) cVarF2.h(j3, str2.substring(str2.indexOf(58) + 1), this.D.R())));
                        i6++;
                    }
                    i7++;
                    cVarF = cVar2;
                    iArrA2 = iArr;
                    cVarF3 = cVar;
                }
            }
            i4++;
            cVarF3 = cVarF3;
        }
        int iJ0 = j0(inputStream, iArrA);
        int i8 = this.E.f() ? 62 : 31;
        int i9 = i8 + 1;
        T20.c[] cVarArr = new T20.c[i9];
        int[] iArr3 = new int[i9];
        java.util.List[] listArr = new java.util.List[i9];
        for (int i10 = 0; i10 < i8; i10++) {
            T20.c cVarE = this.C.e(i10, 1);
            if (cVarE != null && !cVarE.j()) {
                cVarArr[i10] = cVarE;
                iArr3[i10] = T20.v.h(this.v, cVarE);
            }
        }
        for (int i11 = 0; i11 < i9; i11++) {
            if (iArr3[i11] > 0) {
                T20.o oVarD = this.C.d(cVarArr[i11]);
                listArr[i11] = oVarD.H(inputStream, iArr3[i11]);
                int iK = cVarArr[i11].k();
                if (iK > 0) {
                    int[] iArr4 = new int[iK];
                    java.lang.System.arraycopy(iArrA, iJ0, iArr4, 0, iK);
                    oVarD.R(iArr4);
                    iJ0 += iK;
                }
            }
        }
        for (int i12 = 0; i12 < this.F; i12++) {
            int i13 = 0;
            while (true) {
                long[] jArr2 = this.v[i12];
                if (i13 < jArr2.length) {
                    long j4 = jArr2[i13];
                    int i14 = 0;
                    for (int i15 = 0; i15 < i9; i15++) {
                        T20.c cVar4 = cVarArr[i15];
                        if (cVar4 != null && cVar4.a(j4)) {
                            if (cVarArr[i15].d() < 15) {
                                i = 0;
                                this.s[i12][i13].add(i14, listArr[i15].get(0));
                                i14++;
                            } else {
                                i = 0;
                                this.s[i12][i13].add(listArr[i15].get(0));
                            }
                            listArr[i15].remove(i);
                        }
                    }
                    i13++;
                }
            }
        }
    }

    public final void i0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int[][] iArrB = b("field_descr", inputStream, S20.u.f, this.c);
        this.u = iArrB;
        this.t = d(iArrB, this.D.T());
        h0(inputStream);
    }

    public final int j0(java.io.InputStream inputStream, int[] iArr) throws S20.G, java.io.IOException {
        int i;
        java.lang.String[] strArr = {"RVA", "RIA"};
        T20.c cVarF = this.C.f(T20.c.J, 1);
        T20.c cVarF2 = this.C.f(T20.c.H, 1);
        int iH = T20.v.h(this.v, cVarF);
        int iH2 = T20.v.h(this.v, cVarF2);
        int[] iArr2 = {iH, iH2};
        int[] iArr3 = {0, 0};
        if (iH > 0) {
            iArr3[0] = iArr[0];
            if (iH2 > 0) {
                iArr3[1] = iArr[1];
                i = 2;
            } else {
                i = 1;
            }
        } else if (iH2 > 0) {
            iArr3[1] = iArr[0];
            i = 1;
        } else {
            i = 0;
        }
        T20.n[] nVarArrK0 = k0(inputStream, strArr, iArr2, iArr3, "field");
        java.util.List listC = nVarArrK0[0].c();
        java.util.List listC2 = nVarArrK0[1].c();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.v.length; i4++) {
            int i5 = 0;
            while (true) {
                long[] jArr = this.v[i4];
                if (i5 < jArr.length) {
                    if (cVarF.a(jArr[i5])) {
                        this.s[i4][i5].add(listC.get(i2));
                        i2++;
                    }
                    if (cVarF2.a(this.v[i4][i5])) {
                        this.s[i4][i5].add(listC2.get(i3));
                        i3++;
                    }
                    i5++;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T20.n[] k0(java.io.InputStream inputStream, java.lang.String[] strArr, int[] iArr, int[] iArr2, java.lang.String str) throws S20.G, java.io.IOException {
        int i;
        T20.n nVar;
        T20.g gVar = this;
        java.io.InputStream inputStream2 = inputStream;
        java.lang.String[] strArr2 = strArr;
        T20.n[] nVarArr = new T20.n[strArr2.length];
        int i2 = 0;
        while (i2 < strArr2.length) {
            nVarArr[i2] = new T20.n(strArr2[i2], gVar.D);
            java.lang.String str2 = strArr2[i2];
            if (str2.indexOf(80) >= 0) {
                nVarArr[i2].d = gVar.a(str + "_" + str2 + "_param_NB", inputStream2, S20.u.d, iArr[i2]);
            }
            if (str2.equals("AD")) {
                i = iArr[i2];
            } else {
                S20.C0320c c0320c = S20.u.j;
                nVarArr[i2].e = gVar.a(str + "_" + str2 + "_anno_N", inputStream2, c0320c, iArr[i2]);
                nVarArr[i2].f = gVar.o(str + "_" + str2 + "_type_RS", inputStream2, c0320c, nVarArr[i2].e);
                nVarArr[i2].g = gVar.b(str + "_" + str2 + "_pair_N", inputStream2, c0320c, nVarArr[i2].e);
                int i3 = 0;
                i = 0;
                while (true) {
                    T20.n nVar2 = nVarArr[i2];
                    if (i3 < nVar2.g.length) {
                        int i4 = 0;
                        while (true) {
                            int[] iArr3 = nVarArr[i2].g[i3];
                            if (i4 < iArr3.length) {
                                i += iArr3[i4];
                                i4++;
                            }
                        }
                        i3++;
                    } else {
                        nVar2.h = gVar.q(str + "_" + str2 + "_name_RU", inputStream2, S20.u.j, i);
                    }
                }
            }
            nVarArr[i2].i = gVar.a(str + "_" + str2 + "_T", inputStream2, S20.u.d, i + iArr2[i2]);
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                T20.n nVar3 = nVarArr[i2];
                T20.n[] nVarArr2 = nVarArr;
                int[] iArr4 = nVar3.i;
                if (i5 < iArr4.length) {
                    char c = (char) iArr4[i5];
                    if (c == '@') {
                        i11++;
                    } else if (c == 'F') {
                        i8++;
                    } else if (c == 'S') {
                        i6++;
                    } else if (c == 'c') {
                        i10++;
                    } else if (c == 'e') {
                        i14++;
                    } else if (c == 's') {
                        i13++;
                    } else if (c != 'I') {
                        if (c == 'J') {
                            i9++;
                        } else if (c != 'Z') {
                            if (c != '[') {
                                switch (c) {
                                    case 'D':
                                        i7++;
                                        break;
                                }
                            } else {
                                i12++;
                            }
                        }
                    }
                    i5++;
                    nVarArr = nVarArr2;
                } else {
                    S20.C0320c c0320c2 = S20.u.j;
                    int i15 = i11;
                    gVar = this;
                    int i16 = i12;
                    nVar3.j = gVar.j(str + "_" + str2 + "_caseI_KI", inputStream, c0320c2, i6);
                    nVarArr2[i2].k = gVar.g(str + "_" + str2 + "_caseD_KD", inputStream, c0320c2, i7);
                    nVarArr2[i2].l = gVar.i(str + "_" + str2 + "_caseF_KF", inputStream, c0320c2, i8);
                    nVarArr2[i2].m = gVar.l(str + "_" + str2 + "_caseJ_KJ", inputStream, c0320c2, i9);
                    nVarArr2[i2].n = gVar.n(str + "_" + str2 + "_casec_RS", inputStream, c0320c2, i10);
                    int i17 = i14;
                    nVarArr2[i2].o = w(str + "_" + str2 + "_caseet_RS", inputStream, c0320c2, i17, gVar.D.c0());
                    nVarArr2[i2].p = w(str + "_" + str2 + "_caseec_RU", inputStream, c0320c2, i17, gVar.D.d0());
                    nVarArr2[i2].q = gVar.q(str + "_" + str2 + "_cases_RU", inputStream, c0320c2, i13);
                    nVarArr2[i2].r = gVar.a(str + "_" + str2 + "_casearray_N", inputStream, c0320c2, i16);
                    nVarArr2[i2].s = gVar.q(str + "_" + str2 + "_nesttype_RS", inputStream, c0320c2, i15);
                    nVarArr2[i2].t = gVar.a(str + "_" + str2 + "_nestpair_N", inputStream, c0320c2, i15);
                    int i18 = 0;
                    int i19 = 0;
                    while (true) {
                        nVar = nVarArr2[i2];
                        int[] iArr5 = nVar.t;
                        if (i18 < iArr5.length) {
                            i19 += iArr5[i18];
                            i18++;
                        }
                    }
                    nVar.u = gVar.q(str + "_" + str2 + "_nestname_RU", inputStream, S20.u.j, i19);
                    i2++;
                    strArr2 = strArr;
                    inputStream2 = inputStream;
                    nVarArr = nVarArr2;
                }
            }
        }
        return nVarArr;
    }

    public final void l0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int i;
        T20.c cVar;
        int[] iArr;
        int[] iArr2 = this.g;
        S20.C0320c c0320c = S20.u.j;
        long[][] jArrV = v("method_flags", inputStream, iArr2, c0320c, this.E.j());
        this.A = jArrV;
        this.G = a("method_attr_calls", inputStream, c0320c, B(b("method_attr_indexes", inputStream, c0320c, a("method_attr_count", inputStream, c0320c, T20.v.e(jArrV))), this.A, 2));
        this.x = new java.util.ArrayList[this.F][];
        for (int i2 = 0; i2 < this.F; i2++) {
            this.x[i2] = new java.util.ArrayList[this.A[i2].length];
            for (int i3 = 0; i3 < this.A[i2].length; i3++) {
                this.x[i2][i3] = new java.util.ArrayList();
            }
        }
        T20.c cVarF = this.C.f(T20.c.C, 2);
        int iH = T20.v.h(this.A, cVarF);
        S20.C0320c c0320c2 = S20.u.j;
        int[] iArrA = a("method_Exceptions_n", inputStream, c0320c2, iH);
        int[][] iArrB = b("method_Exceptions_RC", inputStream, c0320c2, iArrA);
        T20.c cVarF2 = this.C.f(T20.c.L, 2);
        int[] iArrA2 = a("method_signature_RS", inputStream, c0320c2, T20.v.h(this.A, cVarF2));
        T20.c cVarF3 = this.C.f(T20.c.A, 2);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.x.length; i6++) {
            int i7 = 0;
            while (i7 < this.x[i6].length) {
                long j = this.A[i6][i7];
                if (cVarF.a(j)) {
                    int i8 = iArrA[i4];
                    int[] iArr3 = iArrB[i4];
                    U20.C0363f[] c0363fArr = new U20.C0363f[i8];
                    cVar = cVarF;
                    int i9 = 0;
                    while (i9 < i8) {
                        c0363fArr[i9] = this.D.B(iArr3[i9]);
                        i9++;
                        i8 = i8;
                        iArrA = iArrA;
                    }
                    iArr = iArrA;
                    this.x[i6][i7].add(new U20.I(c0363fArr));
                    i4++;
                } else {
                    cVar = cVarF;
                    iArr = iArrA;
                }
                if (cVarF2.a(j)) {
                    long j2 = iArrA2[i5];
                    java.lang.String str = this.y[i6][i7];
                    java.lang.String strSubstring = str.substring(str.indexOf(58) + 1);
                    if (strSubstring.equals("B") || strSubstring.equals("H")) {
                        strSubstring = "I";
                    }
                    this.x[i6][i7].add(new U20.S((U20.v) cVarF2.h(j2, strSubstring, this.D.R())));
                    i5++;
                }
                if (cVarF3.a(j)) {
                    this.x[i6][i7].add(new U20.F());
                }
                i7++;
                cVarF = cVar;
                iArrA = iArr;
            }
        }
        int iN0 = n0(inputStream, this.G);
        int i10 = this.E.j() ? 62 : 31;
        int i11 = i10 + 1;
        T20.c[] cVarArr = new T20.c[i11];
        int[] iArr4 = new int[i11];
        java.util.List[] listArr = new java.util.List[i11];
        for (int i12 = 0; i12 < i10; i12++) {
            T20.c cVarE = this.C.e(i12, 2);
            if (cVarE != null && !cVarE.j()) {
                cVarArr[i12] = cVarE;
                iArr4[i12] = T20.v.h(this.A, cVarE);
            }
        }
        for (int i13 = 0; i13 < i11; i13++) {
            if (iArr4[i13] > 0) {
                T20.o oVarD = this.C.d(cVarArr[i13]);
                listArr[i13] = oVarD.H(inputStream, iArr4[i13]);
                int iK = cVarArr[i13].k();
                if (iK > 0) {
                    int[] iArr5 = new int[iK];
                    java.lang.System.arraycopy(this.G, iN0, iArr5, 0, iK);
                    oVarD.R(iArr5);
                    iN0 += iK;
                }
            }
        }
        for (int i14 = 0; i14 < this.x.length; i14++) {
            for (int i15 = 0; i15 < this.x[i14].length; i15++) {
                long j3 = this.A[i14][i15];
                int i16 = 0;
                for (int i17 = 0; i17 < i11; i17++) {
                    T20.c cVar2 = cVarArr[i17];
                    if (cVar2 != null && cVar2.a(j3)) {
                        if (cVarArr[i17].d() < 15) {
                            i = 0;
                            this.x[i14][i15].add(i16, listArr[i17].get(0));
                            i16++;
                        } else {
                            i = 0;
                            this.x[i14][i15].add(listArr[i17].get(0));
                        }
                        listArr[i17].remove(i);
                    }
                }
            }
        }
    }

    public final void m0(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int[][] iArrB = b("method_descr", inputStream, S20.u.g, this.g);
        this.z = iArrB;
        this.y = d(iArrB, this.D.T());
        l0(inputStream);
    }

    public final int n0(java.io.InputStream inputStream, int[] iArr) throws S20.G, java.io.IOException {
        java.lang.String[] strArr = {"RVA", "RIA", "RVPA", "RIPA", "AD"};
        int[] iArr2 = new int[5];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        iArr2[4] = 0;
        T20.c[] cVarArr = {this.C.f(T20.c.J, 2), this.C.f(T20.c.H, 2), this.C.f(T20.c.K, 2), this.C.f(T20.c.I, 2), this.C.f(T20.c.w, 2)};
        for (int i = 0; i < 5; i++) {
            iArr2[i] = T20.v.h(this.A, cVarArr[i]);
        }
        int[] iArr3 = new int[5];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 5; i4++) {
            if (iArr2[i4] > 0) {
                i2++;
                iArr3[i4] = iArr[i3];
                i3++;
            } else {
                iArr3[i4] = 0;
            }
        }
        T20.n[] nVarArrK0 = k0(inputStream, strArr, iArr2, iArr3, "method");
        java.util.List[] listArr = new java.util.List[5];
        int[] iArr4 = new int[5];
        for (int i5 = 0; i5 < nVarArrK0.length; i5++) {
            listArr[i5] = nVarArrK0[i5].c();
            iArr4[i5] = 0;
        }
        for (int i6 = 0; i6 < this.A.length; i6++) {
            for (int i7 = 0; i7 < this.A[i6].length; i7++) {
                for (int i8 = 0; i8 < 5; i8++) {
                    if (cVarArr[i8].a(this.A[i6][i7])) {
                        java.util.ArrayList arrayList = this.x[i6][i7];
                        java.util.List list = listArr[i8];
                        int i9 = iArr4[i8];
                        iArr4[i8] = i9 + 1;
                        arrayList.add(list.get(i9));
                    }
                }
            }
        }
        return i2;
    }

    @Override // T20.e
    public void y(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int i = this.b.i();
        S20.C0320c c0320c = S20.u.f;
        int[] iArrA = a("class_this", inputStream, c0320c, i);
        this.j = iArrA;
        this.i = c(iArrA, this.D.S());
        this.h = a("class_super", inputStream, c0320c, i);
        this.f = b("class_interface", inputStream, c0320c, a("class_interface_count", inputStream, c0320c, i));
        this.c = a("class_field_count", inputStream, c0320c, i);
        this.g = a("class_method_count", inputStream, c0320c, i);
        i0(inputStream);
        m0(inputStream);
        d0(inputStream);
        g0(inputStream);
    }

    @Override // T20.e
    public void z() {
    }
}
