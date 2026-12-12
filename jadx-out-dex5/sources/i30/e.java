package i30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {
    public static byte[] a(int i, int i2, byte[] bArr) {
        int i3;
        int i4 = i * i2;
        byte[] bArr2 = new byte[i4 * 4];
        int i5 = (i < 128 || i2 < 128) ? 0 : 4;
        for (int i6 = 1; i6 <= 3; i6++) {
            int i7 = i4;
            int i8 = 0;
            while (i7 > 0) {
                byte b = bArr[i5];
                if ((b & org.apache.commons.compress.archivers.zip.X.y) != 0) {
                    i3 = (b & v60.C1740a.b) + org.chromium.net.M.E4;
                    int i9 = 0;
                    while (i9 < i3) {
                        bArr2[(i8 * 4) + i6] = bArr[i5 + 1];
                        i9++;
                        i8++;
                    }
                    i5 += 2;
                } else {
                    i3 = (b & v60.C1740a.b) + 1;
                    i5++;
                    int i10 = 0;
                    while (i10 < i3) {
                        bArr2[(i8 * 4) + i6] = bArr[i5];
                        i10++;
                        i8++;
                        i5++;
                    }
                }
                i7 -= i3;
            }
        }
        return bArr2;
    }
}
