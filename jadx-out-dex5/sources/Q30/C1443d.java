package q30;

/* renamed from: q30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1443d {
    public int a;
    public int b;
    public int c;
    public Z20.p d;
    public final q30.f e;

    public C1443d(q30.C1442c c1442c) throws Z20.i {
        this.b = -1;
        this.c = -1;
        c1442c = c1442c == null ? new q30.C1442c() : c1442c;
        this.a = 1;
        if (c1442c.j() == 0) {
            this.a = 0;
        }
        if (this.a == 0) {
            this.e = new q30.f(false);
        } else {
            this.e = new q30.f(true);
        }
        this.b = c1442c.i();
        this.c = c1442c.k();
        Z20.p pVarC = c1442c.c();
        this.d = pVarC;
        if (pVarC == null) {
            this.d = Z20.p.b(72.0d, 72.0d);
        }
    }

    public void a(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream) throws java.io.IOException {
        int i;
        int i2;
        int i3;
        int entry;
        int entry2;
        M30.q qVarL = new M30.o().l(bufferedImage, 256);
        b30.e eVar = new b30.e(outputStream, java.nio.ByteOrder.LITTLE_ENDIAN);
        if (qVarL != null && (i3 = this.b) != 24 && i3 != 32) {
            if (qVarL.length() > 16 || this.b == 8) {
                i2 = 8;
            } else if (qVarL.length() <= 8 && this.b != 4) {
                if (qVarL.length() > 4 || this.b == 3) {
                    i = 3;
                } else {
                    if (qVarL.length() <= 2 && this.b != 2) {
                        boolean z = qVarL.length() < 1 || (entry2 = qVarL.getEntry(0)) == 0 || entry2 == 16777215;
                        if (qVarL.length() == 2 && (entry = qVarL.getEntry(1)) != 0 && entry != 16777215) {
                            z = false;
                        }
                        if (z) {
                            i2 = 1;
                            i = 1;
                        }
                    } else if (this.c != 2) {
                        i2 = 2;
                    }
                    i = 2;
                }
                i2 = 1;
            } else if (this.c == 1) {
                i2 = 4;
            } else {
                i = 4;
                i2 = 1;
            }
            i = 1;
        } else if (this.b == 32) {
            i2 = 32;
            i = 1;
        } else {
            i = 3;
            i2 = 8;
        }
        int width = ((bufferedImage.getWidth() * i2) + 7) / 8;
        if (width % 2 != 0) {
            width++;
        }
        byte[] bArr = new byte[48];
        int i4 = 0;
        for (int i5 = 16; i4 < i5; i5 = 16) {
            int entry3 = i4 < qVarL.length() ? qVarL.getEntry(i4) : 0;
            int i6 = i4 * 3;
            bArr[i6] = (byte) ((entry3 >> 16) & 255);
            bArr[i6 + 1] = (byte) ((entry3 >> 8) & 255);
            bArr[i6 + 2] = (byte) (entry3 & 255);
            i4++;
        }
        eVar.write(10);
        eVar.write((i2 == 1 && i == 1) ? 3 : 5);
        eVar.write(this.a);
        eVar.write(i2);
        eVar.d(0);
        eVar.d(0);
        eVar.d(bufferedImage.getWidth() - 1);
        eVar.d(bufferedImage.getHeight() - 1);
        eVar.d((short) java.lang.Math.round(this.d.h()));
        eVar.d((short) java.lang.Math.round(this.d.o()));
        eVar.write(bArr);
        eVar.write(0);
        eVar.write(i);
        eVar.d(width);
        eVar.d(1);
        eVar.d(0);
        eVar.d(0);
        eVar.write(new byte[54]);
        if (i2 == 32) {
            c(bufferedImage, width, eVar);
        } else {
            b(bufferedImage, i2, i, width, qVarL, eVar);
        }
        if (i2 == 8 && i == 1) {
            eVar.write(12);
            int i7 = 0;
            while (i7 < 256) {
                int entry4 = i7 < qVarL.length() ? qVarL.getEntry(i7) : 0;
                eVar.write((entry4 >> 16) & 255);
                eVar.write((entry4 >> 8) & 255);
                eVar.write(entry4 & 255);
                i7++;
            }
        }
    }

    public final void b(java.awt.image.BufferedImage bufferedImage, int i, int i2, int i3, M30.q qVar, b30.e eVar) throws java.io.IOException {
        byte[] bArr = new byte[i3];
        byte[] bArr2 = new byte[i3];
        byte[] bArr3 = new byte[i3];
        byte[] bArr4 = new byte[i3];
        byte[][] bArr5 = {bArr, bArr2, bArr3, bArr4};
        byte b = 0;
        int i4 = 0;
        while (i4 < bufferedImage.getHeight()) {
            for (int i5 = b; i5 < i2; i5++) {
                java.util.Arrays.fill(bArr5[i5], b);
            }
            int i6 = X50.r.q;
            if (i == 1 && i2 == 1) {
                for (int i7 = b; i7 < bufferedImage.getWidth(); i7++) {
                    int i8 = i7 >>> 3;
                    bArr[i8] = (byte) (bArr[i8] | (((bufferedImage.getRGB(i7, i4) & X50.r.q) == 0 ? 0 : 1) << (7 - (i7 & 7))));
                }
            } else if (i == 1 && i2 == 2) {
                int i9 = 0;
                while (i9 < bufferedImage.getWidth()) {
                    int iA = qVar.a(bufferedImage.getRGB(i9, i4) & i6);
                    int i10 = i9 >>> 3;
                    int i11 = 7 - (i9 & 7);
                    bArr[i10] = (byte) (bArr[i10] | ((iA & 1) << i11));
                    bArr2[i10] = (byte) (bArr2[i10] | (((iA & 2) >> 1) << i11));
                    i9++;
                    i6 = X50.r.q;
                }
            } else if (i == 1 && i2 == 3) {
                for (int i12 = 0; i12 < bufferedImage.getWidth(); i12++) {
                    int iA2 = qVar.a(bufferedImage.getRGB(i12, i4) & X50.r.q);
                    int i13 = i12 >>> 3;
                    int i14 = 7 - (i12 & 7);
                    bArr[i13] = (byte) (bArr[i13] | ((iA2 & 1) << i14));
                    bArr2[i13] = (byte) (bArr2[i13] | (((iA2 & 2) >> 1) << i14));
                    bArr3[i13] = (byte) (bArr3[i13] | (((iA2 & 4) >> 2) << i14));
                }
            } else if (i == 1 && i2 == 4) {
                for (int i15 = 0; i15 < bufferedImage.getWidth(); i15++) {
                    int iA3 = qVar.a(bufferedImage.getRGB(i15, i4) & X50.r.q);
                    int i16 = i15 >>> 3;
                    int i17 = 7 - (i15 & 7);
                    bArr[i16] = (byte) (bArr[i16] | ((iA3 & 1) << i17));
                    bArr2[i16] = (byte) (bArr2[i16] | (((iA3 & 2) >> 1) << i17));
                    bArr3[i16] = (byte) (bArr3[i16] | (((iA3 & 4) >> 2) << i17));
                    bArr4[i16] = (byte) (bArr4[i16] | (((iA3 & 8) >> 3) << i17));
                }
            } else if (i == 2 && i2 == 1) {
                for (int i18 = 0; i18 < bufferedImage.getWidth(); i18++) {
                    int i19 = i18 >>> 2;
                    bArr[i19] = (byte) ((qVar.a(bufferedImage.getRGB(i18, i4) & X50.r.q) << ((3 - (i18 & 3)) * 2)) | bArr[i19]);
                }
            } else if (i == 4 && i2 == 1) {
                for (int i20 = 0; i20 < bufferedImage.getWidth(); i20++) {
                    int i21 = i20 >>> 1;
                    bArr[i21] = (byte) (bArr[i21] | (qVar.a(bufferedImage.getRGB(i20, i4) & X50.r.q) << ((1 - (i20 & 1)) * 4)));
                }
            } else if (i == 8 && i2 == 1) {
                for (int i22 = 0; i22 < bufferedImage.getWidth(); i22++) {
                    bArr[i22] = (byte) qVar.a(bufferedImage.getRGB(i22, i4) & X50.r.q);
                }
            } else if (i == 8 && i2 == 3) {
                for (int i23 = 0; i23 < bufferedImage.getWidth(); i23++) {
                    int rgb = bufferedImage.getRGB(i23, i4);
                    bArr[i23] = (byte) (rgb >>> 16);
                    bArr2[i23] = (byte) (rgb >>> 8);
                    bArr3[i23] = (byte) rgb;
                }
            }
            for (int i24 = 0; i24 < i2; i24++) {
                this.e.b(eVar, bArr5[i24]);
            }
            i4++;
            b = 0;
        }
        this.e.a(eVar);
    }

    public final void c(java.awt.image.BufferedImage bufferedImage, int i, b30.e eVar) throws java.io.IOException {
        int width = bufferedImage.getWidth();
        int[] iArr = new int[width];
        byte[] bArr = new byte[i * 4];
        for (int i2 = 0; i2 < bufferedImage.getHeight(); i2++) {
            bufferedImage.getRGB(0, i2, bufferedImage.getWidth(), 1, iArr, 0, bufferedImage.getWidth());
            for (int i3 = 0; i3 < width; i3++) {
                int i4 = i3 * 4;
                int i5 = iArr[i3];
                bArr[i4] = (byte) i5;
                bArr[i4 + 1] = (byte) (i5 >> 8);
                bArr[i4 + 2] = (byte) (i5 >> 16);
                bArr[i4 + 3] = 0;
            }
            this.e.b(eVar, bArr);
        }
        this.e.a(eVar);
    }
}
