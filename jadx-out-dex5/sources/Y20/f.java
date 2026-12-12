package Y20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f {
    public static final byte[] a = new byte[0];

    public interface a {
        void a(int i) throws java.io.IOException;
    }

    public interface b {
        int a() throws java.io.IOException;
    }

    public static class c implements Y20.f.b {
        public final java.io.InputStream a;

        public c(java.io.InputStream inputStream) {
            this.a = inputStream;
        }

        @Override // Y20.f.b
        public int a() throws java.io.IOException {
            return this.a.read();
        }
    }

    public static class d implements Y20.f.a {
        public final java.io.OutputStream a;

        public d(java.io.OutputStream outputStream) {
            this.a = outputStream;
        }

        @Override // Y20.f.a
        public void a(int i) throws java.io.IOException {
            this.a.write(i);
        }
    }

    public static void a(int i) {
        if (i > 8) {
            throw new java.lang.IllegalArgumentException("Can't read more than eight bytes into a long value");
        }
    }

    public static long b(Y20.f.b bVar, int i) throws java.io.IOException {
        a(i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            long jA = bVar.a();
            if (jA == -1) {
                throw new java.io.IOException("Premature end of data");
            }
            j |= jA << (i2 * 8);
        }
        return j;
    }

    public static long c(java.io.DataInput dataInput, int i) throws java.io.IOException {
        a(i);
        long unsignedByte = 0;
        for (int i2 = 0; i2 < i; i2++) {
            unsignedByte |= dataInput.readUnsignedByte() << (i2 * 8);
        }
        return unsignedByte;
    }

    public static long d(java.io.InputStream inputStream, int i) throws java.io.IOException {
        a(i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            long j2 = inputStream.read();
            if (j2 == -1) {
                throw new java.io.IOException("Premature end of data");
            }
            j |= j2 << (i2 * 8);
        }
        return j;
    }

    public static long e(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public static long f(byte[] bArr, int i, int i2) {
        a(i2);
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j |= (bArr[i + i3] & 255) << (i3 * 8);
        }
        return j;
    }

    public static void g(Y20.f.a aVar, long j, int i) throws java.io.IOException {
        for (int i2 = 0; i2 < i; i2++) {
            aVar.a((int) (255 & j));
            j >>= 8;
        }
    }

    public static void h(java.io.DataOutput dataOutput, long j, int i) throws java.io.IOException {
        for (int i2 = 0; i2 < i; i2++) {
            dataOutput.write((int) (255 & j));
            j >>= 8;
        }
    }

    public static void i(java.io.OutputStream outputStream, long j, int i) throws java.io.IOException {
        for (int i2 = 0; i2 < i; i2++) {
            outputStream.write((int) (255 & j));
            j >>= 8;
        }
    }

    public static void j(byte[] bArr, long j, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i + i3] = (byte) (255 & j);
            j >>= 8;
        }
    }
}
