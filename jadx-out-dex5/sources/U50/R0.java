package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class R0 {
    public static final java.util.Random q = new java.util.Random();
    public static volatile U50.R0 r;
    public static volatile int s;
    public final U50.R0.a a;
    public final int b;
    public final java.util.concurrent.atomic.AtomicLong c;
    public final java.util.concurrent.atomic.AtomicReferenceArray<U50.R0.b> d;
    public final U50.R0.c[] e;
    public final java.util.concurrent.locks.ReentrantLock f;
    public final int g;
    public final int h;
    public final long i;
    public final boolean j;
    public final int k;
    public final int l;
    public final U50.R0.g m;
    public final U50.R0.h n;
    public final java.util.concurrent.atomic.AtomicBoolean o = new java.util.concurrent.atomic.AtomicBoolean();
    public boolean p;

    public interface a {
        boolean a(U50.R0.d<U50.AbstractC0387f> dVar);

        void b();
    }

    public static class b {
        public final U50.R0.b a;
        public final U50.R0.d<U50.AbstractC0387f> b;
        public volatile boolean c;

        public b(U50.R0.b bVar, U50.R0.d<U50.AbstractC0387f> dVar) {
            this.a = bVar;
            this.b = dVar;
        }

        public final void a() {
            this.c = true;
            this.b.e();
        }
    }

    public static final class c {
        public c() {
        }

        public /* synthetic */ c(U50.R0.c cVar) {
            this();
        }
    }

    public interface d<T> {
        long a();

        U50.C0408p0 b();

        boolean c();

        void d(long j);

        boolean e();

        T get();

        long getPosition();

        int getSize();
    }

    public static class e extends java.lang.ref.ReferenceQueue<U50.AbstractC0387f> implements U50.R0.a {
        public final U50.R0 a;

        public e(U50.R0 r0) {
            this.a = r0;
        }

        @Override // U50.R0.a
        public boolean a(U50.R0.d<U50.AbstractC0387f> dVar) {
            return false;
        }

        @Override // U50.R0.a
        public void b() {
            while (true) {
                U50.R0.f fVar = (U50.R0.f) poll();
                if (fVar == null) {
                    return;
                }
                this.a.g(fVar);
                int iD = this.a.D(fVar.b(), fVar.getPosition());
                U50.R0.b bVar = (U50.R0.b) this.a.d.get(iD);
                U50.R0.b bVar2 = bVar;
                while (true) {
                    if (bVar2 != null) {
                        if (bVar2.b == fVar) {
                            bVar2.c = true;
                            com.google.common.util.concurrent.F.a(this.a.d, iD, bVar, U50.R0.f(bVar));
                            break;
                        }
                        bVar2 = bVar2.a;
                    }
                }
            }
        }
    }

    public static class f extends java.lang.ref.SoftReference<U50.AbstractC0387f> implements U50.R0.d<U50.AbstractC0387f> {
        public final U50.C0408p0 a;
        public final long b;
        public final int c;
        public long d;

        public f(U50.C0408p0 c0408p0, long j, U50.AbstractC0387f abstractC0387f, U50.R0.e eVar) {
            super(abstractC0387f, eVar);
            this.a = c0408p0;
            this.b = j;
            this.c = abstractC0387f.f();
        }

        @Override // U50.R0.d
        public long a() {
            return this.d;
        }

        @Override // U50.R0.d
        public U50.C0408p0 b() {
            return this.a;
        }

        @Override // U50.R0.d
        public boolean c() {
            return false;
        }

        @Override // U50.R0.d
        public void d(long j) {
            this.d = j;
        }

        @Override // U50.R0.d
        public boolean e() {
            return enqueue();
        }

        @Override // U50.R0.d
        public long getPosition() {
            return this.b;
        }

        @Override // U50.R0.d
        public int getSize() {
            return this.c;
        }
    }

    public interface g {
        @A50.a
        o60.d b();

        void h(int i);

        void i(U50.C0408p0 c0408p0, int i);

        void o(int i);

        void recordHits(int i);

        void recordLoadSuccess(long j);

        void recordMisses(int i);

        void u(long j);
    }

    public static class h implements U50.R0.g, o60.d {
        public final java.util.concurrent.atomic.LongAdder a = new java.util.concurrent.atomic.LongAdder();
        public final java.util.concurrent.atomic.LongAdder b = new java.util.concurrent.atomic.LongAdder();
        public final java.util.concurrent.atomic.LongAdder c = new java.util.concurrent.atomic.LongAdder();
        public final java.util.concurrent.atomic.LongAdder d = new java.util.concurrent.atomic.LongAdder();
        public final java.util.concurrent.atomic.LongAdder e = new java.util.concurrent.atomic.LongAdder();
        public final java.util.concurrent.atomic.LongAdder f = new java.util.concurrent.atomic.LongAdder();
        public final java.util.concurrent.atomic.LongAdder g = new java.util.concurrent.atomic.LongAdder();
        public final java.util.concurrent.atomic.LongAdder h = new java.util.concurrent.atomic.LongAdder();
        public final java.util.Map<java.lang.String, java.util.concurrent.atomic.LongAdder> i = new java.util.concurrent.ConcurrentHashMap();

        public static /* synthetic */ java.util.concurrent.atomic.LongAdder C(java.lang.String str) {
            return new java.util.concurrent.atomic.LongAdder();
        }

        public static /* synthetic */ java.util.concurrent.atomic.LongAdder D(java.lang.String str, java.util.concurrent.atomic.LongAdder longAdder) {
            if (longAdder.longValue() == 0) {
                return null;
            }
            return longAdder;
        }

        public static /* synthetic */ java.lang.Long E(java.util.Map.Entry entry) {
            return java.lang.Long.valueOf(((java.util.concurrent.atomic.LongAdder) entry.getValue()).sum());
        }

        public static /* synthetic */ java.lang.Long F(java.lang.Long l, java.lang.Long l2) {
            return l2;
        }

        public static java.lang.String G(U50.C0408p0 c0408p0) {
            return c0408p0.H().getParentFile().getParentFile().getParent();
        }

        @Override // U50.R0.g
        public o60.d b() {
            return this;
        }

        @Override // o60.d
        public long c() {
            return this.d.sum();
        }

        @Override // o60.d
        public java.util.Map<java.lang.String, java.lang.Long> d() {
            return java.util.Collections.unmodifiableMap((java.util.Map) this.i.entrySet().stream().collect(java.util.stream.Collectors.toMap(new java.util.function.Function() { // from class: U50.U0
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return (java.lang.String) ((java.util.Map.Entry) obj).getKey();
                }
            }, new java.util.function.Function() { // from class: U50.V0
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return U50.R0.h.E((java.util.Map.Entry) obj);
                }
            }, new java.util.function.BinaryOperator() { // from class: U50.W0
                @Override // java.util.function.BiFunction
                public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                    return U50.R0.h.F((java.lang.Long) obj, (java.lang.Long) obj2);
                }
            })));
        }

        @Override // o60.d
        public long f() {
            return this.b.sum();
        }

        @Override // o60.d
        public long g() {
            return this.h.sum();
        }

        @Override // U50.R0.g
        public void h(int i) {
            this.g.add(i);
        }

        @Override // U50.R0.g
        public void i(U50.C0408p0 c0408p0, int i) {
            long j = i;
            this.h.add(j);
            java.lang.String strG = G(c0408p0);
            this.i.computeIfAbsent(strG, new java.util.function.Function() { // from class: U50.S0
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return U50.R0.h.C((java.lang.String) obj);
                }
            }).add(j);
            if (i < 0) {
                this.i.computeIfPresent(strG, new java.util.function.BiFunction() { // from class: U50.T0
                    @Override // java.util.function.BiFunction
                    public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                        return U50.R0.h.D((java.lang.String) obj, (java.util.concurrent.atomic.LongAdder) obj2);
                    }
                });
            }
        }

        @Override // o60.d
        public long k() {
            return this.f.sum();
        }

        @Override // o60.d
        public long l() {
            return this.a.sum();
        }

        @Override // o60.d
        public long m() {
            return this.g.sum();
        }

        @Override // U50.R0.g
        public void o(int i) {
            this.f.add(i);
        }

        @Override // U50.R0.g
        public void recordHits(int i) {
            this.a.add(i);
        }

        @Override // U50.R0.g
        public void recordLoadSuccess(long j) {
            this.c.increment();
            this.e.add(j);
        }

        @Override // U50.R0.g
        public void recordMisses(int i) {
            this.b.add(i);
        }

        @Override // o60.d
        public long s() {
            return this.e.sum();
        }

        @Override // U50.R0.g
        public void u(long j) {
            this.d.increment();
            this.e.add(j);
        }

        @Override // o60.d
        public void v() {
            this.a.reset();
            this.b.reset();
            this.c.reset();
            this.d.reset();
            this.e.reset();
            this.f.reset();
        }

        @Override // o60.d
        public long w() {
            return this.c.sum();
        }
    }

    public static class i implements U50.R0.a {
        public final U50.R0 a;
        public final java.util.concurrent.ConcurrentLinkedQueue<U50.R0.d<U50.AbstractC0387f>> b = new java.util.concurrent.ConcurrentLinkedQueue<>();

        public i(U50.R0 r0) {
            this.a = r0;
        }

        @Override // U50.R0.a
        public boolean a(U50.R0.d<U50.AbstractC0387f> dVar) {
            if (this.b.contains(dVar)) {
                return false;
            }
            return this.b.add(dVar);
        }

        @Override // U50.R0.a
        public void b() {
            while (true) {
                U50.R0.d<U50.AbstractC0387f> dVarPoll = this.b.poll();
                if (dVarPoll == null) {
                    return;
                }
                this.a.g(dVarPoll);
                int iD = this.a.D(dVarPoll.b(), dVarPoll.getPosition());
                U50.R0.b bVar = (U50.R0.b) this.a.d.get(iD);
                U50.R0.b bVar2 = bVar;
                while (true) {
                    if (bVar2 != null) {
                        if (bVar2.b == dVarPoll) {
                            bVar2.c = true;
                            com.google.common.util.concurrent.F.a(this.a.d, iD, bVar, U50.R0.f(bVar));
                            break;
                        }
                        bVar2 = bVar2.a;
                    }
                }
            }
        }
    }

    public static class j implements U50.R0.d<U50.AbstractC0387f> {
        public U50.AbstractC0387f a;
        public final U50.C0408p0 b;
        public final long c;
        public final int d;
        public long e;
        public U50.R0.a f;

        public j(U50.C0408p0 c0408p0, long j, U50.AbstractC0387f abstractC0387f, U50.R0.a aVar) {
            this.b = c0408p0;
            this.c = j;
            this.a = abstractC0387f;
            this.d = abstractC0387f.f();
            this.f = aVar;
        }

        @Override // U50.R0.d
        public long a() {
            return this.e;
        }

        @Override // U50.R0.d
        public U50.C0408p0 b() {
            return this.b;
        }

        @Override // U50.R0.d
        public boolean c() {
            return true;
        }

        @Override // U50.R0.d
        public void d(long j) {
            this.e = j;
        }

        @Override // U50.R0.d
        public boolean e() {
            if (this.a == null) {
                return false;
            }
            this.a = null;
            return this.f.a(this);
        }

        @Override // U50.R0.d
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public U50.AbstractC0387f get() {
            return this.a;
        }

        @Override // U50.R0.d
        public long getPosition() {
            return this.c;
        }

        @Override // U50.R0.d
        public int getSize() {
            return this.d;
        }
    }

    static {
        y(new o60.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048 A[PHI: r3
  0x0048: PHI (r3v8 int) = (r3v5 int), (r3v6 int) binds: [B:9:0x0046, B:12:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public R0(o60.c cVar) {
        int iE = E(cVar);
        this.b = iE;
        int iV = v(cVar);
        if (iE < 1) {
            throw new java.lang.IllegalArgumentException(P50.a.d().vc);
        }
        if (iV < 1) {
            throw new java.lang.IllegalArgumentException(P50.a.d().S6);
        }
        this.c = new java.util.concurrent.atomic.AtomicLong(1L);
        this.d = new java.util.concurrent.atomic.AtomicReferenceArray<>(iE);
        this.e = new U50.R0.c[iV];
        int i2 = 0;
        while (true) {
            U50.R0.c[] cVarArr = this.e;
            if (i2 >= cVarArr.length) {
                break;
            }
            cVarArr[i2] = new U50.R0.c(null);
            i2++;
        }
        this.f = new java.util.concurrent.locks.ReentrantLock();
        int i3 = this.b;
        int i4 = (int) (i3 * 0.1d);
        int i5 = 64;
        if (64 < i4) {
            i4 = i5;
        } else {
            i5 = 4;
            if (i4 < 4) {
            }
        }
        this.g = i3 >= i4 ? i4 : i3;
        int iE2 = cVar.e();
        this.h = iE2;
        long jD = cVar.d();
        this.i = jD;
        this.j = cVar.i();
        int iE3 = e(cVar.f());
        this.k = iE3;
        int i6 = 1 << iE3;
        this.l = i6;
        boolean zJ = cVar.j();
        this.p = zJ;
        this.a = zJ ? new U50.R0.i(this) : new U50.R0.e(this);
        U50.R0.h hVar = new U50.R0.h();
        this.n = hVar;
        this.m = hVar;
        this.o.set(cVar.c());
        if (iE2 < 1) {
            throw new java.lang.IllegalArgumentException(P50.a.d().v8);
        }
        if (jD < i6) {
            throw new java.lang.IllegalArgumentException(P50.a.d().Jd);
        }
    }

    public static int E(o60.c cVar) {
        int iF = cVar.f();
        long jD = cVar.d();
        if (iF <= 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().D6);
        }
        long j2 = iF;
        if (jD >= j2) {
            return (int) java.lang.Math.min(((jD / j2) * 5) / 2, 2000000000L);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().Jd);
    }

    public static final int e(int i2) {
        if (i2 < 4096) {
            throw new java.lang.IllegalArgumentException(P50.a.d().D6);
        }
        if (java.lang.Integer.bitCount(i2) == 1) {
            return java.lang.Integer.numberOfTrailingZeros(i2);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().Kd);
    }

    public static U50.R0.b f(U50.R0.b bVar) {
        while (bVar != null && bVar.c) {
            bVar.b.e();
            bVar = bVar.a;
        }
        if (bVar == null) {
            return null;
        }
        U50.R0.b bVarF = f(bVar.a);
        return bVarF == bVar.a ? bVar : new U50.R0.b(bVarF, bVar.b);
    }

    public static final U50.AbstractC0387f l(U50.C0408p0 c0408p0, long j2) throws java.io.IOException {
        U50.R0 r0 = r;
        U50.AbstractC0387f abstractC0387fN = r0.n(c0408p0, r0.F(j2));
        if (r0 != r.w()) {
            r0.z();
        }
        return abstractC0387fN;
    }

    public static U50.R0 m() {
        return r.w();
    }

    public static int p() {
        return s;
    }

    public static int v(o60.c cVar) {
        return java.lang.Math.max(cVar.e(), 32);
    }

    public static final void x(U50.C0408p0 c0408p0) {
        r.A(c0408p0);
    }

    @java.lang.Deprecated
    public static void y(o60.c cVar) {
        U50.R0 r0 = new U50.R0(cVar);
        U50.R0 r02 = r;
        if (r02 != null) {
            r02.z();
        }
        r = r0;
        s = cVar.g();
        U50.C0393i.e(cVar);
    }

    public final void A(U50.C0408p0 c0408p0) {
        for (int i2 = 0; i2 < this.b; i2++) {
            U50.R0.b bVar = this.d.get(i2);
            boolean z = false;
            for (U50.R0.b bVar2 = bVar; bVar2 != null; bVar2 = bVar2.a) {
                if (bVar2.b.b() == c0408p0) {
                    bVar2.a();
                } else {
                    if (bVar2.c) {
                    }
                }
                z = true;
            }
            if (z) {
                com.google.common.util.concurrent.F.a(this.d, i2, bVar, f(bVar));
            }
        }
        k();
    }

    public void B() {
        this.n.v();
    }

    public final U50.AbstractC0387f C(U50.R0.b bVar, U50.C0408p0 c0408p0, long j2) {
        while (bVar != null) {
            U50.R0.d<U50.AbstractC0387f> dVar = bVar.b;
            if (dVar.b() == c0408p0 && dVar.getPosition() == j2) {
                U50.AbstractC0387f abstractC0387f = dVar.get();
                if (abstractC0387f != null) {
                    r(dVar);
                    return abstractC0387f;
                }
                bVar.a();
                return null;
            }
            bVar = bVar.a;
        }
        return null;
    }

    public final int D(U50.C0408p0 c0408p0, long j2) {
        return (q(c0408p0.e, j2) >>> 1) % this.b;
    }

    public final long F(long j2) {
        int i2 = this.k;
        return (j2 >>> i2) << i2;
    }

    public final void g(U50.R0.d<U50.AbstractC0387f> dVar) {
        this.m.i(dVar.b(), -dVar.getSize());
        this.m.o(1);
        h(dVar.b());
    }

    public final void h(U50.C0408p0 c0408p0) {
        if (c0408p0.q()) {
            this.m.h(-1);
        }
    }

    public final U50.R0.d<U50.AbstractC0387f> i(U50.C0408p0 c0408p0, long j2, U50.AbstractC0387f abstractC0387f) {
        U50.R0.d<U50.AbstractC0387f> jVar = this.p ? new U50.R0.j(c0408p0, j2, abstractC0387f, this.a) : new U50.R0.f(c0408p0, j2, abstractC0387f, (U50.R0.e) this.a);
        this.m.i(jVar.b(), jVar.getSize());
        return jVar;
    }

    public final void j() {
        while (s()) {
            int iNextInt = q.nextInt(this.b);
            int i2 = this.g - 1;
            U50.R0.b bVar = null;
            int i3 = 0;
            while (i2 >= 0) {
                if (this.b <= iNextInt) {
                    iNextInt = 0;
                }
                for (U50.R0.b bVar2 = this.d.get(iNextInt); bVar2 != null; bVar2 = bVar2.a) {
                    if (!bVar2.c && (bVar == null || bVar2.b.a() < bVar.b.a())) {
                        i3 = iNextInt;
                        bVar = bVar2;
                    }
                }
                i2--;
                iNextInt++;
            }
            if (bVar != null) {
                bVar.a();
                k();
                U50.R0.b bVar3 = this.d.get(i3);
                com.google.common.util.concurrent.F.a(this.d, i3, bVar3, f(bVar3));
            }
        }
    }

    public final void k() {
        this.a.b();
    }

    public final U50.AbstractC0387f n(U50.C0408p0 c0408p0, long j2) throws java.io.IOException {
        U50.AbstractC0387f abstractC0387fC;
        int iD = D(c0408p0, j2);
        U50.R0.b bVar = this.d.get(iD);
        U50.AbstractC0387f abstractC0387fC2 = C(bVar, c0408p0, j2);
        if (abstractC0387fC2 != null) {
            this.m.recordHits(1);
            return abstractC0387fC2;
        }
        synchronized (u(c0408p0, j2)) {
            try {
                U50.R0.b bVar2 = this.d.get(iD);
                if (bVar2 != bVar && (abstractC0387fC = C(bVar2, c0408p0, j2)) != null) {
                    this.m.recordHits(1);
                    return abstractC0387fC;
                }
                U50.AbstractC0387f abstractC0387fT = t(c0408p0, j2);
                U50.R0.d<U50.AbstractC0387f> dVarI = i(c0408p0, j2, abstractC0387fT);
                r(dVarI);
                while (!com.google.common.util.concurrent.F.a(this.d, iD, bVar2, new U50.R0.b(f(bVar2), dVarI))) {
                    bVar2 = this.d.get(iD);
                }
                if (this.f.tryLock()) {
                    try {
                        k();
                        j();
                    } finally {
                        this.f.unlock();
                    }
                }
                return abstractC0387fT;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public o60.d o() {
        return this.m.b();
    }

    public final int q(int i2, long j2) {
        return i2 + ((int) (j2 >>> this.k));
    }

    public final void r(U50.R0.d dVar) {
        long j2 = this.c.get();
        this.c.compareAndSet(j2, 1 + j2);
        dVar.d(j2);
    }

    public final boolean s() {
        return ((long) this.h) < this.n.m() || this.i < this.n.g();
    }

    public final U50.AbstractC0387f t(U50.C0408p0 c0408p0, long j2) throws java.io.IOException {
        long jNanoTime = java.lang.System.nanoTime();
        if (c0408p0.g()) {
            this.m.h(1);
        }
        try {
            try {
                if (this.j) {
                    return c0408p0.T(j2, this.l);
                }
                U50.C0383d c0383dW = c0408p0.W(j2, this.l);
                this.m.recordLoadSuccess(java.lang.System.nanoTime() - jNanoTime);
                return c0383dW;
            } finally {
                this.m.recordMisses(1);
            }
        } catch (java.io.IOException | java.lang.Error | java.lang.RuntimeException e2) {
            h(c0408p0);
            this.m.u(java.lang.System.nanoTime() - jNanoTime);
            throw e2;
        }
    }

    public final U50.R0.c u(U50.C0408p0 c0408p0, long j2) {
        return this.e[(q(c0408p0.e, j2) >>> 1) % this.e.length];
    }

    public final U50.R0 w() {
        if (this.o.getAndSet(false)) {
            v60.G.b(this.n, "block_cache");
        }
        return this;
    }

    public final void z() {
        U50.R0.b bVar;
        for (int i2 = 0; i2 < this.b; i2++) {
            do {
                bVar = this.d.get(i2);
                for (U50.R0.b bVar2 = bVar; bVar2 != null; bVar2 = bVar2.a) {
                    bVar2.a();
                }
            } while (!com.google.common.util.concurrent.F.a(this.d, i2, bVar, (java.lang.Object) null));
        }
        k();
    }
}
