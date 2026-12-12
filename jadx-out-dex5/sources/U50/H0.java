package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class H0 extends e60.g0 {
    public static final java.lang.String q = "ref: ";
    public static final java.lang.String r = "# pack-refs with:";
    public static final java.lang.String s = " peeled";
    public static final /* synthetic */ boolean w = false;
    public final U50.F d;
    public final java.io.File e;
    public final java.io.File f;
    public final java.io.File g;
    public final java.io.File h;
    public final java.io.File i;
    public final java.util.concurrent.atomic.AtomicReference<v60.V<U50.H0.d>> j;
    public final java.util.concurrent.atomic.AtomicReference<U50.H0.h> k;
    public final java.util.concurrent.locks.ReentrantLock l;
    public final java.util.concurrent.atomic.AtomicInteger m;
    public final java.util.concurrent.atomic.AtomicInteger n;
    public java.util.List<java.lang.Integer> o;
    public static final R60.c p = R60.e.l(U50.H0.class);
    public static final java.lang.String[] t = {e60.C0805v.D0, e60.C0805v.e, e60.C0805v.H0, e60.C0805v.E0};
    public static final java.util.List<java.lang.Integer> u = java.util.Collections.unmodifiableList(java.util.Arrays.asList(0, 100, 200, java.lang.Integer.valueOf(P30.A.s), 800, 1600));
    public static final U50.H0.h v = new U50.H0.h(v60.V.m(), U50.G.t, e60.M.P0(), null);

    public class a extends e60.j0 {
        public final /* synthetic */ U50.C0386e0 c;
        public final /* synthetic */ v60.V d;
        public final /* synthetic */ U50.H0.h e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ java.util.concurrent.atomic.AtomicReference g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(v60.V v, U50.C0386e0 c0386e0, v60.V v2, U50.H0.h hVar, boolean z, java.util.concurrent.atomic.AtomicReference atomicReference) {
            super((v60.V<e60.InterfaceC0783b0>) v);
            this.c = c0386e0;
            this.d = v2;
            this.e = hVar;
            this.f = z;
            this.g = atomicReference;
        }

        public static /* synthetic */ U50.H0.h e(U50.H0.h hVar, U50.H0.h hVar2, U50.H0.h hVar3) {
            return hVar3.e.w(hVar.e) ? hVar2 : hVar3;
        }

        @Override // e60.j0
        public void a(java.lang.String str, byte[] bArr) throws java.lang.Throwable {
            this.c.p(true);
            this.c.q(true);
            try {
                this.c.w(bArr);
                try {
                    this.c.u();
                    if (!this.c.c()) {
                        throw new H50.C(java.text.MessageFormat.format(P50.a.d().Ac, str));
                    }
                    final U50.H0.h hVar = new U50.H0.h(this.d, this.c.h(), e60.M.v0(e60.C0805v.f().digest(bArr)), null);
                    java.util.concurrent.atomic.AtomicReference<U50.H0.h> atomicReference = U50.H0.this.k;
                    final U50.H0.h hVar2 = this.e;
                    if (!atomicReference.updateAndGet(new java.util.function.UnaryOperator() { // from class: U50.G0
                        @Override // java.util.function.Function
                        public final java.lang.Object apply(java.lang.Object obj) {
                            return U50.H0.a.e(hVar2, hVar, (U50.H0.h) obj);
                        }
                    }).e.w(hVar.e)) {
                        throw new H50.C(java.text.MessageFormat.format(P50.a.d().Ac, str));
                    }
                    if (this.f) {
                        U50.H0.this.m.incrementAndGet();
                    }
                    this.g.set(hVar);
                } catch (java.lang.InterruptedException e) {
                    this.c.s();
                    throw new H50.C(java.text.MessageFormat.format(P50.a.d().x5, str), e);
                }
            } catch (java.io.IOException e2) {
                throw new H50.C(java.text.MessageFormat.format(P50.a.d().Ac, str), e2);
            }
        }
    }

    public static final class b extends e60.O.a implements U50.H0.d {
        public final U50.G f;

        public b(U50.G g, @A50.a java.lang.String str, @A50.a e60.M m) {
            super(e60.InterfaceC0783b0.a.LOOSE, str, m);
            this.f = g;
        }

        @Override // U50.H0.d
        public U50.G b() {
            return this.f;
        }

        @Override // U50.H0.d
        public U50.H0.d f(e60.O o) {
            return this;
        }
    }

    public static final class c extends e60.O.b implements U50.H0.d {
        public final U50.G g;

        public c(U50.G g, @A50.a java.lang.String str, @A50.a e60.M m, @A50.a e60.M m2) {
            super(e60.InterfaceC0783b0.a.LOOSE, str, m, m2);
            this.g = g;
        }

        @Override // U50.H0.d
        public U50.G b() {
            return this.g;
        }

        @Override // U50.H0.d
        public U50.H0.d f(e60.O o) {
            return this;
        }
    }

    public interface d extends e60.InterfaceC0783b0 {
        U50.G b();

        U50.H0.d f(e60.O o);
    }

    public class e {
        public final v60.V<U50.H0.d> a;
        public int b;
        public final v60.V.b<e60.InterfaceC0783b0> c = new v60.V.b<>(4);
        public v60.V.b<U50.H0.d> d;

        public e(v60.V<U50.H0.d> v) {
            this.a = v;
        }

        public void a(java.lang.String str) {
            if ("".equals(str)) {
                b("HEAD");
                c(e60.C0805v.G, U50.H0.this.f);
                if (this.d != null || this.b >= this.a.size()) {
                    return;
                }
                this.d = this.a.l(this.b);
                return;
            }
            if (str.startsWith(e60.C0805v.G) && str.endsWith(K50.c.r)) {
                this.b = -(this.a.n(str) + 1);
                c(str, new java.io.File(U50.H0.this.f, str.substring(5)));
                while (this.b < this.a.size() && ((U50.H0.d) this.a.p(this.b)).getName().startsWith(str)) {
                    if (this.d == null) {
                        this.d = this.a.l(this.b);
                    }
                    this.b++;
                }
                if (this.d != null) {
                    while (this.b < this.a.size()) {
                        v60.V.b<U50.H0.d> bVar = this.d;
                        v60.V<U50.H0.d> v = this.a;
                        int i = this.b;
                        this.b = i + 1;
                        bVar.a((U50.H0.d) v.p(i));
                    }
                }
            }
        }

        public final void b(java.lang.String str) {
            U50.H0.d dVar;
            U50.H0.d dVarV0 = null;
            if (this.b < this.a.size()) {
                while (true) {
                    dVar = (U50.H0.d) this.a.p(this.b);
                    int iC = e60.C0785c0.c(dVar, str);
                    if (iC >= 0) {
                        if (iC > 0) {
                            break;
                        }
                    } else {
                        if (this.d == null) {
                            this.d = this.a.l(this.b);
                        }
                        int i = this.b + 1;
                        this.b = i;
                        if (i >= this.a.size()) {
                            break;
                        }
                    }
                }
                dVar = null;
            } else {
                dVar = null;
            }
            try {
                dVarV0 = U50.H0.this.v0(dVar, str);
            } catch (java.io.IOException unused) {
            }
            if (dVarV0 != null) {
                if (dVar != dVarV0 && this.d == null) {
                    this.d = this.a.l(this.b);
                }
                v60.V.b<U50.H0.d> bVar = this.d;
                if (bVar != null) {
                    bVar.a(dVarV0);
                }
                if (dVarV0.i()) {
                    this.c.a(dVarV0);
                }
            } else if (dVar != null && this.d == null) {
                this.d = this.a.l(this.b);
            }
            if (dVar != null) {
                this.b++;
            }
        }

        public final boolean c(java.lang.String str, java.io.File file) {
            java.lang.String[] list = file.list(U50.C0386e0.j);
            if (list == null) {
                return false;
            }
            if (list.length > 0) {
                for (int i = 0; i < list.length; i++) {
                    if (new java.io.File(file, list[i]).isDirectory()) {
                        list[i] = java.lang.String.valueOf(list[i]) + '/';
                    }
                }
                java.util.Arrays.sort(list);
                for (java.lang.String str2 : list) {
                    if (str2.charAt(str2.length() - 1) == '/') {
                        c(java.lang.String.valueOf(str) + str2, new java.io.File(file, str2));
                    } else {
                        b(java.lang.String.valueOf(str) + str2);
                    }
                }
            }
            return true;
        }
    }

    public static final class f extends e60.w0 implements U50.H0.d {
        public final U50.G e;

        public f(U50.G g, @A50.a java.lang.String str, @A50.a e60.InterfaceC0783b0 interfaceC0783b0) {
            super(str, interfaceC0783b0);
            this.e = g;
        }

        @Override // U50.H0.d
        public U50.G b() {
            return this.e;
        }

        @Override // U50.H0.d
        public U50.H0.d f(e60.O o) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public static final class g extends e60.O.c implements U50.H0.d {
        public static final /* synthetic */ boolean g = false;
        public U50.G f;

        public g(U50.G g2, @A50.a java.lang.String str, @A50.a e60.M m) {
            super(e60.InterfaceC0783b0.a.LOOSE, str, m);
            this.f = g2;
        }

        @Override // e60.O, e60.InterfaceC0783b0
        @A50.a
        public e60.M a() {
            return super.a();
        }

        @Override // U50.H0.d
        public U50.G b() {
            return this.f;
        }

        @Override // U50.H0.d
        public U50.H0.d f(e60.O o) {
            e60.M mD = o.d();
            e60.M mA = a();
            return mD != null ? new U50.H0.c(this.f, getName(), mA, mD) : new U50.H0.b(this.f, getName(), mA);
        }
    }

    public static class h extends v60.V<e60.InterfaceC0783b0> {
        public final U50.G d;
        public final e60.M e;

        public /* synthetic */ h(v60.V v, U50.G g, e60.M m, U50.H0.h hVar) {
            this(v, g, m);
        }

        public h(v60.V<e60.InterfaceC0783b0> v, U50.G g, e60.M m) {
            super(v);
            this.d = g;
            this.e = m;
        }
    }

    public H0(U50.F f2) {
        java.util.concurrent.atomic.AtomicReference<v60.V<U50.H0.d>> atomicReference = new java.util.concurrent.atomic.AtomicReference<>();
        this.j = atomicReference;
        java.util.concurrent.atomic.AtomicReference<U50.H0.h> atomicReference2 = new java.util.concurrent.atomic.AtomicReference<>();
        this.k = atomicReference2;
        this.l = new java.util.concurrent.locks.ReentrantLock(true);
        this.m = new java.util.concurrent.atomic.AtomicInteger();
        this.n = new java.util.concurrent.atomic.AtomicInteger();
        this.o = u;
        v60.AbstractC1745f abstractC1745fP = f2.P();
        this.d = f2;
        java.io.File fileB = f2.B();
        this.e = fileB;
        this.f = abstractC1745fP.P(fileB, e60.C0805v.G);
        this.h = abstractC1745fP.P(fileB, e60.C0805v.I);
        this.i = abstractC1745fP.P(fileB, "logs/refs/");
        this.g = abstractC1745fP.P(fileB, e60.C0805v.P);
        atomicReference.set(v60.V.m());
        atomicReference2.set(v);
    }

    public static java.lang.String J(java.lang.String str, int i, int i2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(i2 - i);
        sb.append((java.lang.CharSequence) str, i, i2);
        return sb.toString();
    }

    public static void L(java.io.File file, int i) throws java.io.IOException {
        M(file, i, null);
    }

    public static void M(java.io.File file, int i, U50.C0386e0 c0386e0) throws java.io.IOException {
        if (!file.delete() && file.isFile()) {
            throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().I4, file));
        }
        if (c0386e0 != null) {
            c0386e0.s();
        }
        java.io.File parentFile = file.getParentFile();
        for (int i2 = 0; i2 < i; i2++) {
            try {
                java.nio.file.Files.deleteIfExists(parentFile.toPath());
                parentFile = parentFile.getParentFile();
            } catch (java.nio.file.DirectoryNotEmptyException unused) {
                return;
            } catch (java.io.IOException e2) {
                p.s(java.text.MessageFormat.format(P50.a.d().zc, parentFile), e2);
                return;
            }
        }
    }

    public static boolean X(byte[] bArr, int i) {
        return i >= 6 && bArr[0] == 114 && bArr[1] == 101 && bArr[2] == 102 && bArr[3] == 58 && bArr[4] == 32;
    }

    public static /* synthetic */ boolean Y(java.nio.file.Path path) {
        return java.nio.file.Files.isRegularFile(path, new java.nio.file.LinkOption[0]);
    }

    public static int Z(java.lang.String str) {
        int iIndexOf = str.indexOf(47);
        int i = 0;
        while (iIndexOf >= 0) {
            i++;
            iIndexOf = str.indexOf(47, iIndexOf + 1);
        }
        return i;
    }

    public static U50.H0.f h0(U50.G g2, java.lang.String str, java.lang.String str2) {
        return new U50.H0.f(g2, str, new e60.O.c(e60.InterfaceC0783b0.a.NEW, str2, null));
    }

    public static e60.InterfaceC0783b0 t0(e60.InterfaceC0783b0 interfaceC0783b0, e60.O o) {
        if (!interfaceC0783b0.i()) {
            return o;
        }
        return new e60.w0(interfaceC0783b0.getName(), t0(interfaceC0783b0.getTarget(), o));
    }

    public static void x0(long j) throws java.lang.InterruptedException, java.io.InterruptedIOException {
        if (j <= 0) {
            return;
        }
        try {
            java.lang.Thread.sleep(j);
        } catch (java.lang.InterruptedException e2) {
            java.io.InterruptedIOException interruptedIOException = new java.io.InterruptedIOException();
            interruptedIOException.initCause(e2);
            throw interruptedIOException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v60.V<e60.InterfaceC0783b0> A0(v60.V<? extends e60.InterfaceC0783b0> v2) {
        return v2;
    }

    @Override // e60.g0
    public e60.InterfaceC0783b0 C(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        v60.V<U50.H0.d> v2;
        int iN;
        e60.InterfaceC0783b0 interfaceC0783b0G = interfaceC0783b0.g();
        if (interfaceC0783b0G.e() || interfaceC0783b0G.a() == null) {
            return interfaceC0783b0;
        }
        e60.O oN = N(interfaceC0783b0G);
        if (interfaceC0783b0G.c().isLoose() && (iN = (v2 = this.j.get()).n(interfaceC0783b0G.getName())) >= 0 && v2.p(iN) == interfaceC0783b0G) {
            B.s0.a(this.j, v2, v2.y(iN, ((U50.H0.d) interfaceC0783b0G).f(oN)));
        }
        return t0(interfaceC0783b0, oN);
    }

    @Override // e60.g0
    public boolean D() {
        return true;
    }

    @Override // e60.g0
    public void E() {
        super.E();
        H();
    }

    public final void H() {
        this.j.set(v60.V.m());
        this.k.set(v);
    }

    public U50.H0.h I(U50.C0386e0 c0386e0, v60.V<e60.InterfaceC0783b0> v2, U50.H0.h hVar, boolean z) throws java.io.IOException {
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        new U50.H0.a(v2, c0386e0, v2, hVar, z, atomicReference).c();
        return (U50.H0.h) atomicReference.get();
    }

    public void K(U50.J0 j0) throws java.io.IOException {
        v60.V<U50.H0.d> v2;
        int iN;
        e60.InterfaceC0783b0 interfaceC0783b0M = j0.m();
        if (!j0.s()) {
            interfaceC0783b0M = interfaceC0783b0M.g();
        }
        java.lang.String name = interfaceC0783b0M.getName();
        U50.H0.h hVarR = R();
        if (hVarR.k(name)) {
            this.l.lock();
            try {
                U50.C0386e0 c0386e0B0 = b0();
                try {
                    U50.H0.h hVarR0 = r0();
                    int iN2 = hVarR0.n(name);
                    if (iN2 >= 0) {
                        I(c0386e0B0, hVarR0.w(iN2), hVarR, true);
                    }
                } finally {
                    c0386e0B0.s();
                }
            } finally {
                this.l.unlock();
            }
        }
        do {
            v2 = this.j.get();
            iN = v2.n(name);
            if (iN < 0) {
                break;
            }
        } while (!B.s0.a(this.j, v2, v2.w(iN)));
        int iZ = Z(name) - 2;
        L(d0(name), iZ);
        if (interfaceC0783b0M.c().isLoose()) {
            j0.L();
            L(O(name), iZ);
        }
        this.m.incrementAndGet();
        P();
    }

    public final e60.O N(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        try {
            m60.O o = new m60.O(S());
            try {
                m60.J jB2 = o.B2(interfaceC0783b0.a());
                if (jB2 instanceof m60.M) {
                    e60.O.b bVar = new e60.O.b(interfaceC0783b0.c(), interfaceC0783b0.getName(), interfaceC0783b0.a(), o.I2(jB2).e());
                    o.close();
                    return bVar;
                }
                e60.O.a aVar = new e60.O.a(interfaceC0783b0.c(), interfaceC0783b0.getName(), interfaceC0783b0.a());
                o.close();
                return aVar;
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    public java.io.File O(java.lang.String str) {
        if (!str.startsWith(e60.C0805v.G)) {
            return new java.io.File(this.e, str);
        }
        return new java.io.File(this.f, str.substring(5));
    }

    public void P() {
        int i = this.n.get();
        int i2 = this.m.get();
        if (i == i2 || !this.n.compareAndSet(i, i2) || i == 0) {
            return;
        }
        this.d.o(new I50.g());
    }

    public final v60.V<U50.H0.d> Q() {
        v60.V<U50.H0.d> v2 = this.j.get();
        U50.H0.e eVar = new U50.H0.e(v2);
        eVar.a("");
        v60.V.b<U50.H0.d> bVar = eVar.d;
        if (bVar == null) {
            return v2;
        }
        v60.V vJ = bVar.j();
        if (B.s0.a(this.j, v2, vJ)) {
            this.m.incrementAndGet();
        }
        return vJ;
    }

    public U50.H0.h R() throws java.io.IOException {
        boolean zP = S().z().p(e60.C0802s.a, e60.C0802s.F0, true);
        U50.H0.h hVar = this.k.get();
        if (zP && !hVar.d.e(this.g)) {
            return hVar;
        }
        U50.H0.h hVarR0 = r0();
        if (B.s0.a(this.k, hVar, hVarR0) && !hVar.e.w(hVarR0.e)) {
            this.m.incrementAndGet();
        }
        return hVarR0;
    }

    public e60.n0 S() {
        return this.d;
    }

    public java.lang.Iterable<java.lang.Integer> T() {
        return this.o;
    }

    public final boolean U() throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0F = f("HEAD");
        if (interfaceC0783b0F == null) {
            return false;
        }
        e60.M mA = interfaceC0783b0F.a();
        return mA == null || mA.w(e60.M.P0());
    }

    public final boolean V() throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            java.util.stream.Stream<java.nio.file.Path> streamWalk = java.nio.file.Files.walk(this.f.toPath(), new java.nio.file.FileVisitOption[0]);
            try {
                boolean zAnyMatch = streamWalk.anyMatch(new java.util.function.Predicate() { // from class: U50.F0
                    @Override // java.util.function.Predicate
                    public final boolean test(java.lang.Object obj) {
                        return U50.H0.Y((java.nio.file.Path) obj);
                    }
                });
                streamWalk.close();
                return zAnyMatch;
            } catch (java.lang.Throwable th2) {
                if (streamWalk != null) {
                    streamWalk.close();
                }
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
            throw null;
        }
    }

    public boolean W() throws java.io.IOException {
        return (!U() || this.g.exists() || V()) ? false : true;
    }

    @A50.b
    public U50.C0386e0 a0() throws java.lang.InterruptedException, java.io.IOException {
        U50.C0386e0 c0386e0 = new U50.C0386e0(this.g);
        java.util.Iterator<java.lang.Integer> it = T().iterator();
        while (it.hasNext()) {
            x0(it.next().intValue());
            if (c0386e0.l()) {
                return c0386e0;
            }
        }
        return null;
    }

    public final U50.C0386e0 b0() throws java.lang.InterruptedException, java.io.IOException {
        U50.C0386e0 c0386e0A0 = a0();
        if (c0386e0A0 != null) {
            return c0386e0A0;
        }
        throw new H50.C0258t(this.g);
    }

    public void c0(boolean z, e60.i0 i0Var, java.lang.String str, boolean z2) throws java.io.IOException {
        f0(z).e(i0Var, str, z2);
    }

    @Override // e60.g0
    public void d() {
        H();
    }

    public java.io.File d0(java.lang.String str) {
        if (!str.startsWith(e60.C0805v.G)) {
            return new java.io.File(this.h, str);
        }
        return new java.io.File(this.i, str.substring(5));
    }

    @Override // e60.g0
    public void e() throws java.io.IOException {
        v60.C1758t.w(this.f);
        v60.C1758t.w(new java.io.File(this.f, "heads/"));
        v60.C1758t.w(new java.io.File(this.f, "tags/"));
        f0(false).b();
    }

    @Override // e60.g0
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public U50.E0 z() {
        return new U50.E0(this);
    }

    @Override // e60.g0
    public e60.InterfaceC0783b0 f(java.lang.String str) throws java.io.IOException {
        try {
            return q0(str, R());
        } finally {
            P();
        }
    }

    public U50.M0 f0(boolean z) {
        return new U50.M0(this, z);
    }

    @Override // e60.g0
    @A50.a
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> g(java.lang.String... strArr) throws java.io.IOException {
        try {
            U50.H0.h hVarR = R();
            java.util.HashMap map = new java.util.HashMap(strArr.length);
            for (java.lang.String str : strArr) {
                e60.InterfaceC0783b0 interfaceC0783b0Q0 = q0(str, hVarR);
                if (interfaceC0783b0Q0 != null) {
                    map.put(str, interfaceC0783b0Q0);
                }
            }
            return map;
        } finally {
            P();
        }
    }

    @Override // e60.g0
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public U50.I0 A(java.lang.String str, java.lang.String str2) throws java.io.IOException {
        return new U50.I0(B(str, false), B(str2, false));
    }

    public U50.J0 i0() throws java.io.IOException {
        return new U50.J0(this, new e60.O.c(e60.InterfaceC0783b0.a.NEW, e60.C0805v.G + java.io.File.createTempFile("renamed_", "_ref", this.f).getName(), null));
    }

    @Override // e60.g0
    @A50.b
    public e60.InterfaceC0783b0 j(java.lang.String... strArr) throws java.io.IOException {
        try {
            U50.H0.h hVarR = R();
            for (java.lang.String str : strArr) {
                e60.InterfaceC0783b0 interfaceC0783b0Q0 = q0(str, hVarR);
                if (interfaceC0783b0Q0 != null) {
                    return interfaceC0783b0Q0;
                }
            }
            P();
            return null;
        } finally {
            P();
        }
    }

    @Override // e60.g0
    /* renamed from: j0, reason: merged with bridge method [inline-methods] */
    public U50.J0 B(java.lang.String str, boolean z) throws java.io.IOException {
        U50.H0.h hVarR = R();
        e60.InterfaceC0783b0 interfaceC0783b0S0 = s0(str, hVarR);
        if (interfaceC0783b0S0 != null) {
            interfaceC0783b0S0 = u0(interfaceC0783b0S0, 0, null, null, hVarR);
        }
        boolean z2 = false;
        if (interfaceC0783b0S0 == null) {
            interfaceC0783b0S0 = new e60.O.c(e60.InterfaceC0783b0.a.NEW, str, null);
        } else if (z && interfaceC0783b0S0.i()) {
            z2 = true;
        }
        U50.J0 j0 = new U50.J0(this, interfaceC0783b0S0);
        if (z2) {
            j0.B();
        }
        return j0;
    }

    @Override // e60.g0
    public java.util.List<e60.InterfaceC0783b0> k() throws java.io.IOException {
        java.util.LinkedList linkedList = new java.util.LinkedList();
        for (java.lang.String str : t) {
            e60.InterfaceC0783b0 interfaceC0783b0F = f(str);
            if (interfaceC0783b0F != null) {
                linkedList.add(interfaceC0783b0F);
            }
        }
        return linkedList;
    }

    public final U50.H0.h k0(java.util.Collection<java.lang.String> collection, java.util.Map<java.lang.String, U50.C0386e0> map) throws java.io.IOException {
        boolean z;
        v60.V<U50.H0.d> v2;
        int iN;
        e60.InterfaceC0783b0 interfaceC0783b0O0;
        java.util.Iterator<U50.C0386e0> it = map.values().iterator();
        while (it.hasNext()) {
            it.next().n();
        }
        U50.H0.d dVar = null;
        if (collection.isEmpty()) {
            return null;
        }
        v60.AbstractC1745f abstractC1745fP = this.d.P();
        this.l.lock();
        try {
            U50.C0386e0 c0386e0B0 = b0();
            try {
                U50.H0.h hVarR = R();
                v60.V<e60.InterfaceC0783b0> vR0 = r0();
                boolean z2 = false;
                for (java.lang.String str : collection) {
                    e60.InterfaceC0783b0 interfaceC0783b0S0 = s0(str, vR0);
                    if (interfaceC0783b0S0 != null && !interfaceC0783b0S0.i() && (interfaceC0783b0O0 = o0(interfaceC0783b0S0)) != interfaceC0783b0S0) {
                        int iN2 = vR0.n(str);
                        vR0 = iN2 >= 0 ? vR0.y(iN2, interfaceC0783b0O0) : vR0.h(iN2, interfaceC0783b0O0);
                        z2 = true;
                    }
                    dVar = null;
                }
                if (z2) {
                    hVarR = I(c0386e0B0, vR0, hVarR, false);
                    for (java.lang.String str2 : collection) {
                        java.io.File fileO = O(str2);
                        if (abstractC1745fP.o(fileO)) {
                            U50.C0386e0 c0386e0 = map.get(str2);
                            if (c0386e0 == null) {
                                c0386e0 = new U50.C0386e0(fileO);
                                if (c0386e0.l()) {
                                    z = true;
                                } else {
                                    continue;
                                }
                            } else {
                                z = false;
                            }
                            try {
                                U50.H0.d dVarV0 = v0(dVar, str2);
                                if (dVarV0 == null || dVarV0.i()) {
                                    if (z) {
                                    }
                                    dVar = null;
                                } else {
                                    e60.InterfaceC0783b0 interfaceC0783b0Q = vR0.q(str2);
                                    e60.M mA = dVarV0.a();
                                    if (mA != null && mA.w(interfaceC0783b0Q.a())) {
                                        do {
                                            v2 = this.j.get();
                                            iN = v2.n(str2);
                                            if (iN < 0) {
                                                break;
                                            }
                                        } while (!B.s0.a(this.j, v2, v2.w(iN)));
                                        M(fileO, Z(str2) - 2, c0386e0);
                                    }
                                    dVar = null;
                                }
                            } finally {
                                if (z) {
                                    c0386e0.s();
                                }
                            }
                        }
                    }
                }
                return hVarR;
            } finally {
                c0386e0B0.s();
            }
        } finally {
            this.l.unlock();
        }
    }

    public U50.H0.h l0(java.util.Map<java.lang.String, U50.C0386e0> map) throws java.io.IOException {
        return k0(map.keySet(), map);
    }

    public void m0(java.util.List<java.lang.String> list) throws java.io.IOException {
        k0(list, java.util.Collections.emptyMap());
    }

    public final v60.V<e60.InterfaceC0783b0> n0(java.io.BufferedReader bufferedReader) throws java.io.IOException {
        e60.InterfaceC0783b0 aVar;
        v60.V.b bVar = new v60.V.b();
        e60.InterfaceC0783b0 interfaceC0783b0 = null;
        boolean z = false;
        boolean zContains = false;
        while (true) {
            java.lang.String line = bufferedReader.readLine();
            if (line == null) {
                if (z) {
                    bVar.i();
                }
                return bVar.j();
            }
            if (line.charAt(0) != '#') {
                if (line.charAt(0) != '^') {
                    int iIndexOf = line.indexOf(32);
                    if (iIndexOf < 0) {
                        throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().F8, this.g.getAbsolutePath()));
                    }
                    e60.M mJ0 = e60.M.J0(line.substring(0, iIndexOf));
                    java.lang.String strJ = J(line, iIndexOf + 1, line.length());
                    aVar = zContains ? new e60.O.a(e60.InterfaceC0783b0.a.PACKED, strJ, mJ0) : new e60.O.c(e60.InterfaceC0783b0.a.PACKED, strJ, mJ0);
                    if (interfaceC0783b0 != null && e60.C0785c0.b(interfaceC0783b0, aVar) > 0) {
                        z = true;
                    }
                    bVar.a(aVar);
                } else {
                    if (interfaceC0783b0 == null) {
                        throw new java.io.IOException(P50.a.d().Y8);
                    }
                    aVar = new e60.O.b(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0.getName(), interfaceC0783b0.a(), e60.M.J0(line.substring(1)));
                    bVar.g(bVar.h() - 1, aVar);
                }
                interfaceC0783b0 = aVar;
            } else if (line.startsWith(r)) {
                zContains = line.substring(17).contains(s);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e60.g0
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> o(java.lang.String str) throws java.io.IOException {
        v60.V vW = this.j.get();
        U50.H0.e eVar = new U50.H0.e(vW);
        eVar.a(str);
        U50.H0.h hVarR = R();
        v60.V.b<U50.H0.d> bVar = eVar.d;
        if (bVar != null) {
            bVar.i();
            v60.V vJ = eVar.d.j();
            if (B.s0.a(this.j, vW, vJ)) {
                this.m.incrementAndGet();
            }
            vW = vJ;
        }
        P();
        v60.V.b<e60.InterfaceC0783b0> bVar2 = eVar.c;
        int i = 0;
        while (i < bVar2.h()) {
            e60.InterfaceC0783b0 interfaceC0783b0E = bVar2.e(i);
            e60.InterfaceC0783b0 interfaceC0783b0U0 = u0(interfaceC0783b0E, 0, str, vW, hVarR);
            if (interfaceC0783b0U0 == null || interfaceC0783b0U0.a() == null) {
                bVar2.f(i);
                int iN = vW.n(interfaceC0783b0E.getName());
                if (iN >= 0) {
                    vW = vW.w(iN);
                }
            } else {
                bVar2.g(i, interfaceC0783b0U0);
                i++;
            }
        }
        bVar2.i();
        return new v60.X(str, hVarR, A0(vW), bVar2.j());
    }

    public final e60.InterfaceC0783b0 o0(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        if (interfaceC0783b0.c().isPacked() && interfaceC0783b0.e()) {
            return interfaceC0783b0;
        }
        if (!interfaceC0783b0.e()) {
            interfaceC0783b0 = C(interfaceC0783b0);
        }
        e60.M mD = interfaceC0783b0.d();
        return mD != null ? new e60.O.b(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0.getName(), interfaceC0783b0.a(), mD) : new e60.O.a(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0.getName(), interfaceC0783b0.a());
    }

    public final void p0(U50.H0.d dVar) {
        v60.V<U50.H0.d> v2;
        do {
            v2 = this.j.get();
        } while (!B.s0.a(this.j, v2, v2.v(dVar)));
        this.m.incrementAndGet();
        P();
    }

    @A50.b
    public final e60.InterfaceC0783b0 q0(java.lang.String str, v60.V<e60.InterfaceC0783b0> v2) throws java.io.IOException {
        try {
            e60.InterfaceC0783b0 interfaceC0783b0S0 = s0(str, v2);
            return interfaceC0783b0S0 != null ? u0(interfaceC0783b0S0, 0, null, null, v2) : interfaceC0783b0S0;
        } catch (java.io.IOException e2) {
            if (str.contains(K50.c.r) || !(e2.getCause() instanceof H50.C0256q)) {
                throw e2;
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final U50.H0.h r0() throws java.io.IOException {
        int i = 0;
        while (true) {
            U50.G gN = U50.G.n(this.g);
            java.security.MessageDigest messageDigestF = e60.C0805v.f();
            java.lang.Throwable th = null;
            java.lang.Object[] objArr = 0;
            try {
                java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(new java.security.DigestInputStream(new java.io.FileInputStream(this.g), messageDigestF), java.nio.charset.StandardCharsets.UTF_8));
                try {
                    return new U50.H0.h(n0(bufferedReader), gN, e60.M.v0(messageDigestF.digest()), objArr == true ? 1 : 0);
                } catch (java.io.IOException e2) {
                    try {
                        if (!v60.C1758t.s(e2) || i >= 5) {
                            throw e2;
                        }
                        R60.c cVar = p;
                        if (cVar.f()) {
                            cVar.d(java.text.MessageFormat.format(P50.a.d().C8, java.lang.Integer.valueOf(i)), e2);
                        }
                        i++;
                        bufferedReader.close();
                    } finally {
                        bufferedReader.close();
                    }
                }
            } catch (java.lang.Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null != th2) {
                    try {
                        th.addSuppressed(th2);
                    } catch (java.io.FileNotFoundException e3) {
                        if (this.g.exists()) {
                            throw e3;
                        }
                        return v;
                    }
                }
                throw null;
            }
        }
        throw e2;
    }

    public final e60.InterfaceC0783b0 s0(java.lang.String str, v60.V<e60.InterfaceC0783b0> v2) throws java.io.IOException {
        v60.V<U50.H0.d> v3 = this.j.get();
        int iN = v3.n(str);
        if (iN >= 0) {
            U50.H0.d dVar = (U50.H0.d) v3.p(iN);
            U50.H0.d dVarV0 = v0(dVar, str);
            if (dVarV0 == null) {
                if (B.s0.a(this.j, v3, v3.w(iN))) {
                    this.m.incrementAndGet();
                }
                return v2.q(str);
            }
            if (dVar != dVarV0 && B.s0.a(this.j, v3, v3.y(iN, dVarV0))) {
                this.m.incrementAndGet();
            }
            return dVarV0;
        }
        U50.H0.d dVarV02 = v0(null, str);
        if (dVarV02 == null) {
            return v2.q(str);
        }
        for (java.lang.String str2 : t) {
            if (str.equals(str2)) {
                return dVarV02;
            }
        }
        if (B.s0.a(this.j, v3, v3.h(iN, dVarV02))) {
            this.m.incrementAndGet();
        }
        return dVarV02;
    }

    public final e60.InterfaceC0783b0 u0(e60.InterfaceC0783b0 interfaceC0783b0, int i, java.lang.String str, v60.V<U50.H0.d> v2, v60.V<e60.InterfaceC0783b0> v3) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0S0;
        if (!interfaceC0783b0.i()) {
            return interfaceC0783b0;
        }
        e60.InterfaceC0783b0 target = interfaceC0783b0.getTarget();
        if (5 <= i) {
            return null;
        }
        if (v2 == null || !target.getName().startsWith(str)) {
            interfaceC0783b0S0 = s0(target.getName(), v3);
            if (interfaceC0783b0S0 == null) {
                return interfaceC0783b0;
            }
        } else {
            int iN = v2.n(target.getName());
            if (iN >= 0) {
                interfaceC0783b0S0 = v2.p(iN);
            } else {
                int iN2 = v3.n(target.getName());
                if (iN2 < 0) {
                    return interfaceC0783b0;
                }
                interfaceC0783b0S0 = v3.p(iN2);
            }
        }
        e60.InterfaceC0783b0 interfaceC0783b0U0 = u0(interfaceC0783b0S0, i + 1, str, v2, v3);
        if (interfaceC0783b0U0 == null) {
            return null;
        }
        return new e60.w0(interfaceC0783b0.getName(), interfaceC0783b0U0);
    }

    @Override // e60.g0
    public boolean v(java.lang.String str) throws java.io.IOException {
        U50.H0.h hVarR = R();
        v60.V<U50.H0.d> vQ = Q();
        int iLastIndexOf = str.lastIndexOf(47);
        while (iLastIndexOf > 0) {
            java.lang.String strSubstring = str.substring(0, iLastIndexOf);
            if (vQ.k(strSubstring) || hVarR.k(strSubstring)) {
                return true;
            }
            iLastIndexOf = str.lastIndexOf(47, iLastIndexOf - 1);
        }
        java.lang.String str2 = str + '/';
        int i = -(hVarR.n(str2) + 1);
        if (i < hVarR.size() && hVarR.p(i).getName().startsWith(str2)) {
            return true;
        }
        int i2 = -(vQ.n(str2) + 1);
        return i2 < vQ.size() && ((U50.H0.d) vQ.p(i2)).getName().startsWith(str2);
    }

    public U50.H0.d v0(U50.H0.d dVar, java.lang.String str) throws java.io.IOException {
        U50.G g2;
        java.io.File fileO = O(str);
        if (dVar != null) {
            U50.G gB = dVar.b();
            if (!gB.e(fileO)) {
                return dVar;
            }
            g2 = gB;
            str = dVar.getName();
        } else {
            g2 = null;
        }
        U50.G gN = U50.G.n(fileO);
        try {
            byte[] bArrH = v60.A.h(fileO, 4096);
            int length = bArrH.length;
            if (length == 0) {
                return null;
            }
            if (X(bArrH, length)) {
                if (length == 4096) {
                    return null;
                }
                while (length > 0 && java.lang.Character.isWhitespace(bArrH[length - 1])) {
                    length--;
                }
                if (length < 6) {
                    throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().b8, str, v60.O.i(bArrH, 0, length)));
                }
                java.lang.String strI = v60.O.i(bArrH, 5, length);
                if (dVar == null || !dVar.i() || !dVar.getTarget().getName().equals(strI)) {
                    return h0(gN, str, strI);
                }
                g2.q(gN);
                return dVar;
            }
            if (length < 40) {
                return null;
            }
            try {
                e60.M mK0 = e60.M.K0(bArrH, 0);
                if (dVar == null || dVar.i() || !mK0.w(dVar.getTarget().a())) {
                    return new U50.H0.g(gN, str, mK0);
                }
                g2.q(gN);
                return dVar;
            } catch (java.lang.IllegalArgumentException e2) {
                while (length > 0 && java.lang.Character.isWhitespace(bArrH[length - 1])) {
                    length--;
                }
                throw new java.io.IOException(java.text.MessageFormat.format(P50.a.d().b8, str, v60.O.i(bArrH, 0, length)), e2);
            }
        } catch (java.io.FileNotFoundException e3) {
            if (fileO.exists() && fileO.isFile()) {
                throw e3;
            }
            return null;
        }
    }

    public void w0(java.util.List<java.lang.Integer> list) {
        if (list == null || list.isEmpty() || list.get(0).intValue() != 0) {
            throw new java.lang.IllegalArgumentException();
        }
        this.o = list;
    }

    public void y0(U50.J0 j0, U50.G g2) {
        p0(new U50.H0.g(g2, j0.m().g().getName(), j0.j().e()));
    }

    public void z0(U50.J0 j0, U50.G g2, java.lang.String str) {
        p0(h0(g2, j0.m().getName(), str));
        P();
    }
}
