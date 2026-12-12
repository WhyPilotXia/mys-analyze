package b30;

/* renamed from: b30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0522d {
    public static final java.util.logging.Logger a = java.util.logging.Logger.getLogger(b30.C0522d.class.getName());

    public static boolean A(byte[] bArr, b30.C0520b c0520b) {
        if (bArr == null || bArr.length < c0520b.d()) {
            return false;
        }
        for (int i = 0; i < c0520b.d(); i++) {
            if (bArr[i] != c0520b.c(i)) {
                return false;
            }
        }
        return true;
    }

    public static boolean B(byte[] bArr, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length > bArr.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr2[i] != bArr[i]) {
                return false;
            }
        }
        return true;
    }

    public static int a(char c, char c2, char c3, char c4) {
        return ((c & 255) << 24) | ((c2 & 255) << 16) | ((c3 & 255) << 8) | (c4 & 255);
    }

    public static boolean b(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        if (bArr.length < i + i3 || bArr2.length < i2 + i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i + i4] != bArr2[i2 + i4]) {
                return false;
            }
        }
        return true;
    }

    public static void c(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0);
    }

    public static int e(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static byte[] f(java.io.RandomAccessFile randomAccessFile, long j, int i, java.lang.String str) throws java.io.IOException {
        if (i < 0) {
            throw new java.io.IOException(java.lang.String.format("%s, invalid length: %d", str, java.lang.Integer.valueOf(i)));
        }
        byte[] bArr = new byte[i];
        randomAccessFile.seek(j);
        int i2 = 0;
        while (i2 < i) {
            int i3 = randomAccessFile.read(bArr, i2, i - i2);
            if (i3 < 0) {
                throw new java.io.IOException(str);
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] g(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        c(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] h(byte[] bArr, int i) {
        if (i > bArr.length) {
            i = bArr.length;
        }
        return z(bArr, 0, i);
    }

    public static void i(java.lang.String str, byte b) {
        a.finest(str + ": '" + java.lang.Integer.toBinaryString(b & v60.C1740a.b));
    }

    public static void j(java.io.PrintWriter printWriter, java.lang.String str, int i) {
        printWriter.println(str + ": '" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255)) + "'");
    }

    public static void k(java.lang.String str, int i) {
        a.finest(str + ": '" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255)) + "'");
    }

    public static byte[] l(int i) {
        return new byte[]{(byte) (i >> 24), (byte) (i >> 16), (byte) (i >> 8), (byte) i};
    }

    public static int m(java.lang.String str, java.io.InputStream inputStream, java.lang.String str2, java.nio.ByteOrder byteOrder) throws java.io.IOException {
        int i = inputStream.read();
        int i2 = inputStream.read();
        if ((i | i2) >= 0) {
            return byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? (i << 8) | i2 : i | (i2 << 8);
        }
        throw new java.io.IOException(str2);
    }

    public static int n(java.lang.String str, java.io.InputStream inputStream, java.lang.String str2, java.nio.ByteOrder byteOrder) throws java.io.IOException {
        int i = inputStream.read();
        int i2 = inputStream.read();
        int i3 = inputStream.read();
        if ((i | i2 | i3) >= 0) {
            return byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? (i << 16) | (i2 << 8) | i3 : i | (i3 << 16) | (i2 << 8);
        }
        throw new java.io.IOException(str2);
    }

    public static int o(java.lang.String str, java.io.InputStream inputStream, java.lang.String str2, java.nio.ByteOrder byteOrder) throws java.io.IOException {
        int i = inputStream.read();
        int i2 = inputStream.read();
        int i3 = inputStream.read();
        int i4 = inputStream.read();
        if ((i | i2 | i3 | i4) >= 0) {
            return byteOrder == java.nio.ByteOrder.BIG_ENDIAN ? (i << 24) | (i2 << 16) | (i3 << 8) | i4 : i | (i4 << 24) | (i3 << 16) | (i2 << 8);
        }
        throw new java.io.IOException(str2);
    }

    public static void p(java.io.InputStream inputStream, b30.C0520b c0520b, java.lang.String str) throws Z20.h, java.io.IOException {
        for (int i = 0; i < c0520b.d(); i++) {
            int i2 = inputStream.read();
            byte b = (byte) (i2 & 255);
            if (i2 < 0) {
                throw new Z20.h("Unexpected EOF.");
            }
            if (b != c0520b.c(i)) {
                throw new Z20.h(str);
            }
        }
    }

    public static void q(java.io.InputStream inputStream, byte[] bArr, java.lang.String str) throws Z20.h, java.io.IOException {
        for (byte b : bArr) {
            int i = inputStream.read();
            byte b2 = (byte) (i & 255);
            if (i < 0) {
                throw new Z20.h("Unexpected EOF.");
            }
            if (b2 != b) {
                throw new Z20.h(str);
            }
        }
    }

    public static byte r(java.lang.String str, java.io.InputStream inputStream, java.lang.String str2) throws java.io.IOException {
        int i = inputStream.read();
        if (i >= 0) {
            return (byte) (i & 255);
        }
        throw new java.io.IOException(str2);
    }

    public static byte[] s(java.io.InputStream inputStream, int i) throws java.io.IOException {
        return u("", inputStream, i, "Unexpected EOF");
    }

    public static byte[] t(java.lang.String str, java.io.InputStream inputStream, int i) throws java.io.IOException {
        return u(str, inputStream, i, str + " could not be read.");
    }

    public static byte[] u(java.lang.String str, java.io.InputStream inputStream, int i, java.lang.String str2) throws java.io.IOException {
        if (i < 0) {
            throw new java.io.IOException(java.lang.String.format("%s, invalid length: %d", str2, java.lang.Integer.valueOf(i)));
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                throw new java.io.IOException(str2 + " count: " + i3 + " read: " + i2 + " length: " + i);
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] v(java.lang.String str, byte[] bArr, int i) {
        return z(bArr, i, bArr.length - i);
    }

    public static boolean w(int i, java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArrL = l(i);
        while (true) {
            int i2 = 0;
            do {
                int i3 = inputStream.read();
                if (i3 == -1) {
                    return false;
                }
                if (bArrL[i2] == i3) {
                    i2++;
                }
            } while (i2 != bArrL.length);
            return true;
        }
    }

    public static void x(java.io.InputStream inputStream, long j) throws java.io.IOException {
        y(inputStream, j, "Couldn't skip bytes");
    }

    public static void y(java.io.InputStream inputStream, long j, java.lang.String str) throws java.io.IOException {
        long j2 = 0;
        while (j != j2) {
            long jSkip = inputStream.skip(j - j2);
            if (jSkip < 1) {
                throw new java.io.IOException(str + " (" + jSkip + ")");
            }
            j2 += jSkip;
        }
    }

    public static byte[] z(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        java.lang.System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
