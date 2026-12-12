package u20;

/* renamed from: u20.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1611c extends t20.AbstractC1579d {
    public static final int j = 0;
    public static final int k = 1;
    public final java.io.OutputStream d;
    public long e;
    public u20.C1609a f;
    public boolean g;
    public int h = 0;
    public boolean i;

    public C1611c(java.io.OutputStream outputStream) {
        this.d = outputStream;
    }

    @Override // t20.AbstractC1579d
    public void b() throws java.io.IOException {
        if (this.i) {
            throw new java.io.IOException("Stream has already been finished");
        }
        if (this.f == null || !this.g) {
            throw new java.io.IOException("No current entry to close");
        }
        if (this.e % 2 != 0) {
            this.d.write(10);
        }
        this.g = false;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            if (!this.i) {
                g();
            }
        } finally {
            this.d.close();
            this.f = null;
        }
    }

    @Override // t20.AbstractC1579d
    public t20.InterfaceC1576a e(java.io.File file, java.lang.String str) throws java.io.IOException {
        if (this.i) {
            throw new java.io.IOException("Stream has already been finished");
        }
        return new u20.C1609a(file, str);
    }

    @Override // t20.AbstractC1579d
    public t20.InterfaceC1576a f(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        if (this.i) {
            throw new java.io.IOException("Stream has already been finished");
        }
        return new u20.C1609a(path, str, linkOptionArr);
    }

    @Override // t20.AbstractC1579d
    public void g() throws java.io.IOException {
        if (this.g) {
            throw new java.io.IOException("This archive contains unclosed entries.");
        }
        if (this.i) {
            throw new java.io.IOException("This archive has already been finished");
        }
        this.i = true;
    }

    @Override // t20.AbstractC1579d
    public void o(t20.InterfaceC1576a interfaceC1576a) throws java.io.IOException {
        if (this.i) {
            throw new java.io.IOException("Stream has already been finished");
        }
        u20.C1609a c1609a = (u20.C1609a) interfaceC1576a;
        u20.C1609a c1609a2 = this.f;
        if (c1609a2 == null) {
            x();
        } else {
            if (c1609a2.d() != this.e) {
                throw new java.io.IOException("Length does not match entry (" + this.f.d() + " != " + this.e);
            }
            if (this.g) {
                b();
            }
        }
        this.f = c1609a;
        z(c1609a);
        this.e = 0L;
        this.g = true;
    }

    public final long r(long j2, long j3, char c) throws java.io.IOException {
        long j4 = j3 - j2;
        if (j4 > 0) {
            for (int i = 0; i < j4; i++) {
                write(c);
            }
        }
        return j3;
    }

    public void s(int i) {
        this.h = i;
    }

    public final long w(java.lang.String str) throws java.io.IOException {
        write(str.getBytes(java.nio.charset.StandardCharsets.US_ASCII));
        return r3.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.d.write(bArr, i, i2);
        c(i2);
        this.e += i2;
    }

    public final void x() throws java.io.IOException {
        this.d.write(Y20.C0465a.j(u20.C1609a.g));
    }

    public final void z(u20.C1609a c1609a) throws java.io.IOException {
        long jW;
        boolean z;
        java.lang.String name = c1609a.getName();
        int length = name.length();
        int i = this.h;
        if (i == 0 && length > 16) {
            throw new java.io.IOException("File name too long, > 16 chars: " + name);
        }
        if (1 != i || (length <= 16 && !name.contains(org.eclipse.jgit.transport.M.c))) {
            jW = w(name);
            z = false;
        } else {
            z = true;
            jW = w(u20.C1610b.w + java.lang.String.valueOf(length));
        }
        long jR = r(jW, 16L, ' ');
        java.lang.String str = "" + c1609a.c();
        if (str.length() > 12) {
            throw new java.io.IOException("Last modified too long");
        }
        long jR2 = r(jR + w(str), 28L, ' ');
        java.lang.String str2 = "" + c1609a.f();
        if (str2.length() > 6) {
            throw new java.io.IOException("User id too long");
        }
        long jR3 = r(jR2 + w(str2), 34L, ' ');
        java.lang.String str3 = "" + c1609a.a();
        if (str3.length() > 6) {
            throw new java.io.IOException("Group id too long");
        }
        long jR4 = r(jR3 + w(str3), 40L, ' ');
        java.lang.String str4 = "" + java.lang.Integer.toString(c1609a.e(), 8);
        if (str4.length() > 8) {
            throw new java.io.IOException("Filemode too long");
        }
        long jR5 = r(jR4 + w(str4), 48L, ' ');
        long jD = c1609a.d();
        if (!z) {
            length = 0;
        }
        java.lang.String strValueOf = java.lang.String.valueOf(jD + length);
        if (strValueOf.length() > 10) {
            throw new java.io.IOException("Size too long");
        }
        r(jR5 + w(strValueOf), 58L, ' ');
        w(u20.C1609a.h);
        if (z) {
            w(name);
        }
    }
}
