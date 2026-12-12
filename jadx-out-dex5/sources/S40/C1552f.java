package s40;

@Q30.c
/* renamed from: s40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1552f extends java.io.OutputStream {
    public final u40.g a;
    public byte[] b;
    public int c;
    public boolean d;
    public boolean e;

    public C1552f(u40.g gVar, int i) throws java.io.IOException {
        this.c = 0;
        this.d = false;
        this.e = false;
        this.b = new byte[i];
        this.a = gVar;
    }

    public void a() throws java.io.IOException {
        if (this.d) {
            return;
        }
        b();
        d();
        this.d = true;
    }

    public void b() throws java.io.IOException {
        int i = this.c;
        if (i > 0) {
            this.a.b(java.lang.Integer.toHexString(i));
            this.a.write(this.b, 0, this.c);
            this.a.b("");
            this.c = 0;
        }
    }

    public void c(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.a.b(java.lang.Integer.toHexString(this.c + i2));
        this.a.write(this.b, 0, this.c);
        this.a.write(bArr, i, i2);
        this.a.b("");
        this.c = 0;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.e) {
            return;
        }
        this.e = true;
        a();
        this.a.flush();
    }

    public void d() throws java.io.IOException {
        this.a.b("0");
        this.a.b("");
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        b();
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        if (this.e) {
            throw new java.io.IOException("Attempted write to closed stream.");
        }
        byte[] bArr = this.b;
        int i2 = this.c;
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        this.c = i3;
        if (i3 == bArr.length) {
            b();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws java.io.IOException {
        write(bArr, 0, bArr.length);
    }

    public C1552f(u40.g gVar) throws java.io.IOException {
        this(gVar, 2048);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (!this.e) {
            byte[] bArr2 = this.b;
            int length = bArr2.length;
            int i3 = this.c;
            if (i2 >= length - i3) {
                c(bArr, i, i2);
                return;
            } else {
                java.lang.System.arraycopy(bArr, i, bArr2, i3, i2);
                this.c += i2;
                return;
            }
        }
        throw new java.io.IOException("Attempted write to closed stream.");
    }
}
