package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class U extends t20.AbstractC1578c implements Y20.s {
    public static final byte[] A = org.apache.commons.compress.archivers.zip.f0.d.a();
    public static final byte[] B = org.apache.commons.compress.archivers.zip.f0.c.a();
    public static final byte[] C = org.apache.commons.compress.archivers.zip.f0.e.a();
    public static final byte[] D = {65, 80, A20.i.a1, 32, A20.i.c1, X50.r.i, 103, 32, 66, 108, X50.r.g, 99, 107, 32, 52, 50};
    public static final java.math.BigInteger E = java.math.BigInteger.valueOf(Long.MAX_VALUE);
    public static final int w = 30;
    public static final int x = 46;
    public static final long y = 4294967296L;
    public static final java.lang.String z = " while reading a stored entry using data descriptor. Either the archive is broken or it can not be read using ZipArchiveInputStream and you must use ZipFile. A common cause for this is a ZIP archive containing a ZIP archive. See http://commons.apache.org/proper/commons-compress/zip.html#ZipArchiveInputStream_vs_ZipFile";
    public final org.apache.commons.compress.archivers.zip.Y d;
    public final java.lang.String e;
    public final boolean f;
    public final java.io.InputStream g;
    public final java.util.zip.Inflater h;
    public final java.nio.ByteBuffer i;
    public org.apache.commons.compress.archivers.zip.U.c j;
    public boolean k;
    public boolean l;
    public java.io.ByteArrayInputStream m;
    public boolean n;
    public long o;
    public final boolean p;
    public final byte[] q;
    public final byte[] r;
    public final byte[] s;
    public final byte[] t;
    public final byte[] u;
    public int v;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[org.apache.commons.compress.archivers.zip.g0.values().length];
            a = iArr;
            try {
                iArr[org.apache.commons.compress.archivers.zip.g0.UNSHRINKING.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.IMPLODING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.BZIP2.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.ENHANCED_DEFLATED.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    public U(java.io.InputStream inputStream) {
        this(inputStream, "UTF8");
    }

    private int R0() throws java.io.IOException {
        int i = this.g.read();
        if (i != -1) {
            d(1);
        }
        return i;
    }

    public static boolean m0(byte[] bArr, int i) {
        byte[] bArr2 = org.apache.commons.compress.archivers.zip.V.x2;
        if (i < bArr2.length) {
            return false;
        }
        return z(bArr, bArr2) || z(bArr, org.apache.commons.compress.archivers.zip.V.K2) || z(bArr, org.apache.commons.compress.archivers.zip.V.y2) || z(bArr, org.apache.commons.compress.archivers.zip.f0.g.a());
    }

    public static boolean z(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public final void B() throws java.util.zip.DataFormatException, java.io.IOException {
        if (this.k) {
            throw new java.io.IOException("The stream is closed");
        }
        if (this.j == null) {
            return;
        }
        if (P()) {
            Q();
        } else {
            skip(Long.MAX_VALUE);
            int iX = (int) (this.j.e - (this.j.a.getMethod() == 8 ? X() : this.j.d));
            if (iX > 0) {
                p0(this.i.array(), this.i.limit() - iX, iX);
                this.j.e -= iX;
            }
            if (P()) {
                Q();
            }
        }
        if (this.m == null && this.j.b) {
            v0();
        }
        this.h.reset();
        this.i.clear().flip();
        this.j = null;
        this.m = null;
    }

    public final void F0() throws java.io.IOException {
        readFully(this.q);
        org.apache.commons.compress.archivers.zip.f0 f0Var = new org.apache.commons.compress.archivers.zip.f0(this.q);
        if (!this.p && f0Var.equals(org.apache.commons.compress.archivers.zip.f0.e)) {
            throw new org.apache.commons.compress.archivers.zip.D(org.apache.commons.compress.archivers.zip.D.a.f);
        }
        if (f0Var.equals(org.apache.commons.compress.archivers.zip.f0.g) || f0Var.equals(org.apache.commons.compress.archivers.zip.f0.e)) {
            byte[] bArr = new byte[4];
            readFully(bArr);
            byte[] bArr2 = this.q;
            java.lang.System.arraycopy(bArr2, 4, bArr2, 0, 26);
            java.lang.System.arraycopy(bArr, 0, this.q, 26, 4);
        }
    }

    public final int I0(byte[] bArr, int i, int i2) throws java.util.zip.DataFormatException, java.io.IOException {
        int iInflate = 0;
        while (true) {
            if (this.h.needsInput()) {
                int iR = R();
                if (iR > 0) {
                    this.j.e += this.i.limit();
                    iInflate = this.h.inflate(bArr, i, i2);
                    if (iInflate != 0) {
                        break;
                    }
                    break;
                    break;
                }
                if (iR == -1) {
                    return -1;
                }
            } else {
                try {
                    iInflate = this.h.inflate(bArr, i, i2);
                    if (iInflate != 0 || !this.h.needsInput()) {
                        break;
                    }
                } catch (java.util.zip.DataFormatException e) {
                    throw ((java.io.IOException) new java.util.zip.ZipException(e.getMessage()).initCause(e));
                }
            }
        }
        return iInflate;
    }

    public final void M0(byte[] bArr, int i) throws java.io.IOException {
        int length = bArr.length - i;
        int i2 = Y20.r.i(this.g, bArr, i, length);
        d(i2);
        if (i2 < length) {
            throw new java.io.EOFException();
        }
    }

    public final boolean P() {
        return this.j.e <= this.j.a.getCompressedSize() && !this.j.b;
    }

    public final void Q() throws java.io.IOException {
        long compressedSize = this.j.a.getCompressedSize() - this.j.e;
        while (compressedSize > 0) {
            long j = this.g.read(this.i.array(), 0, (int) java.lang.Math.min(this.i.capacity(), compressedSize));
            if (j < 0) {
                throw new java.io.EOFException("Truncated ZIP entry: " + Y20.C0465a.i(this.j.a.getName()));
            }
            e(j);
            compressedSize -= j;
        }
    }

    public final int R() throws java.io.IOException {
        if (this.k) {
            throw new java.io.IOException("The stream is closed");
        }
        int i = this.g.read(this.i.array());
        if (i > 0) {
            this.i.limit(i);
            d(this.i.limit());
            this.h.setInput(this.i.array(), 0, this.i.limit());
        }
        return i;
    }

    public final byte[] U0(int i) throws java.io.IOException {
        byte[] bArrK = Y20.r.k(this.g, i);
        d(bArrK.length);
        if (bArrK.length >= i) {
            return bArrK;
        }
        throw new java.io.EOFException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        return false;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c A[PHI: r3
  0x000c: PHI (r3v3 int) = (r3v2 int), (r3v8 int) binds: [B:4:0x0004, B:6:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean V() throws java.io.IOException {
        int iR0 = -1;
        loop0: while (true) {
            boolean zL0 = false;
            while (true) {
                if (!zL0) {
                    iR0 = R0();
                    if (iR0 <= -1) {
                        break loop0;
                    }
                } else {
                    if (!l0(iR0)) {
                        break;
                    }
                    iR0 = R0();
                    byte[] bArr = org.apache.commons.compress.archivers.zip.V.K2;
                    if (iR0 == bArr[1]) {
                        iR0 = R0();
                        if (iR0 == bArr[2]) {
                            iR0 = R0();
                            if (iR0 == -1) {
                                break loop0;
                            }
                            if (iR0 == bArr[3]) {
                                return true;
                            }
                            zL0 = l0(iR0);
                        } else {
                            if (iR0 == -1) {
                                break loop0;
                            }
                            zL0 = l0(iR0);
                        }
                    } else {
                        if (iR0 == -1) {
                            break loop0;
                        }
                        zL0 = l0(iR0);
                    }
                }
            }
        }
    }

    public final int W0(byte[] bArr, int i, int i2) throws java.io.IOException {
        if (this.j.b) {
            if (this.m == null) {
                a1();
            }
            return this.m.read(bArr, i, i2);
        }
        long size = this.j.a.getSize();
        if (this.j.d >= size) {
            return -1;
        }
        if (this.i.position() >= this.i.limit()) {
            this.i.position(0);
            int i3 = this.g.read(this.i.array());
            if (i3 == -1) {
                this.i.limit(0);
                throw new java.io.IOException("Truncated ZIP file");
            }
            this.i.limit(i3);
            d(i3);
            this.j.e += i3;
        }
        int iMin = java.lang.Math.min(this.i.remaining(), i2);
        if (size - this.j.d < iMin) {
            iMin = (int) (size - this.j.d);
        }
        this.i.get(bArr, i, iMin);
        this.j.d += iMin;
        return iMin;
    }

    public final long X() {
        long bytesRead = this.h.getBytesRead();
        if (this.j.e >= y) {
            while (true) {
                long j = bytesRead + y;
                if (j > this.j.e) {
                    break;
                }
                bytesRead = j;
            }
        }
        return bytesRead;
    }

    @Override // Y20.s
    public long a() {
        if (this.j.a.getMethod() == 0) {
            return this.j.d;
        }
        if (this.j.a.getMethod() == 8) {
            return X();
        }
        if (this.j.a.getMethod() == org.apache.commons.compress.archivers.zip.g0.UNSHRINKING.getCode()) {
            return ((org.apache.commons.compress.archivers.zip.C) this.j.g).a();
        }
        if (this.j.a.getMethod() == org.apache.commons.compress.archivers.zip.g0.IMPLODING.getCode()) {
            return ((org.apache.commons.compress.archivers.zip.C1260g) this.j.g).a();
        }
        if (this.j.a.getMethod() == org.apache.commons.compress.archivers.zip.g0.ENHANCED_DEFLATED.getCode()) {
            return ((G20.a) this.j.g).a();
        }
        if (this.j.a.getMethod() == org.apache.commons.compress.archivers.zip.g0.BZIP2.getCode()) {
            return ((E20.a) this.j.g).a();
        }
        return -1L;
    }

    public org.apache.commons.compress.archivers.zip.P a0() throws java.util.zip.DataFormatException, java.io.IOException {
        boolean z2;
        org.apache.commons.compress.archivers.zip.f0 f0Var;
        org.apache.commons.compress.archivers.zip.f0 f0Var2;
        this.o = 0L;
        org.apache.commons.compress.archivers.zip.U.a aVar = null;
        if (!this.k && !this.l) {
            if (this.j != null) {
                B();
                z2 = false;
            } else {
                z2 = true;
            }
            long jF = f();
            try {
                if (z2) {
                    F0();
                } else {
                    readFully(this.q);
                }
                org.apache.commons.compress.archivers.zip.f0 f0Var3 = new org.apache.commons.compress.archivers.zip.f0(this.q);
                if (!f0Var3.equals(org.apache.commons.compress.archivers.zip.f0.d)) {
                    if (!f0Var3.equals(org.apache.commons.compress.archivers.zip.f0.c) && !f0Var3.equals(org.apache.commons.compress.archivers.zip.f0.h) && !k0(this.q)) {
                        throw new java.util.zip.ZipException(java.lang.String.format("Unexpected record signature: 0X%X", java.lang.Long.valueOf(f0Var3.d())));
                    }
                    this.l = true;
                    e1();
                    return null;
                }
                this.j = new org.apache.commons.compress.archivers.zip.U.c(aVar);
                this.j.a.b0((org.apache.commons.compress.archivers.zip.h0.e(this.q, 4) >> 8) & 15);
                org.apache.commons.compress.archivers.zip.C1263j c1263jE = org.apache.commons.compress.archivers.zip.C1263j.e(this.q, 6);
                boolean zM = c1263jE.m();
                org.apache.commons.compress.archivers.zip.Y y2 = zM ? org.apache.commons.compress.archivers.zip.Z.b : this.d;
                this.j.b = c1263jE.j();
                this.j.a.V(c1263jE);
                this.j.a.setMethod(org.apache.commons.compress.archivers.zip.h0.e(this.q, 8));
                this.j.a.setTime(org.apache.commons.compress.archivers.zip.k0.g(org.apache.commons.compress.archivers.zip.f0.f(this.q, 10)));
                if (this.j.b) {
                    f0Var = null;
                    f0Var2 = null;
                } else {
                    this.j.a.setCrc(org.apache.commons.compress.archivers.zip.f0.f(this.q, 14));
                    f0Var = new org.apache.commons.compress.archivers.zip.f0(this.q, 18);
                    f0Var2 = new org.apache.commons.compress.archivers.zip.f0(this.q, 22);
                }
                int iE = org.apache.commons.compress.archivers.zip.h0.e(this.q, 26);
                int iE2 = org.apache.commons.compress.archivers.zip.h0.e(this.q, 28);
                byte[] bArrU0 = U0(iE);
                this.j.a.Z(y2.decode(bArrU0), bArrU0);
                if (zM) {
                    this.j.a.a0(org.apache.commons.compress.archivers.zip.P.d.NAME_WITH_EFS_FLAG);
                }
                try {
                    this.j.a.setExtra(U0(iE2));
                    if (!zM && this.f) {
                        org.apache.commons.compress.archivers.zip.k0.l(this.j.a, bArrU0, null);
                    }
                    o0(f0Var2, f0Var);
                    this.j.a.X(jF);
                    this.j.a.Q(f());
                    this.j.a.d0(true);
                    org.apache.commons.compress.archivers.zip.g0 methodByCode = org.apache.commons.compress.archivers.zip.g0.getMethodByCode(this.j.a.getMethod());
                    if (this.j.a.getCompressedSize() != -1) {
                        if (org.apache.commons.compress.archivers.zip.k0.c(this.j.a) && methodByCode != org.apache.commons.compress.archivers.zip.g0.STORED && methodByCode != org.apache.commons.compress.archivers.zip.g0.DEFLATED) {
                            org.apache.commons.compress.archivers.zip.U.b bVar = new org.apache.commons.compress.archivers.zip.U.b(this.g, this.j.a.getCompressedSize());
                            int i = org.apache.commons.compress.archivers.zip.U.a.a[methodByCode.ordinal()];
                            if (i == 1) {
                                this.j.g = new org.apache.commons.compress.archivers.zip.C(bVar);
                            } else if (i == 2) {
                                try {
                                    org.apache.commons.compress.archivers.zip.U.c cVar = this.j;
                                    cVar.g = new org.apache.commons.compress.archivers.zip.C1260g(cVar.a.t().d(), this.j.a.t().c(), bVar);
                                } catch (java.lang.IllegalArgumentException e) {
                                    throw new java.io.IOException("bad IMPLODE data", e);
                                }
                            } else if (i == 3) {
                                this.j.g = new E20.a(bVar);
                            } else if (i == 4) {
                                this.j.g = new G20.a(bVar);
                            }
                        }
                    } else if (methodByCode == org.apache.commons.compress.archivers.zip.g0.ENHANCED_DEFLATED) {
                        this.j.g = new G20.a(this.g);
                    }
                    this.v++;
                    return this.j.a;
                } catch (java.lang.RuntimeException e2) {
                    java.util.zip.ZipException zipException = new java.util.zip.ZipException("Invalid extra data in entry " + this.j.a.getName());
                    zipException.initCause(e2);
                    throw zipException;
                }
            } catch (java.io.EOFException unused) {
            }
        }
        return null;
    }

    public final void a1() throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        int i = this.j.c ? 20 : 12;
        boolean zW = false;
        int iX = 0;
        while (!zW) {
            int i2 = this.g.read(this.i.array(), iX, 512 - iX);
            if (i2 <= 0) {
                throw new java.io.IOException("Truncated ZIP file");
            }
            int i3 = i2 + iX;
            if (i3 < 4) {
                iX = i3;
            } else {
                zW = w(byteArrayOutputStream, iX, i2, i);
                if (!zW) {
                    iX = x(byteArrayOutputStream, iX, i2, i);
                }
            }
        }
        if (this.j.a.getCompressedSize() != this.j.a.getSize()) {
            throw new java.util.zip.ZipException("compressed and uncompressed size don't match while reading a stored entry using data descriptor. Either the archive is broken or it can not be read using ZipArchiveInputStream and you must use ZipFile. A common cause for this is a ZIP archive containing a ZIP archive. See http://commons.apache.org/proper/commons-compress/zip.html#ZipArchiveInputStream_vs_ZipFile");
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length != this.j.a.getSize()) {
            throw new java.util.zip.ZipException("actual and claimed size don't match while reading a stored entry using data descriptor. Either the archive is broken or it can not be read using ZipArchiveInputStream and you must use ZipFile. A common cause for this is a ZIP archive containing a ZIP archive. See http://commons.apache.org/proper/commons-compress/zip.html#ZipArchiveInputStream_vs_ZipFile");
        }
        this.m = new java.io.ByteArrayInputStream(byteArray);
    }

    @Override // Y20.s
    public long b() {
        return this.o;
    }

    @Override // t20.AbstractC1578c
    public boolean c(t20.InterfaceC1576a interfaceC1576a) {
        if (!(interfaceC1576a instanceof org.apache.commons.compress.archivers.zip.P)) {
            return false;
        }
        org.apache.commons.compress.archivers.zip.P p = (org.apache.commons.compress.archivers.zip.P) interfaceC1576a;
        return org.apache.commons.compress.archivers.zip.k0.c(p) && k1(p) && g1(p);
    }

    public final void c1(long j) throws java.io.IOException {
        long j2 = 0;
        if (j < 0) {
            throw new java.lang.IllegalArgumentException();
        }
        while (j2 < j) {
            long length = j - j2;
            java.io.InputStream inputStream = this.g;
            byte[] bArr = this.r;
            if (bArr.length <= length) {
                length = bArr.length;
            }
            int i = inputStream.read(bArr, 0, (int) length);
            if (i == -1) {
                return;
            }
            d(i);
            j2 += i;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.k) {
            return;
        }
        this.k = true;
        try {
            this.g.close();
        } finally {
            this.h.end();
        }
    }

    public final void e1() throws java.io.IOException {
        int i = this.v;
        if (i > 0) {
            c1((i * 46) - 30);
            if (V()) {
                c1(16L);
                readFully(this.s);
                int iD = org.apache.commons.compress.archivers.zip.h0.d(this.s);
                if (iD >= 0) {
                    c1(iD);
                    return;
                }
            }
        }
        throw new java.io.IOException("Truncated ZIP file");
    }

    @Override // t20.AbstractC1578c
    public t20.InterfaceC1576a g() throws java.io.IOException {
        return a0();
    }

    public final boolean g1(org.apache.commons.compress.archivers.zip.P p) {
        return p.getCompressedSize() != -1 || p.getMethod() == 8 || p.getMethod() == org.apache.commons.compress.archivers.zip.g0.ENHANCED_DEFLATED.getCode() || (p.t().j() && this.n && p.getMethod() == 0);
    }

    public final boolean k0(byte[] bArr) throws java.io.IOException {
        java.math.BigInteger bigIntegerH = org.apache.commons.compress.archivers.zip.X.h(bArr);
        long length = 8 - bArr.length;
        byte[] bArr2 = D;
        java.math.BigInteger bigIntegerAdd = bigIntegerH.add(java.math.BigInteger.valueOf(length - bArr2.length));
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length2];
        try {
            if (bigIntegerAdd.signum() < 0) {
                int length3 = bArr.length + bigIntegerAdd.intValue();
                if (length3 < 8) {
                    return false;
                }
                int iAbs = java.lang.Math.abs(bigIntegerAdd.intValue());
                java.lang.System.arraycopy(bArr, length3, bArr3, 0, java.lang.Math.min(iAbs, length2));
                if (iAbs < length2) {
                    M0(bArr3, iAbs);
                }
            } else {
                while (true) {
                    java.math.BigInteger bigInteger = E;
                    if (bigIntegerAdd.compareTo(bigInteger) <= 0) {
                        break;
                    }
                    c1(Long.MAX_VALUE);
                    bigIntegerAdd = bigIntegerAdd.add(bigInteger.negate());
                }
                c1(bigIntegerAdd.longValue());
                readFully(bArr3);
            }
            return java.util.Arrays.equals(bArr3, D);
        } catch (java.io.EOFException unused) {
            return false;
        }
    }

    public final boolean k1(org.apache.commons.compress.archivers.zip.P p) {
        return !p.t().j() || (this.n && p.getMethod() == 0) || p.getMethod() == 8 || p.getMethod() == org.apache.commons.compress.archivers.zip.g0.ENHANCED_DEFLATED.getCode();
    }

    public final boolean l0(int i) {
        return i == org.apache.commons.compress.archivers.zip.V.K2[0];
    }

    public final void o0(org.apache.commons.compress.archivers.zip.f0 f0Var, org.apache.commons.compress.archivers.zip.f0 f0Var2) throws java.util.zip.ZipException {
        org.apache.commons.compress.archivers.zip.a0 a0VarP = this.j.a.p(org.apache.commons.compress.archivers.zip.M.f);
        if (a0VarP != null && !(a0VarP instanceof org.apache.commons.compress.archivers.zip.M)) {
            throw new java.util.zip.ZipException("archive contains unparseable zip64 extra field");
        }
        org.apache.commons.compress.archivers.zip.M m = (org.apache.commons.compress.archivers.zip.M) a0VarP;
        this.j.c = m != null;
        if (this.j.b) {
            return;
        }
        if (m != null) {
            org.apache.commons.compress.archivers.zip.f0 f0Var3 = org.apache.commons.compress.archivers.zip.f0.f;
            if (f0Var3.equals(f0Var2) || f0Var3.equals(f0Var)) {
                if (m.i() == null || m.l() == null) {
                    throw new java.util.zip.ZipException("archive contains corrupted zip64 extra field");
                }
                long jD = m.i().d();
                if (jD < 0) {
                    throw new java.util.zip.ZipException("broken archive, entry with negative compressed size");
                }
                this.j.a.setCompressedSize(jD);
                long jD2 = m.l().d();
                if (jD2 < 0) {
                    throw new java.util.zip.ZipException("broken archive, entry with negative size");
                }
                this.j.a.setSize(jD2);
                return;
            }
        }
        if (f0Var2 == null || f0Var == null) {
            return;
        }
        if (f0Var2.d() < 0) {
            throw new java.util.zip.ZipException("broken archive, entry with negative compressed size");
        }
        this.j.a.setCompressedSize(f0Var2.d());
        if (f0Var.d() < 0) {
            throw new java.util.zip.ZipException("broken archive, entry with negative size");
        }
        this.j.a.setSize(f0Var.d());
    }

    public final void p0(byte[] bArr, int i, int i2) throws java.io.IOException {
        ((java.io.PushbackInputStream) this.g).unread(bArr, i, i2);
        j(i2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.util.zip.DataFormatException, java.io.IOException {
        int iW0;
        if (i2 == 0) {
            return 0;
        }
        if (this.k) {
            throw new java.io.IOException("The stream is closed");
        }
        org.apache.commons.compress.archivers.zip.U.c cVar = this.j;
        if (cVar == null) {
            return -1;
        }
        if (i > bArr.length || i2 < 0 || i < 0 || bArr.length - i < i2) {
            throw new java.lang.ArrayIndexOutOfBoundsException();
        }
        org.apache.commons.compress.archivers.zip.k0.d(cVar.a);
        if (!k1(this.j.a)) {
            throw new org.apache.commons.compress.archivers.zip.D(org.apache.commons.compress.archivers.zip.D.a.e, this.j.a);
        }
        if (!g1(this.j.a)) {
            throw new org.apache.commons.compress.archivers.zip.D(org.apache.commons.compress.archivers.zip.D.a.g, this.j.a);
        }
        if (this.j.a.getMethod() == 0) {
            iW0 = W0(bArr, i, i2);
        } else if (this.j.a.getMethod() == 8) {
            iW0 = w0(bArr, i, i2);
        } else {
            if (this.j.a.getMethod() != org.apache.commons.compress.archivers.zip.g0.UNSHRINKING.getCode() && this.j.a.getMethod() != org.apache.commons.compress.archivers.zip.g0.IMPLODING.getCode() && this.j.a.getMethod() != org.apache.commons.compress.archivers.zip.g0.ENHANCED_DEFLATED.getCode() && this.j.a.getMethod() != org.apache.commons.compress.archivers.zip.g0.BZIP2.getCode()) {
                throw new org.apache.commons.compress.archivers.zip.D(org.apache.commons.compress.archivers.zip.g0.getMethodByCode(this.j.a.getMethod()), this.j.a);
            }
            iW0 = this.j.g.read(bArr, i, i2);
        }
        if (iW0 >= 0) {
            this.j.f.update(bArr, i, iW0);
            this.o += iW0;
        }
        return iW0;
    }

    public final void readFully(byte[] bArr) throws java.io.IOException {
        M0(bArr, 0);
    }

    @Override // java.io.InputStream
    public long skip(long j) throws java.util.zip.DataFormatException, java.io.IOException {
        long j2 = 0;
        if (j < 0) {
            throw new java.lang.IllegalArgumentException();
        }
        while (j2 < j) {
            long length = j - j2;
            byte[] bArr = this.r;
            if (bArr.length <= length) {
                length = bArr.length;
            }
            int i = read(bArr, 0, (int) length);
            if (i == -1) {
                return j2;
            }
            j2 += i;
        }
        return j2;
    }

    public final void v0() throws java.io.IOException {
        readFully(this.t);
        org.apache.commons.compress.archivers.zip.f0 f0Var = new org.apache.commons.compress.archivers.zip.f0(this.t);
        if (org.apache.commons.compress.archivers.zip.f0.e.equals(f0Var)) {
            readFully(this.t);
            f0Var = new org.apache.commons.compress.archivers.zip.f0(this.t);
        }
        this.j.a.setCrc(f0Var.d());
        readFully(this.u);
        org.apache.commons.compress.archivers.zip.f0 f0Var2 = new org.apache.commons.compress.archivers.zip.f0(this.u, 8);
        if (!f0Var2.equals(org.apache.commons.compress.archivers.zip.f0.c) && !f0Var2.equals(org.apache.commons.compress.archivers.zip.f0.d)) {
            long jE = org.apache.commons.compress.archivers.zip.X.e(this.u);
            if (jE < 0) {
                throw new java.util.zip.ZipException("broken archive, entry with negative compressed size");
            }
            this.j.a.setCompressedSize(jE);
            long jF = org.apache.commons.compress.archivers.zip.X.f(this.u, 8);
            if (jF < 0) {
                throw new java.util.zip.ZipException("broken archive, entry with negative size");
            }
            this.j.a.setSize(jF);
            return;
        }
        p0(this.u, 8, 8);
        long jE2 = org.apache.commons.compress.archivers.zip.f0.e(this.u);
        if (jE2 < 0) {
            throw new java.util.zip.ZipException("broken archive, entry with negative compressed size");
        }
        this.j.a.setCompressedSize(jE2);
        long jF2 = org.apache.commons.compress.archivers.zip.f0.f(this.u, 4);
        if (jF2 < 0) {
            throw new java.util.zip.ZipException("broken archive, entry with negative size");
        }
        this.j.a.setSize(jF2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(java.io.ByteArrayOutputStream byteArrayOutputStream, int i, int i2, int i3) throws java.io.IOException {
        int i4;
        boolean z2 = false;
        int i5 = 0;
        while (!z2) {
            int i6 = i + i2;
            if (i5 >= i6 - 4) {
                break;
            }
            byte b2 = this.i.array()[i5];
            byte[] bArr = A;
            if (b2 == bArr[0] && this.i.array()[i5 + 1] == bArr[1]) {
                if (i5 < i3 || this.i.array()[i5 + 2] != bArr[2] || this.i.array()[i5 + 3] != bArr[3]) {
                    int i7 = i5 + 2;
                    byte b3 = this.i.array()[i7];
                    byte[] bArr2 = B;
                    if (b3 == bArr2[2] && this.i.array()[i5 + 3] == bArr2[3]) {
                        i4 = i5 - i3;
                    } else {
                        byte b4 = this.i.array()[i7];
                        byte[] bArr3 = C;
                        if (b4 == bArr3[2] && this.i.array()[i5 + 3] == bArr3[3]) {
                            i4 = i5;
                        } else {
                            i4 = i5;
                            if (!z2) {
                                p0(this.i.array(), i4, i6 - i4);
                                byteArrayOutputStream.write(this.i.array(), 0, i4);
                                v0();
                            }
                        }
                    }
                    z2 = true;
                    if (!z2) {
                    }
                }
            }
            i5++;
        }
        return z2;
    }

    public final int w0(byte[] bArr, int i, int i2) throws java.util.zip.DataFormatException, java.io.IOException {
        int iI0 = I0(bArr, i, i2);
        if (iI0 <= 0) {
            if (this.h.finished()) {
                return -1;
            }
            if (this.h.needsDictionary()) {
                throw new java.util.zip.ZipException("This archive needs a preset dictionary which is not supported by Commons Compress.");
            }
            if (iI0 == -1) {
                throw new java.io.IOException("Truncated ZIP file");
            }
        }
        return iI0;
    }

    public final int x(java.io.ByteArrayOutputStream byteArrayOutputStream, int i, int i2, int i3) {
        int i4 = i + i2;
        int i5 = (i4 - i3) - 3;
        if (i5 <= 0) {
            return i4;
        }
        byteArrayOutputStream.write(this.i.array(), 0, i5);
        int i6 = i3 + 3;
        java.lang.System.arraycopy(this.i.array(), i5, this.i.array(), 0, i6);
        return i6;
    }

    public U(java.io.InputStream inputStream, java.lang.String str) {
        this(inputStream, str, true);
    }

    public static final class c {
        public final org.apache.commons.compress.archivers.zip.P a;
        public boolean b;
        public boolean c;
        public long d;
        public long e;
        public final java.util.zip.CRC32 f;
        public java.io.InputStream g;

        public c() {
            this.a = new org.apache.commons.compress.archivers.zip.P();
            this.f = new java.util.zip.CRC32();
        }

        public static /* synthetic */ long m(org.apache.commons.compress.archivers.zip.U.c cVar) {
            long j = cVar.e;
            cVar.e = 1 + j;
            return j;
        }

        public /* synthetic */ c(org.apache.commons.compress.archivers.zip.U.a aVar) {
            this();
        }
    }

    public U(java.io.InputStream inputStream, java.lang.String str, boolean z2) {
        this(inputStream, str, z2, false);
    }

    public U(java.io.InputStream inputStream, java.lang.String str, boolean z2, boolean z3) {
        this(inputStream, str, z2, z3, false);
    }

    public class b extends java.io.InputStream {
        public final java.io.InputStream a;
        public final long b;
        public long c;

        public b(java.io.InputStream inputStream, long j) {
            this.b = j;
            this.a = inputStream;
        }

        @Override // java.io.InputStream
        public int available() throws java.io.IOException {
            long j = this.b;
            if (j < 0 || this.c < j) {
                return this.a.available();
            }
            return 0;
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            long j = this.b;
            if (j >= 0 && this.c >= j) {
                return -1;
            }
            int i = this.a.read();
            this.c++;
            org.apache.commons.compress.archivers.zip.U.this.d(1);
            org.apache.commons.compress.archivers.zip.U.c.m(org.apache.commons.compress.archivers.zip.U.this.j);
            return i;
        }

        @Override // java.io.InputStream
        public long skip(long j) throws java.io.IOException {
            long j2 = this.b;
            if (j2 >= 0) {
                j = java.lang.Math.min(j, j2 - this.c);
            }
            long jM = Y20.r.m(this.a, j);
            this.c += jM;
            return jM;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) throws java.io.IOException {
            return read(bArr, 0, bArr.length);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            if (i2 == 0) {
                return 0;
            }
            long j = this.b;
            if (j >= 0 && this.c >= j) {
                return -1;
            }
            int i3 = this.a.read(bArr, i, (int) (j >= 0 ? java.lang.Math.min(i2, j - this.c) : i2));
            if (i3 == -1) {
                return -1;
            }
            long j2 = i3;
            this.c += j2;
            org.apache.commons.compress.archivers.zip.U.this.d(i3);
            org.apache.commons.compress.archivers.zip.U.this.j.e += j2;
            return i3;
        }
    }

    public U(java.io.InputStream inputStream, java.lang.String str, boolean z2, boolean z3, boolean z4) {
        this.h = new java.util.zip.Inflater(true);
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(512);
        this.i = byteBufferAllocate;
        this.q = new byte[30];
        this.r = new byte[1024];
        this.s = new byte[2];
        this.t = new byte[4];
        this.u = new byte[16];
        this.e = str;
        this.d = org.apache.commons.compress.archivers.zip.Z.a(str);
        this.f = z2;
        this.g = new java.io.PushbackInputStream(inputStream, byteBufferAllocate.capacity());
        this.n = z3;
        this.p = z4;
        byteBufferAllocate.limit(0);
    }
}
