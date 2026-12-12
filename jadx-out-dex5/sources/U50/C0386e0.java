package U50;

/* renamed from: U50.e0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0386e0 {
    public static final R60.c i = R60.e.l(U50.C0386e0.class);
    public static final java.io.FilenameFilter j = new java.io.FilenameFilter() { // from class: U50.d0
        @Override // java.io.FilenameFilter
        public final boolean accept(java.io.File file, java.lang.String str) {
            return U50.C0386e0.k(file, str);
        }
    };
    public final java.io.File a;
    public final java.io.File b;
    public boolean c;
    public java.io.FileOutputStream d;
    public boolean e;
    public boolean f;
    public U50.G g;
    public v60.AbstractC1745f.g h;

    /* renamed from: U50.e0$a */
    public class a extends java.io.OutputStream {
        public final /* synthetic */ java.io.OutputStream b;

        public a(java.io.OutputStream outputStream) {
            this.b = outputStream;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.lang.Throwable {
            try {
                U50.C0386e0 c0386e0 = U50.C0386e0.this;
                if (c0386e0.f) {
                    c0386e0.d.getChannel().force(true);
                }
                this.b.close();
                U50.C0386e0.this.d = null;
            } catch (java.io.IOException e) {
                e = e;
                U50.C0386e0.this.s();
                throw e;
            } catch (java.lang.Error e2) {
                e = e2;
                U50.C0386e0.this.s();
                throw e;
            } catch (java.lang.RuntimeException e3) {
                e = e3;
                U50.C0386e0.this.s();
                throw e;
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.b.write(bArr, i, i2);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws java.io.IOException {
            this.b.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            this.b.write(i);
        }
    }

    public C0386e0(java.io.File file) {
        this.a = file;
        this.b = i(file);
    }

    public static java.io.File i(java.io.File file) {
        return new java.io.File(file.getParentFile(), java.lang.String.valueOf(file.getName()) + e60.C0805v.L0);
    }

    public static /* synthetic */ boolean k(java.io.File file, java.lang.String str) {
        return !str.endsWith(e60.C0805v.L0);
    }

    public static boolean t(java.io.File file) {
        try {
            v60.C1758t.h(i(file), 6);
        } catch (java.io.IOException unused) {
        }
        return !r1.exists();
    }

    public final void b() throws java.io.IOException {
        v60.AbstractC1745f.g gVar = this.h;
        if (gVar != null) {
            gVar.close();
            this.h = null;
        }
    }

    public boolean c() {
        if (this.d != null) {
            s();
            throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().V6, this.a));
        }
        o();
        try {
            v60.C1758t.I(this.b, this.a, java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            this.c = false;
            b();
            return true;
        } catch (java.io.IOException unused) {
            s();
            return false;
        }
    }

    public void d() throws java.lang.Throwable {
        n();
        java.lang.Throwable th = null;
        try {
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(this.a);
            try {
                if (this.f) {
                    java.nio.channels.FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    long j2 = 0;
                    while (0 < size) {
                        long jTransferFrom = this.d.getChannel().transferFrom(channel, j2, size);
                        j2 += jTransferFrom;
                        size -= jTransferFrom;
                    }
                } else {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 < 0) {
                            break;
                        } else {
                            this.d.write(bArr, 0, i2);
                        }
                    }
                }
            } finally {
                fileInputStream.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            try {
                th.addSuppressed(th2);
            } catch (java.io.FileNotFoundException e) {
                if (this.a.exists()) {
                    s();
                    throw e;
                }
            } catch (java.io.IOException e2) {
                e = e2;
                s();
                throw e;
            } catch (java.lang.Error e3) {
                e = e3;
                s();
                throw e;
            } catch (java.lang.RuntimeException e4) {
                e = e4;
                s();
                throw e;
            }
        }
    }

    public void e() {
        o();
    }

    @java.lang.Deprecated
    public long f() {
        return this.g.j();
    }

    public java.time.Instant g() {
        return this.g.k();
    }

    public U50.G h() {
        return this.g;
    }

    public java.io.OutputStream j() {
        n();
        return new U50.C0386e0.a(this.f ? java.nio.channels.Channels.newOutputStream(this.d.getChannel()) : this.d);
    }

    public boolean l() throws java.io.IOException {
        v60.C1758t.z(this.b.getParentFile(), true);
        try {
            v60.AbstractC1745f.g gVarE = v60.AbstractC1745f.f.e(this.b);
            this.h = gVarE;
            if (gVarE.a()) {
                this.c = true;
                try {
                    this.d = new java.io.FileOutputStream(this.b);
                } catch (java.io.IOException e) {
                    s();
                    throw e;
                }
            } else {
                b();
            }
            return this.c;
        } catch (java.io.IOException e2) {
            i.F(P50.a.d().z4, this.b, e2);
            throw e2;
        }
    }

    public boolean m() throws java.lang.Throwable {
        if (!l()) {
            return false;
        }
        d();
        return true;
    }

    public void n() {
        if (this.d != null) {
            return;
        }
        s();
        throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().W6, this.a));
    }

    public final void o() {
        if (this.e) {
            this.g = U50.G.n(this.b);
        }
    }

    public void p(boolean z) {
        this.f = z;
    }

    public void q(boolean z) {
        this.e = z;
    }

    public void r(boolean z) {
        q(z);
    }

    public void s() {
        java.io.FileOutputStream fileOutputStream = this.d;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (java.io.IOException e) {
                i.b(java.text.MessageFormat.format(P50.a.d().bd, this.b), e);
            }
            this.d = null;
        }
        if (this.c) {
            this.c = false;
            try {
                try {
                    v60.C1758t.h(this.b, 2);
                } finally {
                    b();
                }
            } catch (java.io.IOException e2) {
                i.b(java.text.MessageFormat.format(P50.a.d().bd, this.b), e2);
            }
        }
    }

    public java.lang.String toString() {
        return "LockFile[" + this.b + ", haveLck=" + this.c + "]";
    }

    public void u() throws java.lang.InterruptedException, java.io.IOException {
        U50.G gN = U50.G.n(this.a);
        U50.G gN2 = U50.G.n(this.b);
        long nanos = v60.AbstractC1745f.s(this.b.toPath()).m().toNanos();
        while (gN.a(gN2)) {
            java.util.concurrent.TimeUnit.NANOSECONDS.sleep(nanos);
            try {
                java.nio.file.Files.setLastModifiedTime(this.b.toPath(), java.nio.file.attribute.FileTime.from(java.time.Instant.now()));
            } catch (java.io.IOException unused) {
                gN2.s();
            }
            gN2 = U50.G.n(this.b);
        }
    }

    public void v(e60.M m) throws java.lang.Throwable {
        byte[] bArr = new byte[41];
        m.s(bArr, 0);
        bArr[40] = 10;
        w(bArr);
    }

    public void w(byte[] bArr) throws java.lang.Throwable {
        n();
        try {
            if (this.f) {
                java.nio.channels.FileChannel channel = this.d.getChannel();
                java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(bArr);
                while (byteBufferWrap.remaining() > 0) {
                    channel.write(byteBufferWrap);
                }
                channel.force(true);
            } else {
                this.d.write(bArr);
            }
            this.d.close();
            this.d = null;
        } catch (java.io.IOException e) {
            e = e;
            s();
            throw e;
        } catch (java.lang.Error e2) {
            e = e2;
            s();
            throw e;
        } catch (java.lang.RuntimeException e3) {
            e = e3;
            s();
            throw e;
        }
    }
}
