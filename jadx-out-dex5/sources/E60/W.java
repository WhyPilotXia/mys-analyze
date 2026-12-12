package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class W extends java.io.InputStream {

    public static class a extends e60.W {
        public final int a;
        public final long b;
        public final java.io.InputStream c;

        public a(int i, long j, java.io.InputStream inputStream) {
            this.a = i;
            this.b = j;
            this.c = inputStream;
        }

        @Override // e60.W
        public int a() {
            return this.a;
        }

        @Override // java.io.InputStream
        public int available() throws java.io.IOException {
            return this.c.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            this.c.close();
        }

        @Override // e60.W
        public long getSize() {
            return this.b;
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.c.mark(i);
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return this.c.markSupported();
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            return this.c.read();
        }

        @Override // java.io.InputStream
        public void reset() throws java.io.IOException {
            this.c.reset();
        }

        @Override // java.io.InputStream
        public long skip(long j) throws java.io.IOException {
            return this.c.skip(j);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            return this.c.read(bArr, i, i2);
        }
    }

    public static class b extends e60.W {
        public final int a;
        public final byte[] b;
        public int c;
        public int d;

        public b(e60.U u) {
            this(u.h(), u.e());
        }

        @Override // e60.W
        public int a() {
            return this.a;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.b.length - this.c;
        }

        @Override // e60.W
        public long getSize() {
            return this.b.length;
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.d = this.c;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            int i = this.c;
            byte[] bArr = this.b;
            if (i == bArr.length) {
                return -1;
            }
            this.c = i + 1;
            return bArr[i] & v60.C1740a.b;
        }

        @Override // java.io.InputStream
        public void reset() {
            this.c = this.d;
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            int iMin = (int) java.lang.Math.min(available(), java.lang.Math.max(0L, j));
            this.c += iMin;
            return iMin;
        }

        public b(int i, byte[] bArr) {
            this.a = i;
            this.b = bArr;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (this.c == this.b.length) {
                return -1;
            }
            int iMin = java.lang.Math.min(available(), i2);
            java.lang.System.arraycopy(this.b, this.c, bArr, i, iMin);
            this.c += iMin;
            return iMin;
        }
    }

    public abstract int a();

    public abstract long getSize();
}
