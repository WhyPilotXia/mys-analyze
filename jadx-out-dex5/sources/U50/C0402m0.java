package U50;

/* renamed from: U50.m0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0402m0 extends U50.AbstractC0377a {
    public static final byte[] k = {66, 73, 84, 77};
    public static final int l = 1;
    public static final int m = 126;
    public final U50.AbstractC0411r0 d;
    public final U50.A0 e;
    public final ee.m f;
    public final ee.m g;
    public final ee.m h;
    public final ee.m i;
    public final e60.N<U50.AbstractC0377a.C0066a> j;

    public C0402m0(java.io.InputStream inputStream, U50.AbstractC0411r0 abstractC0411r0, U50.A0 a0) throws java.io.IOException {
        U50.AbstractC0377a.C0066a c0066a;
        super(new e60.N());
        this.d = abstractC0411r0;
        this.e = a0;
        this.j = n();
        byte[] bArr = new byte[32];
        v60.A.c(inputStream, bArr, 0, 32);
        int i = 0;
        while (true) {
            byte[] bArr2 = k;
            if (i >= bArr2.length) {
                char c = 4;
                int iE = v60.I.e(bArr, 4);
                if (iE != 1) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().qd, java.lang.Integer.valueOf(iE)));
                }
                int i2 = 6;
                int iE2 = v60.I.e(bArr, 6);
                if ((iE2 & 1) == 0) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().t4, 1, java.lang.Integer.valueOf(iE2)));
                }
                long jG = v60.I.g(bArr, 8);
                if (jG > 2147483647L) {
                    throw new java.io.IOException(P50.a.d().k5);
                }
                byte[] bArr3 = new byte[20];
                this.a = bArr3;
                java.lang.System.arraycopy(bArr, 12, bArr3, 0, bArr3.length);
                U50.N0 n0 = new U50.N0(inputStream);
                this.f = q(n0);
                this.g = q(n0);
                this.h = q(n0);
                this.i = q(n0);
                U50.AbstractC0377a.C0066a[] c0066aArr = new U50.AbstractC0377a.C0066a[m];
                int i3 = 0;
                while (i3 < ((int) jG)) {
                    v60.A.c(inputStream, bArr, 0, i2);
                    int iC = v60.I.c(bArr, 0);
                    byte b = bArr[c];
                    byte b2 = bArr[5];
                    ee.m mVarQ = q(n0);
                    if (iC < 0) {
                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().R5, java.lang.String.valueOf(iC)));
                    }
                    if (b < 0) {
                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().R5, java.lang.String.valueOf((int) b)));
                    }
                    if (b > 126) {
                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().u4, java.lang.String.valueOf(m), java.lang.String.valueOf((int) b)));
                    }
                    if (b > i3) {
                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().u4, java.lang.String.valueOf(i3), java.lang.String.valueOf((int) b)));
                    }
                    e60.M mI = abstractC0411r0.i(iC);
                    if (b > 0) {
                        c0066a = c0066aArr[(i3 - b) % m];
                        if (c0066a == null) {
                            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().R5, java.lang.String.valueOf((int) b)));
                        }
                    } else {
                        c0066a = null;
                    }
                    U50.AbstractC0377a.C0066a c0066a2 = new U50.AbstractC0377a.C0066a(mI, mVarQ, c0066a, b2);
                    this.j.c(c0066a2);
                    c0066aArr[i3 % m] = c0066a2;
                    i3++;
                    c = 4;
                    i2 = 6;
                }
                return;
            }
            if (bArr[i] != bArr2[i]) {
                byte[] bArr4 = new byte[bArr2.length];
                java.lang.System.arraycopy(bArr, 0, bArr4, 0, bArr2.length);
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().t4, java.util.Arrays.toString(bArr2), java.util.Arrays.toString(bArr4)));
            }
            i++;
        }
    }

    public static ee.m q(java.io.DataInput dataInput) throws java.io.IOException {
        ee.m mVar = new ee.m();
        mVar.S(dataInput);
        return mVar;
    }

    @Override // U50.AbstractC0394i0
    public int c(e60.AbstractC0782b abstractC0782b) {
        long jD = this.d.d(abstractC0782b);
        if (jD == -1) {
            return -1;
        }
        return this.e.e(jD);
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof U50.C0402m0) && p() == ((U50.C0402m0) obj).p();
    }

    @Override // U50.AbstractC0394i0
    public int g() {
        return this.j.size();
    }

    @Override // U50.AbstractC0394i0
    public e60.M h(int i) throws java.lang.IllegalArgumentException {
        e60.M mD = this.e.d(i);
        if (mD != null) {
            return mD;
        }
        throw new java.lang.IllegalArgumentException();
    }

    public int hashCode() {
        return p().hashCode();
    }

    @Override // U50.AbstractC0394i0
    public int i() {
        return (int) this.d.h();
    }

    @Override // U50.AbstractC0394i0
    public ee.m k(ee.m mVar, int i) {
        if (i == 1) {
            return this.f.z(mVar);
        }
        if (i == 2) {
            return this.g.z(mVar);
        }
        if (i == 3) {
            return this.h.z(mVar);
        }
        if (i == 4) {
            return this.i.z(mVar);
        }
        throw new java.lang.IllegalArgumentException();
    }

    public U50.AbstractC0411r0 p() {
        return this.d;
    }
}
