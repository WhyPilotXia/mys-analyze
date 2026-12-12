package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r {
    public final java.util.Deque<org.apache.commons.compress.archivers.zip.C1273u> a;
    public final java.util.concurrent.ExecutorService b;
    public final X20.d c;
    public final java.util.Deque<java.util.concurrent.Future<? extends org.apache.commons.compress.archivers.zip.C1273u>> d;
    public final long e;
    public long f;
    public long g;
    public final int h;
    public final java.lang.ThreadLocal<org.apache.commons.compress.archivers.zip.C1273u> i;

    public class a extends java.lang.ThreadLocal<org.apache.commons.compress.archivers.zip.C1273u> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.apache.commons.compress.archivers.zip.C1273u initialValue() {
            try {
                org.apache.commons.compress.archivers.zip.r rVar = org.apache.commons.compress.archivers.zip.r.this;
                org.apache.commons.compress.archivers.zip.C1273u c1273uL = rVar.l(rVar.c);
                org.apache.commons.compress.archivers.zip.r.this.a.add(c1273uL);
                return c1273uL;
            } catch (java.io.IOException e) {
                throw new java.lang.RuntimeException(e);
            }
        }
    }

    public r() {
        this(java.util.concurrent.Executors.newFixedThreadPool(java.lang.Runtime.getRuntime().availableProcessors()));
    }

    public void g(org.apache.commons.compress.archivers.zip.P p, X20.b bVar) {
        r(j(p, bVar));
    }

    public void h(org.apache.commons.compress.archivers.zip.T t) {
        r(k(t));
    }

    public final void i() {
        java.util.Iterator<org.apache.commons.compress.archivers.zip.C1273u> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                it.next().close();
            } catch (java.io.IOException unused) {
            }
        }
    }

    public final java.util.concurrent.Callable<org.apache.commons.compress.archivers.zip.C1273u> j(org.apache.commons.compress.archivers.zip.P p, X20.b bVar) {
        if (p.getMethod() != -1) {
            final org.apache.commons.compress.archivers.zip.S sA = org.apache.commons.compress.archivers.zip.S.a(p, bVar);
            return new java.util.concurrent.Callable() { // from class: org.apache.commons.compress.archivers.zip.q
                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() {
                    return this.a.n(sA);
                }
            };
        }
        throw new java.lang.IllegalArgumentException("Method must be set on zipArchiveEntry: " + p);
    }

    public final java.util.concurrent.Callable<org.apache.commons.compress.archivers.zip.C1273u> k(final org.apache.commons.compress.archivers.zip.T t) {
        return new java.util.concurrent.Callable() { // from class: org.apache.commons.compress.archivers.zip.o
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.a.o(t);
            }
        };
    }

    public final org.apache.commons.compress.archivers.zip.C1273u l(X20.d dVar) throws java.io.IOException {
        X20.c cVar = dVar.get();
        return new org.apache.commons.compress.archivers.zip.C1273u(cVar, org.apache.commons.compress.archivers.zip.AbstractC1274v.a(this.h, cVar));
    }

    public org.apache.commons.compress.archivers.zip.C1272t m() {
        long j = this.f;
        return new org.apache.commons.compress.archivers.zip.C1272t(j - this.e, this.g - j);
    }

    public final /* synthetic */ org.apache.commons.compress.archivers.zip.C1273u n(org.apache.commons.compress.archivers.zip.S s) throws java.lang.Exception {
        org.apache.commons.compress.archivers.zip.C1273u c1273u = this.i.get();
        c1273u.c(s);
        return c1273u;
    }

    public final /* synthetic */ org.apache.commons.compress.archivers.zip.C1273u o(org.apache.commons.compress.archivers.zip.T t) throws java.lang.Exception {
        org.apache.commons.compress.archivers.zip.C1273u c1273u = this.i.get();
        c1273u.c(t.get());
        return c1273u;
    }

    public final /* synthetic */ org.apache.commons.compress.archivers.zip.C1273u p(java.util.concurrent.Callable callable) throws java.lang.Exception {
        callable.call();
        return this.i.get();
    }

    public final void q(final java.util.concurrent.Callable<? extends java.lang.Object> callable) {
        r(new java.util.concurrent.Callable() { // from class: org.apache.commons.compress.archivers.zip.p
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                return this.a.p(callable);
            }
        });
    }

    public final void r(java.util.concurrent.Callable<? extends org.apache.commons.compress.archivers.zip.C1273u> callable) {
        this.d.add(this.b.submit(callable));
    }

    public void s(org.apache.commons.compress.archivers.zip.V v) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.io.IOException {
        try {
            try {
                java.util.Iterator<java.util.concurrent.Future<? extends org.apache.commons.compress.archivers.zip.C1273u>> it = this.d.iterator();
                while (it.hasNext()) {
                    it.next().get();
                }
                this.b.shutdown();
                this.b.awaitTermination(60000L, java.util.concurrent.TimeUnit.SECONDS);
                this.f = java.lang.System.currentTimeMillis();
                java.util.Iterator<java.util.concurrent.Future<? extends org.apache.commons.compress.archivers.zip.C1273u>> it2 = this.d.iterator();
                while (it2.hasNext()) {
                    it2.next().get().g().a(v);
                }
                java.util.Iterator<org.apache.commons.compress.archivers.zip.C1273u> it3 = this.a.iterator();
                while (it3.hasNext()) {
                    it3.next().close();
                }
                this.g = java.lang.System.currentTimeMillis();
                i();
            } catch (java.lang.Throwable th) {
                this.b.shutdown();
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            i();
            throw th2;
        }
    }

    public static class b implements X20.d {
        public final java.util.concurrent.atomic.AtomicInteger a;

        public b() {
            this.a = new java.util.concurrent.atomic.AtomicInteger(0);
        }

        @Override // X20.d
        public X20.c get() throws java.io.IOException {
            return new X20.a(java.io.File.createTempFile("parallelscatter", "n" + this.a.incrementAndGet()));
        }

        public /* synthetic */ b(org.apache.commons.compress.archivers.zip.r.a aVar) {
            this();
        }
    }

    public r(java.util.concurrent.ExecutorService executorService) {
        this(executorService, new org.apache.commons.compress.archivers.zip.r.b(null));
    }

    public r(java.util.concurrent.ExecutorService executorService, X20.d dVar) {
        this(executorService, dVar, -1);
    }

    public r(java.util.concurrent.ExecutorService executorService, X20.d dVar, int i) throws java.lang.IllegalArgumentException {
        this.a = new java.util.concurrent.ConcurrentLinkedDeque();
        this.d = new java.util.concurrent.ConcurrentLinkedDeque();
        this.e = java.lang.System.currentTimeMillis();
        this.i = new org.apache.commons.compress.archivers.zip.r.a();
        if ((i >= 0 && i <= 9) || i == -1) {
            this.c = dVar;
            this.b = executorService;
            this.h = i;
            return;
        }
        throw new java.lang.IllegalArgumentException("Compression level is expected between -1~9");
    }
}
