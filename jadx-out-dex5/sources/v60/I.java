package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class I {
    public static int a(int i, int i2) {
        int i3 = (i >>> 1) - (i2 >>> 1);
        return i3 != 0 ? i3 : (i & 1) - (i2 & 1);
    }

    public static int b(long j, long j2) {
        long j3 = (j >>> 1) - (j2 >>> 1);
        if (j3 > 0) {
            return 1;
        }
        if (j3 < 0) {
            return -1;
        }
        long j4 = (j & 1) - (j2 & 1);
        if (j4 > 0) {
            return 1;
        }
        return j4 < 0 ? -1 : 0;
    }

    public static int c(byte[] bArr, int i) {
        return (bArr[i + 3] & v60.C1740a.b) | (((((bArr[i] << 8) | (bArr[i + 1] & v60.C1740a.b)) << 8) | (bArr[i + 2] & v60.C1740a.b)) << 8);
    }

    public static long d(byte[] bArr, int i) {
        return (bArr[i + 7] & v60.C1740a.b) | (((((((((((((bArr[i] << 8) | (bArr[i + 1] & v60.C1740a.b)) << 8) | (bArr[i + 2] & v60.C1740a.b)) << 8) | (bArr[i + 3] & v60.C1740a.b)) << 8) | (bArr[i + 4] & v60.C1740a.b)) << 8) | (bArr[i + 5] & v60.C1740a.b)) << 8) | (bArr[i + 6] & v60.C1740a.b)) << 8);
    }

    public static int e(byte[] bArr, int i) {
        return (bArr[i + 1] & v60.C1740a.b) | ((bArr[i] & v60.C1740a.b) << 8);
    }

    public static int f(byte[] bArr, int i) {
        return (bArr[i + 2] & v60.C1740a.b) | ((((bArr[i] & v60.C1740a.b) << 8) | (bArr[i + 1] & v60.C1740a.b)) << 8);
    }

    public static long g(byte[] bArr, int i) {
        return ((bArr[i] & v60.C1740a.b) << 24) | ((((bArr[i + 1] & v60.C1740a.b) << 8) | (bArr[i + 2] & v60.C1740a.b)) << 8) | (bArr[i + 3] & v60.C1740a.b);
    }

    public static long h(byte[] bArr, int i) {
        return g(bArr, i + 4) | (g(bArr, i) << 32);
    }

    public static void i(byte[] bArr, int i, int i2) {
        bArr[i + 1] = (byte) i2;
        bArr[i] = (byte) (i2 >>> 8);
    }

    public static void j(byte[] bArr, int i, int i2) {
        bArr[i + 2] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >>> 8);
        bArr[i] = (byte) (i2 >>> 16);
    }

    public static void k(byte[] bArr, int i, int i2) {
        bArr[i + 3] = (byte) i2;
        bArr[i + 2] = (byte) (i2 >>> 8);
        bArr[i + 1] = (byte) (i2 >>> 16);
        bArr[i] = (byte) (i2 >>> 24);
    }

    public static void l(byte[] bArr, int i, long j) {
        bArr[i + 7] = (byte) j;
        bArr[i + 6] = (byte) (j >>> 8);
        bArr[i + 5] = (byte) (j >>> 16);
        bArr[i + 4] = (byte) (j >>> 24);
        bArr[i + 3] = (byte) (j >>> 32);
        bArr[i + 2] = (byte) (j >>> 40);
        bArr[i + 1] = (byte) (j >>> 48);
        bArr[i] = (byte) (j >>> 56);
    }
}
