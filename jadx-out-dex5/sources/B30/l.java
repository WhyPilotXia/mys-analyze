package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l {
    public byte[] a(byte[] bArr) throws java.io.IOException {
        int iD;
        int i;
        int iC;
        b30.h hVar = new b30.h(bArr.length * 2);
        int i2 = 0;
        while (i2 < bArr.length) {
            try {
                int iC2 = c(bArr, i2);
                if (iC2 == i2) {
                    int iMin = java.lang.Math.min(d(bArr, iC2), 128);
                    hVar.write(-(iMin - 1));
                    hVar.write(bArr[i2]);
                    i2 += iMin;
                } else {
                    int length = iC2 - i2;
                    if (iC2 > 0 && (iD = d(bArr, iC2)) < 3 && (iC = c(bArr, (i = i2 + length + iD))) != i) {
                        length = iC - i2;
                        iC2 = iC;
                    }
                    if (iC2 < 0) {
                        length = bArr.length - i2;
                    }
                    int iMin2 = java.lang.Math.min(length, 128);
                    hVar.write(iMin2 - 1);
                    for (int i3 = 0; i3 < iMin2; i3++) {
                        hVar.write(bArr[i2]);
                        i2++;
                    }
                }
            } catch (java.lang.Throwable th) {
                try {
                    hVar.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] bArrB = hVar.b();
        hVar.close();
        return bArrB;
    }

    public byte[] b(byte[] bArr, int i) throws Z20.h {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            if (i3 >= bArr.length) {
                throw new Z20.h("Tiff: Unpack bits source exhausted: " + i3 + ", done + " + i2 + ", expected + " + i);
            }
            int i4 = i3 + 1;
            int i5 = bArr[i3];
            if (i5 >= 0 && i5 <= 127) {
                int i6 = i5 + 1;
                i2 += i6;
                int i7 = 0;
                while (i7 < i6) {
                    byteArrayOutputStream.write(bArr[i4]);
                    i7++;
                    i4++;
                }
            } else if (i5 >= -127 && i5 <= -1) {
                i3 += 2;
                byte b = bArr[i4];
                int i8 = (-i5) + 1;
                i2 += i8;
                for (int i9 = 0; i9 < i8; i9++) {
                    byteArrayOutputStream.write(b);
                }
            } else if (i5 == -128) {
                throw new Z20.h("Packbits: " + i5);
            }
            i3 = i4;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final int c(byte[] bArr, int i) {
        if (i >= bArr.length) {
            return -1;
        }
        byte b = bArr[i];
        int i2 = i + 1;
        while (i2 < bArr.length) {
            byte b2 = bArr[i2];
            if (b2 == b) {
                return i2 - 1;
            }
            i2++;
            b = b2;
        }
        return -1;
    }

    public final int d(byte[] bArr, int i) {
        byte b = bArr[i];
        int i2 = i + 1;
        while (i2 < bArr.length && bArr[i2] == b) {
            i2++;
        }
        return i2 - i;
    }
}
