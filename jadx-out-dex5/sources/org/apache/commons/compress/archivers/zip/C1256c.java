package org.apache.commons.compress.archivers.zip;

/* renamed from: org.apache.commons.compress.archivers.zip.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1256c {
    public static final int b = -1;
    public static final int c = -2;
    public final int[] a;

    public C1256c(int i) {
        if (i < 0 || i > 30) {
            throw new java.lang.IllegalArgumentException("depth must be bigger than 0 and not bigger than 30 but is " + i);
        }
        int[] iArr = new int[(int) ((1 << (i + 1)) - 1)];
        this.a = iArr;
        java.util.Arrays.fill(iArr, -1);
    }

    public static org.apache.commons.compress.archivers.zip.C1256c b(java.io.InputStream inputStream, int i) throws java.io.IOException {
        if (i < 0) {
            throw new java.lang.IllegalArgumentException("totalNumberOfValues must be bigger than 0, is " + i);
        }
        int i2 = inputStream.read() + 1;
        if (i2 == 0) {
            throw new java.io.IOException("Cannot read the size of the encoded tree, unexpected end of stream");
        }
        byte[] bArrK = Y20.r.k(inputStream, i2);
        if (bArrK.length != i2) {
            throw new java.io.EOFException();
        }
        int[] iArr = new int[i];
        int i3 = 0;
        int iMax = 0;
        for (byte b2 : bArrK) {
            int i4 = ((b2 & 240) >> 4) + 1;
            if (i3 + i4 > i) {
                throw new java.io.IOException("Number of values exceeds given total number of values");
            }
            int i5 = (b2 & 15) + 1;
            int i6 = 0;
            while (i6 < i4) {
                iArr[i3] = i5;
                i6++;
                i3++;
            }
            iMax = java.lang.Math.max(iMax, i5);
        }
        int[] iArr2 = new int[i];
        for (int i7 = 0; i7 < i; i7++) {
            iArr2[i7] = i7;
        }
        int[] iArr3 = new int[i];
        int i8 = 0;
        for (int i9 = 0; i9 < i; i9++) {
            for (int i10 = 0; i10 < i; i10++) {
                if (iArr[i10] == i9) {
                    iArr3[i8] = i9;
                    iArr2[i8] = i10;
                    i8++;
                }
            }
        }
        int[] iArr4 = new int[i];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i - 1; i14 >= 0; i14--) {
            i11 += i12;
            int i15 = iArr3[i14];
            if (i15 != i13) {
                i12 = 1 << (16 - i15);
                i13 = i15;
            }
            iArr4[iArr2[i14]] = i11;
        }
        org.apache.commons.compress.archivers.zip.C1256c c1256c = new org.apache.commons.compress.archivers.zip.C1256c(iMax);
        for (int i16 = 0; i16 < i; i16++) {
            int i17 = iArr[i16];
            if (i17 > 0) {
                c1256c.a(0, java.lang.Integer.reverse(iArr4[i16] << 16), i17, i16);
            }
        }
        return c1256c;
    }

    public void a(int i, int i2, int i3, int i4) {
        if (i3 != 0) {
            this.a[i] = -2;
            a((i * 2) + 1 + (i2 & 1), i2 >>> 1, i3 - 1, i4);
            return;
        }
        int[] iArr = this.a;
        if (iArr[i] == -1) {
            iArr[i] = i4;
            return;
        }
        throw new java.lang.IllegalArgumentException("Tree value at index " + i + " has already been assigned (" + this.a[i] + ")");
    }

    public int c(org.apache.commons.compress.archivers.zip.C1257d c1257d) throws java.io.IOException {
        int i = 0;
        while (true) {
            int iR = c1257d.r();
            if (iR == -1) {
                return -1;
            }
            int i2 = (i * 2) + 1 + iR;
            int i3 = this.a[i2];
            if (i3 != -2) {
                if (i3 != -1) {
                    return i3;
                }
                throw new java.io.IOException("The child " + iR + " of node at index " + i + " is not defined");
            }
            i = i2;
        }
    }
}
