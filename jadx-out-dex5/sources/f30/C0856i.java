package f30;

/* renamed from: f30.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0856i extends f30.AbstractC0859l {
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public int m;

    public C0856i(f30.C0848a c0848a, byte[] bArr, byte[] bArr2) {
        super(c0848a, bArr, bArr2);
        int i = c0848a.q;
        this.i = i;
        int i2 = c0848a.r;
        this.j = i2;
        int i3 = c0848a.s;
        this.k = i3;
        int i4 = c0848a.t;
        this.l = i4;
        this.e = e(i);
        this.f = e(i2);
        this.g = e(i3);
        this.h = i4 != 0 ? e(i4) : 0;
    }

    @Override // f30.AbstractC0859l
    public int c() throws Z20.h, java.io.IOException {
        int iM;
        int i = this.a.j;
        if (i == 8) {
            byte[] bArr = this.c;
            int i2 = this.m;
            iM = bArr[i2] & v60.C1740a.b;
            this.m = i2 + 1;
        } else if (i == 16) {
            iM = b30.C0522d.m("Pixel", this.d, "BMP Image Data", java.nio.ByteOrder.LITTLE_ENDIAN);
            this.m += 2;
        } else if (i == 24) {
            iM = b30.C0522d.n("Pixel", this.d, "BMP Image Data", java.nio.ByteOrder.LITTLE_ENDIAN);
            this.m += 3;
        } else {
            if (i != 32) {
                throw new Z20.h("Unknown BitsPerPixel: " + this.a.j);
            }
            iM = b30.C0522d.o("Pixel", this.d, "BMP Image Data", java.nio.ByteOrder.LITTLE_ENDIAN);
            this.m += 4;
        }
        int i3 = this.i & iM;
        int i4 = this.j & iM;
        int i5 = this.k & iM;
        int i6 = this.l;
        int i7 = i6 != 0 ? i6 & iM : 255;
        int i8 = this.e;
        int i9 = i8 >= 0 ? i3 >> i8 : i3 << (-i8);
        int i10 = this.f;
        int i11 = i10 >= 0 ? i4 >> i10 : i4 << (-i10);
        int i12 = this.g;
        int i13 = i12 >= 0 ? i5 >> i12 : i5 << (-i12);
        int i14 = this.h;
        return (i9 << 16) | ((i14 >= 0 ? i7 >> i14 : i7 << (-i14)) << 24) | (i11 << 8) | i13;
    }

    @Override // f30.AbstractC0859l
    public void d() throws Z20.h, java.io.IOException {
        while (this.m % 4 != 0) {
            b30.C0522d.r("Pixel", this.d, "BMP Image Data");
            this.m++;
        }
    }

    public final int e(int i) {
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = 0;
        while ((i & 1) == 0) {
            i = (i >> 1) & Integer.MAX_VALUE;
            i3++;
        }
        while ((i & 1) == 1) {
            i = (i >> 1) & Integer.MAX_VALUE;
            i2++;
        }
        return i3 - (8 - i2);
    }
}
