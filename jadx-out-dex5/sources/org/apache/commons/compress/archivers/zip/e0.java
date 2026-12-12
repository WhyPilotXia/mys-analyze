package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e0 implements java.io.Closeable {
    public static final int A = 2;
    public static final int B = 3;
    public static final int D = 42;
    public static final int F = 22;
    public static final int G = 65557;
    public static final int H = 16;
    public static final int I = 6;
    public static final int J = 8;
    public static final int K = 20;
    public static final int L = 8;
    public static final int M = 48;
    public static final int N = 20;
    public static final int O = 24;
    public static final long P = 26;
    public static final int v = 509;
    public static final int w = 15;
    public static final int x = 8;
    public static final int y = 0;
    public static final int z = 1;
    public final java.util.List<org.apache.commons.compress.archivers.zip.P> a;
    public final java.util.Map<java.lang.String, java.util.LinkedList<org.apache.commons.compress.archivers.zip.P>> b;
    public final java.lang.String c;
    public final org.apache.commons.compress.archivers.zip.Y d;
    public final java.lang.String e;
    public final java.nio.channels.SeekableByteChannel f;
    public final boolean g;
    public volatile boolean h;
    public final boolean i;
    public final byte[] j;
    public final byte[] k;
    public final byte[] l;
    public final byte[] m;
    public final java.nio.ByteBuffer n;
    public final java.nio.ByteBuffer o;
    public final java.nio.ByteBuffer p;
    public final java.nio.ByteBuffer q;
    public long r;
    public long s;
    public long t;
    public final java.util.Comparator<org.apache.commons.compress.archivers.zip.P> u;
    public static final byte[] C = new byte[1];
    public static final long E = org.apache.commons.compress.archivers.zip.f0.e(org.apache.commons.compress.archivers.zip.V.C2);

    public class a extends org.apache.commons.compress.archivers.zip.C1264k {
        public final /* synthetic */ java.util.zip.Inflater c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(java.io.InputStream inputStream, java.util.zip.Inflater inflater, java.util.zip.Inflater inflater2) {
            super(inputStream, inflater);
            this.c = inflater2;
        }

        @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            try {
                super.close();
            } finally {
                this.c.end();
            }
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[org.apache.commons.compress.archivers.zip.g0.values().length];
            a = iArr;
            try {
                iArr[org.apache.commons.compress.archivers.zip.g0.STORED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.UNSHRINKING.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.IMPLODING.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.DEFLATED.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.BZIP2.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.ENHANCED_DEFLATED.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.AES_ENCRYPTED.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.EXPANDING_LEVEL_1.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.EXPANDING_LEVEL_2.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.EXPANDING_LEVEL_3.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.EXPANDING_LEVEL_4.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.JPEG.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.LZMA.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.PKWARE_IMPLODING.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.PPMD.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.TOKENIZATION.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError unused16) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.UNKNOWN.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError unused17) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.WAVPACK.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError unused18) {
            }
            try {
                a[org.apache.commons.compress.archivers.zip.g0.XZ.ordinal()] = 19;
            } catch (java.lang.NoSuchFieldError unused19) {
            }
        }
    }

    public class c extends Y20.c {
        public final java.nio.channels.FileChannel d;

        public c(long j, long j2) {
            super(j, j2);
            this.d = (java.nio.channels.FileChannel) org.apache.commons.compress.archivers.zip.e0.this.f;
        }

        @Override // Y20.c
        public int a(long j, java.nio.ByteBuffer byteBuffer) throws java.io.IOException {
            int i = this.d.read(byteBuffer, j);
            byteBuffer.flip();
            return i;
        }
    }

    public static class d extends org.apache.commons.compress.archivers.zip.P {
        @Override // org.apache.commons.compress.archivers.zip.P
        public boolean equals(java.lang.Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            org.apache.commons.compress.archivers.zip.e0.d dVar = (org.apache.commons.compress.archivers.zip.e0.d) obj;
            return w() == dVar.w() && super.c() == dVar.c() && super.n() == dVar.n();
        }

        @Override // org.apache.commons.compress.archivers.zip.P, java.util.zip.ZipEntry
        public int hashCode() {
            return (super.hashCode() * 3) + ((int) w()) + ((int) (w() >> 32));
        }
    }

    public static final class e {
        public final byte[] a;
        public final byte[] b;

        public /* synthetic */ e(byte[] bArr, byte[] bArr2, org.apache.commons.compress.archivers.zip.e0.a aVar) {
            this(bArr, bArr2);
        }

        public e(byte[] bArr, byte[] bArr2) {
            this.a = bArr;
            this.b = bArr2;
        }
    }

    public static class f extends Y20.m implements Y20.s {
        public f(java.io.InputStream inputStream) {
            super(inputStream);
        }

        @Override // Y20.s
        public long a() {
            return super.d();
        }

        @Override // Y20.s
        public long b() {
            return a();
        }
    }

    public e0(java.io.File file) throws java.io.IOException {
        this(file, "UTF8");
    }

    public static /* synthetic */ java.util.LinkedList R(java.lang.String str) {
        return new java.util.LinkedList();
    }

    public static void d(org.apache.commons.compress.archivers.zip.e0 e0Var) throws java.io.IOException {
        Y20.r.a(e0Var);
    }

    public java.io.InputStream B(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        if (!(p instanceof org.apache.commons.compress.archivers.zip.e0.d)) {
            return null;
        }
        org.apache.commons.compress.archivers.zip.k0.d(p);
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(f(j(p), p.getCompressedSize()));
        switch (org.apache.commons.compress.archivers.zip.e0.b.a[org.apache.commons.compress.archivers.zip.g0.getMethodByCode(p.getMethod()).ordinal()]) {
            case 1:
                return new org.apache.commons.compress.archivers.zip.e0.f(bufferedInputStream);
            case 2:
                return new org.apache.commons.compress.archivers.zip.C(bufferedInputStream);
            case 3:
                try {
                    return new org.apache.commons.compress.archivers.zip.C1260g(p.t().d(), p.t().c(), bufferedInputStream);
                } catch (java.lang.IllegalArgumentException e2) {
                    throw new java.io.IOException("bad IMPLODE data", e2);
                }
            case 4:
                java.util.zip.Inflater inflater = new java.util.zip.Inflater(true);
                return new org.apache.commons.compress.archivers.zip.e0.a(new java.io.SequenceInputStream(bufferedInputStream, new java.io.ByteArrayInputStream(C)), inflater, inflater);
            case 5:
                return new E20.a(bufferedInputStream);
            case 6:
                return new G20.a(bufferedInputStream);
            default:
                throw new org.apache.commons.compress.archivers.zip.D(org.apache.commons.compress.archivers.zip.g0.getMethodByCode(p.getMethod()), p);
        }
    }

    public final void F0(int i) throws java.io.IOException {
        long jPosition = this.f.position() + i;
        if (jPosition > this.f.size()) {
            throw new java.io.EOFException();
        }
        this.f.position(jPosition);
    }

    public final boolean I0() throws java.io.IOException {
        this.f.position(0L);
        this.o.rewind();
        Y20.r.j(this.f, this.o);
        return java.util.Arrays.equals(this.k, org.apache.commons.compress.archivers.zip.V.x2);
    }

    public final boolean M0(long j, long j2, byte[] bArr) throws java.io.IOException {
        long size = this.f.size() - j;
        long jMax = java.lang.Math.max(0L, this.f.size() - j2);
        boolean z2 = false;
        if (size >= 0) {
            while (true) {
                if (size < jMax) {
                    break;
                }
                this.f.position(size);
                try {
                    this.o.rewind();
                    Y20.r.j(this.f, this.o);
                    this.o.flip();
                    if (this.o.get() == bArr[0] && this.o.get() == bArr[1] && this.o.get() == bArr[2] && this.o.get() == bArr[3]) {
                        z2 = true;
                        break;
                    }
                    size--;
                } catch (java.io.EOFException unused) {
                }
            }
        }
        if (z2) {
            this.f.position(size);
        }
        return z2;
    }

    public java.io.InputStream P(org.apache.commons.compress.archivers.zip.P p) {
        if (!(p instanceof org.apache.commons.compress.archivers.zip.e0.d)) {
            return null;
        }
        long jC = p.c();
        if (jC == -1) {
            return null;
        }
        return f(jC, p.getCompressedSize());
    }

    public java.lang.String Q(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        if (p == null || !p.J()) {
            return null;
        }
        java.io.InputStream inputStreamB = B(p);
        try {
            java.lang.String strDecode = this.d.decode(Y20.r.n(inputStreamB));
            if (inputStreamB != null) {
                inputStreamB.close();
            }
            return strDecode;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                if (inputStreamB != null) {
                    try {
                        inputStreamB.close();
                    } catch (java.lang.Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public final java.util.Map<org.apache.commons.compress.archivers.zip.P, org.apache.commons.compress.archivers.zip.e0.e> V() throws java.io.IOException {
        java.util.HashMap map = new java.util.HashMap();
        X();
        this.t = this.f.position();
        this.o.rewind();
        Y20.r.j(this.f, this.o);
        long jE = org.apache.commons.compress.archivers.zip.f0.e(this.k);
        if (jE != E && I0()) {
            throw new java.io.IOException("Central directory is empty, can't expand corrupt archive.");
        }
        while (jE == E) {
            m0(map);
            this.o.rewind();
            Y20.r.j(this.f, this.o);
            jE = org.apache.commons.compress.archivers.zip.f0.e(this.k);
        }
        return map;
    }

    public final void X() throws java.io.IOException {
        l0();
        boolean zEquals = false;
        boolean z2 = this.f.position() > 20;
        if (z2) {
            java.nio.channels.SeekableByteChannel seekableByteChannel = this.f;
            seekableByteChannel.position(seekableByteChannel.position() - 20);
            this.o.rewind();
            Y20.r.j(this.f, this.o);
            zEquals = java.util.Arrays.equals(org.apache.commons.compress.archivers.zip.V.K3, this.k);
        }
        if (zEquals) {
            k0();
            return;
        }
        if (z2) {
            F0(16);
        }
        a0();
    }

    public final void a0() throws java.io.IOException {
        if (!this.i) {
            F0(16);
            this.o.rewind();
            Y20.r.j(this.f, this.o);
            this.r = 0L;
            long jE = org.apache.commons.compress.archivers.zip.f0.e(this.k);
            this.s = jE;
            this.f.position(jE);
            return;
        }
        F0(6);
        this.q.rewind();
        Y20.r.j(this.f, this.q);
        this.r = org.apache.commons.compress.archivers.zip.h0.d(this.m);
        F0(8);
        this.o.rewind();
        Y20.r.j(this.f, this.o);
        long jE2 = org.apache.commons.compress.archivers.zip.f0.e(this.k);
        this.s = jE2;
        ((org.apache.commons.compress.archivers.zip.j0) this.f).c(this.r, jE2);
    }

    public boolean c(org.apache.commons.compress.archivers.zip.P p) {
        return org.apache.commons.compress.archivers.zip.k0.c(p);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.h = true;
        this.f.close();
    }

    public void e(org.apache.commons.compress.archivers.zip.V v2, org.apache.commons.compress.archivers.zip.Q q) throws java.io.IOException {
        java.util.Enumeration<org.apache.commons.compress.archivers.zip.P> enumerationX = x();
        while (enumerationX.hasMoreElements()) {
            org.apache.commons.compress.archivers.zip.P pNextElement = enumerationX.nextElement();
            if (q.a(pNextElement)) {
                v2.r(pNextElement, P(pNextElement));
            }
        }
    }

    public final Y20.c f(long j, long j2) {
        if (j < 0 || j2 < 0 || j + j2 < j) {
            throw new java.lang.IllegalArgumentException("Corrupted archive, stream boundaries are out of range");
        }
        return this.f instanceof java.nio.channels.FileChannel ? new org.apache.commons.compress.archivers.zip.e0.c(j, j2) : new Y20.e(j, j2, this.f);
    }

    public void finalize() throws java.lang.Throwable {
        try {
            if (!this.h) {
                java.lang.System.err.println("Cleaning up unclosed ZipFile for archive " + this.e);
                close();
            }
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        for (org.apache.commons.compress.archivers.zip.P p : this.a) {
            this.b.computeIfAbsent(p.getName(), new java.util.function.Function() { // from class: org.apache.commons.compress.archivers.zip.b0
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return org.apache.commons.compress.archivers.zip.e0.R((java.lang.String) obj);
                }
            }).addLast(p);
        }
    }

    public final long j(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        long jC = p.c();
        if (jC != -1) {
            return jC;
        }
        v0(p);
        return p.c();
    }

    public final void k0() throws java.io.IOException {
        if (this.i) {
            this.o.rewind();
            Y20.r.j(this.f, this.o);
            long jE = org.apache.commons.compress.archivers.zip.f0.e(this.k);
            this.n.rewind();
            Y20.r.j(this.f, this.n);
            ((org.apache.commons.compress.archivers.zip.j0) this.f).c(jE, org.apache.commons.compress.archivers.zip.X.e(this.j));
        } else {
            F0(4);
            this.n.rewind();
            Y20.r.j(this.f, this.n);
            this.f.position(org.apache.commons.compress.archivers.zip.X.e(this.j));
        }
        this.o.rewind();
        Y20.r.j(this.f, this.o);
        if (!java.util.Arrays.equals(this.k, org.apache.commons.compress.archivers.zip.V.V2)) {
            throw new java.util.zip.ZipException("Archive's ZIP64 end of central directory locator is corrupt.");
        }
        if (!this.i) {
            F0(44);
            this.n.rewind();
            Y20.r.j(this.f, this.n);
            this.r = 0L;
            long jE2 = org.apache.commons.compress.archivers.zip.X.e(this.j);
            this.s = jE2;
            this.f.position(jE2);
            return;
        }
        F0(16);
        this.o.rewind();
        Y20.r.j(this.f, this.o);
        this.r = org.apache.commons.compress.archivers.zip.f0.e(this.k);
        F0(24);
        this.n.rewind();
        Y20.r.j(this.f, this.n);
        long jE3 = org.apache.commons.compress.archivers.zip.X.e(this.j);
        this.s = jE3;
        ((org.apache.commons.compress.archivers.zip.j0) this.f).c(this.r, jE3);
    }

    public final void l0() throws java.io.IOException {
        if (!M0(22L, 65557L, org.apache.commons.compress.archivers.zip.V.K2)) {
            throw new java.util.zip.ZipException("Archive is not a ZIP archive");
        }
    }

    public final void m0(java.util.Map<org.apache.commons.compress.archivers.zip.P, org.apache.commons.compress.archivers.zip.e0.e> map) throws java.io.IOException {
        this.p.rewind();
        Y20.r.j(this.f, this.p);
        org.apache.commons.compress.archivers.zip.e0.d dVar = new org.apache.commons.compress.archivers.zip.e0.d();
        int iE = org.apache.commons.compress.archivers.zip.h0.e(this.l, 0);
        dVar.g0(iE);
        dVar.b0((iE >> 8) & 15);
        dVar.h0(org.apache.commons.compress.archivers.zip.h0.e(this.l, 2));
        org.apache.commons.compress.archivers.zip.C1263j c1263jE = org.apache.commons.compress.archivers.zip.C1263j.e(this.l, 4);
        boolean zM = c1263jE.m();
        org.apache.commons.compress.archivers.zip.Y y2 = zM ? org.apache.commons.compress.archivers.zip.Z.b : this.d;
        if (zM) {
            dVar.a0(org.apache.commons.compress.archivers.zip.P.d.NAME_WITH_EFS_FLAG);
        }
        dVar.V(c1263jE);
        dVar.c0(org.apache.commons.compress.archivers.zip.h0.e(this.l, 4));
        dVar.setMethod(org.apache.commons.compress.archivers.zip.h0.e(this.l, 6));
        dVar.setTime(org.apache.commons.compress.archivers.zip.k0.g(org.apache.commons.compress.archivers.zip.f0.f(this.l, 8)));
        dVar.setCrc(org.apache.commons.compress.archivers.zip.f0.f(this.l, 12));
        long jF = org.apache.commons.compress.archivers.zip.f0.f(this.l, 16);
        if (jF < 0) {
            throw new java.io.IOException("broken archive, entry with negative compressed size");
        }
        dVar.setCompressedSize(jF);
        long jF2 = org.apache.commons.compress.archivers.zip.f0.f(this.l, 20);
        if (jF2 < 0) {
            throw new java.io.IOException("broken archive, entry with negative size");
        }
        dVar.setSize(jF2);
        int iE2 = org.apache.commons.compress.archivers.zip.h0.e(this.l, 24);
        if (iE2 < 0) {
            throw new java.io.IOException("broken archive, entry with negative fileNameLen");
        }
        int iE3 = org.apache.commons.compress.archivers.zip.h0.e(this.l, 26);
        if (iE3 < 0) {
            throw new java.io.IOException("broken archive, entry with negative extraLen");
        }
        int iE4 = org.apache.commons.compress.archivers.zip.h0.e(this.l, 28);
        if (iE4 < 0) {
            throw new java.io.IOException("broken archive, entry with negative commentLen");
        }
        dVar.R(org.apache.commons.compress.archivers.zip.h0.e(this.l, 30));
        dVar.W(org.apache.commons.compress.archivers.zip.h0.e(this.l, 32));
        dVar.S(org.apache.commons.compress.archivers.zip.f0.f(this.l, 34));
        byte[] bArrL = Y20.r.l(this.f, iE2);
        if (bArrL.length < iE2) {
            throw new java.io.EOFException();
        }
        dVar.Z(y2.decode(bArrL), bArrL);
        dVar.X(org.apache.commons.compress.archivers.zip.f0.f(this.l, 38));
        this.a.add(dVar);
        byte[] bArrL2 = Y20.r.l(this.f, iE3);
        if (bArrL2.length < iE3) {
            throw new java.io.EOFException();
        }
        try {
            dVar.O(bArrL2);
            w0(dVar);
            p0(dVar);
            byte[] bArrL3 = Y20.r.l(this.f, iE4);
            if (bArrL3.length < iE4) {
                throw new java.io.EOFException();
            }
            dVar.setComment(y2.decode(bArrL3));
            if (!zM && this.g) {
                map.put(dVar, new org.apache.commons.compress.archivers.zip.e0.e(bArrL, bArrL3, null));
            }
            dVar.d0(true);
        } catch (java.lang.RuntimeException e2) {
            java.util.zip.ZipException zipException = new java.util.zip.ZipException("Invalid extra data in entry " + dVar.getName());
            zipException.initCause(e2);
            throw zipException;
        }
    }

    public java.lang.String o() {
        return this.c;
    }

    public final void o0(java.util.Map<org.apache.commons.compress.archivers.zip.P, org.apache.commons.compress.archivers.zip.e0.e> map) throws java.io.IOException {
        java.util.Iterator<org.apache.commons.compress.archivers.zip.P> it = this.a.iterator();
        while (it.hasNext()) {
            org.apache.commons.compress.archivers.zip.e0.d dVar = (org.apache.commons.compress.archivers.zip.e0.d) it.next();
            int[] iArrV0 = v0(dVar);
            int i = iArrV0[0];
            int i2 = iArrV0[1];
            F0(i);
            byte[] bArrL = Y20.r.l(this.f, i2);
            if (bArrL.length < i2) {
                throw new java.io.EOFException();
            }
            try {
                dVar.setExtra(bArrL);
                if (map.containsKey(dVar)) {
                    org.apache.commons.compress.archivers.zip.e0.e eVar = map.get(dVar);
                    org.apache.commons.compress.archivers.zip.k0.l(dVar, eVar.a, eVar.b);
                }
            } catch (java.lang.RuntimeException e2) {
                java.util.zip.ZipException zipException = new java.util.zip.ZipException("Invalid extra data in entry " + dVar.getName());
                zipException.initCause(e2);
                throw zipException;
            }
        }
    }

    public final void p0(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        if (p.n() < 0) {
            throw new java.io.IOException("broken archive, entry with negative disk number");
        }
        if (p.w() < 0) {
            throw new java.io.IOException("broken archive, entry with negative local file header offset");
        }
        if (!this.i) {
            if (p.w() <= this.t) {
                return;
            }
            throw new java.io.IOException("local file header for " + p.getName() + " starts after central directory");
        }
        if (p.n() > this.r) {
            throw new java.io.IOException("local file header for " + p.getName() + " starts on a later disk than central directory");
        }
        if (p.n() != this.r || p.w() <= this.s) {
            return;
        }
        throw new java.io.IOException("local file header for " + p.getName() + " starts after central directory");
    }

    public java.lang.Iterable<org.apache.commons.compress.archivers.zip.P> r(java.lang.String str) {
        java.util.LinkedList<org.apache.commons.compress.archivers.zip.P> linkedList = this.b.get(str);
        return linkedList != null ? linkedList : java.util.Collections.emptyList();
    }

    public java.util.Enumeration<org.apache.commons.compress.archivers.zip.P> s() {
        return java.util.Collections.enumeration(this.a);
    }

    public final int[] v0(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        long jW = p.w();
        if (this.i) {
            ((org.apache.commons.compress.archivers.zip.j0) this.f).c(p.n(), jW + 26);
            jW = this.f.position() - 26;
        } else {
            this.f.position(26 + jW);
        }
        this.o.rewind();
        Y20.r.j(this.f, this.o);
        this.o.flip();
        this.o.get(this.m);
        int iD = org.apache.commons.compress.archivers.zip.h0.d(this.m);
        this.o.get(this.m);
        int iD2 = org.apache.commons.compress.archivers.zip.h0.d(this.m);
        p.Q(jW + 30 + iD + iD2);
        if (p.c() + p.getCompressedSize() <= this.t) {
            return new int[]{iD, iD2};
        }
        throw new java.io.IOException("data for " + p.getName() + " overlaps with central directory.");
    }

    public java.lang.Iterable<org.apache.commons.compress.archivers.zip.P> w(java.lang.String str) {
        org.apache.commons.compress.archivers.zip.P[] pArr = org.apache.commons.compress.archivers.zip.P.z;
        if (this.b.containsKey(str)) {
            pArr = (org.apache.commons.compress.archivers.zip.P[]) this.b.get(str).toArray(pArr);
            java.util.Arrays.sort(pArr, this.u);
        }
        return java.util.Arrays.asList(pArr);
    }

    public final void w0(org.apache.commons.compress.archivers.zip.P p) throws java.io.IOException {
        org.apache.commons.compress.archivers.zip.a0 a0VarP = p.p(org.apache.commons.compress.archivers.zip.M.f);
        if (a0VarP != null && !(a0VarP instanceof org.apache.commons.compress.archivers.zip.M)) {
            throw new java.util.zip.ZipException("archive contains unparseable zip64 extra field");
        }
        org.apache.commons.compress.archivers.zip.M m = (org.apache.commons.compress.archivers.zip.M) a0VarP;
        if (m != null) {
            boolean z2 = p.getSize() == 4294967295L;
            boolean z3 = p.getCompressedSize() == 4294967295L;
            boolean z4 = p.w() == 4294967295L;
            boolean z5 = p.n() == 65535;
            m.m(z2, z3, z4, z5);
            if (z2) {
                long jD = m.l().d();
                if (jD < 0) {
                    throw new java.io.IOException("broken archive, entry with negative size");
                }
                p.setSize(jD);
            } else if (z3) {
                m.q(new org.apache.commons.compress.archivers.zip.X(p.getSize()));
            }
            if (z3) {
                long jD2 = m.i().d();
                if (jD2 < 0) {
                    throw new java.io.IOException("broken archive, entry with negative compressed size");
                }
                p.setCompressedSize(jD2);
            } else if (z2) {
                m.n(new org.apache.commons.compress.archivers.zip.X(p.getCompressedSize()));
            }
            if (z4) {
                p.X(m.k().d());
            }
            if (z5) {
                p.R(m.j().d());
            }
        }
    }

    public java.util.Enumeration<org.apache.commons.compress.archivers.zip.P> x() {
        org.apache.commons.compress.archivers.zip.P[] pArr = (org.apache.commons.compress.archivers.zip.P[]) this.a.toArray(org.apache.commons.compress.archivers.zip.P.z);
        java.util.Arrays.sort(pArr, this.u);
        return java.util.Collections.enumeration(java.util.Arrays.asList(pArr));
    }

    public org.apache.commons.compress.archivers.zip.P z(java.lang.String str) {
        java.util.LinkedList<org.apache.commons.compress.archivers.zip.P> linkedList = this.b.get(str);
        if (linkedList != null) {
            return linkedList.getFirst();
        }
        return null;
    }

    public e0(java.lang.String str) throws java.io.IOException {
        this(new java.io.File(str), "UTF8");
    }

    public e0(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        this(new java.io.File(str), str2, true);
    }

    public e0(java.io.File file, java.lang.String str) throws java.io.IOException {
        this(file, str, true);
    }

    public e0(java.io.File file, java.lang.String str, boolean z2) throws java.io.IOException {
        this(file, str, z2, false);
    }

    public e0(java.io.File file, java.lang.String str, boolean z2, boolean z3) throws java.io.IOException {
        this(java.nio.file.Files.newByteChannel(file.toPath(), java.util.EnumSet.of(java.nio.file.StandardOpenOption.READ), new java.nio.file.attribute.FileAttribute[0]), file.getAbsolutePath(), str, z2, true, z3);
    }

    public e0(java.nio.channels.SeekableByteChannel seekableByteChannel) throws java.io.IOException {
        this(seekableByteChannel, z20.C1923p.m, "UTF8", true);
    }

    public e0(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str) throws java.io.IOException {
        this(seekableByteChannel, z20.C1923p.m, str, true);
    }

    public e0(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str, java.lang.String str2, boolean z2) throws java.io.IOException {
        this(seekableByteChannel, str, str2, z2, false, false);
    }

    public e0(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str, java.lang.String str2, boolean z2, boolean z3) throws java.io.IOException {
        this(seekableByteChannel, str, str2, z2, false, z3);
    }

    public e0(java.nio.channels.SeekableByteChannel seekableByteChannel, java.lang.String str, java.lang.String str2, boolean z2, boolean z3, boolean z4) throws java.io.IOException {
        this.a = new java.util.LinkedList();
        this.b = new java.util.HashMap(v);
        this.h = true;
        byte[] bArr = new byte[8];
        this.j = bArr;
        byte[] bArr2 = new byte[4];
        this.k = bArr2;
        byte[] bArr3 = new byte[42];
        this.l = bArr3;
        byte[] bArr4 = new byte[2];
        this.m = bArr4;
        this.n = java.nio.ByteBuffer.wrap(bArr);
        this.o = java.nio.ByteBuffer.wrap(bArr2);
        this.p = java.nio.ByteBuffer.wrap(bArr3);
        this.q = java.nio.ByteBuffer.wrap(bArr4);
        this.u = java.util.Comparator.comparingLong(new java.util.function.ToLongFunction() { // from class: org.apache.commons.compress.archivers.zip.c0
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(java.lang.Object obj) {
                return ((org.apache.commons.compress.archivers.zip.P) obj).n();
            }
        }).thenComparingLong(new java.util.function.ToLongFunction() { // from class: org.apache.commons.compress.archivers.zip.d0
            @Override // java.util.function.ToLongFunction
            public final long applyAsLong(java.lang.Object obj) {
                return ((org.apache.commons.compress.archivers.zip.P) obj).w();
            }
        });
        this.i = seekableByteChannel instanceof org.apache.commons.compress.archivers.zip.j0;
        this.e = str;
        this.c = str2;
        this.d = org.apache.commons.compress.archivers.zip.Z.a(str2);
        this.g = z2;
        this.f = seekableByteChannel;
        try {
            try {
                java.util.Map<org.apache.commons.compress.archivers.zip.P, org.apache.commons.compress.archivers.zip.e0.e> mapV = V();
                if (!z4) {
                    o0(mapV);
                }
                g();
                this.h = false;
            } catch (java.io.IOException e2) {
                throw new java.io.IOException("Error on ZipFile " + str, e2);
            }
        } catch (java.lang.Throwable th) {
            this.h = true;
            if (z3) {
                Y20.r.a(this.f);
            }
            throw th;
        }
    }
}
