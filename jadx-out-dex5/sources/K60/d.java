package k60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends F50.e {
    public final byte[] n;
    public final int o;
    public int p;
    public k60.d.a q;
    public java.util.List<k60.f> r;
    public k60.C1088a s;
    public k60.C1088a t;
    public static final byte[] u = e60.C0805v.d("old mode ");
    public static final byte[] v = e60.C0805v.d("new mode ");
    public static final byte[] w = e60.C0805v.d("deleted file mode ");
    public static final byte[] x = e60.C0805v.d("new file mode ");
    public static final byte[] y = e60.C0805v.d("copy from ");
    public static final byte[] z = e60.C0805v.d("copy to ");
    public static final byte[] A = e60.C0805v.d("rename old ");
    public static final byte[] B = e60.C0805v.d("rename new ");
    public static final byte[] C = e60.C0805v.d("rename from ");
    public static final byte[] D = e60.C0805v.d("rename to ");
    public static final byte[] E = e60.C0805v.d("similarity index ");
    public static final byte[] F = e60.C0805v.d("dissimilarity index ");
    public static final byte[] G = e60.C0805v.d("index ");
    public static final byte[] H = e60.C0805v.d("--- ");
    public static final byte[] I = e60.C0805v.d("+++ ");

    public enum a {
        UNIFIED,
        BINARY,
        GIT_BINARY;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static k60.d.a[] valuesCustom() {
            k60.d.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            k60.d.a[] aVarArr = new k60.d.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public d(byte[] bArr, F50.h hVar, k60.d.a aVar) {
        this(bArr, 0);
        this.p = bArr.length;
        R(Q(k60.g.c.length, bArr.length), bArr.length);
        this.q = aVar;
        x(new k60.f(this, hVar));
    }

    public static int M(byte[] bArr, int i, int i2) {
        int i3 = i;
        while (i3 < i2 && bArr[i3] == 64) {
            i3++;
        }
        if (i3 - i >= 2 && i3 != i2) {
            int i4 = i3 + 1;
            if (bArr[i3] == 32 && i4 != i2 && bArr[i4] == 45) {
                return (i3 - 1) - i;
            }
        }
        return 0;
    }

    public static java.lang.String O(java.lang.String str) {
        int iIndexOf = str.indexOf(47);
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    public static boolean Z(java.nio.charset.Charset[] charsetArr) {
        if (charsetArr == null) {
            return true;
        }
        for (int i = 1; i < charsetArr.length; i++) {
            if (charsetArr[i] != charsetArr[0]) {
                return false;
            }
        }
        return true;
    }

    public byte[] A() {
        return this.n;
    }

    public int B() {
        return this.p;
    }

    public k60.C1088a C() {
        return this.s;
    }

    public java.util.List<? extends k60.f> D() {
        java.util.List<k60.f> list = this.r;
        return list == null ? java.util.Collections.emptyList() : list;
    }

    public int E() {
        return 1;
    }

    public k60.d.a F() {
        return this.q;
    }

    public k60.C1088a G() {
        return this.t;
    }

    public java.lang.String H() {
        return I(null, null);
    }

    public java.lang.String I(java.nio.charset.Charset charset, java.nio.charset.Charset charset2) {
        return J(new java.nio.charset.Charset[]{charset, charset2});
    }

    public java.lang.String J(java.nio.charset.Charset[] charsetArr) {
        if (D().isEmpty()) {
            return v60.O.n(this.n, this.o, this.p);
        }
        if (charsetArr != null && charsetArr.length != E() + 1) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().q4, java.lang.Integer.valueOf(E() + 1)));
        }
        if (Z(charsetArr)) {
            java.nio.charset.Charset charset = charsetArr != null ? charsetArr[0] : null;
            if (charset == null) {
                charset = java.nio.charset.StandardCharsets.UTF_8;
            }
            try {
                return v60.O.j(charset, this.n, this.o, this.p);
            } catch (java.nio.charset.CharacterCodingException unused) {
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.p - this.o);
        int iK = D().get(0).k();
        int i = this.o;
        while (i < iK) {
            int iMin = java.lang.Math.min(iK, v60.O.x(this.n, i));
            sb.append(v60.O.n(this.n, i, iMin));
            i = iMin;
        }
        java.lang.String[] strArrZ = z(charsetArr);
        int[] iArr = new int[strArrZ.length];
        java.util.Iterator<? extends k60.f> it = D().iterator();
        while (it.hasNext()) {
            it.next().b(sb, strArrZ, iArr);
        }
        return sb.toString();
    }

    public int K() {
        return this.o;
    }

    public boolean L() {
        return (this.f == F50.e.a.MODIFY && this.e == this.d) ? false : true;
    }

    public k60.f N(int i) {
        return new k60.f(this, i);
    }

    public e60.AbstractC0773A P(int i, int i2) {
        int i3 = 0;
        while (i < i2 - 1) {
            i3 = (i3 << 3) + (this.n[i] - 48);
            i++;
        }
        return e60.AbstractC0773A.e(i3);
    }

    public int Q(int i, int i2) {
        int iY;
        int iX = v60.O.x(this.n, i);
        if (iX >= i2) {
            return -1;
        }
        int iY2 = v60.O.y(this.n, i, '/');
        if (iY2 >= iX) {
            return iX;
        }
        int iY3 = i;
        while (iY3 < iX) {
            iY3 = v60.O.y(this.n, iY3, ' ');
            if (iY3 >= iX || (iY = v60.O.y(this.n, iY3, '/')) >= iX) {
                return iX;
            }
            int i3 = iY3 - 1;
            if (y(iY2, i3, iY, iX - 1)) {
                byte[] bArr = this.n;
                if (bArr[i] != 34) {
                    this.a = v60.O.g(java.nio.charset.StandardCharsets.UTF_8, bArr, iY2, i3);
                } else {
                    if (bArr[iY3 - 2] != 34) {
                        return iX;
                    }
                    java.lang.String strB = v60.L.a.b(bArr, i, i3);
                    this.a = strB;
                    this.a = O(strB);
                }
                this.b = this.a;
                return iX;
            }
        }
        return iX;
    }

    public int R(int i, int i2) {
        while (i < i2) {
            int iX = v60.O.x(this.n, i);
            if (M(this.n, i, iX) >= 1) {
                break;
            }
            if (v60.O.v(this.n, i, H) < 0) {
                if (v60.O.v(this.n, i, I) < 0) {
                    byte[] bArr = this.n;
                    byte[] bArr2 = u;
                    if (v60.O.v(bArr, i, bArr2) < 0) {
                        byte[] bArr3 = this.n;
                        byte[] bArr4 = v;
                        if (v60.O.v(bArr3, i, bArr4) < 0) {
                            byte[] bArr5 = this.n;
                            byte[] bArr6 = w;
                            if (v60.O.v(bArr5, i, bArr6) < 0) {
                                if (v60.O.v(this.n, i, x) < 0) {
                                    byte[] bArr7 = this.n;
                                    byte[] bArr8 = y;
                                    if (v60.O.v(bArr7, i, bArr8) < 0) {
                                        byte[] bArr9 = this.n;
                                        byte[] bArr10 = z;
                                        if (v60.O.v(bArr9, i, bArr10) < 0) {
                                            byte[] bArr11 = this.n;
                                            byte[] bArr12 = A;
                                            if (v60.O.v(bArr11, i, bArr12) < 0) {
                                                byte[] bArr13 = this.n;
                                                byte[] bArr14 = B;
                                                if (v60.O.v(bArr13, i, bArr14) < 0) {
                                                    byte[] bArr15 = this.n;
                                                    byte[] bArr16 = C;
                                                    if (v60.O.v(bArr15, i, bArr16) < 0) {
                                                        byte[] bArr17 = this.n;
                                                        byte[] bArr18 = D;
                                                        if (v60.O.v(bArr17, i, bArr18) < 0) {
                                                            byte[] bArr19 = this.n;
                                                            byte[] bArr20 = E;
                                                            if (v60.O.v(bArr19, i, bArr20) < 0) {
                                                                byte[] bArr21 = this.n;
                                                                byte[] bArr22 = F;
                                                                if (v60.O.v(bArr21, i, bArr22) < 0) {
                                                                    byte[] bArr23 = this.n;
                                                                    byte[] bArr24 = G;
                                                                    if (v60.O.v(bArr23, i, bArr24) < 0) {
                                                                        break;
                                                                    }
                                                                    S(i + bArr24.length, iX);
                                                                } else {
                                                                    this.g = v60.O.z(this.n, i + bArr22.length, null);
                                                                }
                                                            } else {
                                                                this.g = v60.O.z(this.n, i + bArr20.length, null);
                                                            }
                                                        } else {
                                                            this.b = T(this.b, i + bArr18.length, iX);
                                                            this.f = F50.e.a.RENAME;
                                                        }
                                                    } else {
                                                        this.a = T(this.a, i + bArr16.length, iX);
                                                        this.f = F50.e.a.RENAME;
                                                    }
                                                } else {
                                                    this.b = T(this.b, i + bArr14.length, iX);
                                                    this.f = F50.e.a.RENAME;
                                                }
                                            } else {
                                                this.a = T(this.a, i + bArr12.length, iX);
                                                this.f = F50.e.a.RENAME;
                                            }
                                        } else {
                                            this.b = T(this.b, i + bArr10.length, iX);
                                            this.f = F50.e.a.COPY;
                                        }
                                    } else {
                                        this.a = T(this.a, i + bArr8.length, iX);
                                        this.f = F50.e.a.COPY;
                                    }
                                } else {
                                    U(i, iX);
                                }
                            } else {
                                this.d = P(i + bArr6.length, iX);
                                this.e = e60.AbstractC0773A.o;
                                this.f = F50.e.a.DELETE;
                            }
                        } else {
                            this.e = P(i + bArr4.length, iX);
                        }
                    } else {
                        this.d = P(i + bArr2.length, iX);
                    }
                } else {
                    V(i, iX);
                }
            } else {
                W(i, iX);
            }
            i = iX;
        }
        return i;
    }

    public void S(int i, int i2) {
        int iY = v60.O.y(this.n, i, '.');
        int iY2 = v60.O.y(this.n, iY, ' ');
        this.h = e60.C0780a.d(this.n, i, iY - 1);
        this.i = e60.C0780a.d(this.n, iY + 1, iY2 - 1);
        if (iY2 < i2) {
            e60.AbstractC0773A abstractC0773AP = P(iY2, i2);
            this.d = abstractC0773AP;
            this.e = abstractC0773AP;
        }
    }

    public final java.lang.String T(java.lang.String str, int i, int i2) {
        java.lang.String strG;
        if (i == i2) {
            return str;
        }
        byte[] bArr = this.n;
        if (bArr[i] == 34) {
            strG = v60.L.a.b(bArr, i, i2 - 1);
        } else {
            int i3 = i2;
            while (i < i3 && this.n[i3 - 1] != 9) {
                i3--;
            }
            if (i != i3) {
                i2 = i3;
            }
            strG = v60.O.g(java.nio.charset.StandardCharsets.UTF_8, this.n, i, i2 - 1);
        }
        return strG.equals(F50.e.l) ? F50.e.l : strG;
    }

    public void U(int i, int i2) {
        this.d = e60.AbstractC0773A.o;
        this.e = P(i + x.length, i2);
        this.f = F50.e.a.ADD;
    }

    public void V(int i, int i2) {
        java.lang.String strO = O(T(this.b, i + I.length, i2));
        this.b = strO;
        if (strO == F50.e.l) {
            this.f = F50.e.a.DELETE;
        }
    }

    public void W(int i, int i2) {
        java.lang.String strO = O(T(this.a, i + H.length, i2));
        this.a = strO;
        if (strO == F50.e.l) {
            this.f = F50.e.a.ADD;
        }
    }

    public int X(int i, int i2) {
        while (i < i2) {
            int iX = v60.O.x(this.n, i);
            if (M(this.n, i, iX) >= 1) {
                break;
            }
            if (v60.O.v(this.n, i, H) < 0) {
                if (v60.O.v(this.n, i, I) < 0) {
                    break;
                }
                V(i, iX);
            } else {
                W(i, iX);
            }
            i = iX;
        }
        return i;
    }

    public F50.h Y() {
        F50.h hVar = new F50.h();
        java.util.Iterator<k60.f> it = this.r.iterator();
        while (it.hasNext()) {
            hVar.addAll(it.next().o());
        }
        return hVar;
    }

    public void x(k60.f fVar) {
        if (fVar.f() != this) {
            throw new java.lang.IllegalArgumentException(P50.a.d().a5);
        }
        if (this.r == null) {
            this.r = new java.util.ArrayList();
        }
        this.r.add(fVar);
    }

    public final boolean y(int i, int i2, int i3, int i4) {
        if (i2 - i != i4 - i3) {
            return false;
        }
        while (i < i2) {
            byte[] bArr = this.n;
            int i5 = i + 1;
            int i6 = i3 + 1;
            if (bArr[i] != bArr[i3]) {
                return false;
            }
            i = i5;
            i3 = i6;
        }
        return true;
    }

    public final java.lang.String[] z(java.nio.charset.Charset[] charsetArr) {
        int iE = E() + 1;
        v60.h0[] h0VarArr = new v60.h0[iE];
        for (int i = 0; i < iE; i++) {
            try {
                h0VarArr[i] = new v60.h0.d(Integer.MAX_VALUE);
            } catch (java.io.IOException e) {
                throw new java.lang.RuntimeException(P50.a.d().i0, e);
            }
        }
        java.util.Iterator<? extends k60.f> it = D().iterator();
        while (it.hasNext()) {
            it.next().c(h0VarArr);
        }
        java.lang.String[] strArr = new java.lang.String[iE];
        for (int i2 = 0; i2 < iE; i2++) {
            java.nio.charset.Charset charset = charsetArr != null ? charsetArr[i2] : null;
            if (charset == null) {
                charset = java.nio.charset.StandardCharsets.UTF_8;
            }
            strArr[i2] = v60.O.f(charset, h0VarArr[i2].x());
        }
        return strArr;
    }

    public d(byte[] bArr, int i) {
        this.n = bArr;
        this.o = i;
        this.f = F50.e.a.MODIFY;
        this.q = k60.d.a.UNIFIED;
    }
}
