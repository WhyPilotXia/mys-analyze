package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u extends X50.j implements java.lang.AutoCloseable {
    public static final v60.E s = new v60.E(0);
    public final V50.a b;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public int k;
    public X50.a o;
    public X50.a p;
    public X50.a q;
    public v60.F<X50.a> r;
    public int c = -1;
    public long l = -1;
    public long m = -1;
    public long n = -1;

    public class a extends X50.e {
        public final long a;
        public final byte[] b;
        public java.lang.String c;
        public long d;
        public e60.k0 e;
        public X50.a f;

        public a(long j, byte[] bArr) {
            this.a = j;
            this.b = bArr;
        }

        @Override // X50.e
        public java.lang.String a() {
            return this.c;
        }

        @Override // X50.e
        public e60.k0 b() {
            return this.e;
        }

        @Override // X50.e
        public long c() {
            return this.d;
        }

        @Override // X50.e, java.lang.AutoCloseable
        public void close() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
        
            return false;
         */
        @Override // X50.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean d() throws java.io.IOException {
            while (true) {
                X50.a aVar = this.f;
                if (aVar == null || aVar.F() != 103) {
                    break;
                }
                if (this.f.i()) {
                    this.f.k();
                    byte[] bArr = this.b;
                    if (bArr != null && !this.f.f(bArr, false)) {
                        this.f.D();
                        return false;
                    }
                    this.c = this.f.g();
                    this.d = this.f.q();
                    e60.k0 k0VarP = this.f.p();
                    this.e = k0VarP;
                    if (k0VarP != null || X50.u.this.a) {
                        return true;
                    }
                } else {
                    long jB = this.f.b();
                    long j = this.a;
                    if (jB >= j) {
                        return false;
                    }
                    this.f = X50.u.this.F0(jB, j);
                }
            }
        }
    }

    public class b extends X50.i {
        public final long a;
        public final e60.M b;
        public e60.InterfaceC0783b0 c;
        public int d;
        public v60.E e;
        public X50.a f;

        public b(long j, e60.AbstractC0782b abstractC0782b) {
            this.a = j;
            this.b = abstractC0782b.e();
        }

        @Override // X50.i
        public e60.InterfaceC0783b0 a() {
            return this.c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
        
            return false;
         */
        @Override // X50.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean b() throws java.io.IOException {
            long jB;
            while (true) {
                X50.a aVar = this.f;
                if (aVar == null || aVar.F() != 114) {
                    break;
                }
                if (this.f.i()) {
                    this.f.k();
                    e60.InterfaceC0783b0 interfaceC0783b0T = this.f.t(X50.u.this.d);
                    this.c = interfaceC0783b0T;
                    e60.M mA = interfaceC0783b0T.a();
                    if (mA != null && this.b.w(mA) && (X50.u.this.a || !c())) {
                        return true;
                    }
                } else {
                    v60.E e = this.e;
                    if (e == null) {
                        jB = this.f.b();
                    } else {
                        if (this.d >= e.h()) {
                            return false;
                        }
                        v60.E e2 = this.e;
                        int i = this.d;
                        this.d = i + 1;
                        jB = e2.e(i);
                    }
                    long j = this.a;
                    if (jB >= j) {
                        return false;
                    }
                    this.f = X50.u.this.F0(jB, j);
                }
            }
        }

        @Override // X50.i, java.lang.AutoCloseable
        public void close() {
        }

        public void d() throws java.io.IOException {
            this.f = X50.u.this.F0(0L, this.a);
        }

        public void e() throws java.io.IOException {
            byte[] bArr = new byte[20];
            this.b.n(bArr, 0);
            byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, X50.u.this.k);
            X50.a aVarF0 = X50.u.this.p;
            while (aVarF0.A(bArrCopyOf) <= 0) {
                long jS = aVarF0.s();
                X50.u uVar = X50.u.this;
                aVarF0 = uVar.F0(jS, uVar.h);
                if (aVarF0.F() != 105) {
                    aVarF0.A(bArrCopyOf);
                    while (true) {
                        if (!aVarF0.i()) {
                            break;
                        }
                        aVarF0.k();
                        if (aVarF0.f(bArrCopyOf, false)) {
                            v60.E eN = aVarF0.n();
                            this.e = eN;
                            if (eN == null) {
                                d();
                                return;
                            }
                        } else {
                            aVarF0.D();
                        }
                    }
                    if (this.e == null) {
                        this.e = X50.u.s;
                    }
                    if (this.e.h() > 0) {
                        v60.E e = this.e;
                        int i = this.d;
                        this.d = i + 1;
                        this.f = X50.u.this.F0(e.e(i), this.a);
                        return;
                    }
                    return;
                }
            }
            this.e = X50.u.s;
        }
    }

    public class c extends X50.i {
        public final long a;
        public final byte[] b;
        public final boolean c;
        public e60.InterfaceC0783b0 d;
        public X50.a e;

        public c(long j, byte[] bArr, boolean z) {
            this.a = j;
            this.b = bArr;
            this.c = z;
        }

        @Override // X50.i
        public e60.InterfaceC0783b0 a() {
            return this.d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
        
            return false;
         */
        @Override // X50.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean b() throws java.io.IOException {
            while (true) {
                X50.a aVar = this.e;
                if (aVar == null || aVar.F() != 114) {
                    break;
                }
                if (this.e.i()) {
                    this.e.k();
                    byte[] bArr = this.b;
                    if (bArr != null && !this.e.f(bArr, this.c)) {
                        this.e.D();
                        return false;
                    }
                    this.d = this.e.t(X50.u.this.d);
                    if (X50.u.this.a || !c()) {
                        return true;
                    }
                } else {
                    long jB = this.e.b();
                    long j = this.a;
                    if (jB >= j) {
                        return false;
                    }
                    this.e = X50.u.this.F0(jB, j);
                }
            }
        }

        @Override // X50.i, java.lang.AutoCloseable
        public void close() {
        }
    }

    public u(V50.a aVar) {
        this.b = aVar;
    }

    @Override // X50.j
    public X50.e B(java.lang.String str, long j) throws java.io.IOException {
        p0();
        if (this.i <= 0) {
            return new X50.d();
        }
        byte[] bArrH = X50.c.d.h(str, j);
        X50.u.a aVar = new X50.u.a(this.j, str.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        aVar.f = a1((byte) 103, bArrH, this.q, this.i, this.j);
        return aVar;
    }

    public final X50.a F0(long j, long j2) throws java.io.IOException {
        X50.a aVarC;
        v60.F<X50.a> f = this.r;
        if (f != null && (aVarC = f.c(j)) != null) {
            return aVarC;
        }
        int iI0 = this.c;
        if (iI0 == 0) {
            iI0 = I0(j);
        } else if (iI0 + j > j2) {
            iI0 = (int) (j2 - j);
        }
        X50.a aVar = new X50.a();
        aVar.l(this.b, j, iI0);
        if (aVar.F() == 105 && !aVar.E()) {
            if (this.r == null) {
                this.r = new v60.F<>();
            }
            this.r.g(j, aVar);
        }
        return aVar;
    }

    public final int I0(long j) throws java.io.IOException {
        byte[] bArrArray;
        int i = j == 0 ? 28 : 4;
        java.nio.ByteBuffer byteBufferE = this.b.e(j, i);
        if (byteBufferE.position() < i) {
            throw new java.io.IOException(P50.a.d().o6);
        }
        if (byteBufferE.hasArray() && byteBufferE.arrayOffset() == 0) {
            bArrArray = byteBufferE.array();
        } else {
            byte[] bArr = new byte[i];
            byteBufferE.flip();
            byteBufferE.get(bArr);
            bArrArray = bArr;
        }
        if (j == 0 && bArrArray[24] == 82) {
            return 24;
        }
        return X50.a.a(v60.I.c(bArrArray, j != 0 ? 0 : 24));
    }

    public final void M0() throws java.io.IOException {
        long j = 68;
        byte[] bArrU0 = U0(this.b.size() - j, 68);
        java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
        crc32.update(bArrU0, 0, 64);
        if (crc32.getValue() != v60.I.g(bArrU0, 64)) {
            throw new java.io.IOException(P50.a.d().n6);
        }
        this.l = v60.I.d(bArrU0, 24);
        long jD = v60.I.d(bArrU0, 32);
        this.g = jD >>> 5;
        this.k = (int) (jD & 31);
        this.m = v60.I.d(bArrU0, 40);
        this.i = v60.I.d(bArrU0, 48);
        this.n = v60.I.d(bArrU0, 56);
        long j2 = this.l;
        if (j2 > 0) {
            this.f = j2;
        } else {
            long j3 = this.g;
            if (j3 > 0) {
                this.f = j3;
            } else {
                long j4 = this.i;
                if (j4 > 0) {
                    this.f = j4;
                } else {
                    this.f = this.b.size() - j;
                }
            }
        }
        if (this.g > 0) {
            long j5 = this.m;
            if (j5 > 0) {
                this.h = j5;
            } else {
                long j6 = this.i;
                if (j6 > 0) {
                    this.h = j6;
                } else {
                    this.h = this.b.size() - j;
                }
            }
        }
        if (this.i > 0) {
            long j7 = this.n;
            if (j7 > 0) {
                this.j = j7;
            } else {
                this.j = this.b.size() - j;
            }
        }
    }

    @Override // X50.j
    public X50.i P(java.lang.String str) throws java.io.IOException {
        w0();
        byte[] bytes = str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        X50.u.c cVar = new X50.u.c(this.f, bytes, false);
        cVar.e = a1(X50.r.f, bytes, this.o, 0L, this.f);
        return cVar;
    }

    @Override // X50.j
    public X50.i Q(java.lang.String str) throws java.io.IOException {
        w0();
        byte[] bytes = str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        X50.u.c cVar = new X50.u.c(this.f, bytes, true);
        cVar.e = a1(X50.r.f, bytes, this.o, 0L, this.f);
        return cVar;
    }

    public final void R0() throws java.io.IOException {
        U0(0L, 24);
    }

    public final byte[] U0(long j, int i) throws java.io.IOException {
        java.nio.ByteBuffer byteBufferE = this.b.e(j, i);
        if (byteBufferE.position() != i) {
            throw new java.io.IOException(P50.a.d().Ra);
        }
        byte[] bArr = new byte[i];
        byteBufferE.flip();
        byteBufferE.get(bArr);
        if (!X50.r.a(bArr, 0, i)) {
            throw new java.io.IOException(P50.a.d().o6);
        }
        int iC = v60.I.c(bArr, 4);
        int i2 = iC >>> 24;
        if (1 != i2) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().sd, java.lang.Integer.valueOf(i2)));
        }
        if (this.c == -1) {
            this.c = iC & X50.r.q;
        }
        this.d = v60.I.d(bArr, 8);
        this.e = v60.I.d(bArr, 16);
        return bArr;
    }

    public final X50.a W0(long j) throws java.io.IOException {
        int iI0 = I0(j);
        X50.a aVar = new X50.a();
        aVar.l(this.b, j, iI0);
        aVar.G();
        return aVar;
    }

    @Override // X50.j
    public X50.e a() throws java.io.IOException {
        p0();
        long j = this.i;
        if (j <= 0) {
            return new X50.d();
        }
        this.b.a(j, this.j);
        X50.u.a aVar = new X50.u.a(this.j, null);
        aVar.f = F0(this.i, this.j);
        return aVar;
    }

    public final X50.a a1(byte b2, byte[] bArr, X50.a aVar, long j, long j2) throws java.io.IOException {
        if (aVar != null) {
            while (aVar.A(bArr) <= 0) {
                aVar = F0(aVar.s(), j2);
                if (aVar.F() != 105) {
                    aVar.A(bArr);
                    return aVar;
                }
            }
            return null;
        }
        if (b2 != 103) {
            return m0(b2, bArr, j, j2);
        }
        X50.a aVarF0 = F0(j, j2);
        while (aVarF0 != null && aVarF0.F() == 103) {
            if (aVarF0.A(bArr) <= 0) {
                return aVarF0;
            }
            long jB = aVarF0.b();
            if (jB >= j2) {
                return null;
            }
            aVarF0 = F0(jB, j2);
        }
        return null;
    }

    @Override // X50.j
    public X50.i b() throws java.io.IOException {
        if (this.c == -1) {
            R0();
        }
        if (this.f == 0) {
            M0();
        }
        this.b.a(0L, this.f);
        X50.u.c cVar = new X50.u.c(this.f, null, false);
        cVar.e = F0(0L, this.f);
        return cVar;
    }

    @Override // X50.j
    public X50.i c(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        v0();
        X50.u.b bVar = new X50.u.b(this.f, abstractC0782b);
        if (this.p != null) {
            bVar.e();
        } else {
            bVar.d();
        }
        return bVar;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        this.b.close();
    }

    @Override // X50.j
    public boolean g() throws java.io.IOException {
        if (this.m == -1) {
            M0();
        }
        return this.g > 0 || this.f == 24 || this.l == 0;
    }

    public final X50.a m0(byte b2, byte[] bArr, long j, long j2) throws java.io.IOException {
        X50.a aVarF0;
        int i = this.c;
        if (i == 0) {
            X50.a aVarF02 = F0(j, j2);
            if (b2 != aVarF02.F()) {
                return null;
            }
            aVarF02.A(bArr);
            return aVarF02;
        }
        int i2 = (int) (j / i);
        int iO0 = o0(j, j2);
        do {
            int i3 = (i2 + iO0) >>> 1;
            aVarF0 = F0(i3 * this.c, j2);
            if (b2 != aVarF0.F()) {
                return null;
            }
            int iA = aVarF0.A(bArr);
            if (iA < 0) {
                iO0 = i3;
            } else {
                if (iA == 0) {
                    break;
                }
                i2 = i3 + 1;
            }
        } while (i2 < iO0);
        return aVarF0;
    }

    public final int o0(long j, long j2) {
        int i = this.c;
        int i2 = (int) ((j2 - j) / i);
        return j2 % ((long) i) == 0 ? i2 : i2 + 1;
    }

    public final void p0() throws java.io.IOException {
        if (this.n < 0) {
            M0();
        }
        if (this.q == null) {
            long j = this.n;
            if (j > 0) {
                this.q = W0(j);
            }
        }
    }

    @Override // X50.j
    public long r() throws java.io.IOException {
        if (this.c == -1) {
            R0();
        }
        return this.e;
    }

    @Override // X50.j
    public long s() throws java.io.IOException {
        if (this.c == -1) {
            R0();
        }
        return this.d;
    }

    public long size() throws java.io.IOException {
        return this.b.size();
    }

    public final void v0() throws java.io.IOException {
        if (this.m < 0) {
            M0();
        }
        if (this.p == null) {
            long j = this.m;
            if (j > 0) {
                this.p = W0(j);
            }
        }
    }

    public int v1() throws java.io.IOException {
        if (this.c == -1) {
            R0();
        }
        return this.c;
    }

    public final void w0() throws java.io.IOException {
        if (this.l < 0) {
            M0();
        }
        if (this.o == null) {
            long j = this.l;
            if (j > 0) {
                this.o = W0(j);
            }
        }
    }
}
