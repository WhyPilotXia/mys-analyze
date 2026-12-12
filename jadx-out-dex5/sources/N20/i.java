package n20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i extends java.io.FilterOutputStream {
    public final boolean a;
    public final n20.AbstractC1172g b;
    public final byte[] c;

    public i(java.io.OutputStream outputStream, n20.AbstractC1172g abstractC1172g, boolean z) {
        super(outputStream);
        this.c = new byte[1];
        this.b = abstractC1172g;
        this.a = z;
    }

    public final void a(boolean z) throws java.io.IOException {
        byte[] bArr;
        int iQ;
        int iA = this.b.a();
        if (iA > 0 && (iQ = this.b.q((bArr = new byte[iA]), 0, iA)) > 0) {
            ((java.io.FilterOutputStream) this).out.write(bArr, 0, iQ);
        }
        if (z) {
            ((java.io.FilterOutputStream) this).out.flush();
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.a) {
            this.b.f(this.c, 0, -1);
        } else {
            this.b.c(this.c, 0, -1);
        }
        flush();
        ((java.io.FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        a(true);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        byte[] bArr = this.c;
        bArr[0] = (byte) i;
        write(bArr, 0, 1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        bArr.getClass();
        if (i >= 0 && i2 >= 0) {
            if (i > bArr.length || i + i2 > bArr.length) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            if (i2 > 0) {
                if (this.a) {
                    this.b.f(bArr, i, i2);
                } else {
                    this.b.c(bArr, i, i2);
                }
                a(false);
                return;
            }
            return;
        }
        throw new java.lang.IndexOutOfBoundsException();
    }
}
