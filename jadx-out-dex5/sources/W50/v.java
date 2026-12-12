package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v implements java.lang.AutoCloseable {
    public static final int M = 2;
    public static final java.util.Set<e60.M> N = java.util.Collections.emptySet();
    public static final java.util.Map<java.lang.ref.WeakReference<W50.v>, java.lang.Boolean> O = new java.util.concurrent.ConcurrentHashMap();
    public static final java.lang.Iterable<W50.v> P = new java.lang.Iterable() { // from class: W50.t
        @Override // java.lang.Iterable
        public final java.util.Iterator iterator() {
            return W50.v.w1();
        }
    };
    public static volatile /* synthetic */ int[] Q;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public java.util.Collection<? extends e60.M> G;
    public U50.C0398k0 H;
    public java.util.zip.CRC32 I;
    public org.eclipse.jgit.transport.Y J;
    public org.eclipse.jgit.transport.I K;
    public W50.v.e L;
    public v60.C1741b<W50.p>[] a;
    public e60.N<W50.p> b;
    public java.util.List<W50.p> c;
    public e60.InterfaceC0794j.b d;
    public java.util.List<W50.d> e;
    public java.util.Set<e60.M> f;
    public java.util.Set<? extends e60.M> g;
    public e60.Q[] h;
    public e60.Q i;
    public java.util.zip.Deflater j;
    public final e60.V k;
    public final W50.o l;
    public final p60.C1432a m;
    public final p60.b.a n;
    public final W50.v.d o;
    public final java.lang.ref.WeakReference<W50.v> p;
    public p60.b.C0164b.a q;
    public java.util.List<W50.p> r;
    public byte[] s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public class a implements java.util.Iterator<W50.v> {
        public final java.util.Iterator<java.lang.ref.WeakReference<W50.v>> a = W50.v.O.keySet().iterator();
        public W50.v b;

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public W50.v next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            W50.v vVar = this.b;
            this.b = null;
            return vVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b != null) {
                return true;
            }
            while (this.a.hasNext()) {
                W50.v vVar = this.a.next().get();
                this.b = vVar;
                if (vVar != null) {
                    return true;
                }
                this.a.remove();
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    public class b extends e60.N.b {
        public b(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
        }
    }

    public static class c implements m60.y.c {
        public final java.util.Map<e60.M, java.lang.Integer> a = new java.util.HashMap();
        public final m60.y b;

        public c(m60.y yVar) {
            java.util.Objects.requireNonNull(yVar);
            this.b = yVar;
        }

        @Override // m60.y.c
        public boolean a(m60.J j) {
            java.lang.Integer num = this.a.get(j);
            return num == null || this.b.g3() < num.intValue();
        }

        @Override // m60.y.c
        public void b(m60.J j) {
            this.a.put(j, java.lang.Integer.valueOf(this.b.g3()));
        }
    }

    public class d {
        public static final long d = 120;
        public final long a;
        public volatile W50.v.f b = W50.v.f.COUNTING;

        public d() {
            if (!W50.v.this.m.x()) {
                this.a = 0L;
            } else {
                this.a = ((W50.v.this.m.u() <= 0 ? java.lang.Runtime.getRuntime().availableProcessors() : r0) * W50.v.this.m.n()) + W50.v.this.m.c();
            }
        }

        public W50.v.g b() {
            long size = (W50.v.this.a != null ? r0[1].size() + r0[2].size() + r0[3].size() + r0[4].size() : 0L) * 120;
            W50.v.f fVar = this.b;
            if (fVar == W50.v.f.COMPRESSING) {
                size += this.a;
            }
            return W50.v.this.new g(fVar, size);
        }
    }

    public static class e {

        @A50.a
        public final org.eclipse.jgit.transport.C1326e0 a;

        @A50.a
        public final java.util.Collection<java.lang.String> b;

        @A50.a
        public final W50.e c;

        public e(@A50.a org.eclipse.jgit.transport.C1326e0 c1326e0, @A50.a java.util.Collection<java.lang.String> collection, @A50.a W50.e eVar) {
            this.a = c1326e0;
            this.b = collection;
            this.c = eVar;
        }
    }

    public enum f {
        COUNTING,
        GETTING_SIZES,
        FINDING_SOURCES,
        COMPRESSING,
        WRITING,
        BUILDING_BITMAPS;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static W50.v.f[] valuesCustom() {
            W50.v.f[] fVarArrValuesCustom = values();
            int length = fVarArrValuesCustom.length;
            W50.v.f[] fVarArr = new W50.v.f[length];
            java.lang.System.arraycopy(fVarArrValuesCustom, 0, fVarArr, 0, length);
            return fVarArr;
        }
    }

    public class g {
        public final W50.v.f a;
        public final long b;

        public g(W50.v.f fVar, long j) {
            this.a = fVar;
            this.b = j;
        }

        public long a() {
            return this.b;
        }

        public p60.C1432a b() {
            return W50.v.this.m;
        }

        public W50.v.f c() {
            return this.a;
        }

        public java.lang.String toString() {
            return "PackWriter.State[" + this.a + ", memory=" + this.b + "]";
        }
    }

    public v(e60.n0 n0Var) {
        this(n0Var, n0Var.m1());
    }

    public static /* synthetic */ int B1(W50.p pVar, W50.p pVar2) {
        int i = (pVar.o1() ? 1 : 0) - (pVar2.o1() ? 1 : 0);
        if (i != 0) {
            return i;
        }
        int iU0 = pVar.U0() - pVar2.U0();
        if (iU0 != 0) {
            return iU0;
        }
        int iL1 = (pVar.l1() >>> 1) - (pVar2.l1() >>> 1);
        if (iL1 != 0) {
            return iL1;
        }
        int iL12 = (pVar.l1() & 1) - (pVar2.l1() & 1);
        if (iL12 != 0) {
            return iL12;
        }
        int i2 = (!pVar.p1() ? 1 : 0) - (!pVar2.p1() ? 1 : 0);
        return i2 != 0 ? i2 : pVar2.m1() - pVar.m1();
    }

    public static /* synthetic */ void E1(W50.k kVar, java.util.List list) {
        try {
            kVar.call();
        } catch (java.lang.Throwable th) {
            list.add(th);
        }
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = Q;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[W50.v.f.valuesCustom().length];
        try {
            iArr2[W50.v.f.BUILDING_BITMAPS.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[W50.v.f.COMPRESSING.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[W50.v.f.COUNTING.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[W50.v.f.FINDING_SOURCES.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[W50.v.f.GETTING_SIZES.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[W50.v.f.WRITING.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        Q = iArr2;
        return iArr2;
    }

    public static void k2(java.util.List<W50.p> list) {
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            W50.p pVar = list.get(i2);
            if (!pVar.p1()) {
                if (i != i2) {
                    list.set(i, pVar);
                }
                i++;
            }
        }
        while (i < list.size()) {
            list.remove(list.size() - 1);
        }
    }

    public static java.lang.Iterable<W50.v> p0() {
        return P;
    }

    public static byte[] s(p60.C1432a c1432a, e60.V v, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return v.V(abstractC0782b).f(c1432a.c());
    }

    public static /* synthetic */ java.util.Iterator w1() {
        return new W50.v.a();
    }

    public static void w2(java.util.concurrent.ExecutorService executorService, e60.z0 z0Var, W50.k.a aVar, java.util.List<java.lang.Throwable> list) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(aVar.a.size());
        java.util.Iterator<W50.k> it = aVar.a.iterator();
        while (it.hasNext()) {
            arrayList.add(executorService.submit(it.next()));
        }
        try {
            z0Var.j();
            java.util.Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    ((java.util.concurrent.Future) it2.next()).get();
                } catch (java.util.concurrent.ExecutionException e2) {
                    list.add(e2.getCause());
                }
            }
        } catch (java.lang.InterruptedException e3) {
            java.util.Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((java.util.concurrent.Future) it3.next()).cancel(true);
            }
            throw new java.io.IOException(P50.a.d().N8, e3);
        }
    }

    public final void A2(e60.Y y, java.util.List<W50.p> list) throws java.io.IOException {
        this.B = false;
        this.l.a(this, y, list);
        if (this.B) {
            k2(list);
        }
    }

    public final v60.h0.d B(W50.p pVar) throws java.io.IOException {
        W50.h hVar = new W50.h(r(pVar.h1()));
        byte[] bArrR = r(pVar);
        v60.h0.d dVar = new v60.h0.d(bArrR.length);
        hVar.c(dVar, bArrR);
        return dVar;
    }

    public void B2(W50.p pVar, W50.y yVar) {
        int iB = yVar.b();
        if (!this.e.isEmpty()) {
            if (pVar.p1()) {
                return;
            }
            if (iB == 1 || iB == 0) {
                java.util.Iterator<W50.d> it = this.e.iterator();
                while (it.hasNext()) {
                    if (it.next().c(pVar, yVar)) {
                        pVar.D1();
                        pVar.a1();
                        pVar.c1();
                        this.B = true;
                        return;
                    }
                }
            }
        }
        if (iB == 0 && this.u && v2(pVar)) {
            e60.M mA = yVar.a();
            W50.p pVar2 = (W50.p) this.b.i(mA);
            if (pVar2 != null && !pVar2.p1()) {
                pVar.A1(pVar2);
                pVar.H1();
            } else if (this.x && U0(pVar2, mA)) {
                pVar.A1(mA);
                pVar.H1();
            } else {
                pVar.a1();
                pVar.c1();
            }
        } else if (iB == 1 && this.m.B()) {
            int iC = yVar.c();
            if (pVar.r1() && !pVar.n1() && pVar.m1() <= iC) {
                return;
            }
            pVar.a1();
            pVar.H1();
            pVar.I1(iC);
        } else {
            pVar.a1();
            pVar.c1();
        }
        pVar.z1(this.u && yVar.d());
        pVar.v1(yVar);
    }

    public void C2(java.util.Set<e60.M> set) {
        this.n.h = java.util.Collections.unmodifiableSet(new java.util.HashSet(set));
    }

    public void D2(boolean z) {
        this.t = z;
    }

    public void E2(@A50.a org.eclipse.jgit.transport.I i) {
        java.util.Objects.requireNonNull(i);
        this.K = i;
    }

    public final m60.y F0() {
        return this.C ? new m60.InterfaceC1155n.b(this.k, this.F - 1) : new m60.y(this.k);
    }

    public final void F1(e60.Y y, W50.p[] pVarArr, int i, int i2) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        W50.z zVar = new W50.z(this.m);
        e60.z0 z0Var = new e60.z0(y);
        W50.k.a aVar = new W50.k.a(i2, this.m, this.k, zVar, z0Var, pVarArr, 0, i);
        aVar.e();
        o(W50.v.f.COMPRESSING, y, aVar.c());
        z0Var.i(aVar.a.size());
        java.util.concurrent.Executor executorP = this.m.p();
        final java.util.List listSynchronizedList = java.util.Collections.synchronizedList(new java.util.ArrayList(i2));
        if (executorP instanceof java.util.concurrent.ExecutorService) {
            w2((java.util.concurrent.ExecutorService) executorP, z0Var, aVar, listSynchronizedList);
        } else if (executorP == null) {
            java.util.concurrent.ExecutorService executorServiceNewFixedThreadPool = java.util.concurrent.Executors.newFixedThreadPool(i2);
            try {
                w2(executorServiceNewFixedThreadPool, z0Var, aVar, listSynchronizedList);
                executorServiceNewFixedThreadPool.shutdown();
                do {
                    try {
                    } catch (java.lang.InterruptedException e2) {
                        throw new java.io.IOException(P50.a.d().N8, e2);
                    }
                } while (!executorServiceNewFixedThreadPool.awaitTermination(60L, java.util.concurrent.TimeUnit.SECONDS));
            } catch (java.lang.Exception e3) {
                executorServiceNewFixedThreadPool.shutdown();
                do {
                    try {
                    } catch (java.lang.InterruptedException e4) {
                        e4.addSuppressed(e3);
                        throw new java.io.IOException(P50.a.d().N8, e4);
                    }
                } while (!executorServiceNewFixedThreadPool.awaitTermination(60L, java.util.concurrent.TimeUnit.SECONDS));
            } catch (java.lang.Throwable th) {
                executorServiceNewFixedThreadPool.shutdown();
                do {
                    try {
                    } catch (java.lang.InterruptedException e5) {
                        throw new java.io.IOException(P50.a.d().N8, e5);
                    }
                } while (!executorServiceNewFixedThreadPool.awaitTermination(60L, java.util.concurrent.TimeUnit.SECONDS));
                throw th;
            }
        } else {
            for (final W50.k kVar : aVar.a) {
                executorP.execute(new java.lang.Runnable() { // from class: W50.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        W50.v.E1(kVar, listSynchronizedList);
                    }
                });
            }
            try {
                z0Var.j();
            } catch (java.lang.InterruptedException e6) {
                throw new java.io.IOException(P50.a.d().N8, e6);
            }
        }
        if (listSynchronizedList.isEmpty()) {
            Q(y);
            return;
        }
        java.lang.Throwable th2 = (java.lang.Throwable) listSynchronizedList.get(0);
        if (th2 instanceof java.lang.Error) {
            throw ((java.lang.Error) th2);
        }
        if (th2 instanceof java.lang.RuntimeException) {
            throw ((java.lang.RuntimeException) th2);
        }
        if (!(th2 instanceof java.io.IOException)) {
            throw new java.io.IOException(th2.getMessage(), th2);
        }
        throw ((java.io.IOException) th2);
    }

    public void F2(boolean z) {
        this.A = z;
    }

    public void G2(boolean z) {
        this.E = z;
    }

    public boolean H1(e60.Y y) throws java.io.IOException {
        if (!this.D || v0() > 2147483647L || !this.e.isEmpty()) {
            return false;
        }
        if (y == null) {
            y = e60.J.b;
        }
        int size = this.a[1].size();
        java.util.List<W50.p> listR2 = R2();
        this.r = null;
        this.a = null;
        this.b = null;
        this.H = new U50.C0398k0(listR2);
        W50.x xVar = new W50.x(this.k, this.H, y, this.n.f, this.m);
        java.util.Collection<W50.c> collectionG = xVar.g(size, this.g);
        o(W50.v.f.BUILDING_BITMAPS, y, collectionG.size());
        m60.C1144c c1144cE = xVar.e();
        W50.c cVarA = null;
        for (W50.c cVar : collectionG) {
            if (!cVar.U0()) {
                c1144cE = xVar.e();
            }
            e60.InterfaceC0794j.b bVarA = c1144cE.a(java.util.Collections.singleton(cVar), null, false);
            if (cVarA != null && cVar.U0() && !bVarA.o(cVarA)) {
                throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().L, cVar.Q(), cVarA.Q()));
            }
            cVarA = W50.c.Q0(cVar).a();
            this.H.D(cVar, bVarA.build(), cVar.S0());
            c1144cE.e(cVarA);
            c1144cE.d(bVarA);
            y.update(1);
        }
        Q(y);
        return true;
    }

    public W50.v H2(org.eclipse.jgit.transport.Y y) {
        this.J = y;
        return this;
    }

    public W50.v.g I0() {
        return this.o.b();
    }

    public void I2(W50.v.e eVar) {
        this.L = eVar;
    }

    public void J2(boolean z) {
        this.v = z;
    }

    public void K2(boolean z) {
        this.w = z;
    }

    public void L2(int i, java.util.Collection<? extends e60.M> collection) {
        this.C = true;
        this.F = i;
        this.G = collection;
    }

    public p60.b M0() {
        return new p60.b(this.n);
    }

    public void M2(java.util.Set<e60.M> set) {
        this.f = set;
    }

    public void N2(boolean z) {
        this.x = z;
    }

    public void O1(e60.Y y, @A50.a java.util.Set<? extends e60.M> set, @A50.a java.util.Set<? extends e60.M> set2) throws java.io.IOException {
        java.util.Set<e60.M> set3 = N;
        Y1(y, set, set2, set3, set3);
    }

    public void O2(boolean z) {
        this.z = z;
    }

    public final boolean P(@A50.a m60.J j, m60.y yVar) {
        long jG3 = yVar.g3();
        if (j.V0() == 3) {
            jG3++;
        } else {
            this.n.A++;
        }
        if (this.K.e() < 0 || jG3 <= this.K.e()) {
            return false;
        }
        yVar.r3();
        return true;
    }

    public void P2(boolean z) {
        this.y = z;
    }

    public final void Q(e60.Y y) {
        y.c();
    }

    public void Q1(e60.Y y, @A50.a java.util.Set<? extends e60.M> set, @A50.a java.util.Set<? extends e60.M> set2, @A50.a java.util.Set<? extends e60.M> set3) throws java.io.IOException {
        Y1(y, set, set2, set3, N);
    }

    public final void Q2(e60.Y y, W50.p[] pVarArr, int i) throws java.io.IOException {
        long j;
        long jB = 0;
        for (int i2 = 0; i2 < i; i2++) {
            jB += W50.k.b(pVarArr[i2]);
        }
        long j2 = 1;
        while (true) {
            j = jB / j2;
            if (W50.k.e > j) {
                break;
            } else {
                j2 <<= 10;
            }
        }
        int i3 = (int) j;
        if (jB % j2 != 0) {
            i3++;
        }
        o(W50.v.f.COMPRESSING, y, i3);
        p60.C1432a c1432a = this.m;
        new W50.l(c1432a, new W50.f(c1432a), this.k, y, j2, pVarArr, 0, i).o();
        Q(y);
    }

    public final boolean R(e60.AbstractC0782b abstractC0782b) {
        if (this.h == null) {
            return false;
        }
        if (this.i.o(abstractC0782b)) {
            return true;
        }
        for (e60.Q q : this.h) {
            if (q.o(abstractC0782b)) {
                this.i = q;
                return true;
            }
        }
        return false;
    }

    public final long R0() throws java.io.IOException {
        long size = this.a[1].size() + this.a[2].size() + this.a[3].size() + this.a[4].size();
        for (W50.d dVar : this.e) {
            if (this.L.c.a(dVar, this.L.b) == null) {
                size += dVar.b();
            }
        }
        return size;
    }

    public final java.util.List<W50.p> R2() {
        if (this.r == null) {
            v60.C1741b c1741b = new v60.C1741b(this.a[1].size() + this.a[2].size() + this.a[3].size() + this.a[4].size());
            this.r = c1741b;
            c1741b.addAll(this.a[1]);
            this.r.addAll(this.a[2]);
            this.r.addAll(this.a[3]);
            this.r.addAll(this.a[4]);
            java.util.Collections.sort(this.r);
        }
        return this.r;
    }

    public boolean S2(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        W50.p pVar = (W50.p) this.b.i(abstractC0782b);
        return (pVar == null || pVar.p1()) ? false : true;
    }

    public final void T2(W50.r rVar, W50.p pVar) throws java.io.IOException {
        if (pVar == null || pVar.s1() || pVar.p1()) {
            return;
        }
        Z2(rVar, pVar);
    }

    public final boolean U0(W50.p pVar, e60.AbstractC0782b abstractC0782b) {
        if (pVar != null && pVar.p1()) {
            return true;
        }
        e60.InterfaceC0794j.b bVar = this.d;
        return bVar != null && bVar.o(abstractC0782b);
    }

    public void U2(java.io.OutputStream outputStream) throws java.io.IOException {
        if (this.H == null) {
            throw new java.io.IOException(P50.a.d().M);
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        new U50.C0404n0(outputStream).a(this.H, this.s);
        this.n.y += java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
    }

    public void V(e60.Q q) {
        e60.Q[] qArr = this.h;
        if (qArr == null) {
            this.h = new e60.Q[]{q};
            this.i = q;
            return;
        }
        int length = qArr.length;
        e60.Q[] qArr2 = new e60.Q[1 + length];
        java.lang.System.arraycopy(qArr, 0, qArr2, 0, length);
        qArr2[length] = q;
        this.h = qArr2;
    }

    public final void V2(W50.r rVar) throws java.io.IOException {
        byte[] bArrC = rVar.c();
        this.s = bArrC;
        rVar.write(bArrC);
    }

    public boolean W0() {
        return this.t;
    }

    public final void W2(W50.r rVar, W50.p pVar) throws java.io.IOException {
        byte[] bArr;
        T2(rVar, pVar.g1());
        this.I.reset();
        pVar.W0(rVar.d());
        W50.f.a aVarU1 = pVar.u1();
        if (aVarU1 != null && (bArr = aVarU1.get()) != null) {
            rVar.o(pVar, pVar.e1());
            rVar.write(bArr);
            p60.b.C0164b.a aVar = this.q;
            aVar.b++;
            aVar.f += rVar.d() - pVar.S0();
            return;
        }
        try {
            v60.h0.d dVarB = B(pVar);
            try {
                rVar.o(pVar, dVarB.f());
                java.util.zip.Deflater deflaterZ = z();
                deflaterZ.reset();
                java.util.zip.DeflaterOutputStream deflaterOutputStream = new java.util.zip.DeflaterOutputStream(rVar, deflaterZ);
                dVarB.B(deflaterOutputStream, null);
                deflaterOutputStream.finish();
                dVarB.close();
                p60.b.C0164b.a aVar2 = this.q;
                aVar2.b++;
                aVar2.f += rVar.d() - pVar.S0();
            } finally {
            }
        } finally {
        }
    }

    public final void X(@A50.a e60.AbstractC0782b abstractC0782b, int i, int i2, @A50.a java.util.Set<? extends e60.AbstractC0782b> set) throws java.io.IOException {
        if (this.K.a(i) || set.contains(abstractC0782b)) {
            if (this.K.d() < 0 || i != 3 || set.contains(abstractC0782b) || this.k.s(abstractC0782b, 3) <= this.K.d()) {
                f(abstractC0782b, i, i2);
            }
        }
    }

    public void X2(java.io.OutputStream outputStream) throws java.io.IOException {
        if (c1()) {
            throw new java.io.IOException(P50.a.d().U);
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        U50.AbstractC0417u0.b(outputStream, o0()).d(R2(), this.s);
        this.n.y += java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
    }

    public void Y1(e60.Y y, @A50.a java.util.Set<? extends e60.M> set, @A50.a java.util.Set<? extends e60.M> set2, @A50.a java.util.Set<? extends e60.M> set3, @A50.a java.util.Set<? extends e60.M> set4) throws java.io.IOException {
        try {
            m60.y yVarF0 = F0();
            try {
                yVarF0.a0(set3);
                b2(y, yVarF0, set, set2, set4);
                yVarF0.close();
            } finally {
            }
        } finally {
        }
    }

    public void Y2(W50.r rVar, W50.p pVar) throws java.io.IOException {
        if (pVar.s1()) {
            return;
        }
        Z2(rVar, pVar);
    }

    public final void Z2(W50.r rVar, W50.p pVar) throws java.io.IOException {
        if (pVar.J1()) {
            u2(pVar);
        }
        pVar.t1();
        while (pVar.r1()) {
            T2(rVar, pVar.g1());
            if (pVar.s1()) {
                return;
            }
            this.I.reset();
            pVar.W0(rVar.d());
            try {
                this.l.f(rVar, pVar, this.w);
                rVar.a();
                pVar.V0((int) this.I.getValue());
                this.q.c++;
                if (pVar.n1()) {
                    p60.b.C0164b.a aVar = this.q;
                    aVar.d++;
                    aVar.f += rVar.d() - pVar.S0();
                    return;
                }
                return;
            } catch (H50.L e2) {
                if (pVar.S0() != rVar.d()) {
                    H50.C0247h c0247h = new H50.C0247h((e60.M) pVar, "");
                    c0247h.initCause(e2);
                    throw c0247h;
                }
                pVar.W0(0L);
                pVar.a1();
                pVar.c1();
                this.l.a(this, e60.J.b, java.util.Collections.singleton(pVar));
            }
        }
        if (pVar.n1()) {
            W2(rVar, pVar);
        } else {
            d3(rVar, pVar);
        }
        rVar.a();
        pVar.V0((int) this.I.getValue());
    }

    public final int a0(W50.p[] pVarArr, int i, int i2) {
        java.util.Iterator<W50.p> it = this.a[i2].iterator();
        while (it.hasNext()) {
            W50.p next = it.next();
            if (!next.o1() && !next.n1()) {
                next.I1(0);
                pVarArr[i] = next;
                i++;
            }
        }
        return i;
    }

    public boolean a1() {
        return this.A;
    }

    public final void a3(W50.r rVar) throws java.io.IOException {
        b3(rVar, this.a[1]);
        b3(rVar, this.a[4]);
        b3(rVar, this.a[2]);
        b3(rVar, this.a[3]);
    }

    public void b2(e60.Y y, @A50.a m60.y yVar, @A50.a java.util.Set<? extends e60.M> set, @A50.a java.util.Set<? extends e60.M> set2, @A50.a java.util.Set<? extends e60.M> set3) throws java.io.IOException {
        if (y == null) {
            y = e60.J.b;
        }
        e60.Y y2 = y;
        if (this.C && !(yVar instanceof m60.InterfaceC1155n.b)) {
            throw new java.lang.IllegalArgumentException(P50.a.d().Pa);
        }
        if (this.K.e() >= 0) {
            yVar.q3(new W50.v.c(yVar));
        }
        k0(y2, yVar, set, set2, set3);
    }

    public final void b3(W50.r rVar, java.util.List<W50.p> list) throws java.io.IOException {
        if (list.isEmpty()) {
            return;
        }
        this.q = this.n.D[list.get(0).U0()];
        long jD = rVar.d();
        W50.o oVar = this.l;
        if (oVar != null) {
            oVar.e(rVar, list);
        } else {
            java.util.Iterator<W50.p> it = list.iterator();
            while (it.hasNext()) {
                rVar.r(it.next());
            }
        }
        this.q.e += rVar.d() - jD;
        this.q.a = list.size();
    }

    public boolean c1() {
        return this.E || !this.e.isEmpty();
    }

    public void c3(e60.Y y, e60.Y y2, java.io.OutputStream outputStream) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, H50.C0257s, java.io.IOException {
        java.util.List<W50.d> arrayList;
        e60.Y y3 = y == null ? e60.J.b : y;
        e60.Y y4 = y2 == null ? e60.J.b : y2;
        this.h = null;
        this.i = null;
        int i = 0;
        boolean z = this.l != null && (this.u || this.m.B() || !this.e.isEmpty());
        if (y3 instanceof e60.AbstractC0793i) {
            ((e60.AbstractC0793i) y3).h((z && this.m.x()) ? 500L : 1000L, java.util.concurrent.TimeUnit.MILLISECONDS);
        }
        if (z) {
            z2(y3);
        }
        if (this.m.x()) {
            x2(y3);
        }
        this.I = new java.util.zip.CRC32();
        W50.r rVar = new W50.r(y4, c1() ? outputStream : new java.util.zip.CheckedOutputStream(outputStream, this.I), this);
        long jV0 = this.L == null ? v0() : R0();
        this.n.n = jV0;
        org.eclipse.jgit.transport.Y y5 = this.J;
        if (y5 != null) {
            y5.a(jV0);
        }
        o(W50.v.f.WRITING, y4, jV0);
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        try {
            if (this.L != null) {
                arrayList = new java.util.ArrayList();
                W50.e eVar = this.L.c;
                org.eclipse.jgit.transport.C1326e0 c1326e0 = this.L.a;
                c1326e0.k("packfile-uris\n");
                for (W50.d dVar : this.e) {
                    W50.e.a aVarA = eVar.a(dVar, this.L.b);
                    if (aVarA != null) {
                        c1326e0.k(java.lang.String.valueOf(aVarA.a()) + ' ' + aVarA.c() + '\n');
                        p60.b.a aVar = this.n;
                        aVar.B = aVar.B + 1;
                        aVar.C = aVar.C + aVarA.b();
                    } else {
                        arrayList.add(dVar);
                    }
                }
                this.L.a.h();
                this.L.a.k("packfile\n");
            } else {
                arrayList = this.e;
            }
            rVar.j(2, jV0);
            rVar.flush();
            a3(rVar);
            if (!this.c.isEmpty() || !this.e.isEmpty()) {
                for (p60.b.C0164b.a aVar2 : this.n.D) {
                    if (aVar2 != null) {
                        this.n.t += aVar2.e;
                    }
                }
            }
            this.n.i = java.util.Collections.unmodifiableList(this.e);
            for (W50.d dVar2 : arrayList) {
                long jA = dVar2.a();
                this.n.q += dVar2.b();
                p60.b.a aVar3 = this.n;
                aVar3.r += jA;
                aVar3.p += jA;
                this.l.c(rVar, dVar2);
            }
            V2(rVar);
            rVar.flush();
            this.n.y = java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
            p60.b.a aVar4 = this.n;
            aVar4.k = this.F;
            p60.b.C0164b.a[] aVarArr = aVar4.D;
            int length = aVarArr.length;
            while (i < length) {
                p60.b.C0164b.a aVar5 = aVarArr[i];
                if (aVar5 != null) {
                    long j = aVar5.b;
                    long j2 = aVar5.d;
                    long j3 = j + j2;
                    aVar5.b = j3;
                    p60.b.a aVar6 = this.n;
                    aVar6.q += aVar5.c;
                    aVar6.r += j2;
                    aVar6.p += j3;
                }
                i++;
            }
            this.n.s = rVar.d();
            this.k.close();
            Q(y4);
        } catch (java.lang.Throwable th) {
            this.n.y = java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
            p60.b.a aVar7 = this.n;
            aVar7.k = this.F;
            p60.b.C0164b.a[] aVarArr2 = aVar7.D;
            int length2 = aVarArr2.length;
            while (i < length2) {
                p60.b.C0164b.a aVar8 = aVarArr2[i];
                if (aVar8 != null) {
                    long j4 = aVar8.b;
                    long j5 = aVar8.d;
                    long j6 = j4 + j5;
                    aVar8.b = j6;
                    p60.b.a aVar9 = this.n;
                    aVar9.q += aVar8.c;
                    aVar9.r += j5;
                    aVar9.p += j6;
                }
                i++;
            }
            throw th;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.k.close();
        java.util.zip.Deflater deflater = this.j;
        if (deflater != null) {
            deflater.end();
            this.j = null;
        }
        O.remove(this.p);
    }

    public final void d3(W50.r rVar, W50.p pVar) throws java.io.IOException {
        java.util.zip.Deflater deflaterZ = z();
        e60.U uX = this.k.X(pVar, pVar.U0());
        this.I.reset();
        pVar.W0(rVar.d());
        rVar.o(pVar, uX.g());
        deflaterZ.reset();
        java.util.zip.DeflaterOutputStream deflaterOutputStream = new java.util.zip.DeflaterOutputStream(rVar, deflaterZ);
        uX.b(deflaterOutputStream);
        deflaterOutputStream.finish();
    }

    public boolean e1() {
        return this.v;
    }

    public final void f(e60.AbstractC0782b abstractC0782b, int i, int i2) {
        W50.o oVar = this.l;
        W50.p pVarD = oVar != null ? oVar.d(abstractC0782b, i) : new W50.p(abstractC0782b, i);
        pVarD.G1(i2);
        this.a[i].add(pVarD);
        this.b.c(pVarD);
    }

    public void f2(java.util.Collection<? extends W50.d> collection) {
        this.e.addAll(collection);
    }

    public void g(m60.J j) throws H50.C0253n {
        if (R(j)) {
            return;
        }
        j(j, 0);
    }

    public boolean g1() {
        return this.w;
    }

    public void i2(@A50.a java.util.Iterator<m60.J> it) throws java.io.IOException {
        while (it.hasNext()) {
            g(it.next());
        }
    }

    public final void j(m60.J j, int i) {
        f(j, j.V0(), i);
    }

    public final void k0(@A50.a e60.Y y, @A50.a m60.y yVar, @A50.a java.util.Set<? extends e60.M> set, @A50.a java.util.Set<? extends e60.M> set2, @A50.a java.util.Set<? extends e60.M> set3) throws java.io.IOException {
        m60.J next;
        e60.InterfaceC0794j interfaceC0794jO;
        e60.Q[] qArr;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        o(W50.v.f.COUNTING, y, 0L);
        this.n.f = java.util.Collections.unmodifiableSet(new java.util.HashSet(set));
        this.n.g = java.util.Collections.unmodifiableSet(new java.util.HashSet(set2));
        this.g = set3;
        int i = 0;
        int i2 = 1;
        this.D = this.m.v() && !this.C && set2.isEmpty() && ((qArr = this.h) == null || qArr.length == 0);
        if (!this.C && this.z && (interfaceC0794jO = this.k.o()) != null) {
            m60.C1144c c1144c = new m60.C1144c(yVar, interfaceC0794jO, y);
            l0(c1144c, set, set2);
            Q(y);
            this.n.u = java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
            this.n.o = c1144c.c();
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(set.size() + set2.size());
        arrayList.addAll(set);
        arrayList.addAll(set2);
        m60.H hX2 = yVar.x2("include");
        m60.H hX22 = yVar.x2("added");
        yVar.m0(hX2);
        int size = set2.size();
        if (set2.isEmpty()) {
            yVar.U2(m60.L.COMMIT_TIME_DESC);
        } else {
            yVar.U2(m60.L.TOPO);
            if (this.x) {
                yVar.V2(m60.L.BOUNDARY, true);
            }
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(set.size());
        java.util.ArrayList<m60.J> arrayList3 = new java.util.ArrayList(size);
        java.util.ArrayList arrayList4 = new java.util.ArrayList(set.size());
        m60.InterfaceC1143b interfaceC1143bA2 = yVar.A2(arrayList, true);
        while (true) {
            try {
                try {
                    next = interfaceC1143bA2.next();
                } catch (H50.C0260v e2) {
                    if (!this.A || !set2.contains(e2.a())) {
                        throw e2;
                    }
                }
                if (next == null) {
                    interfaceC1143bA2.release();
                    if (!arrayList4.isEmpty()) {
                        java.util.ArrayList arrayList5 = new java.util.ArrayList(arrayList4.size());
                        java.util.Iterator it = arrayList4.iterator();
                        while (it.hasNext()) {
                            arrayList5.add(((m60.M) it.next()).f1());
                        }
                        interfaceC1143bA2 = yVar.A2(arrayList5, true);
                        do {
                            try {
                            } finally {
                                interfaceC1143bA2.release();
                            }
                        } while (interfaceC1143bA2.next() != null);
                    }
                    if (yVar instanceof m60.InterfaceC1155n.b) {
                        m60.InterfaceC1155n.b bVar = (m60.InterfaceC1155n.b) yVar;
                        java.util.Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            bVar.v3((m60.J) it2.next());
                        }
                        for (m60.J j : arrayList3) {
                            if (j instanceof m60.F) {
                                bVar.k3(((m60.F) j).z1());
                            }
                        }
                        java.util.Collection<? extends e60.M> collection = this.G;
                        if (collection != null) {
                            java.util.Iterator<? extends e60.M> it3 = collection.iterator();
                            while (it3.hasNext()) {
                                bVar.w3(yVar.B2(it3.next()));
                            }
                        }
                    } else {
                        java.util.Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            yVar.i3((m60.J) it4.next());
                        }
                    }
                    java.util.Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        yVar.k3((m60.J) it5.next());
                    }
                    int iO = this.m.o();
                    java.util.HashSet hashSet = new java.util.HashSet();
                    v60.C1741b c1741b = new v60.C1741b();
                    java.util.HashSet hashSet2 = new java.util.HashSet();
                    while (true) {
                        m60.F fY2 = yVar.y2();
                        if (fY2 == null) {
                            break;
                        }
                        if (!R(fY2)) {
                            if (!fY2.W0(m60.H.d)) {
                                c1741b.add(fY2);
                                if (fY2.u1() == 0) {
                                    hashSet2.add(fY2.e());
                                }
                                i2 = 1;
                                y.update(1);
                            } else if (hashSet.size() <= iO) {
                                hashSet.add(fY2.z1());
                            }
                        }
                        i2 = 1;
                    }
                    this.n.j = java.util.Collections.unmodifiableSet(hashSet2);
                    if (this.C) {
                        java.util.Iterator it6 = c1741b.iterator();
                        while (it6.hasNext()) {
                            j((m60.F) it6.next(), i);
                        }
                    } else {
                        java.util.Iterator it7 = c1741b.iterator();
                        int i3 = i;
                        int i4 = i3;
                        while (it7.hasNext()) {
                            m60.F f2 = (m60.F) it7.next();
                            if (!f2.W0(hX22)) {
                                f2.Q0(hX22);
                                j(f2, i);
                                i3++;
                            }
                            int i5 = i;
                            while (i5 < f2.u1()) {
                                m60.J jT1 = f2.t1(i5);
                                if (!jT1.W0(hX22) && !jT1.W0(m60.H.d) && !R(jT1)) {
                                    jT1.Q0(hX22);
                                    j(jT1, i);
                                    i3++;
                                }
                                i5++;
                                i2 = 1;
                            }
                            if (i4 == 0 && 4096 < i3) {
                                java.util.Iterator<e60.M> it8 = this.f.iterator();
                                while (it8.hasNext()) {
                                    m60.J jF2 = yVar.f2(it8.next());
                                    if ((jF2 instanceof m60.F) && jF2.W0(hX2) && !jF2.W0(m60.H.d) && !jF2.W0(hX22)) {
                                        jF2.Q0(hX22);
                                        j(jF2, i);
                                    }
                                }
                                i4 = i2;
                            }
                        }
                    }
                    if (!this.x || hashSet.isEmpty()) {
                        while (true) {
                            m60.J jL3 = yVar.l3();
                            if (jL3 == null) {
                                break;
                            }
                            if (!jL3.W0(m60.H.d) && !R(jL3)) {
                                if (!P(jL3, yVar)) {
                                    X(jL3, jL3.V0(), yVar.d3(), set);
                                }
                                y.update(i2);
                            }
                        }
                    } else {
                        W50.C0464a c0464a = new W50.C0464a(y, hashSet, this.b, this.c, this.k);
                        while (true) {
                            m60.J jL32 = yVar.l3();
                            if (jL32 == null) {
                                break;
                            }
                            if (!jL32.W0(m60.H.d) && !R(jL32)) {
                                int iD3 = yVar.d3();
                                c0464a.b(jL32.V0(), yVar.c3(), yVar.e3(), iD3);
                                if (!P(jL32, yVar)) {
                                    X(jL32, jL32.V0(), iD3, set);
                                }
                                y.update(i2);
                            }
                        }
                    }
                    java.util.Iterator<W50.d> it9 = this.e.iterator();
                    while (it9.hasNext()) {
                        y.update((int) it9.next().b());
                    }
                    Q(y);
                    this.n.u = java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
                    this.n.o = -1L;
                    return;
                }
                if (set2.contains(next)) {
                    arrayList3.add(next);
                }
                if (set.contains(next)) {
                    next.Q0(hX2);
                    arrayList2.add(next);
                    if (next instanceof m60.M) {
                        arrayList4.add((m60.M) next);
                    }
                    i = 0;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public boolean k1() {
        return this.x;
    }

    public final void l0(m60.C1144c c1144c, java.util.Set<? extends e60.M> set, java.util.Set<? extends e60.M> set2) throws java.io.IOException {
        W50.o oVar;
        e60.Q[] qArr;
        e60.InterfaceC0794j.b bVarA = c1144c.a(set2, null, true);
        e60.InterfaceC0794j.b bVarF = c1144c.a(set, bVarA, false).f((e60.InterfaceC0794j.a) bVarA);
        if (this.y && (oVar = this.l) != null && !this.w && ((qArr = this.h) == null || qArr.length == 0)) {
            this.e.addAll(oVar.b(bVarF));
        }
        for (e60.AbstractC0795k abstractC0795k : bVarF) {
            e60.M mA = abstractC0795k.a();
            if (R(mA)) {
                bVarF.Q(mA);
            } else {
                X(mA, abstractC0795k.b(), 0, set);
            }
        }
        if (this.x) {
            this.d = bVarA;
        }
    }

    public W50.p m0(e60.AbstractC0782b abstractC0782b) {
        W50.p pVar = (W50.p) this.b.i(abstractC0782b);
        if (pVar == null || pVar.p1()) {
            return null;
        }
        return pVar;
    }

    public boolean m1() {
        return this.z;
    }

    public final void o(W50.v.f fVar, e60.Y y, long j) {
        java.lang.String str;
        this.o.b = fVar;
        switch (a()[fVar.ordinal()]) {
            case 1:
                str = P50.a.d().S2;
                break;
            case 2:
                str = P50.a.d().Ha;
                break;
            case 3:
                str = P50.a.d().Ga;
                break;
            case 4:
                str = P50.a.d().z1;
                break;
            case 5:
                str = P50.a.d().Pd;
                break;
            case 6:
                str = P50.a.d().T;
                break;
            default:
                throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().g5, fVar));
        }
        y.b(str, (int) j);
    }

    public int o0() {
        int iQ = this.m.q();
        if (iQ <= 0) {
            for (v60.C1741b<W50.p> c1741b : this.a) {
                iQ = java.lang.Math.max(iQ, U50.AbstractC0417u0.c(c1741b));
            }
        }
        return iQ;
    }

    public final byte[] r(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        return s(this.m, this.k, abstractC0782b);
    }

    public boolean u1() {
        return this.y;
    }

    public final void u2(W50.p pVar) throws java.io.IOException {
        pVar.a1();
        pVar.c1();
        boolean z = this.u;
        this.u = false;
        this.l.a(this, e60.J.b, java.util.Collections.singleton(pVar));
        this.u = z;
    }

    public long v0() throws java.io.IOException {
        long j = this.n.n;
        if (j != 0) {
            return j;
        }
        long size = this.a[1].size() + this.a[2].size() + this.a[3].size() + this.a[4].size();
        java.util.Iterator<W50.d> it = this.e.iterator();
        while (it.hasNext()) {
            size += it.next().b();
        }
        return size;
    }

    public final boolean v2(W50.p pVar) {
        int iU0 = pVar.U0();
        if ((iU0 & 2) != 0) {
            return true;
        }
        return iU0 == 1 ? this.v : iU0 != 4;
    }

    public e60.M w() {
        byte[] bArr = new byte[20];
        java.security.MessageDigest messageDigestF = e60.C0805v.f();
        java.util.Iterator<W50.p> it = R2().iterator();
        while (it.hasNext()) {
            it.next().n(bArr, 0);
            messageDigestF.update(bArr, 0, 20);
        }
        return e60.M.v0(messageDigestF.digest());
    }

    public e60.N<e60.N.b> w0() throws java.io.IOException {
        if (!this.e.isEmpty()) {
            throw new java.io.IOException(P50.a.d().V);
        }
        U50.C0398k0 c0398k0 = this.H;
        if (c0398k0 != null) {
            return c0398k0.y();
        }
        e60.N<e60.N.b> n = new e60.N<>();
        for (v60.C1741b<W50.p> c1741b : this.a) {
            if (c1741b != null) {
                java.util.Iterator<W50.p> it = c1741b.iterator();
                while (it.hasNext()) {
                    n.c(new W50.v.b(it.next()));
                }
            }
        }
        return n;
    }

    public final void x(v60.C1741b<W50.p> c1741b) throws java.io.IOException {
        int iR = this.m.r();
        for (int size = c1741b.size() - 1; size >= 0; size--) {
            W50.p pVarG1 = c1741b.get(size).g1();
            int i = 0;
            while (true) {
                if (pVarG1 != null && i >= pVarG1.f1()) {
                    i++;
                    pVarG1.y1(i);
                    if (i >= iR && pVarG1.n1()) {
                        u2(pVarG1);
                        break;
                    }
                    pVarG1 = pVarG1.g1();
                }
            }
        }
        if (this.m.x()) {
            java.util.Iterator<W50.p> it = c1741b.iterator();
            while (it.hasNext()) {
                it.next().Z0();
            }
        }
    }

    public final void x2(e60.Y y) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, H50.C0257s, java.io.IOException {
        W50.p[] pVarArr = new W50.p[this.a[2].size() + this.a[3].size() + this.c.size()];
        int iA0 = a0(pVarArr, a0(pVarArr, 0, 2), 3);
        if (iA0 == 0) {
            return;
        }
        int i = iA0;
        for (W50.p pVar : this.c) {
            pVar.I1(0);
            pVarArr[i] = pVar;
            i++;
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        o(W50.v.f.GETTING_SIZES, y, i);
        e60.InterfaceC0786d interfaceC0786dW = this.k.w(java.util.Arrays.asList(pVarArr).subList(0, i), false);
        try {
            long jMin = java.lang.Math.min(this.m.c(), Integer.MAX_VALUE);
            while (interfaceC0786dW.next()) {
                try {
                    W50.p pVar2 = (W50.p) interfaceC0786dW.getCurrent();
                    if (pVar2 == null) {
                        pVar2 = (W50.p) this.b.i(interfaceC0786dW.a());
                    }
                    long size = interfaceC0786dW.getSize();
                    if (16 >= size || size >= jMin) {
                        pVar2.C1();
                    } else {
                        pVar2.I1((int) size);
                    }
                    y.update(1);
                } catch (H50.C0260v e2) {
                    y.update(1);
                    if (!this.A) {
                        throw e2;
                    }
                    W50.p pVar3 = (W50.p) interfaceC0786dW.getCurrent();
                    if (pVar3 == null || !pVar3.p1()) {
                        W50.p pVar4 = (W50.p) this.b.i(e2.a());
                        if (pVar4 == null) {
                            throw e2;
                        }
                        if (!pVar4.p1()) {
                            throw e2;
                        }
                        pVar4.C1();
                    } else {
                        pVar3.C1();
                    }
                }
            }
            interfaceC0786dW.release();
            Q(y);
            this.n.w = java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
            java.util.Arrays.sort(pVarArr, 0, i, new java.util.Comparator() { // from class: W50.s
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return W50.v.B1((W50.p) obj, (W50.p) obj2);
                }
            });
            int i2 = i;
            while (i2 > 0) {
                int i3 = i2 - 1;
                if (!pVarArr[i3].o1()) {
                    break;
                }
                if (!pVarArr[i3].p1()) {
                    iA0--;
                }
                i2--;
            }
            if (i2 == 0) {
                return;
            }
            long jCurrentTimeMillis2 = java.lang.System.currentTimeMillis();
            y2(y, pVarArr, i2);
            p60.b.a aVar = this.n;
            aVar.l = iA0;
            aVar.x = java.lang.System.currentTimeMillis() - jCurrentTimeMillis2;
            for (int i4 = 0; i4 < i2; i4++) {
                if (!pVarArr[i4].p1() && pVarArr[i4].n1()) {
                    this.n.m++;
                }
            }
        } catch (java.lang.Throwable th) {
            interfaceC0786dW.release();
            throw th;
        }
    }

    public final void y2(e60.Y y, W50.p[] pVarArr, int i) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, H50.C0257s, java.io.IOException {
        int iU = this.m.u();
        if (iU == 0) {
            iU = java.lang.Runtime.getRuntime().availableProcessors();
        }
        if (iU <= 1 || i <= this.m.o()) {
            Q2(y, pVarArr, i);
        } else {
            F1(y, pVarArr, i, iU);
        }
    }

    public final java.util.zip.Deflater z() {
        if (this.j == null) {
            this.j = new java.util.zip.Deflater(this.m.j());
        }
        return this.j;
    }

    public final void z2(e60.Y y) throws java.io.IOException {
        long size = this.a[1].size() + this.a[2].size() + this.a[3].size() + this.a[4].size();
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        o(W50.v.f.FINDING_SOURCES, y, size);
        if (size <= 4096) {
            v60.C1741b c1741b = new v60.C1741b((int) size);
            c1741b.c(this.a[4]);
            c1741b.c(this.a[1]);
            c1741b.c(this.a[2]);
            c1741b.c(this.a[3]);
            A2(y, c1741b);
            if (this.B) {
                k2(this.a[1]);
                k2(this.a[2]);
                k2(this.a[3]);
                k2(this.a[4]);
            }
        } else {
            A2(y, this.a[4]);
            A2(y, this.a[1]);
            A2(y, this.a[2]);
            A2(y, this.a[3]);
        }
        Q(y);
        this.n.v = java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
        if (this.m.A() && this.m.k()) {
            x(this.a[2]);
            x(this.a[3]);
        }
    }

    public v(e60.V v) {
        this(new p60.C1432a(), v);
    }

    public v(e60.n0 n0Var, e60.V v) {
        this(new p60.C1432a(n0Var), v);
    }

    public v(p60.C1432a c1432a, e60.V v) {
        this(c1432a, v, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(p60.C1432a c1432a, e60.V v, @A50.b p60.b.a aVar) {
        v60.C1741b<W50.p>[] c1741bArr = new v60.C1741b[5];
        this.a = c1741bArr;
        c1741bArr[1] = new v60.C1741b<>();
        this.a[2] = new v60.C1741b<>();
        this.a[3] = new v60.C1741b<>();
        this.a[4] = new v60.C1741b<>();
        this.b = new e60.N<>();
        this.c = new v60.C1741b();
        this.e = new java.util.ArrayList(2);
        java.util.Set<e60.M> set = N;
        this.f = set;
        this.g = set;
        this.A = true;
        this.K = org.eclipse.jgit.transport.I.d;
        this.m = c1432a;
        this.k = v;
        if (v instanceof W50.o) {
            this.l = (W50.o) v;
        } else {
            this.l = null;
        }
        this.t = c1432a.w();
        this.u = c1432a.A();
        this.w = true;
        this.n = aVar == null ? new p60.b.a() : aVar;
        this.o = new W50.v.d();
        java.lang.ref.WeakReference<W50.v> weakReference = new java.lang.ref.WeakReference<>(this);
        this.p = weakReference;
        O.put(weakReference, java.lang.Boolean.TRUE);
    }
}
