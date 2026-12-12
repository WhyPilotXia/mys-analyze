package I20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements java.util.zip.Checksum {
    public static final int g = 16;
    public static final int h = 13;
    public static final int i = -1640531535;
    public static final int j = -2048144777;
    public static final int k = -1028477379;
    public static final int l = 668265263;
    public static final int m = 374761393;
    public final byte[] a;
    public final int[] b;
    public final byte[] c;
    public final int d;
    public int e;
    public int f;

    public g() {
        this(0);
    }

    public static int a(byte[] bArr, int i2) {
        return (int) (Y20.f.f(bArr, i2, 4) & 4294967295L);
    }

    public final void b() {
        int[] iArr = this.b;
        int i2 = this.d;
        iArr[0] = 606290984 + i2;
        iArr[1] = j + i2;
        iArr[2] = i2;
        iArr[3] = i2 - i;
    }

    public final void c(byte[] bArr, int i2) {
        int[] iArr = this.b;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        int iRotateLeft = java.lang.Integer.rotateLeft(i3 + (a(bArr, i2) * j), 13) * i;
        int iRotateLeft2 = java.lang.Integer.rotateLeft(i4 + (a(bArr, i2 + 4) * j), 13) * i;
        int iRotateLeft3 = java.lang.Integer.rotateLeft(i5 + (a(bArr, i2 + 8) * j), 13) * i;
        int iRotateLeft4 = java.lang.Integer.rotateLeft(i6 + (a(bArr, i2 + 12) * j), 13) * i;
        int[] iArr2 = this.b;
        iArr2[0] = iRotateLeft;
        iArr2[1] = iRotateLeft2;
        iArr2[2] = iRotateLeft3;
        iArr2[3] = iRotateLeft4;
        this.f = 0;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        int i2 = 0;
        int iRotateLeft = (this.e > 16 ? java.lang.Integer.rotateLeft(this.b[0], 1) + java.lang.Integer.rotateLeft(this.b[1], 7) + java.lang.Integer.rotateLeft(this.b[2], 12) + java.lang.Integer.rotateLeft(this.b[3], 18) : this.b[2] + m) + this.e;
        int i3 = this.f - 4;
        while (i2 <= i3) {
            iRotateLeft = java.lang.Integer.rotateLeft(iRotateLeft + (a(this.c, i2) * k), 17) * l;
            i2 += 4;
        }
        while (i2 < this.f) {
            iRotateLeft = java.lang.Integer.rotateLeft(iRotateLeft + ((this.c[i2] & v60.C1740a.b) * m), 11) * i;
            i2++;
        }
        int i4 = (iRotateLeft ^ (iRotateLeft >>> 15)) * j;
        int i5 = (i4 ^ (i4 >>> 13)) * k;
        return (i5 ^ (i5 >>> 16)) & 4294967295L;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        b();
        this.e = 0;
        this.f = 0;
    }

    @Override // java.util.zip.Checksum
    public void update(int i2) {
        byte[] bArr = this.a;
        bArr[0] = (byte) (i2 & 255);
        update(bArr, 0, 1);
    }

    public g(int i2) {
        this.a = new byte[1];
        this.b = new int[4];
        this.c = new byte[16];
        this.d = i2;
        b();
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i2, int i3) {
        if (i3 <= 0) {
            return;
        }
        this.e += i3;
        int i4 = i2 + i3;
        int i5 = this.f;
        if (i5 + i3 < 16) {
            java.lang.System.arraycopy(bArr, i2, this.c, i5, i3);
            this.f += i3;
            return;
        }
        if (i5 > 0) {
            int i6 = 16 - i5;
            java.lang.System.arraycopy(bArr, i2, this.c, i5, i6);
            c(this.c, 0);
            i2 += i6;
        }
        int i7 = i4 - 16;
        while (i2 <= i7) {
            c(bArr, i2);
            i2 += 16;
        }
        if (i2 < i4) {
            int i8 = i4 - i2;
            this.f = i8;
            java.lang.System.arraycopy(bArr, i2, this.c, 0, i8);
        }
    }
}
