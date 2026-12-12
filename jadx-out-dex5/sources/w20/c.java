package w20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends t20.AbstractC1579d implements w20.d {
    public w20.C1769a d;
    public boolean e;
    public boolean f;
    public final short g;
    public final java.util.HashMap<java.lang.String, w20.C1769a> h;
    public long i;
    public long j;
    public final java.io.OutputStream k;
    public final int l;
    public long m;
    public final org.apache.commons.compress.archivers.zip.Y n;
    public final java.lang.String o;

    public c(java.io.OutputStream outputStream, short s) {
        this(outputStream, s, 512, "US-ASCII");
    }

    private void s() throws java.io.IOException {
        if (this.e) {
            throw new java.io.IOException("Stream closed");
        }
    }

    public final void B(byte[] bArr) throws java.io.IOException {
        this.k.write(bArr);
        this.k.write(0);
        c(bArr.length + 1);
    }

    public final void P(w20.C1769a c1769a) throws java.io.IOException {
        short sJ = c1769a.j();
        if (sJ == 1) {
            this.k.write(Y20.C0465a.j(w20.d.I4));
            c(6);
            Q(c1769a);
            return;
        }
        if (sJ == 2) {
            this.k.write(Y20.C0465a.j(w20.d.J4));
            c(6);
            Q(c1769a);
        } else if (sJ == 4) {
            this.k.write(Y20.C0465a.j(w20.d.K4));
            c(6);
            R(c1769a);
        } else if (sJ == 8) {
            z(29127L, 2, true);
            V(c1769a, true);
        } else {
            throw new java.io.IOException("Unknown format " + ((int) c1769a.j()));
        }
    }

    public final void Q(w20.C1769a c1769a) throws java.io.IOException {
        long jP = c1769a.p();
        long jI = c1769a.i();
        if (w20.d.p5.equals(c1769a.getName())) {
            jP = 0;
            jI = 0;
        } else if (jP == 0 && jI == 0) {
            jP = this.m;
            this.m = jP + 1;
            jI = jP >> 32;
        } else {
            this.m = java.lang.Math.max(this.m, (org.apache.commons.compress.archivers.zip.U.y * jI) + jP) + 1;
        }
        x(jP, 8, 16);
        x(c1769a.q(), 8, 16);
        x(c1769a.w(), 8, 16);
        x(c1769a.k(), 8, 16);
        x(c1769a.r(), 8, 16);
        x(c1769a.v(), 8, 16);
        x(c1769a.getSize(), 8, 16);
        x(c1769a.h(), 8, 16);
        x(jI, 8, 16);
        x(c1769a.t(), 8, 16);
        x(c1769a.u(), 8, 16);
        byte[] bArrR = r(c1769a.getName());
        x(bArrR.length + 1, 8, 16);
        x(c1769a.e(), 8, 16);
        B(bArrR);
        w(c1769a.m(bArrR.length));
    }

    public final void R(w20.C1769a c1769a) throws java.io.IOException {
        long jP = c1769a.p();
        long jG = c1769a.g();
        if (w20.d.p5.equals(c1769a.getName())) {
            jP = 0;
            jG = 0;
        } else if (jP == 0 && jG == 0) {
            long j = this.m;
            this.m = j + 1;
            jG = 262143 & (j >> 18);
            jP = j & 262143;
        } else {
            this.m = java.lang.Math.max(this.m, (262144 * jG) + jP) + 1;
        }
        x(jG, 6, 8);
        x(jP, 6, 8);
        x(c1769a.q(), 6, 8);
        x(c1769a.w(), 6, 8);
        x(c1769a.k(), 6, 8);
        x(c1769a.r(), 6, 8);
        x(c1769a.s(), 6, 8);
        x(c1769a.v(), 11, 8);
        byte[] bArrR = r(c1769a.getName());
        x(bArrR.length + 1, 6, 8);
        x(c1769a.getSize(), 11, 8);
        B(bArrR);
    }

    public final void V(w20.C1769a c1769a, boolean z) throws java.io.IOException {
        long jP = c1769a.p();
        long jG = c1769a.g();
        if (w20.d.p5.equals(c1769a.getName())) {
            jP = 0;
            jG = 0;
        } else if (jP == 0 && jG == 0) {
            long j = this.m;
            this.m = j + 1;
            jG = 65535 & (j >> 16);
            jP = j & 65535;
        } else {
            this.m = java.lang.Math.max(this.m, (65536 * jG) + jP) + 1;
        }
        z(jG, 2, z);
        z(jP, 2, z);
        z(c1769a.q(), 2, z);
        z(c1769a.w(), 2, z);
        z(c1769a.k(), 2, z);
        z(c1769a.r(), 2, z);
        z(c1769a.s(), 2, z);
        z(c1769a.v(), 4, z);
        byte[] bArrR = r(c1769a.getName());
        z(bArrR.length + 1, 2, z);
        z(c1769a.getSize(), 4, z);
        B(bArrR);
        w(c1769a.m(bArrR.length));
    }

    @Override // t20.AbstractC1579d
    public void b() throws java.io.IOException {
        if (this.f) {
            throw new java.io.IOException("Stream has already been finished");
        }
        s();
        w20.C1769a c1769a = this.d;
        if (c1769a == null) {
            throw new java.io.IOException("Trying to close non-existent entry");
        }
        if (c1769a.getSize() != this.j) {
            throw new java.io.IOException("Invalid entry size (expected " + this.d.getSize() + " but got " + this.j + " bytes)");
        }
        w(this.d.f());
        if (this.d.j() == 2 && this.i != this.d.e()) {
            throw new java.io.IOException("CRC Error");
        }
        this.d = null;
        this.i = 0L;
        this.j = 0L;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        try {
            if (!this.f) {
                g();
            }
        } finally {
            if (!this.e) {
                this.k.close();
                this.e = true;
            }
        }
    }

    @Override // t20.AbstractC1579d
    public t20.InterfaceC1576a e(java.io.File file, java.lang.String str) throws java.io.IOException {
        if (this.f) {
            throw new java.io.IOException("Stream has already been finished");
        }
        return new w20.C1769a(file, str);
    }

    @Override // t20.AbstractC1579d
    public t20.InterfaceC1576a f(java.nio.file.Path path, java.lang.String str, java.nio.file.LinkOption... linkOptionArr) throws java.io.IOException {
        if (this.f) {
            throw new java.io.IOException("Stream has already been finished");
        }
        return new w20.C1769a(path, str, linkOptionArr);
    }

    @Override // t20.AbstractC1579d
    public void g() throws java.io.IOException {
        s();
        if (this.f) {
            throw new java.io.IOException("This archive has already been finished");
        }
        if (this.d != null) {
            throw new java.io.IOException("This archive contains unclosed entries.");
        }
        w20.C1769a c1769a = new w20.C1769a(this.g);
        this.d = c1769a;
        c1769a.L(w20.d.p5);
        this.d.M(1L);
        P(this.d);
        b();
        long j = j();
        int i = this.l;
        int i2 = (int) (j % i);
        if (i2 != 0) {
            w(i - i2);
        }
        this.f = true;
    }

    @Override // t20.AbstractC1579d
    public void o(t20.InterfaceC1576a interfaceC1576a) throws java.io.IOException {
        if (this.f) {
            throw new java.io.IOException("Stream has already been finished");
        }
        w20.C1769a c1769a = (w20.C1769a) interfaceC1576a;
        s();
        if (this.d != null) {
            b();
        }
        if (c1769a.v() == -1) {
            c1769a.R(java.lang.System.currentTimeMillis() / 1000);
        }
        short sJ = c1769a.j();
        if (sJ != this.g) {
            throw new java.io.IOException("Header format: " + ((int) sJ) + " does not match existing format: " + ((int) this.g));
        }
        if (this.h.put(c1769a.getName(), c1769a) == null) {
            P(c1769a);
            this.d = c1769a;
            this.j = 0L;
        } else {
            throw new java.io.IOException("Duplicate entry: " + c1769a.getName());
        }
    }

    public final byte[] r(java.lang.String str) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferE = this.n.e(str);
        return java.util.Arrays.copyOfRange(byteBufferE.array(), byteBufferE.arrayOffset(), byteBufferE.arrayOffset() + (byteBufferE.limit() - byteBufferE.position()));
    }

    public final void w(int i) throws java.io.IOException {
        if (i > 0) {
            this.k.write(new byte[i]);
            c(i);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
        s();
        if (i < 0 || i2 < 0 || i > bArr.length - i2) {
            throw new java.lang.IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return;
        }
        w20.C1769a c1769a = this.d;
        if (c1769a == null) {
            throw new java.io.IOException("No current CPIO entry");
        }
        long j = i2;
        if (this.j + j > c1769a.getSize()) {
            throw new java.io.IOException("Attempt to write past end of STORED entry");
        }
        this.k.write(bArr, i, i2);
        this.j += j;
        if (this.d.j() == 2) {
            for (int i3 = 0; i3 < i2; i3++) {
                this.i = (this.i + (bArr[i3] & v60.C1740a.b)) & 4294967295L;
            }
        }
        c(i2);
    }

    public final void x(long j, int i, int i2) throws java.io.IOException {
        java.lang.String strSubstring;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (i2 == 16) {
            sb.append(java.lang.Long.toHexString(j));
        } else if (i2 == 8) {
            sb.append(java.lang.Long.toOctalString(j));
        } else {
            sb.append(java.lang.Long.toString(j));
        }
        if (sb.length() <= i) {
            int length = i - sb.length();
            for (int i3 = 0; i3 < length; i3++) {
                sb.insert(0, "0");
            }
            strSubstring = sb.toString();
        } else {
            strSubstring = sb.substring(sb.length() - i);
        }
        byte[] bArrJ = Y20.C0465a.j(strSubstring);
        this.k.write(bArrJ);
        c(bArrJ.length);
    }

    public final void z(long j, int i, boolean z) throws java.io.IOException {
        byte[] bArrC = w20.e.c(j, i, z);
        this.k.write(bArrC);
        c(bArrC.length);
    }

    public c(java.io.OutputStream outputStream, short s, int i) {
        this(outputStream, s, i, "US-ASCII");
    }

    public c(java.io.OutputStream outputStream, short s, int i, java.lang.String str) {
        this.h = new java.util.HashMap<>();
        this.m = 1L;
        this.k = outputStream;
        if (s != 1 && s != 2 && s != 4 && s != 8) {
            throw new java.lang.IllegalArgumentException("Unknown format: " + ((int) s));
        }
        this.g = s;
        this.l = i;
        this.o = str;
        this.n = org.apache.commons.compress.archivers.zip.Z.a(str);
    }

    public c(java.io.OutputStream outputStream) {
        this(outputStream, (short) 1);
    }

    public c(java.io.OutputStream outputStream, java.lang.String str) {
        this(outputStream, (short) 1, 512, str);
    }
}
