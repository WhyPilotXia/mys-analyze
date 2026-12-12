package t60;

/* renamed from: t60.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1603i extends t60.AbstractC1595a {
    public static final long A = 65536;
    public static volatile /* synthetic */ int[] E = null;
    public static volatile /* synthetic */ int[] F = null;
    public static final /* synthetic */ boolean G = false;
    public static final int x = 10240;
    public static final int z = 2048;
    public final t60.AbstractC1603i.b k;
    public byte[] l;
    public int m;
    public t60.AbstractC1603i.a[] n;
    public int o;
    public int p;
    public N50.c q;
    public v60.C1763y<java.lang.String> r;
    public v60.C1763y<e60.C0807x.d> s;
    public e60.n0 t;
    public long u;
    public int v;
    public final t60.C1599e w;
    public static final t60.AbstractC1603i.a[] y = new t60.AbstractC1603i.a[0];
    public static final byte[] B = {A20.i.Q0, 49, 50, 51, 52, 53, 54, 55, 56, 57};
    public static final byte[] C = e60.C0805v.e(3);
    public static final java.util.Comparator<t60.AbstractC1603i.a> D = new java.util.Comparator() { // from class: t60.h
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return t60.AbstractC1603i.A0((t60.AbstractC1603i.a) obj, (t60.AbstractC1603i.a) obj2);
        }
    };

    /* renamed from: t60.i$a */
    public static abstract class a {
        public byte[] a;
        public int b;

        public void a(java.nio.charset.CharsetEncoder charsetEncoder) throws java.nio.charset.CharacterCodingException {
            try {
                java.nio.ByteBuffer byteBufferEncode = charsetEncoder.encode(java.nio.CharBuffer.wrap(f()));
                this.b = byteBufferEncode.limit();
                if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
                    this.a = byteBufferEncode.array();
                    return;
                }
                byte[] bArr = new byte[this.b];
                this.a = bArr;
                byteBufferEncode.get(bArr);
            } catch (java.nio.charset.CharacterCodingException e) {
                throw new java.lang.RuntimeException(java.text.MessageFormat.format(P50.a.d().Dc, f()), e);
            }
        }

        @java.lang.Deprecated
        public abstract long b();

        public abstract java.time.Instant c();

        public abstract long d();

        public abstract e60.AbstractC0773A e();

        public abstract java.lang.String f();

        public abstract java.io.InputStream g() throws java.io.IOException;

        public java.lang.String toString() {
            return java.lang.String.valueOf(e().toString()) + org.eclipse.jgit.transport.M.c + f();
        }
    }

    /* renamed from: t60.i$b */
    public static final class b {
        public final t60.k a;
        public byte[] c;
        public t60.C1601g d;
        public int e = -1;
        public boolean f = false;
        public final java.util.Map<java.lang.String, java.lang.Boolean> g = new java.util.HashMap();
        public final java.nio.charset.CharsetEncoder b = java.nio.charset.StandardCharsets.UTF_8.newEncoder();

        public b(t60.k kVar) {
            this.a = kVar;
        }

        public void a() {
            if (this.c == null) {
                this.c = new byte[2048];
            }
        }
    }

    /* renamed from: t60.i$c */
    public enum c {
        EQUAL,
        DIFFER_BY_METADATA,
        SMUDGED,
        DIFFER_BY_TIMESTAMP;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static t60.AbstractC1603i.c[] valuesCustom() {
            t60.AbstractC1603i.c[] cVarArrValuesCustom = values();
            int length = cVarArrValuesCustom.length;
            t60.AbstractC1603i.c[] cVarArr = new t60.AbstractC1603i.c[length];
            java.lang.System.arraycopy(cVarArrValuesCustom, 0, cVarArr, 0, length);
            return cVarArr;
        }
    }

    /* renamed from: t60.i$d */
    public static class d extends D50.d {
        public final t60.AbstractC1603i.a b;

        public d(t60.AbstractC1603i.a aVar) {
            super(java.util.Collections.emptyList());
            this.b = aVar;
        }

        public D50.d d() throws java.io.IOException {
            D50.d dVar = new D50.d();
            try {
                java.io.InputStream inputStreamG = this.b.g();
                try {
                    dVar.c(inputStreamG);
                    if (dVar.b().isEmpty()) {
                        return null;
                    }
                    return dVar;
                } finally {
                    if (inputStreamG != null) {
                        inputStreamG.close();
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: t60.i$e */
    public static class e extends N50.c {
        public final t60.AbstractC1603i.a b;

        public e(t60.AbstractC1603i.a aVar) {
            super(java.util.Collections.emptyList());
            this.b = aVar;
        }

        public N50.c f() throws java.io.IOException {
            N50.c cVar = new N50.c();
            try {
                java.io.InputStream inputStreamG = this.b.g();
                try {
                    cVar.e(inputStreamG);
                    if (cVar.c().isEmpty()) {
                        return null;
                    }
                    return cVar;
                } finally {
                    if (inputStreamG != null) {
                        inputStreamG.close();
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: t60.i$f */
    public static class f extends t60.AbstractC1603i.e {
        public final e60.n0 c;

        public f(t60.AbstractC1603i.a aVar, e60.n0 n0Var) {
            super(aVar);
            this.c = n0Var;
        }

        public static void g(N50.c cVar, java.io.File file) throws java.io.IOException {
            if (!v60.AbstractC1745f.f.o(file)) {
                return;
            }
            try {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
                try {
                    cVar.e(fileInputStream);
                    fileInputStream.close();
                } catch (java.lang.Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            } finally {
            }
        }

        @Override // t60.AbstractC1603i.e
        public N50.c f() throws java.io.IOException {
            N50.c cVar;
            if (this.b == null || (cVar = super.f()) == null) {
                cVar = new N50.c();
            }
            v60.AbstractC1745f abstractC1745fP = this.c.P();
            java.nio.file.Path pathA = this.c.z().A(e60.C0802s.a, null, e60.C0802s.G, abstractC1745fP, null, null);
            if (pathA != null) {
                g(cVar, pathA.toFile());
            }
            g(cVar, abstractC1745fP.P(this.c.B(), e60.C0805v.Q));
            if (cVar.c().isEmpty()) {
                return null;
            }
            return cVar;
        }
    }

    public AbstractC1603i(t60.k kVar) {
        this.u = -1L;
        this.w = new t60.C1599e();
        this.k = new t60.AbstractC1603i.b(kVar);
    }

    public static /* synthetic */ int A0(t60.AbstractC1603i.a aVar, t60.AbstractC1603i.a aVar2) {
        return v60.J.a(aVar.a, 0, aVar.b, aVar.e().f(), aVar2.a, 0, aVar2.b, aVar2.e().f());
    }

    private void C0() {
        t60.AbstractC1603i.a aVar = this.n[this.p];
        this.e = aVar.e().f();
        int i = aVar.b;
        int i2 = this.g;
        f(i2 + i, i2);
        java.lang.System.arraycopy(aVar.a, 0, this.f, this.g, i);
        this.h = this.g + i;
        this.u = -1L;
        this.r = null;
        this.s = null;
    }

    public static java.lang.String F0(G50.j jVar, e60.V v) throws H50.C0257s, java.io.IOException {
        return v60.AbstractC1745f.i().K(v60.O.h(v.V(jVar.o()).e()));
    }

    public static void H0(java.io.InputStream inputStream) throws java.io.IOException {
        try {
            inputStream.close();
        } catch (java.io.IOException unused) {
        }
    }

    public static /* synthetic */ int[] L() {
        int[] iArr = F;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[e60.C0807x.a.valuesCustom().length];
        try {
            iArr2[e60.C0807x.a.FALSE.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[e60.C0807x.a.INPUT.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[e60.C0807x.a.TRUE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        F = iArr2;
        return iArr2;
    }

    public static /* synthetic */ int[] M() {
        int[] iArr = E;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[t60.AbstractC1603i.c.valuesCustom().length];
        try {
            iArr2[t60.AbstractC1603i.c.DIFFER_BY_METADATA.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[t60.AbstractC1603i.c.DIFFER_BY_TIMESTAMP.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[t60.AbstractC1603i.c.EQUAL.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[t60.AbstractC1603i.c.SMUDGED.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        E = iArr2;
        return iArr2;
    }

    public static long Q(java.io.InputStream inputStream) throws java.io.IOException {
        long j = 0;
        while (true) {
            long jSkip = inputStream.skip(e60.r.f);
            if (jSkip <= 0) {
                return j;
            }
            j += jSkip;
        }
    }

    public static java.lang.String R(java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(str));
        sb.append((str.length() <= 0 || str2.length() <= 0) ? "" : K50.c.r);
        sb.append(str2);
        return sb.toString();
    }

    public static java.lang.String j0(java.lang.String str) {
        int iLastIndexOf = str.lastIndexOf(47, str.length() - 2);
        if (iLastIndexOf > 0) {
            return str.substring(str.charAt(0) == '/' ? 1 : 0, iLastIndexOf);
        }
        if (str.length() > 0) {
            return "";
        }
        return null;
    }

    public static boolean s0(t60.AbstractC1603i.a aVar) throws java.io.IOException {
        java.io.InputStream inputStreamG = aVar.g();
        try {
            return F50.q.i(inputStreamG);
        } finally {
            H0(inputStreamG);
        }
    }

    @Override // t60.AbstractC1595a
    public boolean A() {
        return true;
    }

    public java.io.InputStream B0() throws java.io.IOException {
        java.io.InputStream inputStreamG = T().g();
        return (X() == null && e0() == e60.C0807x.d.DIRECT) ? inputStreamG : U(inputStreamG);
    }

    @Override // t60.AbstractC1595a
    public void C(int i) throws H50.C0247h {
        this.p += i;
        if (g()) {
            return;
        }
        C0();
    }

    public final java.io.InputStream D0(t60.AbstractC1603i.a aVar, java.io.InputStream inputStream, long j) throws java.io.IOException {
        return E0(aVar, inputStream, j, null);
    }

    public final java.io.InputStream E0(t60.AbstractC1603i.a aVar, java.io.InputStream inputStream, long j, t60.C1601g.a aVar2) throws java.io.IOException {
        if (X() == null && f0(aVar2) == e60.C0807x.d.DIRECT) {
            this.u = j;
            return inputStream;
        }
        if (j <= 65536) {
            java.nio.ByteBuffer byteBufferI = v60.A.i(inputStream, (int) j);
            java.nio.ByteBuffer byteBufferW = W(byteBufferI.array(), byteBufferI.limit(), aVar2);
            this.u = byteBufferW.limit();
            return new java.io.ByteArrayInputStream(byteBufferW.array(), 0, (int) this.u);
        }
        if (X() == null && s0(aVar)) {
            this.u = j;
            return inputStream;
        }
        java.io.InputStream inputStreamV = V(aVar.g(), aVar2);
        try {
            this.u = Q(inputStreamV);
            H0(inputStreamV);
            return V(inputStream, aVar2);
        } catch (java.lang.Throwable th) {
            H0(inputStreamV);
            throw th;
        }
    }

    public java.lang.String G0(t60.AbstractC1603i.a aVar) throws java.io.IOException {
        if (!aVar.e().equals(e60.AbstractC0773A.k)) {
            throw new java.nio.file.NotLinkException(aVar.f());
        }
        byte[] bArr = new byte[(int) aVar.d()];
        try {
            java.io.InputStream inputStreamG = aVar.g();
            try {
                java.lang.String strK = v60.AbstractC1745f.i().K(v60.O.i(bArr, 0, v60.A.b(inputStreamG, bArr, 0)));
                if (inputStreamG != null) {
                    inputStreamG.close();
                }
                return strK;
            } finally {
            }
        } finally {
        }
    }

    @Override // t60.AbstractC1595a
    public void H() {
        if (j()) {
            return;
        }
        this.p = 0;
        if (g()) {
            return;
        }
        C0();
    }

    public void I0(t60.C1601g c1601g, int i) {
        t60.AbstractC1603i.b bVar = this.k;
        bVar.d = c1601g;
        bVar.e = i;
    }

    public void J0(boolean z2) {
        this.k.f = z2;
    }

    public boolean K0() {
        return this.k.f;
    }

    public t60.AbstractC1603i.c O(G50.j jVar) {
        if (jVar.v()) {
            return t60.AbstractC1603i.c.EQUAL;
        }
        if (!jVar.B() && !y0(jVar.q())) {
            int i = this.e & 61440;
            if (i == 16384 || i == 57344) {
                return t60.AbstractC1603i.c.EQUAL;
            }
            if (jVar.A() || jVar.m() == ((int) d0())) {
                return this.w.b(jVar.l(), c0(), i0().c() == e60.C0807x.b.MINIMAL) != 0 ? t60.AbstractC1603i.c.DIFFER_BY_TIMESTAMP : jVar.A() ? t60.AbstractC1603i.c.SMUDGED : t60.AbstractC1603i.c.EQUAL;
            }
            return t60.AbstractC1603i.c.DIFFER_BY_METADATA;
        }
        return t60.AbstractC1603i.c.DIFFER_BY_METADATA;
    }

    public final byte[] P(java.io.InputStream inputStream, long j) throws java.io.IOException {
        long j2;
        x60.a aVarI = x60.a.i();
        byte[] bArr = this.k.c;
        aVarI.s(C);
        aVarI.r((byte) 32);
        if (j == 0) {
            aVarI.r(A20.i.Q0);
            j2 = j;
        } else {
            int length = bArr.length;
            j2 = j;
            int i = length;
            do {
                i--;
                bArr[i] = B[(int) (j2 % 10)];
                j2 /= 10;
            } while (j2 > 0);
            aVarI.t(bArr, i, length - i);
        }
        aVarI.r((byte) 0);
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 <= 0) {
                break;
            }
            aVarI.t(bArr, 0, i2);
            j2 += i2;
        }
        return j2 != j ? t60.AbstractC1595a.j : aVarI.d();
    }

    public final boolean S(G50.j jVar, e60.V v) throws java.io.IOException {
        if (l().w(jVar.o())) {
            jVar.L((int) d0());
            return false;
        }
        if (this.e == e60.AbstractC0773A.k.f()) {
            return !new java.io.File(G0(T())).equals(new java.io.File(F0(jVar, v)));
        }
        return true;
    }

    public t60.AbstractC1603i.a T() {
        return this.n[this.p];
    }

    public final java.io.InputStream U(java.io.InputStream inputStream) throws java.io.IOException {
        return V(inputStream, null);
    }

    public final java.io.InputStream V(java.io.InputStream inputStream, t60.C1601g.a aVar) throws java.io.IOException {
        java.io.InputStream inputStreamL0 = l0(inputStream, aVar);
        java.lang.String strX = X();
        if (strX == null) {
            return inputStreamL0;
        }
        if (D50.j.c(strX)) {
            v60.h0.e eVar = new v60.h0.e(null);
            while (D50.j.a(strX, this.t, inputStreamL0, eVar).a() != -1) {
            }
            return eVar.j();
        }
        v60.AbstractC1745f abstractC1745fP = this.t.P();
        java.lang.ProcessBuilder processBuilderU = abstractC1745fP.U(strX, new java.lang.String[0]);
        processBuilderU.directory(this.t.I0());
        processBuilderU.environment().put(e60.C0805v.b0, this.t.B().getAbsolutePath());
        try {
            v60.AbstractC1745f.b bVarN = abstractC1745fP.n(processBuilderU, inputStreamL0);
            int iA = bVarN.a();
            if (iA == 0) {
                return bVarN.c().j();
            }
            throw new java.io.IOException(new C50.C0227h(iA, strX, q(), bVarN.c().z(10240), v60.O.h(bVarN.b().z(10240))));
        } catch (java.io.IOException | java.lang.InterruptedException e2) {
            throw new java.io.IOException(new C50.C0227h(e2, strX, q()));
        }
    }

    public final java.nio.ByteBuffer W(byte[] bArr, int i, t60.C1601g.a aVar) throws java.io.IOException {
        java.io.ByteArrayInputStream byteArrayInputStream = new java.io.ByteArrayInputStream(bArr);
        try {
            return v60.A.i(V(byteArrayInputStream, aVar), i);
        } finally {
            H0(byteArrayInputStream);
        }
    }

    public java.lang.String X() throws java.io.IOException {
        if (this.r == null) {
            t60.C1601g c1601g = this.k.d;
            this.r = new v60.C1763y<>(c1601g != null ? c1601g.P(e60.C0805v.q0) : null);
        }
        return this.r.a();
    }

    public G50.k Y() {
        t60.C1601g c1601g;
        t60.AbstractC1603i.b bVar = this.k;
        int i = bVar.e;
        if (i < 0 || (c1601g = bVar.d) == null) {
            return null;
        }
        return (G50.k) c1601g.v0(i, G50.k.class);
    }

    public D50.d Z() throws java.io.IOException {
        D50.d dVar = this.c;
        if (dVar instanceof t60.AbstractC1603i.d) {
            this.c = ((t60.AbstractC1603i.d) dVar).d();
        }
        return this.c;
    }

    public long a0() throws java.io.IOException {
        if (this.u == -1) {
            if (d0() == 0) {
                this.u = 0L;
            }
            java.io.InputStream inputStreamG = T().g();
            try {
                D0(T(), inputStreamG, T().d());
            } finally {
                H0(inputStreamG);
            }
        }
        return this.u;
    }

    @Override // t60.AbstractC1595a
    public void b(int i) throws H50.C0247h {
        this.p -= i;
        C0();
    }

    @java.lang.Deprecated
    public long b0() {
        return T().b();
    }

    public java.time.Instant c0() {
        return T().c();
    }

    public long d0() {
        return T().d();
    }

    public e60.C0807x.d e0() throws java.io.IOException {
        return f0(null);
    }

    public final e60.C0807x.d f0(t60.C1601g.a aVar) throws java.io.IOException {
        e60.C0807x.d dVarW;
        if (this.s == null) {
            t60.C1601g c1601g = this.k.d;
            if (c1601g != null) {
                dVarW = c1601g.w(aVar);
                if (aVar == null) {
                    aVar = this.k.d.k0();
                }
                if (t60.C1601g.a.CHECKIN_OP.equals(aVar) && e60.C0807x.d.AUTO_LF.equals(dVarW) && m0(Y())) {
                    dVarW = e60.C0807x.d.DIRECT;
                }
            } else {
                int i = L()[i0().b().ordinal()];
                dVarW = i != 1 ? (i == 2 || i == 3) ? e60.C0807x.d.AUTO_LF : null : e60.C0807x.d.DIRECT;
            }
            this.s = new v60.C1763y<>(dVarW);
        }
        return this.s.a();
    }

    @Override // t60.AbstractC1595a
    public boolean g() {
        return this.p == this.o;
    }

    public final N50.c g0() throws java.io.IOException {
        N50.c cVar = this.q;
        if (cVar instanceof t60.AbstractC1603i.e) {
            this.q = ((t60.AbstractC1603i.e) cVar).f();
        }
        return this.q;
    }

    public e60.AbstractC0773A h0(G50.k kVar) {
        e60.AbstractC0773A abstractC0773AK = k();
        if (kVar == null) {
            return abstractC0773AK;
        }
        e60.AbstractC0773A abstractC0773AK2 = kVar.k();
        if (i0().h() && abstractC0773AK2 != e60.AbstractC0773A.n && abstractC0773AK2 != e60.AbstractC0773A.j) {
            return abstractC0773AK;
        }
        if (!i0().h()) {
            e60.AbstractC0773A abstractC0773A = e60.AbstractC0773A.l;
            if (abstractC0773A == abstractC0773AK && e60.AbstractC0773A.m == abstractC0773AK2) {
                return abstractC0773AK2;
            }
            if (e60.AbstractC0773A.m == abstractC0773AK && abstractC0773A == abstractC0773AK2) {
                return abstractC0773AK2;
            }
        }
        e60.AbstractC0773A abstractC0773A2 = e60.AbstractC0773A.n;
        return (abstractC0773A2 == abstractC0773AK2 && e60.AbstractC0773A.j == abstractC0773AK && !i0().g()) ? abstractC0773AK2 : (e60.AbstractC0773A.j == abstractC0773AK2 && abstractC0773A2 == abstractC0773AK) ? abstractC0773AK2 : abstractC0773AK;
    }

    public t60.k i0() {
        return this.k.a;
    }

    @Override // t60.AbstractC1595a
    public boolean j() {
        return this.p == 0;
    }

    public e60.n0 k0() {
        return this.t;
    }

    public final java.io.InputStream l0(java.io.InputStream inputStream, t60.C1601g.a aVar) throws java.io.IOException {
        return w60.g.i(inputStream, f0(aVar));
    }

    public final boolean m0(G50.k kVar) {
        e60.M mO;
        if (kVar == null) {
            return false;
        }
        G50.j jVarL = kVar.L();
        if ((jVarL.q() & 61440) == 32768) {
            e60.M mO2 = jVarL.o();
            java.lang.Throwable th = null;
            if (jVarL.s() > 0 && jVarL.s() != 2) {
                byte[] bArrR = jVarL.r();
                int i = 0;
                while (true) {
                    if (kVar.g()) {
                        break;
                    }
                    kVar.C(1);
                    i++;
                    G50.j jVarL2 = kVar.L();
                    if (jVarL2 == null || !java.util.Arrays.equals(bArrR, jVarL2.r())) {
                        break;
                    }
                    if (jVarL2.s() == 2) {
                        if ((jVarL2.q() & 61440) == 32768) {
                            mO = jVarL2.o();
                        }
                    }
                }
                mO = null;
                kVar.b(i);
                mO2 = mO;
            }
            if (mO2 != null) {
                try {
                    e60.V vM1 = this.t.m1();
                    try {
                        e60.U uX = vM1.X(mO2, 3);
                        try {
                            try {
                                boolean zM = F50.q.m(uX.e());
                                vM1.close();
                                return zM;
                            } catch (H50.C0257s unused) {
                                e60.W wJ = uX.j();
                                try {
                                    boolean zL = F50.q.l(wJ);
                                    vM1.close();
                                    return zL;
                                } finally {
                                    if (wJ != null) {
                                        wJ.close();
                                    }
                                }
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (java.lang.Throwable th2) {
                    if (0 == 0) {
                        throw th2;
                    }
                    if (null != th2) {
                        try {
                            th.addSuppressed(th2);
                        } catch (java.io.IOException unused2) {
                        }
                    }
                    throw null;
                }
            }
        }
        return false;
    }

    public final byte[] n0(t60.AbstractC1603i.a aVar) {
        try {
            java.io.InputStream inputStreamG = aVar.g();
            if (inputStreamG == null) {
                return t60.AbstractC1595a.j;
            }
            try {
                this.k.a();
                return P(E0(aVar, inputStreamG, aVar.d(), t60.C1601g.a.CHECKIN_OP), this.u);
            } finally {
                H0(inputStreamG);
            }
        } catch (java.io.IOException unused) {
            return t60.AbstractC1595a.j;
        }
    }

    public byte[] o0(java.io.File file, t60.AbstractC1603i.a aVar) {
        java.lang.Throwable th = null;
        try {
            java.lang.String strF = aVar.f();
            e60.n0 n0Var = this.t;
            e60.n0 n0VarM0 = q60.C1462d.m0(file, strF, n0Var != null ? n0Var.P() : v60.AbstractC1745f.f);
            try {
                if (n0VarM0 == null) {
                    byte[] bArr = t60.AbstractC1595a.j;
                    if (n0VarM0 != null) {
                        n0VarM0.close();
                    }
                    return bArr;
                }
                e60.M mA2 = n0VarM0.A2("HEAD");
                if (mA2 == null) {
                    byte[] bArr2 = t60.AbstractC1595a.j;
                    n0VarM0.close();
                    return bArr2;
                }
                byte[] bArr3 = new byte[20];
                mA2.n(bArr3, 0);
                n0VarM0.close();
                return bArr3;
            } finally {
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                try {
                    th.addSuppressed(th2);
                } catch (java.io.IOException unused) {
                    return t60.AbstractC1595a.j;
                }
            }
            throw null;
        }
    }

    public byte[] p0(t60.AbstractC1603i.a aVar) {
        e60.n0 n0Var = this.t;
        if (n0Var == null) {
            return t60.AbstractC1595a.j;
        }
        try {
            return o0(n0Var.I0(), aVar);
        } catch (H50.A unused) {
            return t60.AbstractC1595a.j;
        }
    }

    public void q0(t60.AbstractC1603i.a[] aVarArr) throws java.nio.charset.CharacterCodingException {
        t60.AbstractC1603i.a[] aVarArr2;
        this.n = aVarArr;
        java.nio.charset.CharsetEncoder charsetEncoder = this.k.b;
        int i = 0;
        int i2 = 0;
        while (true) {
            aVarArr2 = this.n;
            if (i >= aVarArr2.length) {
                break;
            }
            t60.AbstractC1603i.a aVar = aVarArr2[i];
            if (aVar != null) {
                java.lang.String strF = aVar.f();
                if (!".".equals(strF) && !Y50.c.d.equals(strF) && !".git".equals(strF)) {
                    if (".gitignore".equals(strF)) {
                        this.q = new t60.AbstractC1603i.e(aVar);
                    }
                    if (e60.C0805v.o0.equals(strF)) {
                        this.c = new t60.AbstractC1603i.d(aVar);
                    }
                    if (i != i2) {
                        this.n[i2] = aVar;
                    }
                    aVar.a(charsetEncoder);
                    i2++;
                }
            }
            i++;
        }
        this.o = i2;
        java.util.Arrays.sort(aVarArr2, 0, i2, D);
        this.m = -1;
        this.p = 0;
        if (!g()) {
            C0();
        } else if (this.h == 0) {
            this.h = this.g;
        }
    }

    public void r0(e60.n0 n0Var) {
        this.t = n0Var;
        N50.c cVar = this.q;
        this.q = new t60.AbstractC1603i.f(cVar instanceof t60.AbstractC1603i.e ? ((t60.AbstractC1603i.e) cVar).b : null, n0Var);
    }

    public final boolean t0(java.lang.String str) throws java.io.IOException {
        int i = this.g;
        if (i > 0) {
            i--;
        }
        return u0(str, R(t60.C1601g.w1(this.f, 0, i), str));
    }

    public final boolean u0(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        java.lang.Boolean bool = this.k.g.get(str2);
        if (bool != null) {
            return bool.booleanValue();
        }
        java.lang.String strJ0 = j0(str);
        if (strJ0 != null && t0(strJ0)) {
            this.k.g.put(str2, java.lang.Boolean.TRUE);
            return true;
        }
        N50.c cVarG0 = g0();
        for (java.lang.String strJ02 = str; cVarG0 != null && !"".equals(strJ02); strJ02 = j0(strJ02)) {
            java.lang.Boolean boolB = cVarG0.b(strJ02, true);
            if (boolB != null) {
                this.k.g.put(str2, boolB);
                return boolB.booleanValue();
            }
        }
        t60.AbstractC1595a abstractC1595a = this.a;
        if (abstractC1595a instanceof t60.AbstractC1603i) {
            t60.AbstractC1603i abstractC1603i = (t60.AbstractC1603i) abstractC1595a;
            return abstractC1603i.u0(R(t60.C1601g.w1(this.f, abstractC1603i.g, this.g - 1), str), str2);
        }
        this.k.g.put(str2, java.lang.Boolean.FALSE);
        return false;
    }

    public boolean v0() throws java.io.IOException {
        return w0(this.h);
    }

    @Override // t60.AbstractC1595a
    public boolean w() {
        return this.m == this.p || (this.e & 61440) == 32768;
    }

    public boolean w0(int i) throws java.io.IOException {
        return x0(i, this.e);
    }

    @Override // t60.AbstractC1595a
    public byte[] x() {
        G50.j jVarL;
        if (this.m == this.p) {
            return this.l;
        }
        t60.AbstractC1603i.b bVar = this.k;
        t60.C1601g c1601g = bVar.d;
        if (c1601g != null) {
            G50.k kVar = (G50.k) c1601g.v0(bVar.e, G50.k.class);
            if (kVar != null && (jVarL = kVar.L()) != null && O(jVarL) == t60.AbstractC1603i.c.EQUAL && (jVarL.j().f() & 61440) != 57344) {
                this.v = kVar.z();
                this.m = this.p;
                byte[] bArrX = kVar.x();
                this.l = bArrX;
                return bArrX;
            }
            this.v = 0;
        }
        int i = this.e & 61440;
        if (i == 32768 || i == 40960) {
            int i2 = this.p;
            this.m = i2;
            byte[] bArrN0 = n0(this.n[i2]);
            this.l = bArrN0;
            return bArrN0;
        }
        if (i != 57344) {
            return t60.AbstractC1595a.j;
        }
        int i3 = this.p;
        this.m = i3;
        byte[] bArrP0 = p0(this.n[i3]);
        this.l = bArrP0;
        return bArrP0;
    }

    public final boolean x0(int i, int i2) throws java.io.IOException {
        int i3 = this.g;
        if (i3 > 0) {
            i3--;
        }
        java.lang.String strW1 = t60.C1601g.w1(this.f, i3, i);
        if (t0(j0(strW1))) {
            return true;
        }
        N50.c cVarG0 = g0();
        java.lang.Boolean boolB = cVarG0 != null ? cVarG0.b(strW1, e60.AbstractC0773A.j.d(i2)) : null;
        if (boolB != null) {
            return boolB.booleanValue();
        }
        t60.AbstractC1595a abstractC1595a = this.a;
        return (abstractC1595a instanceof t60.AbstractC1603i) && ((t60.AbstractC1603i) abstractC1595a).x0(i, i2);
    }

    public boolean y0(int i) {
        int iR = r() ^ i;
        if (iR == 0) {
            return false;
        }
        if (i0().f() == e60.C0807x.g.FALSE && e60.AbstractC0773A.k.d(i)) {
            return false;
        }
        if (!this.k.a.h()) {
            iR &= ~e60.AbstractC0773A.m.f();
        }
        return iR != 0;
    }

    @Override // t60.AbstractC1595a
    public int z() {
        return this.v;
    }

    public boolean z0(G50.j jVar, boolean z2, e60.V v) throws java.io.IOException {
        if (jVar == null) {
            return !e60.AbstractC0773A.o.equals(k());
        }
        t60.AbstractC1603i.c cVarO = O(jVar);
        int i = M()[cVarO.ordinal()];
        if (i == 1) {
            if (this.e == e60.AbstractC0773A.k.f()) {
                return S(jVar, v);
            }
            return false;
        }
        if (i != 2) {
            if (i == 3) {
                return S(jVar, v);
            }
            if (i != 4) {
                throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().Ec, cVarO.name()));
            }
            if (z2) {
                return S(jVar, v);
            }
            return true;
        }
        if (this.e != e60.AbstractC0773A.j.f() || !jVar.j().equals(e60.AbstractC0773A.n)) {
            if (this.e == e60.AbstractC0773A.k.f()) {
                return S(jVar, v);
            }
            return true;
        }
        byte[] bArrX = x();
        int iZ = z();
        if (jVar.o().c(bArrX, iZ) == 0) {
            return true;
        }
        return e60.M.P0().c(bArrX, iZ) == 0 && new java.io.File(this.t.I0(), jVar.p()).list().length > 0;
    }

    public AbstractC1603i(java.lang.String str, t60.k kVar) {
        super(str);
        this.u = -1L;
        this.w = new t60.C1599e();
        this.k = new t60.AbstractC1603i.b(kVar);
    }

    public AbstractC1603i(t60.AbstractC1603i abstractC1603i) {
        super(abstractC1603i);
        this.u = -1L;
        this.w = new t60.C1599e();
        this.k = abstractC1603i.k;
        this.t = abstractC1603i.t;
    }
}
