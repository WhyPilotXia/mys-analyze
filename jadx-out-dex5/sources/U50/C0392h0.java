package U50;

/* renamed from: U50.h0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0392h0 extends org.eclipse.jgit.transport.AbstractC1314a0 {
    public final U50.AbstractC0395j H;
    public final java.util.zip.CRC32 I;
    public final java.security.MessageDigest J;
    public int K;
    public boolean L;
    public java.io.File M;
    public java.io.File N;
    public java.io.RandomAccessFile O;
    public long P;
    public byte[] Q;
    public long R;
    public byte[] S;
    public java.util.zip.Deflater T;
    public U50.C0408p0 U;
    public p60.C1432a V;

    public C0392h0(U50.AbstractC0395j abstractC0395j, java.io.InputStream inputStream) {
        super(abstractC0395j, inputStream);
        this.H = abstractC0395j;
        this.V = new p60.C1432a(abstractC0395j.k());
        this.I = new java.util.zip.CRC32();
        this.J = e60.C0805v.f();
        this.K = ((e60.C0807x) abstractC0395j.k().l(e60.C0807x.f)).e();
    }

    public static java.lang.String z0(java.io.File file) {
        java.lang.String name = file.getName();
        return name.substring(0, name.lastIndexOf(46));
    }

    public final void A0() {
        java.io.File file = this.N;
        if (file != null && !file.delete() && this.N.exists()) {
            this.N.deleteOnExit();
        }
        java.io.File file2 = this.M;
        if (file2 == null || file2.delete() || !this.M.exists()) {
            return;
        }
        this.M.deleteOnExit();
    }

    public U50.C0408p0 B0() {
        return this.U;
    }

    public final U50.C0427z0 C0(java.lang.String str) throws java.io.IOException {
        boolean z = false;
        if (!this.L && p() == 0) {
            A0();
            return null;
        }
        java.security.MessageDigest messageDigestF = e60.C0805v.f();
        byte[] bArr = new byte[20];
        for (int i = 0; i < p(); i++) {
            o(i).n(bArr, 0);
            messageDigestF.update(bArr);
        }
        java.lang.String strQ = e60.M.v0(messageDigestF.digest()).Q();
        java.io.File file = new java.io.File(this.H.l(), e60.C0802s.m);
        java.io.File file2 = new java.io.File(file, "pack-" + strQ + ".pack");
        java.io.File file3 = new java.io.File(file, "pack-" + strQ + ".idx");
        U50.C0427z0 c0427z0 = new U50.C0427z0(file2, this.H.m());
        if (!file.exists() && !file.mkdir() && !file.exists()) {
            A0();
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().k0, file.getAbsolutePath()));
        }
        if (file2.exists()) {
            A0();
            return null;
        }
        if (str != null) {
            try {
                if (!c0427z0.a(str)) {
                    throw new H50.C0258t(file2, java.text.MessageFormat.format(P50.a.d().D0, file2));
                }
            } catch (java.io.IOException e) {
                A0();
                throw e;
            }
        }
        try {
            java.io.File file4 = this.M;
            java.nio.file.StandardCopyOption standardCopyOption = java.nio.file.StandardCopyOption.ATOMIC_MOVE;
            v60.C1758t.I(file4, file2, standardCopyOption);
            try {
                v60.C1758t.I(this.N, file3, standardCopyOption);
                try {
                    U50.G gN = U50.G.n(file2);
                    if (this.V.a(gN.r())) {
                        gN.s();
                    }
                } catch (java.lang.InterruptedException unused) {
                    z = true;
                }
                try {
                    try {
                        this.U = this.H.u(file2);
                        if (str != null) {
                            return c0427z0;
                        }
                        return null;
                    } finally {
                        if (z) {
                            java.lang.Thread.currentThread().interrupt();
                        }
                    }
                } catch (java.io.IOException e2) {
                    c0427z0.b();
                    if (file2.exists()) {
                        v60.C1758t.g(file2);
                    }
                    if (file3.exists()) {
                        v60.C1758t.g(file3);
                    }
                    throw e2;
                }
            } catch (java.io.IOException e3) {
                A0();
                c0427z0.b();
                if (!file2.delete()) {
                    file2.deleteOnExit();
                }
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().G0, file3), e3);
            }
        } catch (java.io.IOException e4) {
            A0();
            c0427z0.b();
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().H0, file2), e4);
        }
    }

    public void D0(int i) {
        this.K = i;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public boolean E(int i, byte[] bArr, org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException {
        c1320c0.W0(this.R);
        byte[] bArrC = c();
        int length = bArr.length;
        bArrC[0] = (byte) ((i << 4) | (length & 15));
        int i2 = length >>> 4;
        int i3 = 1;
        while (i2 > 0) {
            int i4 = i3 - 1;
            bArrC[i4] = (byte) (bArrC[i4] | org.apache.commons.compress.archivers.zip.X.y);
            bArrC[i3] = (byte) (i2 & 127);
            i2 >>>= 7;
            i3++;
        }
        this.J.update(bArrC, 0, i3);
        this.I.reset();
        this.I.update(bArrC, 0, i3);
        this.O.seek(this.R);
        this.O.write(bArrC, 0, i3);
        this.R += i3;
        java.util.zip.Deflater deflater = this.T;
        if (deflater == null) {
            this.T = new java.util.zip.Deflater(-1, false);
        } else {
            deflater.reset();
        }
        this.T.setInput(bArr);
        this.T.finish();
        while (!this.T.finished()) {
            int iDeflate = this.T.deflate(bArrC);
            this.J.update(bArrC, 0, iDeflate);
            this.I.update(bArrC, 0, iDeflate);
            this.O.write(bArrC, 0, iDeflate);
            this.R += iDeflate;
        }
        c1320c0.V0((int) this.I.getValue());
        return true;
    }

    public void E0(boolean z) {
        this.L = z;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void F(long j, long j2, long j3) throws java.io.IOException {
        this.I.reset();
    }

    public final void F0() throws java.io.IOException {
        java.lang.Throwable th = null;
        java.util.List<org.eclipse.jgit.transport.C1320c0> listS = s(null);
        try {
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(this.N);
            try {
                int i = this.K;
                (i <= 0 ? U50.AbstractC0417u0.a(fileOutputStream, listS) : U50.AbstractC0417u0.b(fileOutputStream, i)).d(listS, this.S);
                fileOutputStream.getChannel().force(true);
                fileOutputStream.close();
            } catch (java.lang.Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            th.addSuppressed(th3);
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void G(long j, e60.AbstractC0782b abstractC0782b, long j2) throws java.io.IOException {
        this.I.reset();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void H(long j, int i, long j2) throws java.io.IOException {
        this.I.reset();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.f I() throws java.io.IOException {
        org.eclipse.jgit.transport.AbstractC1314a0.f fVar = new org.eclipse.jgit.transport.AbstractC1314a0.f();
        fVar.c((int) this.I.getValue());
        return fVar;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void J() throws java.io.IOException {
        byte[] bArrC = c();
        java.security.MessageDigest messageDigestF = e60.C0805v.f();
        java.security.MessageDigest messageDigestF2 = e60.C0805v.f();
        java.security.MessageDigest messageDigestF3 = e60.C0805v.f();
        long j = this.P;
        this.O.seek(0L);
        this.O.readFully(bArrC, 0, 12);
        messageDigestF.update(bArrC, 0, 12);
        long j2 = j - 12;
        v60.I.k(bArrC, 8, p());
        this.O.seek(0L);
        this.O.write(bArrC, 0, 12);
        messageDigestF3.update(bArrC, 0, 12);
        while (true) {
            int i = this.O.read(bArrC);
            if (i < 0) {
                break;
            }
            if (j2 != 0) {
                int iMin = (int) java.lang.Math.min(i, j2);
                messageDigestF.update(bArrC, 0, iMin);
                j2 -= iMin;
                if (j2 == 0) {
                    messageDigestF2.update(bArrC, iMin, i - iMin);
                }
            } else {
                messageDigestF2.update(bArrC, 0, i);
            }
            messageDigestF3.update(bArrC, 0, i);
        }
        if (!java.util.Arrays.equals(messageDigestF.digest(), this.Q) || !java.util.Arrays.equals(messageDigestF2.digest(), this.J.digest())) {
            throw new java.io.IOException(P50.a.d().B8);
        }
        this.S = messageDigestF3.digest();
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void K(org.eclipse.jgit.transport.C1320c0 c1320c0) throws java.io.IOException {
        c1320c0.V0((int) this.I.getValue());
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void L(org.eclipse.jgit.transport.C1320c0 c1320c0, int i, byte[] bArr) throws java.io.IOException {
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void M(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, byte[] bArr, int i, int i2) throws java.io.IOException {
        this.I.update(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void N(org.eclipse.jgit.transport.AbstractC1314a0.e eVar, byte[] bArr, int i, int i2) throws java.io.IOException {
        this.I.update(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void O(byte[] bArr) throws java.io.IOException {
        long filePointer = this.O.getFilePointer();
        this.R = filePointer;
        this.P = filePointer;
        this.Q = bArr;
        this.S = bArr;
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void P(long j) throws java.io.IOException {
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public void Q(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.O.write(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public U50.C0427z0 U(e60.Y y, e60.Y y2) throws java.io.IOException {
        this.M = java.io.File.createTempFile("incoming_", ".pack", this.H.l());
        this.N = new java.io.File(this.H.l(), java.lang.String.valueOf(z0(this.M)) + ".idx");
        try {
            this.O = new java.io.RandomAccessFile(this.M, "rw");
            super.U(y, y2);
            this.O.seek(this.R);
            this.O.write(this.S);
            this.O.getChannel().force(true);
            this.O.close();
            F0();
            this.M.setReadOnly();
            this.N.setReadOnly();
            return C0(m());
        } finally {
            java.util.zip.Deflater deflater = this.T;
            if (deflater != null) {
                deflater.end();
            }
            try {
                java.io.RandomAccessFile randomAccessFile = this.O;
                if (randomAccessFile != null && randomAccessFile.getChannel().isOpen()) {
                    this.O.close();
                }
            } catch (java.io.IOException unused) {
            }
            A0();
        }
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public int W(byte[] bArr, int i, int i2) throws java.io.IOException {
        return this.O.read(bArr, i, i2);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public boolean d(int i) {
        return i == ((int) this.I.getValue());
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.d h0(org.eclipse.jgit.transport.AbstractC1314a0.f fVar, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        this.O.seek(fVar.b());
        this.I.reset();
        return Y(dVar);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public org.eclipse.jgit.transport.AbstractC1314a0.d i0(org.eclipse.jgit.transport.C1320c0 c1320c0, org.eclipse.jgit.transport.AbstractC1314a0.d dVar) throws java.io.IOException {
        this.O.seek(c1320c0.S0());
        this.I.reset();
        return Y(dVar);
    }

    @Override // org.eclipse.jgit.transport.AbstractC1314a0
    public long q() {
        U50.C0408p0 c0408p0 = this.U;
        if (c0408p0 == null) {
            return super.q();
        }
        java.io.File fileH = c0408p0.H();
        long length = fileH.length();
        java.io.File file = new java.io.File(java.lang.String.valueOf(fileH.getAbsolutePath().substring(0, r0.length() - 5)) + ".idx");
        return (file.exists() && file.isFile()) ? length + file.length() : length;
    }
}
