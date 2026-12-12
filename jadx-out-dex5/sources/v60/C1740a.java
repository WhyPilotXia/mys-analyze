package v60;

/* renamed from: v60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1740a {
    public static final byte a = 61;
    public static final byte b = -1;
    public static final byte c = -2;
    public static final byte d = -3;
    public static final byte[] e = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".getBytes(java.nio.charset.StandardCharsets.UTF_8);
    public static final byte[] f;

    static {
        byte[] bArr = new byte[128];
        f = bArr;
        java.util.Arrays.fill(bArr, (byte) -3);
        for (int i = 0; i < 64; i++) {
            f[e[i]] = (byte) i;
        }
        byte[] bArr2 = f;
        bArr2[61] = -1;
        bArr2[9] = -2;
        bArr2[10] = -2;
        bArr2[13] = -2;
        bArr2[32] = -2;
    }

    public static byte[] a(java.lang.String str) {
        byte[] bytes = str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        return b(bytes, 0, bytes.length);
    }

    public static byte[] b(byte[] bArr, int i, int i2) {
        int i3 = (i2 * 3) / 4;
        byte[] bArr2 = new byte[i3];
        byte[] bArr3 = new byte[4];
        int i4 = 0;
        int iC = 0;
        for (int i5 = i; i5 < i + i2; i5++) {
            byte b2 = (byte) (bArr[i5] & 127);
            byte b3 = f[b2];
            if (-1 <= b3) {
                int i6 = i4 + 1;
                bArr3[i4] = b2;
                if (i6 > 3) {
                    iC += c(bArr3, 0, bArr2, iC);
                    if (b2 == 61) {
                        break;
                    }
                    i4 = 0;
                } else {
                    i4 = i6;
                }
            } else if (b3 != -2) {
                throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().A, java.lang.Integer.valueOf(i5), java.lang.Integer.valueOf(bArr[i5] & b)));
            }
        }
        if (i3 == iC) {
            return bArr2;
        }
        byte[] bArr4 = new byte[iC];
        java.lang.System.arraycopy(bArr2, 0, bArr4, 0, iC);
        return bArr4;
    }

    public static int c(byte[] bArr, int i, byte[] bArr2, int i2) {
        byte b2 = bArr[i + 2];
        if (b2 == 61) {
            byte[] bArr3 = f;
            bArr2[i2] = (byte) ((((bArr3[bArr[i + 1]] & b) << 12) | ((bArr3[bArr[i]] & b) << 18)) >>> 16);
            return 1;
        }
        byte b3 = bArr[i + 3];
        if (b3 == 61) {
            byte[] bArr4 = f;
            int i3 = ((bArr4[bArr[i + 1]] & b) << 12) | ((bArr4[bArr[i]] & b) << 18) | ((bArr4[b2] & b) << 6);
            bArr2[i2] = (byte) (i3 >>> 16);
            bArr2[i2 + 1] = (byte) (i3 >>> 8);
            return 2;
        }
        byte[] bArr5 = f;
        int i4 = ((bArr5[bArr[i + 1]] & b) << 12) | ((bArr5[bArr[i]] & b) << 18) | ((bArr5[b2] & b) << 6) | (bArr5[b3] & b);
        bArr2[i2] = (byte) (i4 >> 16);
        bArr2[i2 + 1] = (byte) (i4 >> 8);
        bArr2[i2 + 2] = (byte) i4;
        return 3;
    }

    public static void d(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (i2 == 1) {
            i |= (bArr[i] << 24) >>> 8;
        } else {
            if (i2 != 2) {
                i = i2 == 3 ? (bArr[i + 2] << 24) >>> 24 : 0;
            }
            i |= (bArr[i + 1] << 24) >>> 16;
            i |= (bArr[i] << 24) >>> 8;
        }
        if (i2 == 1) {
            byte[] bArr3 = e;
            bArr2[i3] = bArr3[i >>> 18];
            bArr2[i3 + 1] = bArr3[(i >>> 12) & 63];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
            return;
        }
        if (i2 == 2) {
            byte[] bArr4 = e;
            bArr2[i3] = bArr4[i >>> 18];
            bArr2[i3 + 1] = bArr4[(i >>> 12) & 63];
            bArr2[i3 + 2] = bArr4[(i >>> 6) & 63];
            bArr2[i3 + 3] = 61;
            return;
        }
        if (i2 != 3) {
            return;
        }
        byte[] bArr5 = e;
        bArr2[i3] = bArr5[i >>> 18];
        bArr2[i3 + 1] = bArr5[(i >>> 12) & 63];
        bArr2[i3 + 2] = bArr5[(i >>> 6) & 63];
        bArr2[i3 + 3] = bArr5[i & 63];
    }

    public static java.lang.String e(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public static java.lang.String f(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[((i2 * 4) / 3) + (i2 % 3 > 0 ? 4 : 0)];
        int i3 = i2 - 2;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            d(bArr, i4 + i, 3, bArr2, i5);
            i4 += 3;
            i5 += 4;
        }
        if (i4 < i2) {
            d(bArr, i + i4, i2 - i4, bArr2, i5);
            i5 += 4;
        }
        return new java.lang.String(bArr2, 0, i5, java.nio.charset.StandardCharsets.UTF_8);
    }
}
