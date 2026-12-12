package f30;

/* renamed from: f30.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0857j extends f30.AbstractC0859l {
    public int e;
    public int f;
    public int g;

    public C0857j(f30.C0848a c0848a, byte[] bArr, byte[] bArr2) {
        super(c0848a, bArr, bArr2);
    }

    @Override // f30.AbstractC0859l
    public int c() throws Z20.h, java.io.IOException {
        int i = this.a.j;
        if (i == 1 || i == 4) {
            int i2 = this.f;
            if (i2 < i) {
                if (i2 != 0) {
                    throw new Z20.h("Unexpected leftover bits: " + this.f + K50.c.r + this.a.j);
                }
                this.f = i2 + 8;
                byte[] bArr = this.c;
                int i3 = this.e;
                this.g = bArr[i3] & v60.C1740a.b;
                this.e = i3 + 1;
            }
            int i4 = this.g;
            int i5 = ((1 << i) - 1) & (i4 >> (8 - i));
            this.g = (i4 << i) & 255;
            this.f -= i;
            return a(i5);
        }
        if (i == 8) {
            int iA = a(this.c[this.e] & v60.C1740a.b);
            this.e++;
            return iA;
        }
        if (i == 16) {
            int iM = b30.C0522d.m("Pixel", this.d, "BMP Image Data", java.nio.ByteOrder.LITTLE_ENDIAN);
            int i6 = (((iM >> 10) & 31) << 19) | (-16777216) | (((iM >> 5) & 31) << 11) | ((iM & 31) << 3);
            this.e += 2;
            return i6;
        }
        if (i == 24) {
            byte[] bArr2 = this.c;
            int i7 = this.e;
            int i8 = ((bArr2[i7 + 2] & v60.C1740a.b) << 16) | (-16777216) | ((bArr2[i7 + 1] & v60.C1740a.b) << 8) | (bArr2[i7] & v60.C1740a.b);
            this.e = i7 + 3;
            return i8;
        }
        if (i != 32) {
            throw new Z20.h("Unknown BitsPerPixel: " + this.a.j);
        }
        byte[] bArr3 = this.c;
        int i9 = this.e;
        int i10 = ((bArr3[i9 + 2] & v60.C1740a.b) << 16) | (-16777216) | ((bArr3[i9 + 1] & v60.C1740a.b) << 8) | (bArr3[i9] & v60.C1740a.b);
        this.e = i9 + 4;
        return i10;
    }

    @Override // f30.AbstractC0859l
    public void d() throws Z20.h, java.io.IOException {
        this.f = 0;
        while (this.e % 4 != 0) {
            b30.C0522d.r("Pixel", this.d, "BMP Image Data");
            this.e++;
        }
    }
}
