package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class r {
    public static final int a = 8024;
    public static final int b = 4096;
    public static final java.nio.file.LinkOption[] c = new java.nio.file.LinkOption[0];
    public static final byte[] d = new byte[4096];

    public static void a(java.io.Closeable closeable) throws java.io.IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (java.io.IOException unused) {
            }
        }
    }

    public static long b(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        return c(inputStream, outputStream, a);
    }

    public static long c(java.io.InputStream inputStream, java.io.OutputStream outputStream, int i) throws java.io.IOException {
        if (i < 1) {
            throw new java.lang.IllegalArgumentException("buffersize must be bigger than 0");
        }
        byte[] bArr = new byte[i];
        long j = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (-1 == i2) {
                return j;
            }
            outputStream.write(bArr, 0, i2);
            j += i2;
        }
    }

    public static void d(java.io.File file, java.io.OutputStream outputStream) throws java.io.IOException {
        java.nio.file.Files.copy(file.toPath(), outputStream);
    }

    public static long e(java.io.InputStream inputStream, long j, java.io.OutputStream outputStream) throws java.io.IOException {
        return f(inputStream, j, outputStream, a);
    }

    public static long f(java.io.InputStream inputStream, long j, java.io.OutputStream outputStream, int i) throws java.io.IOException {
        int i2;
        if (i < 1) {
            throw new java.lang.IllegalArgumentException("buffersize must be bigger than 0");
        }
        int iMin = (int) java.lang.Math.min(i, j);
        byte[] bArr = new byte[iMin];
        long j2 = 0;
        while (j2 < j && -1 != (i2 = inputStream.read(bArr, 0, (int) java.lang.Math.min(j - j2, iMin)))) {
            outputStream.write(bArr, 0, i2);
            j2 += i2;
        }
        return j2;
    }

    public static int g(java.io.File file, byte[] bArr) throws java.io.IOException {
        java.io.InputStream inputStreamNewInputStream = java.nio.file.Files.newInputStream(file.toPath(), new java.nio.file.OpenOption[0]);
        try {
            int i = i(inputStreamNewInputStream, bArr, 0, bArr.length);
            if (inputStreamNewInputStream != null) {
                inputStreamNewInputStream.close();
            }
            return i;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                if (inputStreamNewInputStream != null) {
                    try {
                        inputStreamNewInputStream.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public static int h(java.io.InputStream inputStream, byte[] bArr) throws java.io.IOException {
        return i(inputStream, bArr, 0, bArr.length);
    }

    public static int i(java.io.InputStream inputStream, byte[] bArr, int i, int i2) throws java.io.IOException {
        int i3;
        if (i2 < 0 || i < 0 || (i3 = i2 + i) > bArr.length || i3 < 0) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        int i4 = 0;
        while (i4 != i2) {
            int i5 = inputStream.read(bArr, i + i4, i2 - i4);
            if (i5 == -1) {
                break;
            }
            i4 += i5;
        }
        return i4;
    }

    public static void j(java.nio.channels.ReadableByteChannel readableByteChannel, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
        int iRemaining = byteBuffer.remaining();
        int i = 0;
        while (i < iRemaining) {
            int i2 = readableByteChannel.read(byteBuffer);
            if (i2 <= 0) {
                break;
            } else {
                i += i2;
            }
        }
        if (i < iRemaining) {
            throw new java.io.EOFException();
        }
    }

    public static byte[] k(java.io.InputStream inputStream, int i) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        e(inputStream, i, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] l(java.nio.channels.ReadableByteChannel readableByteChannel, int i) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(java.lang.Math.min(i, a));
        int i2 = 0;
        while (i2 < i) {
            int i3 = readableByteChannel.read(byteBufferAllocate);
            if (i3 <= 0) {
                break;
            }
            byteArrayOutputStream.write(byteBufferAllocate.array(), 0, i3);
            byteBufferAllocate.rewind();
            i2 += i3;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static long m(java.io.InputStream inputStream, long j) throws java.io.IOException {
        int i;
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip == 0) {
                break;
            }
            j2 -= jSkip;
        }
        while (j2 > 0 && (i = i(inputStream, d, 0, (int) java.lang.Math.min(j2, 4096L))) >= 1) {
            j2 -= i;
        }
        return j - j2;
    }

    public static byte[] n(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        b(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
