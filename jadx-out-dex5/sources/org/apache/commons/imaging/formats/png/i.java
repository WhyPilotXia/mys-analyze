package org.apache.commons.imaging.formats.png;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {
    public final long[] a = new long[256];
    public boolean b;

    public final long a(long j, byte[] bArr, int i) {
        return f(j, bArr);
    }

    public final int b(byte[] bArr, int i) {
        return (int) (f(4294967295L, bArr) ^ 4294967295L);
    }

    public final long c(long j) {
        return j ^ 4294967295L;
    }

    public final void d() {
        for (int i = 0; i < 256; i++) {
            long j = i;
            for (int i2 = 0; i2 < 8; i2++) {
                j = (1 & j) != 0 ? (j >> 1) ^ 3988292384L : j >> 1;
            }
            this.a[i] = j;
        }
        this.b = true;
    }

    public final long e(byte[] bArr, int i) {
        return f(4294967295L, bArr);
    }

    public final long f(long j, byte[] bArr) {
        if (!this.b) {
            d();
        }
        for (byte b : bArr) {
            j = (j >> 8) ^ this.a[(int) ((b ^ j) & 255)];
        }
        return j;
    }
}
