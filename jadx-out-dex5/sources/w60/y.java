package w60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y extends java.io.InputStream {
    public static final java.io.InputStream b = new w60.y.a();
    public final java.util.LinkedList<java.io.InputStream> a = new java.util.LinkedList<>();

    public class a extends java.io.InputStream {
        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            return -1;
        }
    }

    public y() {
    }

    public void a(java.io.InputStream inputStream) {
        this.a.add(inputStream);
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        return b().available();
    }

    public final java.io.InputStream b() {
        return this.a.isEmpty() ? b : this.a.getFirst();
    }

    public boolean c() {
        return this.a.isEmpty();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.util.Iterator<java.io.InputStream> it = this.a.iterator();
        java.io.IOException e = null;
        while (it.hasNext()) {
            try {
                it.next().close();
            } catch (java.io.IOException e2) {
                e = e2;
            }
            it.remove();
        }
        if (e != null) {
            throw e;
        }
    }

    public final void d() throws java.io.IOException {
        if (this.a.isEmpty()) {
            return;
        }
        this.a.removeFirst().close();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        while (true) {
            java.io.InputStream inputStreamB = b();
            int i = inputStreamB.read();
            if (i >= 0) {
                return i;
            }
            if (inputStreamB == b) {
                return -1;
            }
            d();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.io.IOException {
        long j2 = 0;
        while (0 < j) {
            java.io.InputStream inputStreamB = b();
            long jSkip = inputStreamB.skip(j);
            if (0 < jSkip) {
                j2 += jSkip;
                j -= jSkip;
            } else {
                if (inputStreamB == b) {
                    return j2;
                }
                if (inputStreamB.read() < 0) {
                    d();
                    if (0 < j2) {
                        break;
                    }
                } else {
                    j2++;
                    j--;
                }
            }
        }
        return j2;
    }

    public y(java.io.InputStream... inputStreamArr) {
        for (java.io.InputStream inputStream : inputStreamArr) {
            a(inputStream);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        while (true) {
            java.io.InputStream inputStreamB = b();
            int i3 = inputStreamB.read(bArr, i, i2);
            if (i3 > 0) {
                return i3;
            }
            if (inputStreamB == b) {
                return -1;
            }
            d();
        }
    }
}
