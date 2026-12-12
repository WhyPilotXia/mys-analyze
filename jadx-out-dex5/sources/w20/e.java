package w20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public static long a(byte[] bArr, boolean z) {
        if (bArr.length % 2 != 0) {
            throw new java.lang.UnsupportedOperationException();
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        if (!z) {
            for (int i = 0; i < length; i += 2) {
                byte b = bArr2[i];
                int i2 = i + 1;
                bArr2[i] = bArr2[i2];
                bArr2[i2] = b;
            }
        }
        long j = bArr2[0] & v60.C1740a.b;
        for (int i3 = 1; i3 < length; i3++) {
            j = (j << 8) | (bArr2[i3] & v60.C1740a.b);
        }
        return j;
    }

    public static long b(long j) {
        return j & 61440;
    }

    public static byte[] c(long j, int i, boolean z) {
        byte[] bArr = new byte[i];
        if (i % 2 != 0 || i < 2) {
            throw new java.lang.UnsupportedOperationException();
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            bArr[i2] = (byte) (255 & j);
            j >>= 8;
        }
        if (!z) {
            for (int i3 = 0; i3 < i; i3 += 2) {
                byte b = bArr[i3];
                int i4 = i3 + 1;
                bArr[i3] = bArr[i4];
                bArr[i4] = b;
            }
        }
        return bArr;
    }
}
