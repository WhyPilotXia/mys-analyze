package T50;

/* renamed from: T50.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0338f {
    public static volatile T50.C0338f p;
    public final int a;
    public final java.util.concurrent.atomic.AtomicReferenceArray<T50.C0338f.a> b;
    public final java.util.concurrent.locks.ReentrantLock[] c;
    public final java.util.concurrent.locks.ReentrantLock[] d;
    public final long e;
    public final long f;
    public final int g;
    public final int h;
    public final java.util.concurrent.atomic.AtomicReference<java.util.concurrent.atomic.AtomicLong[]> i;
    public final java.util.concurrent.atomic.AtomicReference<java.util.concurrent.atomic.AtomicLong[]> j;
    public final java.util.concurrent.atomic.AtomicReference<java.util.concurrent.atomic.AtomicLong[]> k;
    public final java.util.concurrent.atomic.AtomicReference<java.util.concurrent.atomic.AtomicLong[]> l;
    public final java.util.concurrent.locks.ReentrantLock m;
    public final java.util.function.Consumer<java.lang.Long> n;
    public T50.C0338f.c o;

    /* renamed from: T50.f$a */
    public static final class a {
        public final T50.C0338f.a a;
        public final T50.C0338f.c b;

        public a(T50.C0338f.a aVar, T50.C0338f.c cVar) {
            this.a = aVar;
            this.b = cVar;
        }
    }

    @java.lang.FunctionalInterface
    /* renamed from: T50.f$b */
    public interface b {
        T50.g0 get() throws java.io.IOException;
    }

    /* renamed from: T50.f$c */
    public static final class c<T> {
        public final T50.b0 a;
        public final long b;
        public final long c;
        public volatile T d;
        public T50.C0338f.c e;
        public volatile boolean f;

        public c(T50.b0 b0Var, long j, long j2, T t) {
            this.a = b0Var;
            this.b = j;
            this.c = j2;
            this.d = t;
        }

        public T a() {
            T t = this.d;
            if (t != null) {
                this.f = true;
            }
            return t;
        }

        public boolean b() {
            return this.d != null;
        }
    }

    @java.lang.FunctionalInterface
    /* renamed from: T50.f$d */
    public interface d<T> {
        T50.C0338f.c<T> load() throws java.io.IOException;
    }

    static {
        A(new T50.C0339g());
    }

    public C0338f(T50.C0339g c0339g) {
        int iG = G(c0339g);
        this.a = iG;
        if (iG < 1) {
            throw new java.lang.IllegalArgumentException(P50.a.d().vc);
        }
        this.b = new java.util.concurrent.atomic.AtomicReferenceArray<>(iG);
        this.c = new java.util.concurrent.locks.ReentrantLock[c0339g.d()];
        int i = 0;
        int i2 = 0;
        while (true) {
            java.util.concurrent.locks.ReentrantLock[] reentrantLockArr = this.c;
            if (i2 >= reentrantLockArr.length) {
                break;
            }
            reentrantLockArr[i2] = new java.util.concurrent.locks.ReentrantLock(true);
            i2++;
        }
        this.d = new java.util.concurrent.locks.ReentrantLock[c0339g.d()];
        while (true) {
            java.util.concurrent.locks.ReentrantLock[] reentrantLockArr2 = this.d;
            if (i >= reentrantLockArr2.length) {
                long jB = c0339g.b();
                this.e = jB;
                this.f = (long) (jB * c0339g.f());
                int iC = c0339g.c();
                this.g = iC;
                this.h = java.lang.Integer.numberOfTrailingZeros(iC);
                this.m = new java.util.concurrent.locks.ReentrantLock(true);
                T50.C0338f.c cVar = new T50.C0338f.c(T50.b0.a(new T50.a0(""), "", null), -1L, 0L, null);
                this.o = cVar;
                cVar.e = cVar;
                this.i = new java.util.concurrent.atomic.AtomicReference<>(w());
                this.j = new java.util.concurrent.atomic.AtomicReference<>(w());
                this.k = new java.util.concurrent.atomic.AtomicReference<>(w());
                this.l = new java.util.concurrent.atomic.AtomicReference<>(w());
                this.n = c0339g.e();
                return;
            }
            reentrantLockArr2[i] = new java.util.concurrent.locks.ReentrantLock(true);
            i++;
        }
    }

    public static void A(T50.C0339g c0339g) {
        p = new T50.C0338f(c0339g);
    }

    public static int G(T50.C0339g c0339g) {
        int iC = c0339g.c();
        long jB = c0339g.b();
        if (iC <= 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().D6);
        }
        long j = iC;
        if (jB >= j) {
            return (int) java.lang.Math.min(((jB / j) * 5) / 2, 2147483647L);
        }
        throw new java.lang.IllegalArgumentException(P50.a.d().Jd);
    }

    public static T50.C0338f.a b(T50.C0338f.a aVar) {
        while (aVar != null && aVar.b.e == null) {
            aVar = aVar.a;
        }
        if (aVar == null) {
            return null;
        }
        T50.C0338f.a aVarB = b(aVar.a);
        return aVarB == aVar.a ? aVar : new T50.C0338f.a(aVarB, aVar.b);
    }

    public static T50.C0338f l() {
        return p;
    }

    public static java.util.concurrent.atomic.AtomicLong p(java.util.concurrent.atomic.AtomicReference<java.util.concurrent.atomic.AtomicLong[]> atomicReference, T50.b0 b0Var) {
        java.util.concurrent.atomic.AtomicLong[] atomicLongArr;
        java.util.concurrent.atomic.AtomicLong[] atomicLongArr2;
        int i = b0Var.b;
        do {
            atomicLongArr = atomicReference.get();
            if (i < atomicLongArr.length) {
                return atomicLongArr[i];
            }
            int iMax = java.lang.Math.max(i + 1, W50.q.e().length);
            atomicLongArr2 = new java.util.concurrent.atomic.AtomicLong[iMax];
            java.lang.System.arraycopy(atomicLongArr, 0, atomicLongArr2, 0, atomicLongArr.length);
            for (int length = atomicLongArr.length; length < iMax; length++) {
                atomicLongArr2[length] = new java.util.concurrent.atomic.AtomicLong();
            }
        } while (!B.s0.a(atomicReference, atomicLongArr, atomicLongArr2));
        return atomicLongArr2[i];
    }

    public static long[] q(java.util.concurrent.atomic.AtomicReference<java.util.concurrent.atomic.AtomicLong[]> atomicReference) {
        java.util.concurrent.atomic.AtomicLong[] atomicLongArr = atomicReference.get();
        long[] jArr = new long[atomicLongArr.length];
        for (int i = 0; i < atomicLongArr.length; i++) {
            jArr[i] = atomicLongArr[i].get();
        }
        return jArr;
    }

    public static java.util.concurrent.atomic.AtomicLong[] w() {
        int length = W50.q.e().length;
        java.util.concurrent.atomic.AtomicLong[] atomicLongArr = new java.util.concurrent.atomic.AtomicLong[length];
        for (int i = 0; i < length; i++) {
            atomicLongArr[i] = new java.util.concurrent.atomic.AtomicLong();
        }
        return atomicLongArr;
    }

    public final void B(long j, T50.b0 b0Var) {
        this.m.lock();
        try {
            long jSum = java.util.stream.LongStream.of(g()).sum() + j;
            if (this.e < jSum) {
                T50.C0338f.c cVar = this.o;
                T50.C0338f.c cVar2 = cVar.e;
                do {
                    if (cVar2.f) {
                        cVar2.f = false;
                        T50.C0338f.c cVar3 = cVar2;
                        cVar2 = cVar2.e;
                        cVar = cVar3;
                    } else {
                        if (cVar == cVar2) {
                            break;
                        }
                        T50.C0338f.c cVar4 = cVar2.e;
                        cVar.e = cVar4;
                        cVar2.e = null;
                        cVar2.d = null;
                        jSum -= cVar2.c;
                        p(this.l, cVar2.a).addAndGet(-cVar2.c);
                        p(this.k, cVar2.a).incrementAndGet();
                        cVar2 = cVar4;
                    }
                } while (this.e < jSum);
                this.o = cVar;
            }
            p(this.l, b0Var).addAndGet(j);
            this.m.unlock();
        } catch (java.lang.Throwable th) {
            this.m.unlock();
            throw th;
        }
    }

    public final <T> T C(T50.C0338f.a aVar, T50.b0 b0Var, long j) {
        T50.C0338f.c<T> cVarD = D(aVar, b0Var, j);
        if (cVarD != null) {
            return cVarD.a();
        }
        return null;
    }

    public final <T> T50.C0338f.c<T> D(T50.C0338f.a aVar, T50.b0 b0Var, long j) {
        while (aVar != null) {
            T50.C0338f.c<T> cVar = aVar.b;
            if (cVar.b == j && cVar.a.equals(b0Var)) {
                if (cVar.a() != null) {
                    return cVar;
                }
                return null;
            }
            aVar = aVar.a;
        }
        return null;
    }

    public boolean E(long j) {
        return j <= this.f;
    }

    public final int F(T50.b0 b0Var, long j) {
        return (t(b0Var.a, j) >>> 1) % this.a;
    }

    public final void a(T50.C0338f.c cVar, long j) {
        this.m.lock();
        if (j != 0) {
            try {
                p(this.l, cVar.a).addAndGet(-j);
            } catch (java.lang.Throwable th) {
                this.m.unlock();
                throw th;
            }
        }
        T50.C0338f.c cVar2 = this.o;
        cVar.e = cVar2.e;
        cVar2.e = cVar;
        this.o = cVar;
        this.m.unlock();
    }

    public boolean c(T50.b0 b0Var, long j) {
        return C(this.b.get(F(b0Var, j)), b0Var, j) != null;
    }

    public final void d(long j, T50.b0 b0Var) {
        this.m.lock();
        try {
            p(this.l, b0Var).addAndGet(-j);
        } finally {
            this.m.unlock();
        }
    }

    public <T> T e(T50.b0 b0Var, long j) {
        T t = (T) C(this.b.get(F(b0Var, j)), b0Var, j);
        if (t == null) {
            p(this.j, b0Var).incrementAndGet();
        } else {
            p(this.i, b0Var).incrementAndGet();
        }
        return t;
    }

    public int f() {
        return this.g;
    }

    public long[] g() {
        return q(this.l);
    }

    public long[] h() {
        return q(this.k);
    }

    public long i() {
        return (java.util.stream.LongStream.of(g()).sum() * 100) / this.e;
    }

    public long[] j() {
        return q(this.i);
    }

    public long[] k() {
        java.util.concurrent.atomic.AtomicLong[] atomicLongArr = this.i.get();
        java.util.concurrent.atomic.AtomicLong[] atomicLongArr2 = this.j.get();
        int iMax = java.lang.Math.max(atomicLongArr.length, atomicLongArr2.length);
        long[] jArr = new long[iMax];
        for (int i = 0; i < iMax; i++) {
            if (i >= atomicLongArr.length) {
                jArr[i] = 0;
            } else if (i >= atomicLongArr2.length) {
                jArr[i] = 100;
            } else {
                long j = atomicLongArr[i].get();
                long j2 = atomicLongArr2[i].get() + j;
                jArr[i] = j2 != 0 ? (j * 100) / j2 : 0L;
            }
        }
        return jArr;
    }

    public long[] m() {
        return q(this.j);
    }

    public T50.C0337e n(T50.AbstractC0335c abstractC0335c, long j, T50.M m, T50.C0338f.b bVar) throws java.io.IOException {
        int i;
        T50.C0338f.a aVar;
        long j2;
        T50.C0337e c0337e;
        long jA = abstractC0335c.a(j);
        T50.b0 b0Var = abstractC0335c.b;
        int iF = F(b0Var, jA);
        T50.C0338f.a aVar2 = this.b.get(iF);
        T50.C0337e c0337e2 = (T50.C0337e) C(aVar2, b0Var, jA);
        if (c0337e2 != null && c0337e2.b(b0Var, j)) {
            m.e.f++;
            p(this.i, b0Var).incrementAndGet();
            return c0337e2;
        }
        B(this.g, b0Var);
        java.util.concurrent.locks.ReentrantLock reentrantLockU = u(b0Var, jA);
        reentrantLockU.lock();
        try {
            T50.C0338f.a aVar3 = this.b.get(iF);
            if (aVar3 != aVar2 && (c0337e = (T50.C0337e) C(aVar3, b0Var, jA)) != null) {
                m.e.f++;
                p(this.i, b0Var).incrementAndGet();
                return c0337e;
            }
            p(this.j, b0Var).incrementAndGet();
            try {
                T50.C0337e c0337eH = abstractC0335c.h(jA, m, bVar.get());
                long j3 = c0337eH.b;
                if (jA != j3) {
                    int iF2 = F(b0Var, j3);
                    i = iF2;
                    aVar = this.b.get(iF2);
                    j2 = j3;
                } else {
                    i = iF;
                    aVar = aVar3;
                    j2 = jA;
                }
                T50.C0338f.c cVar = new T50.C0338f.c(b0Var, j2, c0337eH.g(), c0337eH);
                cVar.f = true;
                while (!com.google.common.util.concurrent.F.a(this.b, i, aVar, new T50.C0338f.a(b(aVar), cVar))) {
                    aVar = this.b.get(i);
                }
                a(cVar, this.g - c0337eH.g());
                reentrantLockU.unlock();
                return c0337eH.b(abstractC0335c.b, j) ? c0337eH : n(abstractC0335c, j, m, bVar);
            } finally {
                d(this.g, b0Var);
            }
        } finally {
            reentrantLockU.unlock();
        }
    }

    public <T> T50.C0338f.c<T> o(T50.b0 b0Var, long j, T50.C0338f.d<T> dVar) throws java.io.IOException {
        T50.C0338f.c<T> cVarD;
        int iF = F(b0Var, j);
        T50.C0338f.a aVar = this.b.get(iF);
        T50.C0338f.c<T> cVarD2 = D(aVar, b0Var, j);
        if (cVarD2 != null) {
            p(this.i, b0Var).incrementAndGet();
            return cVarD2;
        }
        java.util.concurrent.locks.ReentrantLock reentrantLockV = v(b0Var);
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        reentrantLockV.lock();
        try {
            T50.C0338f.a aVar2 = this.b.get(iF);
            if (aVar2 != aVar && (cVarD = D(aVar2, b0Var, j)) != null) {
                p(this.i, b0Var).incrementAndGet();
                return cVarD;
            }
            java.util.function.Consumer<java.lang.Long> consumer = this.n;
            if (consumer != null) {
                consumer.accept(java.lang.Long.valueOf(java.lang.System.currentTimeMillis() - jCurrentTimeMillis));
            }
            p(this.j, b0Var).incrementAndGet();
            T50.C0338f.c<T> cVarLoad = dVar.load();
            cVarLoad.f = true;
            B(cVarLoad.c, b0Var);
            while (!com.google.common.util.concurrent.F.a(this.b, iF, aVar2, new T50.C0338f.a(b(aVar2), cVarLoad))) {
                aVar2 = this.b.get(iF);
            }
            a(cVarLoad, 0L);
            return cVarLoad;
        } finally {
            reentrantLockV.unlock();
        }
    }

    public long[] r() {
        java.util.concurrent.atomic.AtomicLong[] atomicLongArr = this.i.get();
        java.util.concurrent.atomic.AtomicLong[] atomicLongArr2 = this.j.get();
        long[] jArr = new long[java.lang.Math.max(atomicLongArr.length, atomicLongArr2.length)];
        for (int i = 0; i < atomicLongArr.length; i++) {
            jArr[i] = jArr[i] + atomicLongArr[i].get();
        }
        for (int i2 = 0; i2 < atomicLongArr2.length; i2++) {
            jArr[i2] = jArr[i2] + atomicLongArr2[i2].get();
        }
        return jArr;
    }

    public boolean s(T50.b0 b0Var) {
        T50.C0337e c0337e = (T50.C0337e) C(this.b.get(F(b0Var, 0L)), b0Var, 0L);
        return c0337e != null && c0337e.b(b0Var, 0L);
    }

    public final int t(int i, long j) {
        return i + ((int) (j >>> this.h));
    }

    public final java.util.concurrent.locks.ReentrantLock u(T50.b0 b0Var, long j) {
        return this.c[(t(b0Var.a, j) >>> 1) % this.c.length];
    }

    public final java.util.concurrent.locks.ReentrantLock v(T50.b0 b0Var) {
        java.util.concurrent.locks.ReentrantLock[] reentrantLockArr = this.d;
        return reentrantLockArr[(b0Var.a >>> 1) % reentrantLockArr.length];
    }

    public <T> T50.C0338f.c<T> x(T50.b0 b0Var, long j, long j2, T t) {
        T50.C0338f.c<T> cVarD;
        int iF = F(b0Var, j);
        T50.C0338f.a aVar = this.b.get(iF);
        T50.C0338f.c<T> cVarD2 = D(aVar, b0Var, j);
        if (cVarD2 != null) {
            return cVarD2;
        }
        B(j2, b0Var);
        java.util.concurrent.locks.ReentrantLock reentrantLockU = u(b0Var, j);
        reentrantLockU.lock();
        try {
            T50.C0338f.a aVar2 = this.b.get(iF);
            if (aVar2 != aVar && (cVarD = D(aVar2, b0Var, j)) != null) {
                d(j2, b0Var);
                return cVarD;
            }
            T50.C0338f.c<T> cVar = new T50.C0338f.c<>(b0Var, j, j2, t);
            cVar.f = true;
            while (!com.google.common.util.concurrent.F.a(this.b, iF, aVar2, new T50.C0338f.a(b(aVar2), cVar))) {
                aVar2 = this.b.get(iF);
            }
            a(cVar, 0L);
            return cVar;
        } finally {
            reentrantLockU.unlock();
        }
    }

    public void y(T50.C0337e c0337e) {
        x(c0337e.a, c0337e.b, c0337e.g(), c0337e);
    }

    public <T> T50.C0338f.c<T> z(T50.b0 b0Var, long j, T t) {
        return x(b0Var, 0L, j, t);
    }
}
