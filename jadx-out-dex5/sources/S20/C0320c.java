package S20;

/* renamed from: S20.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0320c extends S20.u {
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public long p;
    public final long q;
    public final long r;
    public final long[] s;

    public C0320c(int i, int i2) {
        this(i, i2, 0, 0);
    }

    @Override // S20.u
    public int a(java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        if (this.l == 0) {
            return b(inputStream, 0L);
        }
        throw new S20.G("Delta encoding used without passing in last value; this is a coding error");
    }

    @Override // S20.u
    public int b(java.io.InputStream inputStream, long j) throws S20.G, java.io.IOException {
        long j2;
        int i = 0;
        long j3 = 0;
        do {
            j2 = inputStream.read();
            this.a++;
            j3 += this.s[i] * j2;
            i++;
            if (j2 < this.n) {
                break;
            }
        } while (i < this.k);
        if (j2 == -1) {
            throw new java.io.EOFException("End of stream reached whilst decoding");
        }
        if (q()) {
            int i2 = this.o;
            long j4 = (1 << i2) - 1;
            j3 = (j3 & j4) == j4 ? ~(j3 >>> i2) : j3 - (j3 >>> i2);
        }
        if (p()) {
            j3 += j;
        }
        return (int) j3;
    }

    @Override // S20.u
    public int[] c(int i, java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        int[] iArrC = super.c(i, inputStream);
        if (p()) {
            for (int i2 = 0; i2 < iArrC.length; i2++) {
                while (true) {
                    int i3 = iArrC[i2];
                    if (i3 <= this.r) {
                        break;
                    }
                    iArrC[i2] = (int) (i3 - this.p);
                }
                while (true) {
                    int i4 = iArrC[i2];
                    if (i4 < this.q) {
                        iArrC[i2] = (int) (i4 + this.p);
                    }
                }
            }
        }
        return iArrC;
    }

    @Override // S20.u
    public int[] d(int i, java.io.InputStream inputStream, int i2) throws S20.G, java.io.IOException {
        int[] iArrD = super.d(i, inputStream, i2);
        if (p()) {
            for (int i3 = 0; i3 < iArrD.length; i3++) {
                while (true) {
                    int i4 = iArrD[i3];
                    if (i4 <= this.r) {
                        break;
                    }
                    iArrD[i3] = (int) (i4 - this.p);
                }
                while (true) {
                    int i5 = iArrD[i3];
                    if (i5 < this.q) {
                        iArrD[i3] = (int) (i5 + this.p);
                    }
                }
            }
        }
        return iArrD;
    }

    @Override // S20.u
    public byte[] e(int i) throws S20.G {
        return f(i, 0);
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof S20.C0320c)) {
            return false;
        }
        S20.C0320c c0320c = (S20.C0320c) obj;
        return c0320c.k == this.k && c0320c.m == this.m && c0320c.o == this.o && c0320c.l == this.l;
    }

    @Override // S20.u
    public byte[] f(int i, int i2) throws S20.G {
        long j;
        long j2 = i;
        if (!k(j2)) {
            throw new S20.G("The codec " + toString() + " does not encode the value " + i);
        }
        if (p()) {
            j2 -= i2;
        }
        boolean zQ = q();
        long j3 = org.apache.commons.compress.archivers.zip.U.y;
        if (zQ) {
            if (j2 < -2147483648L) {
                j2 += org.apache.commons.compress.archivers.zip.U.y;
            } else if (j2 > 2147483647L) {
                j2 -= org.apache.commons.compress.archivers.zip.U.y;
            }
            if (j2 < 0) {
                j2 = ((-j2) << this.o) - 1;
            } else {
                int i3 = this.o;
                if (i3 == 1) {
                    j2 <<= i3;
                } else {
                    j3 = (j2 - (j2 % 3)) / 3;
                }
            }
        } else if (j2 < 0) {
            long j4 = this.p;
            j2 = j4 < org.apache.commons.compress.archivers.zip.U.y ? j2 + j4 : j2 + j3;
        }
        if (j2 < 0) {
            throw new S20.G("unable to encode");
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i4 = 0; i4 < this.k; i4++) {
            if (j2 < this.n) {
                j = j2;
            } else {
                j = j2 % this.m;
                while (j < this.n) {
                    j += this.m;
                }
            }
            arrayList.add(java.lang.Byte.valueOf((byte) j));
            if (j < this.n) {
                break;
            }
            j2 = (j2 - j) / this.m;
        }
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i5 = 0; i5 < size; i5++) {
            bArr[i5] = ((java.lang.Byte) arrayList.get(i5)).byteValue();
        }
        return bArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h() {
        long j;
        long j2;
        if (this.l == 1) {
            return new S20.C0320c(this.k, this.m).r();
        }
        int i = this.o;
        if (i == 0) {
            j2 = j();
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new java.lang.Error("Unknown s value");
                }
                j = ((j() * 3) / 4) - 1;
                return java.lang.Math.min((this.o != 0 ? 4294967294L : 2147483647L) - 1, j);
            }
            j2 = j() / 2;
        }
        j = j2 - 1;
        return java.lang.Math.min((this.o != 0 ? 4294967294L : 2147483647L) - 1, j);
    }

    public int hashCode() {
        return (((((this.k * 37) + this.m) * 37) + this.o) * 37) + this.l;
    }

    public final long i() {
        return (this.l == 1 || !q()) ? this.p >= org.apache.commons.compress.archivers.zip.U.y ? -2147483648L : 0L : java.lang.Math.max(-2147483648L, (-j()) / (1 << this.o));
    }

    public long j() {
        return this.p;
    }

    public boolean k(long j) {
        return j >= this.q && j <= this.r;
    }

    public int l() {
        return this.k;
    }

    public int m() {
        return this.m;
    }

    public int n() {
        return this.n;
    }

    public int o() {
        return this.o;
    }

    public boolean p() {
        return this.l != 0;
    }

    public boolean q() {
        return this.o != 0;
    }

    public long r() {
        return this.r;
    }

    public long s() {
        return this.q;
    }

    public java.lang.String toString() {
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer(11);
        stringBuffer.append('(');
        stringBuffer.append(this.k);
        stringBuffer.append(v40.C1658g.c);
        stringBuffer.append(this.m);
        if (this.o != 0 || this.l != 0) {
            stringBuffer.append(v40.C1658g.c);
            stringBuffer.append(this.o);
        }
        if (this.l != 0) {
            stringBuffer.append(v40.C1658g.c);
            stringBuffer.append(this.l);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public C0320c(int i, int i2, int i3) {
        this(i, i2, i3, 0);
    }

    public C0320c(int i, int i2, int i3, int i4) {
        if (i < 1 || i > 5) {
            throw new java.lang.IllegalArgumentException("1<=b<=5");
        }
        if (i2 < 1 || i2 > 256) {
            throw new java.lang.IllegalArgumentException("1<=h<=256");
        }
        if (i3 < 0 || i3 > 2) {
            throw new java.lang.IllegalArgumentException("0<=s<=2");
        }
        if (i4 < 0 || i4 > 1) {
            throw new java.lang.IllegalArgumentException("0<=d<=1");
        }
        if (i == 1 && i2 != 256) {
            throw new java.lang.IllegalArgumentException("b=1 -> h=256");
        }
        if (i2 == 256 && i == 5) {
            throw new java.lang.IllegalArgumentException("h=256 -> b!=5");
        }
        this.k = i;
        this.m = i2;
        this.o = i3;
        this.l = i4;
        this.n = 256 - i2;
        if (i2 == 1) {
            this.p = (i * 255) + 1;
        } else {
            this.p = (long) (((long) ((r11 * (1.0d - java.lang.Math.pow(r0, r2))) / (1 - i2))) + java.lang.Math.pow(i2, i));
        }
        this.q = i();
        this.r = h();
        this.s = new long[i];
        for (int i5 = 0; i5 < i; i5++) {
            this.s[i5] = (long) java.lang.Math.pow(i2, i5);
        }
    }
}
