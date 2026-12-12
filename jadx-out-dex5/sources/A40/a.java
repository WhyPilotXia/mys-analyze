package A40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static final int j = 1024;
    public static final int k = 16;
    public static final int l = 1040;
    public static final int m = 4096;
    public static final int n = 4160;
    public java.io.InputStream d;
    public boolean e;
    public long f;
    public int g;
    public int h;
    public final byte[] a = new byte[n];
    public final int[] b = new int[1040];
    public final A40.i c = new A40.i();
    public int i = 0;

    public static void a(A40.a aVar, boolean z) {
        if (aVar.e) {
            int i = ((aVar.h << 2) + ((aVar.g + 7) >> 3)) - 8;
            int i2 = aVar.i;
            if (i > i2) {
                throw new A40.c("Read after end");
            }
            if (z && i != i2) {
                throw new A40.c("Unused bytes after end");
            }
        }
    }

    public static void b(A40.a aVar) throws java.io.IOException {
        java.io.InputStream inputStream = aVar.d;
        aVar.d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public static void c(A40.a aVar, byte[] bArr, int i, int i2) throws java.io.IOException {
        if ((aVar.g & 7) != 0) {
            throw new A40.c("Unaligned copyBytes");
        }
        while (true) {
            int i3 = aVar.g;
            if (i3 == 64 || i2 == 0) {
                break;
            }
            bArr[i] = (byte) (aVar.f >>> i3);
            aVar.g = i3 + 8;
            i2--;
            i++;
        }
        if (i2 == 0) {
            return;
        }
        int iMin = java.lang.Math.min(f(aVar), i2 >> 2);
        if (iMin > 0) {
            int i4 = iMin << 2;
            java.lang.System.arraycopy(aVar.a, aVar.h << 2, bArr, i, i4);
            i += i4;
            i2 -= i4;
            aVar.h += iMin;
        }
        if (i2 == 0) {
            return;
        }
        if (f(aVar) <= 0) {
            while (i2 > 0) {
                try {
                    int i5 = aVar.d.read(bArr, i, i2);
                    if (i5 == -1) {
                        throw new A40.c("Unexpected end of input");
                    }
                    i += i5;
                    i2 -= i5;
                } catch (java.io.IOException e) {
                    throw new A40.c("Failed to read input", e);
                }
            }
            return;
        }
        d(aVar);
        while (i2 != 0) {
            long j2 = aVar.f;
            int i6 = aVar.g;
            bArr[i] = (byte) (j2 >>> i6);
            aVar.g = i6 + 8;
            i2--;
            i++;
        }
        a(aVar, false);
    }

    public static void d(A40.a aVar) {
        int i = aVar.g;
        if (i >= 32) {
            int[] iArr = aVar.b;
            aVar.h = aVar.h + 1;
            aVar.f = (iArr[r3] << 32) | (aVar.f >>> 32);
            aVar.g = i - 32;
        }
    }

    public static void e(A40.a aVar, java.io.InputStream inputStream) throws java.io.IOException {
        if (aVar.d != null) {
            throw new java.lang.IllegalStateException("Bit reader already has associated input stream");
        }
        A40.i.b(aVar.c, aVar.a, aVar.b);
        aVar.d = inputStream;
        aVar.f = 0L;
        aVar.g = 64;
        aVar.h = 1024;
        aVar.e = false;
        h(aVar);
    }

    public static int f(A40.a aVar) {
        return (aVar.e ? (aVar.i + 3) >> 2 : 1024) - aVar.h;
    }

    public static void g(A40.a aVar) {
        int i = (64 - aVar.g) & 7;
        if (i != 0 && i(aVar, i) != 0) {
            throw new A40.c("Corrupted padding bits");
        }
    }

    public static void h(A40.a aVar) throws java.io.IOException {
        j(aVar);
        a(aVar, false);
        d(aVar);
        d(aVar);
    }

    public static int i(A40.a aVar, int i) {
        d(aVar);
        long j2 = aVar.f;
        int i2 = aVar.g;
        int i3 = ((int) (j2 >>> i2)) & ((1 << i) - 1);
        aVar.g = i2 + i;
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        r4.e = true;
        r4.i = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        r1 = r1 + 3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void j(A40.a aVar) throws java.io.IOException {
        int i = aVar.h;
        if (i <= 1015) {
            return;
        }
        if (aVar.e) {
            if (f(aVar) < -2) {
                throw new A40.c("No more input");
            }
            return;
        }
        int i2 = i << 2;
        int i3 = 4096 - i2;
        byte[] bArr = aVar.a;
        java.lang.System.arraycopy(bArr, i2, bArr, 0, i3);
        aVar.h = 0;
        while (true) {
            if (i3 >= 4096) {
                break;
            }
            try {
                int i4 = aVar.d.read(aVar.a, i3, 4096 - i3);
                if (i4 <= 0) {
                    break;
                } else {
                    i3 += i4;
                }
            } catch (java.io.IOException e) {
                throw new A40.c("Failed to read input", e);
            }
        }
        A40.i.a(aVar.c, i3 >> 2);
    }

    public static void k(A40.a aVar) throws java.io.IOException {
        if (aVar.g == 64) {
            h(aVar);
        }
    }
}
