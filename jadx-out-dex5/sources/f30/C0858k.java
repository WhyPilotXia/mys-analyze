package f30;

/* renamed from: f30.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0858k extends f30.AbstractC0855h {
    public static final java.util.logging.Logger e = java.util.logging.Logger.getLogger(f30.C0858k.class.getName());

    public C0858k(f30.C0848a c0848a, byte[] bArr, byte[] bArr2) {
        super(c0848a, bArr, bArr2);
    }

    @Override // f30.AbstractC0855h
    public void b(b30.j jVar) throws Z20.h, java.io.IOException {
        f30.C0848a c0848a = this.a;
        int i = c0848a.g;
        int i2 = c0848a.h;
        int iR = i2 - 1;
        boolean z = false;
        int iR2 = 0;
        while (!z) {
            int iR3 = b30.C0522d.r("RLE (" + iR2 + "," + iR + ") a", this.d, "BMP: Bad RLE") & v60.C1740a.b;
            int iR4 = b30.C0522d.r("RLE (" + iR2 + "," + iR + ") b", this.d, "BMP: Bad RLE") & v60.C1740a.b;
            if (iR3 != 0) {
                iR2 += e(c(iR4), iR3, iR2, iR, i, i2, jVar);
            } else if (iR4 == 0) {
                iR--;
                iR2 = 0;
            } else if (iR4 == 1) {
                z = true;
            } else if (iR4 != 2) {
                int iD = d();
                int i3 = iR4 / iD;
                if (iR4 % iD > 0) {
                    i3++;
                }
                if (i3 % 2 != 0) {
                    i3++;
                }
                byte[] bArrU = b30.C0522d.u("bytes", this.d, i3, "RLE: Absolute Mode");
                int i4 = 0;
                int i5 = iR2;
                int i6 = iR4;
                while (i6 > 0) {
                    int iE = e(c(bArrU[i4] & v60.C1740a.b), java.lang.Math.min(i6, iD), i5, iR, i, i2, jVar);
                    i5 += iE;
                    i6 -= iE;
                    i4++;
                    iD = iD;
                }
                iR2 = i5;
            } else {
                iR2 += b30.C0522d.r("RLE deltaX", this.d, "BMP: Bad RLE") & v60.C1740a.b;
                iR -= b30.C0522d.r("RLE deltaY", this.d, "BMP: Bad RLE") & v60.C1740a.b;
            }
        }
    }

    public final int[] c(int i) throws Z20.h {
        int i2 = this.a.j;
        if (i2 == 8) {
            return new int[]{a(i)};
        }
        if (i2 == 4) {
            return new int[]{a(i >> 4), a(i & 15)};
        }
        throw new Z20.h("BMP RLE: bad BitsPerPixel: " + this.a.j);
    }

    public final int d() throws Z20.h {
        int i = this.a.j;
        if (i == 8) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        throw new Z20.h("BMP RLE: bad BitsPerPixel: " + this.a.j);
    }

    public final int e(int[] iArr, int i, int i2, int i3, int i4, int i5, b30.j jVar) {
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            if (i2 < 0 || i2 >= i4 || i3 < 0 || i3 >= i5) {
                e.fine("skipping bad pixel (" + i2 + "," + i3 + ")");
            } else {
                jVar.j(i2, i3, iArr[i7 % iArr.length]);
            }
            i2++;
            i6++;
        }
        return i6;
    }
}
