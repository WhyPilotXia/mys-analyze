package org.apache.commons.compress.archivers.dump;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h {
    public static int a(byte[] bArr) {
        int iC = 0;
        for (int i = 0; i < 256; i++) {
            iC += c(bArr, i * 4);
        }
        return org.apache.commons.compress.archivers.dump.b.g - (iC - c(bArr, 28));
    }

    public static final int b(byte[] bArr, int i) {
        return (int) Y20.f.f(bArr, i, 2);
    }

    public static final int c(byte[] bArr, int i) {
        return (int) Y20.f.f(bArr, i, 4);
    }

    public static final long d(byte[] bArr, int i) {
        return Y20.f.f(bArr, i, 8);
    }

    public static java.lang.String e(org.apache.commons.compress.archivers.zip.Y y, byte[] bArr, int i, int i2) throws java.io.IOException {
        return y.decode(java.util.Arrays.copyOfRange(bArr, i, i2 + i));
    }

    public static final int f(byte[] bArr) {
        return c(bArr, 20);
    }

    public static final boolean g(byte[] bArr) {
        return c(bArr, 24) == 60012 && c(bArr, 28) == a(bArr);
    }
}
