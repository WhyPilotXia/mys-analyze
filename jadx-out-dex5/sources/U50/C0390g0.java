package U50;

/* renamed from: U50.g0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0390g0 extends e60.T {
    public static volatile /* synthetic */ int[] f;
    public final U50.AbstractC0395j c;
    public final U50.Z0 d;
    public java.util.zip.Deflater e;

    public C0390g0(U50.AbstractC0395j abstractC0395j, e60.r rVar) {
        this.c = abstractC0395j;
        this.d = (U50.Z0) rVar.l(U50.Z0.d);
    }

    public static /* synthetic */ int[] B() {
        int[] iArr = f;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[U50.AbstractC0395j.a.valuesCustom().length];
        try {
            iArr2[U50.AbstractC0395j.a.EXISTS_LOOSE.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[U50.AbstractC0395j.a.EXISTS_PACKED.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[U50.AbstractC0395j.a.FAILURE.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[U50.AbstractC0395j.a.INSERTED.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        f = iArr2;
        return iArr2;
    }

    public static java.io.EOFException a0(long j) {
        return new java.io.EOFException(java.text.MessageFormat.format(P50.a.d().s5, java.lang.Long.valueOf(j)));
    }

    public java.util.zip.DeflaterOutputStream P(java.io.OutputStream outputStream) {
        java.util.zip.Deflater deflater = this.e;
        if (deflater == null) {
            this.e = new java.util.zip.Deflater(this.d.b());
        } else {
            deflater.reset();
        }
        return new java.util.zip.DeflaterOutputStream(outputStream, this.e, 8192);
    }

    public e60.M Q(int i, long j, java.io.InputStream inputStream, boolean z) throws java.io.IOException {
        if (j <= a().length) {
            byte[] bArrA = a();
            return R(i, bArrA, 0, v60.A.b(inputStream, bArrA, 0), z);
        }
        x60.a aVarB = b();
        return V(l0(aVarB, i, j, inputStream), aVarB.q(), z);
    }

    public final e60.M R(int i, byte[] bArr, int i2, int i3, boolean z) throws java.io.IOException {
        e60.M mE = e(i, bArr, i2, i3);
        return (z || !this.c.d(mE)) ? V(k0(i, bArr, i2, i3), mE, z) : mE;
    }

    public final e60.M V(java.io.File file, e60.M m, boolean z) throws java.io.IOException {
        int i = B()[this.c.q(file, m, z).ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return m;
        }
        throw new H50.C(java.text.MessageFormat.format(P50.a.d().xc, this.c.j(m)));
    }

    public java.io.File X() throws java.io.IOException {
        return java.io.File.createTempFile("noz", null, this.c.l());
    }

    @Override // e60.T, java.lang.AutoCloseable
    public void close() {
        java.util.zip.Deflater deflater = this.e;
        if (deflater != null) {
            try {
                deflater.end();
            } finally {
                this.e = null;
            }
        }
    }

    @Override // e60.T
    public void flush() throws java.io.IOException {
    }

    @Override // e60.T
    public e60.M g(int i, long j, java.io.InputStream inputStream) throws java.io.IOException {
        return Q(i, j, inputStream, false);
    }

    public final java.io.File k0(int i, byte[] bArr, int i2, int i3) throws java.lang.Throwable {
        java.io.File fileX = X();
        boolean z = true;
        java.lang.Throwable th = null;
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileX);
            try {
                try {
                    java.util.zip.DeflaterOutputStream deflaterOutputStreamP = P(this.d.c() ? java.nio.channels.Channels.newOutputStream(fileOutputStream.getChannel()) : fileOutputStream);
                    m0(deflaterOutputStreamP, i, i3);
                    deflaterOutputStreamP.write(bArr, i2, i3);
                    deflaterOutputStreamP.finish();
                    if (this.d.c()) {
                        fileOutputStream.getChannel().force(true);
                    }
                    try {
                        fileOutputStream.close();
                        return fileX;
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        z = false;
                        if (0 == 0) {
                            throw th;
                        }
                        if (null != th) {
                            try {
                                th.addSuppressed(th);
                            } catch (java.lang.Throwable th3) {
                                if (z) {
                                    v60.C1758t.h(fileX, 2);
                                }
                                throw th3;
                            }
                        }
                        throw null;
                    }
                } catch (java.lang.Throwable th4) {
                    if (this.d.c()) {
                        fileOutputStream.getChannel().force(true);
                    }
                    throw th4;
                }
            } catch (java.lang.Throwable th5) {
                fileOutputStream.close();
                throw th5;
            }
        } catch (java.lang.Throwable th6) {
            th = th6;
        }
    }

    public final java.io.File l0(x60.a aVar, int i, long j, java.io.InputStream inputStream) throws java.lang.Throwable {
        java.io.File fileX = X();
        boolean z = true;
        java.lang.Throwable th = null;
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileX);
            try {
                try {
                    java.util.zip.DeflaterOutputStream deflaterOutputStreamP = P(this.d.c() ? java.nio.channels.Channels.newOutputStream(fileOutputStream.getChannel()) : fileOutputStream);
                    U50.C0390g0.a aVar2 = new U50.C0390g0.a(deflaterOutputStreamP, aVar);
                    m0(aVar2, i, j);
                    byte[] bArrA = a();
                    while (j > 0) {
                        int i2 = inputStream.read(bArrA, 0, (int) java.lang.Math.min(j, bArrA.length));
                        if (i2 <= 0) {
                            throw a0(j);
                        }
                        aVar2.write(bArrA, 0, i2);
                        j -= i2;
                    }
                    aVar2.flush();
                    deflaterOutputStreamP.finish();
                    if (this.d.c()) {
                        fileOutputStream.getChannel().force(true);
                    }
                    try {
                        fileOutputStream.close();
                        return fileX;
                    } catch (java.lang.Throwable th2) {
                        th = th2;
                        z = false;
                        if (0 == 0) {
                            throw th;
                        }
                        if (null != th) {
                            try {
                                th.addSuppressed(th);
                            } finally {
                                if (z) {
                                    v60.C1758t.h(fileX, 2);
                                }
                            }
                        }
                        throw null;
                    }
                } catch (java.lang.Throwable th3) {
                    if (this.d.c()) {
                        fileOutputStream.getChannel().force(true);
                    }
                    throw th3;
                }
            } catch (java.lang.Throwable th4) {
                fileOutputStream.close();
                throw th4;
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
        }
    }

    public void m0(java.io.OutputStream outputStream, int i, long j) throws java.io.IOException {
        outputStream.write(e60.C0805v.e(i));
        outputStream.write(32);
        outputStream.write(e60.C0805v.c(j));
        outputStream.write(0);
    }

    @Override // e60.T
    public e60.M o(int i, byte[] bArr, int i2, int i3) throws java.io.IOException {
        return R(i, bArr, i2, i3, false);
    }

    @Override // e60.T
    public org.eclipse.jgit.transport.AbstractC1314a0 x(java.io.InputStream inputStream) throws java.io.IOException {
        return new U50.C0392h0(this.c, inputStream);
    }

    @Override // e60.T
    public e60.V z() {
        return new U50.X0(this.c, this);
    }

    /* renamed from: U50.g0$a */
    public static class a extends java.io.FilterOutputStream {
        public final x60.a a;

        public a(java.io.OutputStream outputStream, x60.a aVar) {
            super(outputStream);
            this.a = aVar;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            this.a.r((byte) i);
            ((java.io.FilterOutputStream) this).out.write(i);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.a.t(bArr, i, i2);
            ((java.io.FilterOutputStream) this).out.write(bArr, i, i2);
        }
    }
}
