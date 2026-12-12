package P20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends L20.a {
    public static final int r = 31;
    public static final int s = 157;
    public static final int t = 128;
    public static final int u = 31;
    public final boolean o;
    public final int p;
    public long q;

    public a(java.io.InputStream inputStream, int i) throws java.io.IOException {
        super(inputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        int iJ = (int) this.c.j(8);
        int iJ2 = (int) this.c.j(8);
        int iJ3 = (int) this.c.j(8);
        if (iJ != 31 || iJ2 != 157 || iJ3 < 0) {
            throw new java.io.IOException("Input is not in .Z format");
        }
        boolean z = (iJ3 & 128) != 0;
        this.o = z;
        int i2 = iJ3 & 31;
        this.p = i2;
        if (z) {
            m0(9);
        }
        V(i2, i);
        w0();
    }

    public static boolean F0(byte[] bArr, int i) {
        return i > 3 && bArr[0] == 31 && bArr[1] == -99;
    }

    public final void I0() throws java.io.IOException {
        long j = 8 - (this.q % 8);
        if (j == 8) {
            j = 0;
        }
        for (long j2 = 0; j2 < j; j2++) {
            a0();
        }
        this.c.d();
    }

    @Override // L20.a
    public int a0() throws java.io.IOException {
        int iA0 = super.a0();
        if (iA0 >= 0) {
            this.q++;
        }
        return iA0;
    }

    @Override // L20.a
    public int g(int i, byte b) throws java.io.IOException {
        int iX = 1 << x();
        int iJ = j(i, b, iX);
        if (P() == iX && x() < this.p) {
            I0();
            Q();
        }
        return iJ;
    }

    @Override // L20.a
    public int r() throws java.io.IOException {
        int iA0 = a0();
        if (iA0 < 0) {
            return -1;
        }
        boolean z = false;
        if (this.o && iA0 == w()) {
            w0();
            I0();
            k0();
            l0();
            return 0;
        }
        if (iA0 == P()) {
            o();
            z = true;
        } else if (iA0 > P()) {
            throw new java.io.IOException(java.lang.String.format("Invalid %d bit code 0x%x", java.lang.Integer.valueOf(x()), java.lang.Integer.valueOf(iA0)));
        }
        return s(iA0, z);
    }

    public final void w0() {
        v0((this.o ? 1 : 0) + 256);
    }

    public a(java.io.InputStream inputStream) throws java.io.IOException {
        this(inputStream, -1);
    }
}
