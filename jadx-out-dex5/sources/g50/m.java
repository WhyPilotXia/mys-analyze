package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m {
    public static final byte[] g = new byte[0];
    public static final G50.m[] h = new G50.m[0];
    public static final java.util.Comparator<G50.m> i = new java.util.Comparator() { // from class: G50.l
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return G50.m.m((G50.m) obj, (G50.m) obj2);
        }
    };
    public static final /* synthetic */ boolean j = false;
    public G50.m a;
    public byte[] b;
    public int c;
    public e60.M d;
    public G50.m[] e;
    public int f;

    public m() {
        this.b = g;
        this.e = h;
        this.f = 0;
        this.c = -1;
    }

    public static /* synthetic */ int m(G50.m mVar, G50.m mVar2) {
        byte[] bArr = mVar.b;
        byte[] bArr2 = mVar2.b;
        int length = bArr.length;
        int length2 = bArr2.length;
        int i2 = 0;
        while (i2 < length && i2 < length2) {
            int i3 = (bArr[i2] & v60.C1740a.b) - (bArr2[i2] & v60.C1740a.b);
            if (i3 != 0) {
                return i3;
            }
            i2++;
        }
        if (length == length2) {
            return 0;
        }
        return length < length2 ? 47 - (bArr2[i2] & v60.C1740a.b) : (bArr[i2] & v60.C1740a.b) - 47;
    }

    public static int o(byte[] bArr, int i2, G50.m mVar) {
        if (mVar == null) {
            return -1;
        }
        byte[] bArr2 = mVar.b;
        int length = bArr.length;
        int length2 = bArr2.length;
        int i3 = 0;
        while (i2 < length && i3 < length2) {
            int i4 = (bArr[i2] & v60.C1740a.b) - (bArr2[i3] & v60.C1740a.b);
            if (i4 != 0) {
                return i4;
            }
            i2++;
            i3++;
        }
        return i3 == length2 ? bArr[i2] == 47 ? 0 : -1 : length - length2;
    }

    public static boolean p(byte[] bArr, byte[] bArr2, int i2) {
        if (bArr2.length < i2) {
            return false;
        }
        do {
            i2--;
            if (i2 < 0) {
                return true;
            }
        } while (bArr[i2] == bArr2[i2]);
        return false;
    }

    public static int r(byte[] bArr, int i2) {
        int length = bArr.length;
        while (i2 < length) {
            if (bArr[i2] == 47) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public final void b(java.lang.StringBuilder sb) {
        G50.m mVar = this.a;
        if (mVar != null) {
            mVar.b(sb);
            sb.append(h());
            sb.append('/');
        } else if (n() > 0) {
            sb.append(h());
            sb.append('/');
        }
    }

    public final int c(G50.j[] jVarArr, int i2, int i3, e60.T t) throws java.io.IOException {
        int i4 = this.c + i2;
        int iJ = 0;
        int i5 = 0;
        while (i2 < i4) {
            G50.j jVar = jVarArr[i2];
            if (jVar.s() != 0) {
                throw new H50.U(jVar);
            }
            byte[] bArr = jVar.c;
            if (i5 < this.f) {
                G50.m mVar = this.e[i5];
                if (mVar.d(bArr, i3, bArr.length)) {
                    mVar.u(jVarArr, i2, mVar.n() + i3 + 1, t);
                    iJ += e60.A0.j(e60.AbstractC0773A.j, mVar.n());
                    i2 += mVar.c;
                    i5++;
                }
            }
            iJ += e60.A0.j(jVar.j(), bArr.length - i3);
            i2++;
        }
        return iJ;
    }

    public final boolean d(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = this.b;
        int length = bArr2.length;
        int i4 = 0;
        while (i4 < length && i2 < i3) {
            if (bArr2[i4] != bArr[i2]) {
                return false;
            }
            i4++;
            i2++;
        }
        return i2 < i3 && bArr[i2] == 47;
    }

    public G50.m e(int i2) {
        return this.e[i2];
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.c;
    }

    public java.lang.String h() {
        return java.nio.charset.StandardCharsets.UTF_8.decode(java.nio.ByteBuffer.wrap(this.b)).toString();
    }

    public e60.M i() {
        return this.d;
    }

    public java.lang.String j() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        b(sb);
        return sb.toString();
    }

    public final void k(int i2, G50.m mVar) {
        G50.m[] mVarArr = this.e;
        int i3 = this.f;
        if (i3 + 1 <= mVarArr.length) {
            if (i2 < i3) {
                java.lang.System.arraycopy(mVarArr, i2, mVarArr, i2 + 1, i3 - i2);
            }
            mVarArr[i2] = mVar;
            this.f++;
            return;
        }
        int length = mVarArr.length;
        G50.m[] mVarArr2 = new G50.m[length + 1];
        if (i2 > 0) {
            java.lang.System.arraycopy(mVarArr, 0, mVarArr2, 0, i2);
        }
        mVarArr2[i2] = mVar;
        if (i2 < length) {
            java.lang.System.arraycopy(mVarArr, i2, mVarArr2, i2 + 1, length - i2);
        }
        this.e = mVarArr2;
        this.f++;
    }

    public boolean l() {
        return this.d != null;
    }

    public final int n() {
        return this.b.length;
    }

    public final void q(int i2) {
        int i3 = this.f - 1;
        this.f = i3;
        if (i2 < i3) {
            G50.m[] mVarArr = this.e;
            java.lang.System.arraycopy(mVarArr, i2 + 1, mVarArr, i2, i3 - i2);
        }
        this.e[i3] = null;
    }

    public void s(G50.j[] jVarArr, int i2, int i3, int i4) {
        int i5 = this.c;
        if (i5 >= 0 && i5 + i3 <= i2) {
            return;
        }
        int i6 = 0;
        this.c = 0;
        if (i2 == 0) {
            return;
        }
        byte[] bArr = jVarArr[i3].c;
        while (i3 < i2) {
            byte[] bArr2 = jVarArr[i3].c;
            if (i4 > 0 && !p(bArr, bArr2, i4)) {
                break;
            }
            G50.m mVar = i6 < this.f ? this.e[i6] : null;
            int iO = o(bArr2, i4, mVar);
            if (iO > 0) {
                q(i6);
            } else {
                if (iO < 0) {
                    int iR = r(bArr2, i4);
                    if (iR < 0) {
                        i3++;
                        this.c++;
                    } else {
                        G50.m mVar2 = new G50.m(this, bArr2, i4, iR - i4);
                        k(i6, mVar2);
                        mVar = mVar2;
                    }
                }
                mVar.s(jVarArr, i2, i3, mVar.n() + i4 + 1);
                int i7 = mVar.c;
                i3 += i7;
                this.c += i7;
                i6++;
            }
        }
        while (true) {
            int i8 = this.f;
            if (i6 >= i8) {
                return;
            } else {
                q(i8 - 1);
            }
        }
    }

    public void t(byte[] bArr, java.io.OutputStream outputStream) throws java.io.IOException {
        int length = bArr.length - 1;
        bArr[length] = 10;
        int iO = v60.O.o(bArr, length, this.f) - 1;
        bArr[iO] = 32;
        int iO2 = v60.O.o(bArr, iO, l() ? this.c : -1) - 1;
        bArr[iO2] = 0;
        outputStream.write(this.b);
        outputStream.write(bArr, iO2, bArr.length - iO2);
        if (l()) {
            this.d.n(bArr, 0);
            outputStream.write(bArr, 0, 20);
        }
        for (int i2 = 0; i2 < this.f; i2++) {
            this.e[i2].t(bArr, outputStream);
        }
    }

    public java.lang.String toString() {
        return h();
    }

    public e60.M u(G50.j[] jVarArr, int i2, int i3, e60.T t) throws java.io.IOException {
        if (this.d == null) {
            int i4 = this.c + i2;
            e60.A0 a0 = new e60.A0(c(jVarArr, i2, i3, t));
            int i5 = 0;
            while (i2 < i4) {
                G50.j jVar = jVarArr[i2];
                byte[] bArr = jVar.c;
                if (i5 < this.f) {
                    G50.m mVar = this.e[i5];
                    if (mVar.d(bArr, i3, bArr.length)) {
                        a0.h(mVar.b, e60.AbstractC0773A.j, mVar.d);
                        i2 += mVar.c;
                        i5++;
                    }
                }
                a0.g(bArr, i3, bArr.length - i3, jVar.j(), jVar.t(), jVar.u());
                i2++;
            }
            this.d = t.w(a0);
        }
        return this.d;
    }

    public m(G50.m mVar, byte[] bArr, int i2, int i3) {
        this.a = mVar;
        byte[] bArr2 = new byte[i3];
        this.b = bArr2;
        java.lang.System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.e = h;
        this.f = 0;
        this.c = -1;
    }

    public m(byte[] bArr, v60.H h2, G50.m mVar) {
        this.a = mVar;
        int iW = v60.O.w(bArr, h2.a, (char) 0);
        int i2 = h2.a;
        boolean z = true;
        int i3 = (iW - i2) - 1;
        if (i3 > 0) {
            byte[] bArr2 = new byte[i3];
            this.b = bArr2;
            java.lang.System.arraycopy(bArr, i2, bArr2, 0, i3);
        } else {
            this.b = g;
        }
        this.c = v60.O.z(bArr, iW, h2);
        int iZ = v60.O.z(bArr, h2.a, h2);
        int iW2 = v60.O.w(bArr, h2.a, '\n');
        h2.a = iW2;
        if (this.c >= 0) {
            this.d = e60.M.w0(bArr, iW2);
            h2.a += 20;
        }
        if (iZ > 0) {
            this.e = new G50.m[iZ];
            for (int i4 = 0; i4 < iZ; i4++) {
                this.e[i4] = new G50.m(bArr, h2, this);
                if (z && i4 > 0) {
                    java.util.Comparator<G50.m> comparator = i;
                    G50.m[] mVarArr = this.e;
                    if (comparator.compare(mVarArr[i4 - 1], mVarArr[i4]) > 0) {
                        z = false;
                    }
                }
            }
            if (!z) {
                java.util.Arrays.sort(this.e, 0, iZ, i);
            }
        } else {
            this.e = h;
        }
        this.f = iZ;
    }
}
