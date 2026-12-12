package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends T20.e {
    public int[][] A;
    public java.util.List B;
    public byte[][][] c;
    public int[] d;
    public int[] e;
    public int[] f;
    public int[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public int[] k;
    public int[] l;
    public int[] m;
    public int[] n;
    public int[] o;
    public int[] p;
    public int[] q;
    public int[] r;
    public int[] s;
    public int[] t;
    public int[] u;
    public int[] v;
    public int[] w;
    public int[] x;
    public int[] y;
    public int[] z;

    public f(T20.q qVar) {
        super(qVar);
    }

    public final boolean B(int i) {
        return i >= 21 && i <= 25;
    }

    public final boolean C(int i) {
        return i >= 54 && i <= 58;
    }

    public int[] D() {
        return this.f;
    }

    public int[] E() {
        return this.d;
    }

    public int[] F() {
        return this.e;
    }

    public int[] G() {
        return this.o;
    }

    public int[] H() {
        return this.m;
    }

    public int[] I() {
        return this.p;
    }

    public int[] J() {
        return this.k;
    }

    public int[] K() {
        return this.r;
    }

    public int[] L() {
        return this.w;
    }

    public int[] M() {
        return this.j;
    }

    public int[] N() {
        return this.i;
    }

    public int[] O() {
        return this.g;
    }

    public int[] P() {
        return this.l;
    }

    public int[] Q() {
        return this.q;
    }

    public int[] R() {
        return this.h;
    }

    public int[] S() {
        return this.n;
    }

    public int[] T() {
        return this.t;
    }

    public int[] U() {
        return this.v;
    }

    public int[] V() {
        return this.s;
    }

    public int[] W() {
        return this.u;
    }

    public byte[][][] X() {
        return this.c;
    }

    public final boolean Y(int i) {
        return (i >= 153 && i <= 166) || i == 198 || i == 199;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x00fc. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x00ff. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x0102. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011e A[PHI: r10
  0x011e: PHI (r10v16 int) = (r10v12 int), (r10v15 int), (r10v12 int), (r10v12 int) binds: [B:35:0x00ff, B:61:0x014c, B:38:0x0108, B:45:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015e  */
    @Override // T20.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        T20.c cVar;
        long[][] jArr;
        T20.c cVar2;
        int i;
        int i2;
        T20.d dVarB = this.a.c().B();
        int i3 = this.b.i();
        long[][] jArrA0 = this.a.d().a0();
        T20.c cVarF = dVarB.f(T20.c.h, 2);
        T20.c cVarF2 = dVarB.f(T20.c.m, 2);
        this.c = new byte[i3][][];
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.B = new java.util.ArrayList();
        int i4 = 0;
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
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        while (i5 < i3) {
            int length = jArrA0[i5].length;
            int i26 = i3;
            this.c[i5] = new byte[length][];
            i10 = i10;
            int i27 = 0;
            while (i27 < length) {
                int i28 = i6;
                int i29 = i7;
                long j = jArrA0[i5][i27];
                if (cVarF.a(j) || cVarF2.a(j)) {
                    cVar = cVarF2;
                    jArr = jArrA0;
                    cVar2 = cVarF;
                    i = length;
                    i6 = i28;
                    i7 = i29;
                } else {
                    java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                    while (true) {
                        byte b = (byte) (inputStream.read() & 255);
                        cVar = cVarF2;
                        if (b != -1) {
                            byteArrayOutputStream.write(b);
                            cVarF2 = cVar;
                        } else {
                            this.c[i5][i27] = byteArrayOutputStream.toByteArray();
                            byte[] bArr = this.c[i5][i27];
                            int length2 = bArr.length;
                            int length3 = bArr.length;
                            int[] iArr = new int[length3];
                            int i31 = 0;
                            while (i31 < length3) {
                                iArr[i31] = this.c[i5][i27][i31] & v60.C1740a.b;
                                i31++;
                                length3 = length3;
                            }
                            jArr = jArrA0;
                            i6 = i28;
                            i7 = i29;
                            int i32 = 0;
                            while (true) {
                                byte[] bArr2 = this.c[i5][i27];
                                cVar2 = cVarF;
                                if (i32 < bArr2.length) {
                                    int i33 = bArr2[i32] & v60.C1740a.b;
                                    int i34 = length;
                                    if (i33 == 132) {
                                        i9++;
                                        i7++;
                                    } else if (i33 == 192 || i33 == 193) {
                                        i15++;
                                    } else if (i33 != 196) {
                                        if (i33 == 197) {
                                            i7++;
                                        } else if (i33 == 253) {
                                            i25++;
                                        } else if (i33 != 254) {
                                            switch (i33) {
                                                case 16:
                                                    i7++;
                                                    break;
                                                case 17:
                                                    i8++;
                                                    break;
                                                case 18:
                                                case 19:
                                                    i14++;
                                                    break;
                                                case 20:
                                                    i12++;
                                                    break;
                                                default:
                                                    switch (i33) {
                                                        case 167:
                                                        case 168:
                                                            i10++;
                                                            break;
                                                        case 169:
                                                            i9++;
                                                            break;
                                                        case S20.C0323f.O /* 170 */:
                                                            arrayList.add(java.lang.Boolean.TRUE);
                                                            i6++;
                                                            i10++;
                                                            break;
                                                        case S20.C0323f.Q /* 171 */:
                                                            arrayList.add(java.lang.Boolean.FALSE);
                                                            i6++;
                                                            i10++;
                                                            break;
                                                        default:
                                                            switch (i33) {
                                                                case 178:
                                                                case 179:
                                                                case 180:
                                                                case 181:
                                                                    i16++;
                                                                    break;
                                                                case 182:
                                                                case 183:
                                                                case 184:
                                                                    i17++;
                                                                    break;
                                                                case S20.C0323f.N /* 185 */:
                                                                    i18++;
                                                                    break;
                                                                default:
                                                                    switch (i33) {
                                                                        case 187:
                                                                        case 189:
                                                                            break;
                                                                        case 188:
                                                                            break;
                                                                        default:
                                                                            switch (i33) {
                                                                                case 200:
                                                                                case P30.A.e /* 201 */:
                                                                                    break;
                                                                                case P30.A.f /* 202 */:
                                                                                case 203:
                                                                                case P30.A.h /* 204 */:
                                                                                case P30.A.i /* 205 */:
                                                                                case 209:
                                                                                case 210:
                                                                                case 211:
                                                                                case 212:
                                                                                    i19++;
                                                                                    break;
                                                                                case P30.A.j /* 206 */:
                                                                                case P30.A.k /* 207 */:
                                                                                case 208:
                                                                                case 213:
                                                                                case 214:
                                                                                case 215:
                                                                                    i21++;
                                                                                    break;
                                                                                case 216:
                                                                                case 217:
                                                                                case F20.a.i /* 218 */:
                                                                                case 219:
                                                                                case 223:
                                                                                case 224:
                                                                                case 225:
                                                                                case 226:
                                                                                    i20++;
                                                                                    break;
                                                                                case 220:
                                                                                case 221:
                                                                                case 222:
                                                                                case 227:
                                                                                case 228:
                                                                                case 229:
                                                                                    i22++;
                                                                                    break;
                                                                                case 230:
                                                                                case 231:
                                                                                case 232:
                                                                                    i23++;
                                                                                    break;
                                                                                case 233:
                                                                                case 236:
                                                                                    break;
                                                                                case v20.C1643b.j /* 234 */:
                                                                                case 237:
                                                                                    i11++;
                                                                                    break;
                                                                                case 235:
                                                                                case 238:
                                                                                    i4++;
                                                                                    break;
                                                                                case 239:
                                                                                    i13++;
                                                                                    break;
                                                                                default:
                                                                                    if (!B(i33) && !C(i33)) {
                                                                                        if (Y(i33)) {
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                        } else {
                                            i24++;
                                        }
                                        i15++;
                                    } else {
                                        int i35 = i32 + 1;
                                        int i36 = bArr2[i35] & v60.C1740a.b;
                                        this.B.add(java.lang.Integer.valueOf(i36));
                                        if (i36 == 132) {
                                            i9++;
                                            i8++;
                                            i2 = i35;
                                        } else if (B(i36) || C(i36) || i36 == 169) {
                                            i2 = i35;
                                            i9++;
                                        } else {
                                            T20.q qVar = this.a;
                                            java.lang.StringBuilder sb = new java.lang.StringBuilder();
                                            i2 = i35;
                                            sb.append("Found unhandled ");
                                            sb.append(U20.C0362e.h(i36));
                                            qVar.i(2, sb.toString());
                                        }
                                        i32 = i2;
                                    }
                                    i32++;
                                    cVarF = cVar2;
                                    length = i34;
                                } else {
                                    i = length;
                                }
                            }
                        }
                    }
                }
                i27++;
                cVarF2 = cVar;
                jArrA0 = jArr;
                cVarF = cVar2;
                length = i;
            }
            i5++;
            i3 = i26;
            jArrA0 = jArrA0;
        }
        int i37 = i10;
        this.d = a("bc_case_count", inputStream, S20.u.j, i6);
        int i38 = 0;
        for (int i39 = 0; i39 < this.d.length; i39++) {
            i38 = ((java.lang.Boolean) arrayList.get(i39)).booleanValue() ? i38 + 1 : i38 + this.d[i39];
        }
        this.e = a("bc_case_value", inputStream, S20.u.f, i38);
        int i41 = i37;
        for (int i42 = 0; i42 < i6; i42++) {
            i41 += this.d[i42];
        }
        S20.C0320c c0320c = S20.u.d;
        this.f = a("bc_byte", inputStream, c0320c, i7);
        S20.C0320c c0320c2 = S20.u.f;
        this.h = a("bc_short", inputStream, c0320c2, i8);
        S20.C0320c c0320c3 = S20.u.j;
        this.g = a("bc_local", inputStream, c0320c3, i9);
        this.i = a("bc_label", inputStream, S20.u.c, i41);
        this.j = a("bc_intref", inputStream, c0320c2, i11);
        this.k = a("bc_floatref", inputStream, c0320c2, i4);
        this.l = a("bc_longref", inputStream, c0320c2, i12);
        this.m = a("bc_doubleref", inputStream, c0320c2, i13);
        this.n = a("bc_stringref", inputStream, c0320c2, i14);
        this.o = a("bc_classref", inputStream, c0320c3, i15);
        this.p = a("bc_fieldref", inputStream, c0320c2, i16);
        this.q = a("bc_methodref", inputStream, c0320c3, i17);
        this.r = a("bc_imethodref", inputStream, c0320c2, i18);
        this.s = a("bc_thisfield", inputStream, c0320c3, i19);
        this.t = a("bc_superfield", inputStream, c0320c3, i20);
        this.u = a("bc_thismethod", inputStream, c0320c3, i21);
        this.v = a("bc_supermethod", inputStream, c0320c3, i22);
        this.w = a("bc_initref", inputStream, c0320c3, i23);
        int i43 = i25;
        this.x = a("bc_escref", inputStream, c0320c3, i43);
        this.y = a("bc_escrefsize", inputStream, c0320c3, i43);
        int[] iArrA = a("bc_escsize", inputStream, c0320c3, i24);
        this.z = iArrA;
        this.A = b("bc_escbyte", inputStream, c0320c, iArrA);
    }

    @Override // T20.e
    public void z() throws S20.G {
        int[] iArr;
        int[] iArr2;
        java.lang.String[][] strArr;
        T20.c cVar;
        T20.c cVar2;
        java.util.ArrayList arrayList;
        java.util.List list;
        java.util.List list2;
        int i = this.b.i();
        long[][] jArrA0 = this.a.d().a0();
        int[] iArrR = this.a.d().R();
        int[] iArrS = this.a.d().S();
        java.util.ArrayList[][] arrayListArrX = this.a.d().X();
        java.lang.String[][] strArrY = this.a.d().Y();
        T20.d dVarB = this.a.c().B();
        T20.c cVarF = dVarB.f(T20.c.h, 2);
        T20.c cVarF2 = dVarB.f(T20.c.m, 2);
        T20.c cVarF3 = dVarB.f(T20.c.q, 2);
        int size = this.B.size();
        int[] iArr3 = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr3[i2] = ((java.lang.Integer) this.B.get(i2)).intValue();
        }
        U20.O o = new U20.O(this.d, this.e, this.f, this.h, this.g, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, iArr3);
        o.B(this.a);
        java.util.ArrayList arrayListB0 = this.a.d().b0();
        int[] iArrN = this.a.d().N();
        int[][] iArrP = this.a.d().P();
        int[][] iArrO = this.a.d().O();
        int[][] iArrL = this.a.d().L();
        int[][] iArrM = this.a.d().M();
        java.util.ArrayList arrayList2 = arrayListB0;
        boolean zA = this.a.h().z().a();
        boolean[] zArrQ = this.a.d().Q();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i) {
            int i6 = i;
            int length = jArrA0[i3].length;
            int[][] iArr4 = iArrO;
            int[][] iArr5 = iArrL;
            int i7 = i4;
            int i8 = i5;
            int i9 = 0;
            while (i9 < length) {
                int i10 = length;
                long[][] jArr = jArrA0;
                long j = jArrA0[i3][i9];
                if (cVarF.a(j) || cVarF2.a(j)) {
                    iArr = iArrR;
                    iArr2 = iArrS;
                    strArr = strArrY;
                    cVar = cVarF3;
                    cVar2 = cVarF;
                    arrayList = arrayList2;
                    i8 = i8;
                } else {
                    int i11 = iArrS[i7];
                    int i12 = iArrR[i7];
                    if (!cVarF3.a(j)) {
                        i12++;
                    }
                    int iF = i12 + T20.v.f(strArrY[i3][i9]);
                    java.lang.String[] strArrS = this.a.f().S();
                    o.z(strArrS[this.a.d().I()[i3]]);
                    o.C(strArrS[this.a.d().H()[i3]]);
                    java.util.ArrayList arrayList3 = new java.util.ArrayList();
                    iArr = iArrR;
                    if (iArrN != null) {
                        int i13 = 0;
                        while (i13 < iArrN[i7]) {
                            int i14 = iArrM[i7][i13] - 1;
                            int[] iArr6 = iArrS;
                            arrayList3.add(new U20.H(iArrP[i7][i13], iArr4[i7][i13], iArr5[i7][i13], i14 != -1 ? this.a.f().B(i14) : null));
                            i13++;
                            iArrS = iArr6;
                            strArrY = strArrY;
                            cVarF3 = cVarF3;
                            cVarF = cVarF;
                        }
                    }
                    iArr2 = iArrS;
                    strArr = strArrY;
                    cVar = cVarF3;
                    cVar2 = cVarF;
                    U20.C c = new U20.C(i11, iF, this.c[i3][i9], this.a, o, arrayList3);
                    java.util.ArrayList arrayList4 = arrayListArrX[i3][i9];
                    int i15 = 0;
                    for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                        U20.AbstractC0360c abstractC0360c = (U20.AbstractC0360c) arrayList4.get(i16);
                        if (!(abstractC0360c instanceof U20.N) || ((U20.N) abstractC0360c).s() >= 15) {
                            break;
                        }
                        i15++;
                    }
                    arrayList4.add(i15, c);
                    c.m(c.g);
                    if (zA) {
                        arrayList = arrayList2;
                        list2 = (java.util.List) arrayList.get(i7);
                    } else {
                        arrayList = arrayList2;
                        if (zArrQ[i7]) {
                            int i17 = i8;
                            list = (java.util.List) arrayList.get(i17);
                            i8 = i17 + 1;
                        } else {
                            list = java.util.Collections.EMPTY_LIST;
                        }
                        list2 = list;
                    }
                    for (int i18 = 0; i18 < list2.size(); i18++) {
                        U20.AbstractC0360c abstractC0360c2 = (U20.AbstractC0360c) list2.get(i18);
                        c.n(abstractC0360c2);
                        if (abstractC0360c2.i()) {
                            ((U20.AbstractC0361d) abstractC0360c2).m(c.g);
                        }
                    }
                    i7++;
                }
                i9++;
                arrayList2 = arrayList;
                jArrA0 = jArr;
                length = i10;
                iArrR = iArr;
                iArrS = iArr2;
                strArrY = strArr;
                cVarF3 = cVar;
                cVarF = cVar2;
            }
            i3++;
            i5 = i8;
            i4 = i7;
            i = i6;
            iArrL = iArr5;
            iArrO = iArr4;
            iArrR = iArrR;
        }
    }
}
