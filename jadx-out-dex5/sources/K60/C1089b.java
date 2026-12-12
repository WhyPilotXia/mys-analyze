package k60;

/* renamed from: k60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1089b extends k60.d {
    public static final byte[] L = e60.C0805v.d("mode ");
    public e60.C0780a[] J;
    public e60.AbstractC0773A[] K;

    public C1089b(byte[] bArr, int i) {
        super(bArr, i);
    }

    @Override // k60.d
    public java.util.List<? extends k60.c> D() {
        return super.D();
    }

    @Override // k60.d
    public int E() {
        return this.J.length;
    }

    @Override // k60.d
    public java.lang.String I(java.nio.charset.Charset charset, java.nio.charset.Charset charset2) {
        java.nio.charset.Charset[] charsetArr = new java.nio.charset.Charset[E() + 1];
        java.util.Arrays.fill(charsetArr, charset);
        charsetArr[E()] = charset2;
        return J(charsetArr);
    }

    @Override // k60.d
    public java.lang.String J(java.nio.charset.Charset[] charsetArr) {
        return super.J(charsetArr);
    }

    @Override // k60.d
    public k60.f N(int i) {
        return new k60.c(this, i);
    }

    @Override // k60.d
    public int R(int i, int i2) {
        while (i < i2) {
            int iX = v60.O.x(this.n, i);
            if (k60.d.M(this.n, i, i2) >= 1) {
                break;
            }
            if (v60.O.v(this.n, i, k60.d.H) < 0) {
                if (v60.O.v(this.n, i, k60.d.I) < 0) {
                    byte[] bArr = this.n;
                    byte[] bArr2 = k60.d.G;
                    if (v60.O.v(bArr, i, bArr2) < 0) {
                        byte[] bArr3 = this.n;
                        byte[] bArr4 = L;
                        if (v60.O.v(bArr3, i, bArr4) < 0) {
                            if (v60.O.v(this.n, i, k60.d.x) < 0) {
                                byte[] bArr5 = this.n;
                                byte[] bArr6 = k60.d.w;
                                if (v60.O.v(bArr5, i, bArr6) < 0) {
                                    break;
                                }
                                c0(i + bArr6.length, iX);
                            } else {
                                U(i, iX);
                            }
                        } else {
                            d0(i + bArr4.length, iX);
                        }
                    } else {
                        S(i + bArr2.length, iX);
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

    @Override // k60.d
    public void S(int i, int i2) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (i < i2) {
            int iY = v60.O.y(this.n, i, v40.C1658g.c);
            if (i2 <= iY) {
                break;
            }
            arrayList.add(e60.C0780a.d(this.n, i, iY - 1));
            i = iY;
        }
        e60.C0780a[] c0780aArr = new e60.C0780a[arrayList.size() + 1];
        this.J = c0780aArr;
        arrayList.toArray(c0780aArr);
        int iY2 = v60.O.y(this.n, i, '.');
        this.J[arrayList.size()] = e60.C0780a.d(this.n, i, iY2 - 1);
        this.i = e60.C0780a.d(this.n, iY2 + 1, i2 - 1);
        this.K = new e60.AbstractC0773A[this.J.length];
    }

    @Override // k60.d
    public void U(int i, int i2) {
        int i3 = 0;
        while (true) {
            e60.AbstractC0773A[] abstractC0773AArr = this.K;
            if (i3 >= abstractC0773AArr.length) {
                super.U(i, i2);
                return;
            } else {
                abstractC0773AArr[i3] = e60.AbstractC0773A.o;
                i3++;
            }
        }
    }

    public e60.C0780a a0(int i) {
        return this.J[i];
    }

    public e60.AbstractC0773A b0(int i) {
        return this.K[i];
    }

    public final void c0(int i, int i2) {
        this.f = F50.e.a.DELETE;
        int i3 = 0;
        while (i < i2) {
            int iY = v60.O.y(this.n, i, v40.C1658g.c);
            if (i2 <= iY) {
                break;
            }
            this.K[i3] = P(i, iY);
            i = iY;
            i3++;
        }
        this.K[i3] = P(i, i2);
        this.e = e60.AbstractC0773A.o;
    }

    public final void d0(int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            int iY = v60.O.y(this.n, i, v40.C1658g.c);
            if (i2 <= iY) {
                break;
            }
            this.K[i3] = P(i, iY);
            i = iY;
            i3++;
        }
        int iY2 = v60.O.y(this.n, i, '.');
        this.K[i3] = P(i, iY2);
        this.e = P(iY2 + 1, i2);
    }

    @Override // F50.e
    public e60.C0780a l() {
        return a0(0);
    }

    @Override // F50.e
    public e60.AbstractC0773A m() {
        return b0(0);
    }
}
