package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a {
    public final byte[] a;
    public final int b;
    public final int c;

    public a(byte[] bArr, int i, int i2) {
        this.a = (byte[]) bArr.clone();
        this.b = i;
        this.c = i2;
    }

    public int a(int i, int i2) throws Z20.h {
        int i3 = this.b * i;
        int i4 = this.c;
        int i5 = ((i2 * i4) + i3) >> 3;
        if (i4 == 8) {
            return this.a[i5] & v60.C1740a.b;
        }
        if (i4 < 8) {
            return ((1 << i4) - 1) & ((this.a[i5] & v60.C1740a.b) >> (8 - ((i3 & 7) + i4)));
        }
        if (i4 == 16) {
            byte[] bArr = this.a;
            return (bArr[i5 + 1] & v60.C1740a.b) | ((bArr[i5] & v60.C1740a.b) << 8);
        }
        throw new Z20.h("PNG: bad BitDepth: " + this.c);
    }

    public int b(int i, int i2) throws Z20.h {
        int iA = a(i, i2);
        int i3 = this.c;
        int i4 = 8 - i3;
        if (i4 > 0) {
            iA = (iA * 255) / ((1 << i3) - 1);
        } else if (i4 < 0) {
            iA >>= -i4;
        }
        return iA & 255;
    }
}
