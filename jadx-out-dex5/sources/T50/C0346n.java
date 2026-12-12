package T50;

/* renamed from: T50.n, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0346n extends e60.T {
    public static final int m = 2;
    public final T50.AbstractC0348p c;
    public java.util.List<org.eclipse.jgit.transport.C1320c0> e;
    public e60.N<org.eclipse.jgit.transport.C1320c0> f;
    public T50.C0338f g;
    public T50.b0 h;
    public T50.B i;
    public T50.C0346n.a j;
    public boolean k;
    public int d = 9;
    public boolean l = true;

    /* renamed from: T50.n$d */
    public class d extends e60.U {
        public final e60.M a;
        public final int b;
        public final long c;
        public final T50.b0 d;
        public final long e;

        /* renamed from: T50.n$d$a */
        public class a extends e60.W.a {
            public final /* synthetic */ T50.M e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, long j, java.io.InputStream inputStream, T50.M m) {
                super(i, j, inputStream);
                this.e = m;
            }

            @Override // e60.W.a, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws java.io.IOException {
                this.e.close();
                super.close();
            }
        }

        public d(e60.M m, int i, long j, T50.b0 b0Var, long j2) {
            this.a = m;
            this.b = i;
            this.c = j;
            this.d = b0Var;
            this.e = j2;
        }

        @Override // e60.U
        public byte[] e() throws H50.C0257s {
            throw new H50.C0257s.b(T50.C0346n.this.c.t().c(), this.c);
        }

        @Override // e60.U
        public long g() {
            return this.c;
        }

        @Override // e60.U
        public int h() {
            return this.b;
        }

        @Override // e60.U
        public boolean i() {
            return true;
        }

        @Override // e60.U
        public e60.W j() throws java.io.IOException {
            T50.M mG = T50.C0346n.this.c.g();
            if (this.d == T50.C0346n.this.h) {
                return new T50.C0346n.d.a(this.b, this.c, new java.io.BufferedInputStream(new java.util.zip.InflaterInputStream(T50.C0346n.this.new b(this.e), mG.k1(), 8192), 8192), mG);
            }
            try {
                return mG.X(this.a, this.b).j();
            } finally {
                mG.close();
            }
        }
    }

    public C0346n(T50.AbstractC0348p abstractC0348p) {
        this.c = abstractC0348p;
    }

    public static void a0(java.io.OutputStream outputStream, byte[] bArr, java.util.List<org.eclipse.jgit.transport.C1320c0> list) throws java.io.IOException {
        U50.AbstractC0417u0.b(outputStream, 2).d(list, bArr);
    }

    public final long P(int i, long j) throws java.io.IOException {
        if (this.j == null) {
            Q();
        }
        long jE = this.j.e();
        this.j.a(i, j);
        return jE;
    }

    public final void Q() throws java.io.IOException {
        this.e = new v60.C1741b();
        this.f = new e60.N<>();
        this.g = T50.C0338f.l();
        this.k = true;
        T50.B bY = this.c.y(T50.AbstractC0348p.d.INSERT);
        this.i = bY;
        T50.AbstractC0348p abstractC0348p = this.c;
        W50.q qVar = W50.q.d;
        T50.AbstractC0351t abstractC0351tJ = abstractC0348p.J(bY, qVar);
        this.i.E(qVar, abstractC0351tJ.v1());
        this.j = new T50.C0346n.a(abstractC0351tJ);
        this.h = this.i.u(qVar);
        byte[] bArr = this.j.c;
        java.lang.System.arraycopy(e60.C0805v.w, 0, bArr, 0, 4);
        v60.I.k(bArr, 4, 2);
        v60.I.k(bArr, 8, 1);
        this.j.write(bArr, 0, 12);
    }

    public void R(boolean z) {
        this.l = z;
    }

    public final void V() {
        this.e = null;
        this.f = null;
        this.h = null;
        this.i = null;
    }

    public final e60.M X(e60.M m2, long j) {
        org.eclipse.jgit.transport.C1320c0 c1320c0 = new org.eclipse.jgit.transport.C1320c0(m2);
        c1320c0.W0(j);
        c1320c0.V0((int) this.j.i.getValue());
        this.e.add(c1320c0);
        this.f.d(c1320c0);
        return m2;
    }

    @Override // e60.T, java.lang.AutoCloseable
    public void close() {
        T50.B b2;
        T50.C0346n.a aVar = this.j;
        if (aVar != null) {
            try {
                aVar.close();
            } catch (java.io.IOException unused) {
            } catch (java.lang.Throwable th) {
                this.j = null;
                throw th;
            }
            this.j = null;
        }
        if (this.k && (b2 = this.i) != null) {
            try {
                this.c.F(java.util.Collections.singletonList(b2));
            } finally {
                this.i = null;
                this.k = false;
            }
        }
        V();
    }

    @Override // e60.T
    public void flush() throws java.io.IOException {
        if (this.i == null) {
            return;
        }
        T50.C0346n.a aVar = this.j;
        if (aVar == null) {
            throw new java.io.IOException();
        }
        byte[] bArrW = aVar.w();
        T50.B b2 = this.i;
        W50.q qVar = W50.q.d;
        b2.e(qVar);
        this.i.H(qVar, this.j.e());
        this.j.close();
        this.j = null;
        p0();
        U50.AbstractC0411r0 abstractC0411r0V0 = v0(this.i, bArrW, this.e);
        this.c.m(java.util.Collections.singletonList(this.i), null);
        this.k = false;
        T50.G g = new T50.G(this.g, this.i);
        if (abstractC0411r0V0 != null) {
            g.Y(abstractC0411r0V0);
        }
        this.c.j(g);
        V();
    }

    @Override // e60.T
    public e60.M g(int i, long j, java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArrK0 = k0(j);
        if (j <= bArrK0.length) {
            int i2 = (int) j;
            v60.A.c(inputStream, bArrK0, 0, i2);
            return o(i, bArrK0, 0, i2);
        }
        long jP = P(i, j);
        x60.a aVarB = b();
        aVarB.s(e60.C0805v.e(i));
        aVarB.r((byte) 32);
        aVarB.s(e60.C0805v.c(j));
        aVarB.r((byte) 0);
        while (0 < j) {
            int i3 = inputStream.read(bArrK0, 0, (int) java.lang.Math.min(bArrK0.length, j));
            if (i3 <= 0) {
                throw new java.io.EOFException();
            }
            aVarB.t(bArrK0, 0, i3);
            this.j.j.write(bArrK0, 0, i3);
            j -= i3;
        }
        this.j.j.finish();
        return X(aVarB.q(), jP);
    }

    public final byte[] k0(long j) {
        byte[] bArrA = a();
        if (j > bArrA.length && j < this.c.t().c()) {
            try {
                return new byte[(int) j];
            } catch (java.lang.OutOfMemoryError unused) {
            }
        }
        return bArrA;
    }

    @A50.b
    public final v60.h0.d l0(java.util.List<org.eclipse.jgit.transport.C1320c0> list) {
        if (list.size() <= 58000) {
            return new v60.h0.d(2097152);
        }
        return null;
    }

    @Override // e60.T
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public T50.H x(java.io.InputStream inputStream) throws java.io.IOException {
        return new T50.H(this.c, this, inputStream);
    }

    @Override // e60.T
    public e60.M o(int i, byte[] bArr, int i2, int i3) throws java.io.IOException {
        e60.M mE = e(i, bArr, i2, i3);
        e60.N<org.eclipse.jgit.transport.C1320c0> n = this.f;
        if (n != null && n.o(mE)) {
            return mE;
        }
        if (this.l && this.c.w(mE, true)) {
            return mE;
        }
        long jP = P(i, i3);
        this.j.j.write(bArr, i2, i3);
        this.j.j.finish();
        return X(mE, jP);
    }

    public void o0(int i) {
        this.d = i;
    }

    public final void p0() {
        java.util.Collections.sort(this.e);
    }

    public U50.AbstractC0411r0 v0(T50.B b2, byte[] bArr, java.util.List<org.eclipse.jgit.transport.C1320c0> list) throws java.io.IOException {
        U50.AbstractC0411r0 abstractC0411r0T;
        b2.I(2);
        b2.M(list.size());
        java.lang.Throwable th = null;
        try {
            v60.h0.d dVarL0 = l0(list);
            try {
                T50.AbstractC0348p abstractC0348p = this.c;
                W50.q qVar = W50.q.e;
                T50.AbstractC0351t abstractC0351tJ = abstractC0348p.J(b2, qVar);
                try {
                    w60.e eVar = new w60.e(abstractC0351tJ);
                    try {
                        if (dVarL0 != null) {
                            a0(dVarL0, bArr, list);
                            abstractC0411r0T = U50.AbstractC0411r0.t(dVarL0.g());
                            dVarL0.B(eVar, null);
                        } else {
                            a0(eVar, bArr, list);
                            abstractC0411r0T = null;
                        }
                        b2.e(qVar);
                        b2.E(qVar, abstractC0351tJ.v1());
                        b2.H(qVar, eVar.a());
                        eVar.close();
                        abstractC0351tJ.close();
                        if (dVarL0 != null) {
                            dVarL0.close();
                        }
                        return abstractC0411r0T;
                    } catch (java.lang.Throwable th2) {
                        eVar.close();
                        throw th2;
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    @Override // e60.T
    public e60.V z() {
        return new T50.C0346n.c(this, null);
    }

    /* renamed from: T50.n$a */
    public class a extends java.io.OutputStream {
        public final T50.AbstractC0351t a;
        public final java.util.zip.Deflater d;
        public final int e;
        public long f;
        public int g;
        public byte[] h;
        public final java.util.zip.DeflaterOutputStream j;
        public final byte[] c = new byte[32];
        public final java.security.MessageDigest b = e60.C0805v.f();
        public final java.util.zip.CRC32 i = new java.util.zip.CRC32();

        public a(T50.AbstractC0351t abstractC0351t) {
            this.a = abstractC0351t;
            java.util.zip.Deflater deflater = new java.util.zip.Deflater(T50.C0346n.this.d);
            this.d = deflater;
            this.j = new java.util.zip.DeflaterOutputStream(this, deflater, 8192);
            int iV1 = abstractC0351t.v1();
            if (iV1 <= 0) {
                iV1 = T50.C0346n.this.g.f();
            } else if (iV1 < T50.C0346n.this.g.f()) {
                iV1 *= T50.C0346n.this.g.f() / iV1;
            }
            this.e = iV1;
            this.h = new byte[iV1];
        }

        public void a(int i, long j) throws java.io.IOException {
            this.i.reset();
            this.d.reset();
            write(this.c, 0, c(i, j));
        }

        public final byte[] b(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            java.lang.System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }

        public final int c(int i, long j) {
            long j2 = j >>> 4;
            this.c[0] = (byte) ((i << 4) | (j2 > 0 ? 128 : 0) | (j & 15));
            int i2 = 1;
            while (j2 > 0) {
                long j3 = j2 >>> 7;
                int i3 = i2 + 1;
                this.c[i2] = (byte) ((j2 & 127) | (j3 > 0 ? 128 : 0));
                i2 = i3;
                j2 = j3;
            }
            return i2;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws java.io.IOException {
            this.d.end();
            this.a.close();
        }

        public final void d() throws java.io.IOException {
            this.a.write(this.h, 0, this.g);
            int i = this.g;
            byte[] bArrB = this.h;
            if (i != bArrB.length) {
                bArrB = b(bArrB, 0, i);
            }
            T50.C0346n c0346n = T50.C0346n.this;
            c0346n.g.y(new T50.C0337e(c0346n.h, this.f, bArrB));
            this.f += this.g;
            this.g = 0;
            this.h = null;
        }

        public long e() {
            return this.f + this.g;
        }

        public final T50.C0337e f(long j) throws java.io.IOException {
            long jR = r(j);
            T50.C0346n c0346n = T50.C0346n.this;
            T50.C0337e c0337e = (T50.C0337e) c0346n.g.e(c0346n.h, jR);
            if (c0337e != null) {
                return c0337e;
            }
            byte[] bArr = new byte[this.e];
            int i = 0;
            while (true) {
                int i2 = this.e;
                if (i >= i2) {
                    T50.C0337e c0337e2 = new T50.C0337e(T50.C0346n.this.h, jR, bArr);
                    T50.C0346n.this.g.y(c0337e2);
                    return c0337e2;
                }
                int iA = this.a.a(i + jR, java.nio.ByteBuffer.wrap(bArr, i, i2 - i));
                if (iA <= 0) {
                    throw new java.io.EOFException(P50.a.d().Hc);
                }
                i += iA;
            }
        }

        public byte[] g(T50.M m, long j, int i) throws java.util.zip.DataFormatException, java.io.IOException {
            try {
                byte[] bArr = new byte[i];
                java.util.zip.Inflater inflaterK1 = m.k1();
                long jO = j + o(j, inflaterK1);
                int i2 = 0;
                while (true) {
                    int iInflate = inflaterK1.inflate(bArr, i2, i - i2);
                    i2 += iInflate;
                    if (inflaterK1.finished()) {
                        return bArr;
                    }
                    if (inflaterK1.needsInput()) {
                        jO += o(jO, inflaterK1);
                    } else if (iInflate == 0) {
                        throw new java.util.zip.DataFormatException();
                    }
                }
            } catch (java.lang.OutOfMemoryError unused) {
                return null;
            }
        }

        public int j(long j, byte[] bArr, int i, int i2) throws java.io.IOException {
            long j2;
            int i3 = 0;
            while (true) {
                j2 = this.f;
                if (j >= j2 || i3 >= i2) {
                    break;
                }
                int iD = f(j).d(j, bArr, i + i3, i2 - i3);
                j += iD;
                i3 += iD;
            }
            if (j2 > j || i3 >= i2) {
                return i3;
            }
            int i4 = (int) (j - j2);
            int iMin = java.lang.Math.min(this.g - i4, i2 - i3);
            java.lang.System.arraycopy(this.h, i4, bArr, i + i3, iMin);
            return i3 + iMin;
        }

        public final int o(long j, java.util.zip.Inflater inflater) throws java.util.zip.DataFormatException, java.io.IOException {
            long j2 = this.f;
            if (j < j2) {
                return f(j).f(j, inflater);
            }
            int i = this.g;
            if (j >= i + j2) {
                throw new java.io.EOFException(P50.a.d().Hc);
            }
            int i2 = (int) (j - j2);
            int i3 = i - i2;
            inflater.setInput(this.h, i2, i3);
            return i3;
        }

        public final long r(long j) {
            int i = this.e;
            return (j / i) * i;
        }

        public final void s(byte[] bArr, int i, int i2) throws java.io.IOException {
            while (i2 > 0) {
                int iMin = java.lang.Math.min(i2, this.h.length - this.g);
                if (iMin == 0) {
                    d();
                    this.h = new byte[this.e];
                } else {
                    java.lang.System.arraycopy(bArr, i, this.h, this.g, iMin);
                    i += iMin;
                    i2 -= iMin;
                    this.g += iMin;
                }
            }
        }

        public byte[] w() throws java.io.IOException {
            byte[] bArrDigest = this.b.digest();
            s(bArrDigest, 0, bArrDigest.length);
            if (this.g != 0) {
                d();
            }
            return bArrDigest;
        }

        @Override // java.io.OutputStream
        public void write(int i) throws java.io.IOException {
            byte[] bArr = this.c;
            bArr[0] = (byte) i;
            write(bArr, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws java.io.IOException {
            this.i.update(bArr, i, i2);
            this.b.update(bArr, i, i2);
            s(bArr, i, i2);
        }
    }

    /* renamed from: T50.n$c */
    public class c extends e60.V {
        public final T50.M c;

        public c() {
            this.c = T50.C0346n.this.c.g();
        }

        @Override // e60.V
        public boolean B(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
            e60.N<org.eclipse.jgit.transport.C1320c0> n = T50.C0346n.this.f;
            return (n != null && n.o(abstractC0782b)) || this.c.B(abstractC0782b);
        }

        @Override // e60.V
        public e60.V Q() {
            return T50.C0346n.this.c.g();
        }

        @Override // e60.V
        public e60.U X(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
            org.eclipse.jgit.transport.C1320c0 c1320c0;
            byte[] bArrM0;
            e60.N<org.eclipse.jgit.transport.C1320c0> n = T50.C0346n.this.f;
            if (n != null && (c1320c0 = (org.eclipse.jgit.transport.C1320c0) n.i(abstractC0782b)) != null) {
                byte[] bArrA = T50.C0346n.this.a();
                int iJ = T50.C0346n.this.j.j(c1320c0.S0(), bArrA, 0, 20);
                if (iJ <= 0) {
                    throw new java.io.EOFException(P50.a.d().Hc);
                }
                byte b = bArrA[0];
                int i2 = b & v60.C1740a.b;
                int i3 = (i2 >> 4) & 7;
                if (i3 == 6 || i3 == 7) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().N0, java.lang.Integer.toString(i3)));
                }
                if (i != -1 && i3 != i) {
                    throw new H50.C0253n(abstractC0782b.e(), i);
                }
                long j = b & 15;
                int i4 = 1;
                int i5 = 4;
                long j2 = j;
                while ((i2 & 128) != 0) {
                    if (i4 >= iJ) {
                        throw new java.io.EOFException(P50.a.d().Hc);
                    }
                    i2 = bArrA[i4] & v60.C1740a.b;
                    j2 += (r2 & 127) << i5;
                    i5 += 7;
                    i4++;
                }
                long jS0 = c1320c0.S0() + i4;
                return (j2 >= ((long) this.c.z()) || (bArrM0 = m0(c1320c0, jS0, (int) j2)) == null) ? T50.C0346n.this.new d(c1320c0.e(), i3, j2, T50.C0346n.this.h, jS0) : new e60.U.b(i3, bArrM0);
            }
            return this.c.X(abstractC0782b, i);
        }

        @Override // e60.V
        public java.util.Collection<e60.M> a0(e60.C0780a c0780a) throws java.io.IOException {
            java.util.Collection<e60.M> collectionA0 = this.c.a0(c0780a);
            if (T50.C0346n.this.e == null) {
                return collectionA0;
            }
            java.util.HashSet hashSet = new java.util.HashSet(collectionA0.size() + 2);
            hashSet.addAll(collectionA0);
            for (org.eclipse.jgit.transport.C1320c0 c1320c0 : T50.C0346n.this.e) {
                if (c0780a.m(c1320c0) == 0) {
                    hashSet.add(c1320c0.e());
                }
            }
            return hashSet;
        }

        @Override // e60.V, java.lang.AutoCloseable
        public void close() {
            this.c.close();
        }

        public final byte[] m0(org.eclipse.jgit.transport.C1320c0 c1320c0, long j, int i) throws java.io.IOException {
            try {
                return T50.C0346n.this.j.g(this.c, j, i);
            } catch (java.util.zip.DataFormatException e) {
                throw new H50.C0247h(java.text.MessageFormat.format(P50.a.d().k8, java.lang.Long.valueOf(c1320c0.S0()), T50.C0346n.this.i.j(W50.q.d)), e);
            }
        }

        @Override // e60.V
        public e60.T r() {
            return T50.C0346n.this;
        }

        @Override // e60.V
        public java.util.Set<e60.M> x() throws java.io.IOException {
            return this.c.x();
        }

        public /* synthetic */ c(T50.C0346n c0346n, T50.C0346n.c cVar) {
            this();
        }
    }

    /* renamed from: T50.n$b */
    public final class b extends java.io.InputStream {
        public long a;

        public b(long j) {
            this.a = j;
        }

        @Override // java.io.InputStream
        public int read() throws java.io.IOException {
            byte[] bArr = new byte[1];
            if (read(bArr) == 1) {
                return bArr[0] & v60.C1740a.b;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
            int iJ = T50.C0346n.this.j.j(this.a, bArr, i, i2);
            if (iJ > 0) {
                this.a += iJ;
            }
            return iJ;
        }
    }
}
