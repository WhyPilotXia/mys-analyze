package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v {
    public static final F50.v.a f = new F50.v.a();
    public static final int g = 32;
    public static final long h = 4294967295L;
    public long a;
    public int b;
    public int e = 8;
    public long[] d = new long[1 << 8];
    public int c = j(8);

    public static class a extends java.lang.Exception {
        public static final long a = 1;
    }

    public static long c(F50.v vVar, F50.v vVar2) {
        return d(vVar.d, vVar.q(0), vVar2.d, vVar2.q(0));
    }

    public static long d(long[] jArr, int i, long[] jArr2, int i2) {
        long jMin = 0;
        if (i == jArr.length || i2 == jArr2.length) {
            return 0L;
        }
        int iP = p(jArr[i]);
        int iP2 = p(jArr2[i2]);
        while (true) {
            if (iP == iP2) {
                jMin += java.lang.Math.min(f(jArr[i]), f(jArr2[i2]));
                i++;
                if (i == jArr.length) {
                    break;
                }
                iP = p(jArr[i]);
                i2++;
                if (i2 == jArr2.length) {
                    break;
                }
                iP2 = p(jArr2[i2]);
            } else if (iP < iP2) {
                i++;
                if (i == jArr.length) {
                    break;
                }
                iP = p(jArr[i]);
            } else {
                i2++;
                if (i2 == jArr2.length) {
                    break;
                }
                iP2 = p(jArr2[i2]);
            }
        }
        return jMin;
    }

    public static long f(long j) {
        return j & 4294967295L;
    }

    public static F50.v g(e60.U u) throws F50.v.a, java.io.IOException {
        F50.v vVar = new F50.v();
        vVar.k(u);
        vVar.v();
        return vVar;
    }

    public static int j(int i) {
        return ((1 << i) * (i - 3)) / i;
    }

    public static int p(long j) {
        return (int) (j >>> 32);
    }

    public static long r(int i, long j) throws F50.v.a {
        if (4294967295L >= j) {
            return (i << 32) | j;
        }
        throw new F50.v.a();
    }

    public void a(int i, int i2) throws F50.v.a {
        int i3 = (i * (-1640562687)) >>> 1;
        int iU = u(i3);
        while (true) {
            long[] jArr = this.d;
            long j = jArr[iU];
            if (j == 0) {
                if (this.c > this.b) {
                    jArr[iU] = r(i3, i2);
                    this.b++;
                    return;
                } else {
                    i();
                    iU = u(i3);
                }
            } else if (p(j) == i3) {
                this.d[iU] = r(i3, f(j) + i2);
                return;
            } else {
                iU++;
                if (iU >= this.d.length) {
                    iU = 0;
                }
            }
        }
    }

    public long b(F50.v vVar) {
        return c(this, vVar);
    }

    public long e(int i) {
        return f(this.d[q(i)]);
    }

    public int h(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (o(i2) == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void i() throws F50.v.a {
        long[] jArr;
        int i = this.e;
        if (i == 30) {
            throw new F50.v.a();
        }
        long[] jArr2 = this.d;
        int i2 = i + 1;
        this.e = i2;
        this.c = j(i2);
        try {
            this.d = new long[1 << this.e];
            for (long j : jArr2) {
                if (j != 0) {
                    int iU = u(p(j));
                    while (true) {
                        jArr = this.d;
                        if (jArr[iU] == 0) {
                            break;
                        }
                        iU++;
                        if (iU >= jArr.length) {
                            iU = 0;
                        }
                    }
                    jArr[iU] = j;
                }
            }
        } catch (java.lang.OutOfMemoryError unused) {
            throw f;
        }
    }

    public void k(e60.U u) throws F50.v.a, java.io.IOException {
        if (u.i()) {
            n(u);
        } else {
            byte[] bArrE = u.e();
            m(bArrE, 0, bArrE.length);
        }
    }

    public void l(java.io.InputStream inputStream, long j, boolean z) throws F50.v.a, java.io.IOException {
        int i;
        int i2 = 4096;
        byte[] bArr = new byte[4096];
        long j2 = j;
        int i3 = 0;
        int i4 = 0;
        while (0 < j2) {
            int i5 = 5381;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i3 == i4) {
                    int i8 = inputStream.read(bArr, 0, i2);
                    if (i8 <= 0) {
                        throw new java.io.EOFException();
                    }
                    i4 = i8;
                    i3 = 0;
                }
                i6++;
                i = i3 + 1;
                int i9 = bArr[i3] & v60.C1740a.b;
                if (!z || i9 != 13 || i >= i4 || bArr[i] != 10) {
                    i7++;
                    if (i9 == 10) {
                        break;
                    }
                    i5 = (i5 << 5) + i5 + i9;
                    if (i6 < 64 || i6 >= j2) {
                        break;
                    } else {
                        i3 = i;
                    }
                } else if (i6 < 64) {
                }
            }
            this.a += i7;
            a(i5, i7);
            j2 -= i6;
            i3 = i;
            bArr = bArr;
            i2 = 4096;
        }
    }

    public void m(byte[] bArr, int i, int i2) throws F50.v.a {
        int i3;
        boolean zJ = F50.q.j(bArr);
        this.a = 0L;
        while (i < i2) {
            int i4 = 5381;
            int i5 = 0;
            int i6 = i;
            while (true) {
                i3 = i6 + 1;
                int i7 = bArr[i6] & v60.C1740a.b;
                if (zJ || i7 != 13 || i3 >= i2 || bArr[i3] != 10) {
                    i5++;
                    if (i7 == 10) {
                        break;
                    }
                    i4 = (i4 << 5) + i4 + i7;
                    if (i3 < i2 || i3 - i >= 64) {
                        break;
                    } else {
                        i6 = i3;
                    }
                } else if (i3 < i2) {
                }
            }
            this.a += i5;
            a(i4, i5);
            i = i3;
        }
    }

    public final void n(e60.U u) throws F50.v.a, java.io.IOException {
        java.lang.Throwable th = null;
        try {
            e60.W wJ = u.j();
            try {
                boolean z = !F50.q.i(wJ);
                try {
                    wJ = u.j();
                    try {
                        l(wJ, wJ.getSize(), z);
                        wJ.close();
                    } finally {
                        if (wJ != null) {
                            wJ.close();
                        }
                    }
                } finally {
                }
            } finally {
                if (wJ != null) {
                    wJ.close();
                }
            }
        } finally {
            if (0 == 0) {
                throw th;
            }
            if (null != th) {
                th.addSuppressed(th);
            }
        }
    }

    public int o(int i) {
        return p(this.d[q(i)]);
    }

    public final int q(int i) {
        return (this.d.length - this.b) + i;
    }

    public int s(F50.v vVar, int i) {
        long jMax = java.lang.Math.max(this.a, vVar.a);
        return jMax == 0 ? i : (int) ((b(vVar) * i) / jMax);
    }

    public int t() {
        return this.b;
    }

    public final int u(int i) {
        return i >>> (31 - this.e);
    }

    public void v() {
        java.util.Arrays.sort(this.d);
    }
}
