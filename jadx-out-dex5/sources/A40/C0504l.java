package a40;

@Q30.c
/* renamed from: a40.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0504l extends java.io.InputStream implements a40.InterfaceC0502j {
    public java.io.InputStream a;
    public boolean b;
    public final a40.InterfaceC0505m c;

    public C0504l(java.io.InputStream inputStream, a40.InterfaceC0505m interfaceC0505m) {
        if (inputStream == null) {
            throw new java.lang.IllegalArgumentException("Wrapped stream may not be null.");
        }
        this.a = inputStream;
        this.b = false;
        this.c = interfaceC0505m;
    }

    public void a() throws java.io.IOException {
        java.io.InputStream inputStream = this.a;
        if (inputStream != null) {
            try {
                a40.InterfaceC0505m interfaceC0505m = this.c;
                if (interfaceC0505m != null ? interfaceC0505m.f(inputStream) : true) {
                    this.a.close();
                }
                this.a = null;
            } catch (java.lang.Throwable th) {
                this.a = null;
                throw th;
            }
        }
    }

    @Override // java.io.InputStream
    public int available() throws java.io.IOException {
        if (!e()) {
            return 0;
        }
        try {
            return this.a.available();
        } catch (java.io.IOException e) {
            a();
            throw e;
        }
    }

    public void b() throws java.io.IOException {
        java.io.InputStream inputStream = this.a;
        if (inputStream != null) {
            try {
                a40.InterfaceC0505m interfaceC0505m = this.c;
                if (interfaceC0505m != null ? interfaceC0505m.j(inputStream) : true) {
                    this.a.close();
                }
                this.a = null;
            } catch (java.lang.Throwable th) {
                this.a = null;
                throw th;
            }
        }
    }

    public void c(int i) throws java.io.IOException {
        java.io.InputStream inputStream = this.a;
        if (inputStream == null || i >= 0) {
            return;
        }
        try {
            a40.InterfaceC0505m interfaceC0505m = this.c;
            if (interfaceC0505m != null ? interfaceC0505m.c(inputStream) : true) {
                this.a.close();
            }
            this.a = null;
        } catch (java.lang.Throwable th) {
            this.a = null;
            throw th;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.b = true;
        b();
    }

    @Override // a40.InterfaceC0502j
    public void d() throws java.io.IOException {
        this.b = true;
        a();
    }

    public boolean e() throws java.io.IOException {
        if (this.b) {
            throw new java.io.IOException("Attempted read on closed stream.");
        }
        return this.a != null;
    }

    @Override // a40.InterfaceC0502j
    public void o() throws java.io.IOException {
        close();
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (!e()) {
            return -1;
        }
        try {
            int i = this.a.read();
            c(i);
            return i;
        } catch (java.io.IOException e) {
            a();
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (!e()) {
            return -1;
        }
        try {
            int i3 = this.a.read(bArr, i, i2);
            c(i3);
            return i3;
        } catch (java.io.IOException e) {
            a();
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws java.io.IOException {
        if (!e()) {
            return -1;
        }
        try {
            int i = this.a.read(bArr);
            c(i);
            return i;
        } catch (java.io.IOException e) {
            a();
            throw e;
        }
    }
}
