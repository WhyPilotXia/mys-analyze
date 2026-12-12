package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class m<S extends F50.t> {
    public static final int p = 36;
    public static final int q = 8;
    public static final int r = 268435455;
    public static final int s = 255;
    public static final int t = 268435455;
    public static final int u = 255;
    public final int a;
    public final F50.j<S> b;
    public final F50.i<S> c;
    public final F50.i<S> d;
    public final F50.g e;
    public final int[] f;
    public final int g;
    public long[] h;
    public int i;
    public int[] j;
    public int[] k;
    public int l;
    public F50.g m;
    public int n;
    public boolean o;

    public m(int i, F50.j<S> jVar, F50.i<S> iVar, F50.i<S> iVar2, F50.g gVar) {
        this.a = i;
        this.b = jVar;
        this.c = iVar;
        this.d = iVar2;
        this.e = gVar;
        if (gVar.b >= 268435455) {
            throw new java.lang.IllegalArgumentException(P50.a.d().Ka);
        }
        int i2 = gVar.i();
        int iH = h(i2);
        this.f = new int[1 << iH];
        this.g = 32 - iH;
        this.l = gVar.a;
        this.h = new long[java.lang.Math.max(4, i2 >>> 3)];
        this.j = new int[i2];
        this.k = new int[i2];
    }

    public static int c(long j) {
        return ((int) j) & 255;
    }

    public static long d(int i, int i2, int i3) {
        return (i2 << 8) | (i << 36) | i3;
    }

    public static int e(long j) {
        return (int) (j >>> 36);
    }

    public static int f(long j) {
        return ((int) (j >>> 8)) & 268435455;
    }

    public static int h(int i) {
        int iNumberOfLeadingZeros = 31 - java.lang.Integer.numberOfLeadingZeros(i);
        if (iNumberOfLeadingZeros == 0) {
            iNumberOfLeadingZeros = 1;
        }
        return (1 << iNumberOfLeadingZeros) < i ? iNumberOfLeadingZeros + 1 : iNumberOfLeadingZeros;
    }

    public F50.g a() {
        if (!g()) {
            return null;
        }
        this.m = new F50.g(0, 0);
        this.n = this.a + 1;
        int i = this.e.c;
        while (i < this.e.d) {
            i = i(i);
        }
        if (!this.o || this.a >= this.n) {
            return this.m;
        }
        return null;
    }

    public final int b(F50.i<S> iVar, int i) {
        return (this.b.b(iVar, i) * (-1640562687)) >>> this.g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0098, code lost:
    
        r0 = r0 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        int i = this.e.b - 1;
        while (this.e.a <= i) {
            int iB = b(this.c, i);
            int iE = this.f[iB];
            int i2 = 0;
            while (true) {
                if (iE != 0) {
                    long j = this.h[iE];
                    if (this.b.a(this.c, f(j), this.c, i)) {
                        int iC = c(j) + 1;
                        if (255 < iC) {
                            iC = 255;
                        }
                        this.h[iE] = d(e(j), i, iC);
                        this.j[i - this.l] = f(j);
                        this.k[i - this.l] = iE;
                    } else {
                        iE = e(j);
                        i2++;
                    }
                } else {
                    if (i2 == this.a) {
                        return false;
                    }
                    int i3 = this.i + 1;
                    this.i = i3;
                    long[] jArr = this.h;
                    if (i3 == jArr.length) {
                        long[] jArr2 = new long[java.lang.Math.min(jArr.length << 1, this.e.i() + 1)];
                        long[] jArr3 = this.h;
                        java.lang.System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
                        this.h = jArr2;
                    }
                    this.h[i3] = d(this.f[iB], i, 1);
                    this.k[i - this.l] = i3;
                    this.f[iB] = i3;
                }
            }
        }
        return true;
    }

    public final int i(int i) {
        int i2 = i + 1;
        int iE = this.f[b(this.d, i)];
        int i3 = i2;
        while (iE != 0) {
            long j = this.h[iE];
            if (c(j) <= this.n) {
                int iF = f(j);
                if (this.b.a(this.c, iF, this.d, i)) {
                    this.o = true;
                    while (true) {
                        int i4 = this.j[iF - this.l];
                        int i5 = iF + 1;
                        int iC = c(j);
                        int i6 = i;
                        while (true) {
                            F50.g gVar = this.e;
                            if (gVar.a >= iF || gVar.c >= i6 || !this.b.a(this.c, iF - 1, this.d, i6 - 1)) {
                                break;
                            }
                            iF--;
                            i6--;
                            if (1 < iC) {
                                iC = java.lang.Math.min(iC, c(this.h[this.k[iF - this.l]]));
                            }
                        }
                        int i7 = i2;
                        while (true) {
                            F50.g gVar2 = this.e;
                            if (i5 >= gVar2.b || i7 >= gVar2.d || !this.b.a(this.c, i5, this.d, i7)) {
                                break;
                            }
                            if (1 < iC) {
                                iC = java.lang.Math.min(iC, c(this.h[this.k[i5 - this.l]]));
                            }
                            i5++;
                            i7++;
                        }
                        if (i3 < i7) {
                            i3 = i7;
                        }
                        if (this.m.i() < i5 - iF || iC < this.n) {
                            F50.g gVar3 = this.m;
                            gVar3.a = iF;
                            gVar3.c = i6;
                            gVar3.b = i5;
                            gVar3.d = i7;
                            this.n = iC;
                        }
                        if (i4 == 0) {
                            break;
                        }
                        iF = i4;
                        while (iF < i5) {
                            iF = this.j[iF - this.l];
                            if (iF == 0) {
                                break;
                            }
                        }
                    }
                }
            } else if (!this.o) {
                this.o = this.b.a(this.c, f(j), this.d, i);
            }
            iE = e(j);
        }
        return i3;
    }
}
