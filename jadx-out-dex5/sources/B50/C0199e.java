package B50;

/* renamed from: B50.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0199e extends B50.C<java.io.OutputStream> {
    public static final java.util.concurrent.ConcurrentMap<java.lang.String, B50.C0199e.b> j = new java.util.concurrent.ConcurrentHashMap();
    public java.io.OutputStream c;
    public e60.M d;
    public java.lang.String e;
    public java.lang.String f;
    public java.util.Map<java.lang.String, java.lang.Object> g;
    public java.util.List<java.lang.String> h;
    public java.lang.String i;

    /* renamed from: B50.e$a */
    public interface a<T extends java.io.Closeable> {
        T a(java.io.OutputStream outputStream, java.util.Map<java.lang.String, java.lang.Object> map) throws java.io.IOException;

        void b(T t, e60.M m, java.lang.String str, e60.AbstractC0773A abstractC0773A, e60.U u) throws java.io.IOException;

        T c(java.io.OutputStream outputStream) throws java.io.IOException;

        java.lang.Iterable<java.lang.String> d();
    }

    /* renamed from: B50.e$b */
    public static class b {
        public final B50.C0199e.a<?> a;
        public final int b;

        public b(B50.C0199e.a<?> aVar, int i) {
            aVar.getClass();
            this.a = aVar;
            this.b = i;
        }
    }

    /* renamed from: B50.e$c */
    public static class c extends C50.AbstractC0228i {
        public static final long c = 1;
        public final java.lang.String b;

        public c(java.lang.String str) {
            super(java.text.MessageFormat.format(P50.a.d().jd, str));
            this.b = str;
        }

        public java.lang.String a() {
            return this.b;
        }
    }

    public C0199e(e60.n0 n0Var) {
        super(n0Var);
        this.g = new java.util.HashMap();
        this.h = new java.util.ArrayList();
        c(false);
    }

    public static B50.C0199e.a<?> f(java.lang.String str) throws B50.C0199e.c {
        if (str != null) {
            java.util.Iterator<B50.C0199e.b> it = j.values().iterator();
            while (it.hasNext()) {
                B50.C0199e.a<?> aVar = it.next().a;
                java.util.Iterator<java.lang.String> it2 = aVar.d().iterator();
                while (it2.hasNext()) {
                    if (str.endsWith(it2.next())) {
                        return aVar;
                    }
                }
            }
        }
        return h(t20.C1582g.n);
    }

    public static B50.C0199e.a<?> h(java.lang.String str) throws B50.C0199e.c {
        B50.C0199e.b bVar = j.get(str);
        if (bVar != null) {
            return bVar.a;
        }
        throw new B50.C0199e.c(str);
    }

    public static void i(java.lang.String str, B50.C0199e.a<?> aVar) {
        java.util.concurrent.ConcurrentMap<java.lang.String, B50.C0199e.b> concurrentMap;
        B50.C0199e.b bVar;
        B50.C0199e.b bVar2;
        aVar.getClass();
        do {
            concurrentMap = j;
            bVar = concurrentMap.get(str);
            if (bVar == null) {
                bVar2 = new B50.C0199e.b(aVar, 1);
            } else {
                if (!bVar.a.equals(aVar)) {
                    throw new C50.p(java.text.MessageFormat.format(P50.a.d().q, str));
                }
                bVar2 = new B50.C0199e.b(bVar.a, bVar.b + 1);
            }
        } while (!j(concurrentMap, str, bVar, bVar2));
    }

    public static <K, V> boolean j(java.util.concurrent.ConcurrentMap<K, V> concurrentMap, K k, V v, V v2) {
        if (v == null && v2 == null) {
            return true;
        }
        return v == null ? concurrentMap.putIfAbsent(k, v2) == null : v2 == null ? concurrentMap.remove(k, v) : concurrentMap.replace(k, v, v2);
    }

    public static void r(java.lang.String str) {
        java.util.concurrent.ConcurrentMap<java.lang.String, B50.C0199e.b> concurrentMap;
        B50.C0199e.b bVar;
        int i;
        do {
            concurrentMap = j;
            bVar = concurrentMap.get(str);
            if (bVar == null) {
                throw new C50.p(java.text.MessageFormat.format(P50.a.d().p, str));
            }
            i = bVar.b;
        } while (!j(concurrentMap, str, bVar, i == 1 ? null : new B50.C0199e.b(bVar.a, i - 1)));
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.io.OutputStream call() throws C50.AbstractC0228i {
        a();
        java.lang.String str = this.f;
        return s(str == null ? f(this.i) : h(str));
    }

    public final m60.N g(m60.J j2) throws H50.C0253n {
        if (j2 instanceof m60.F) {
            return ((m60.F) j2).z1();
        }
        if (j2 instanceof m60.N) {
            return (m60.N) j2;
        }
        throw new H50.C0253n(this.d.a0(), e60.C0805v.h);
    }

    public B50.C0199e k(java.lang.String str) {
        int iIndexOf = str.indexOf(46, str.lastIndexOf(47) + 1);
        if (iIndexOf == -1) {
            this.i = "";
        } else {
            this.i = str.substring(iIndexOf);
        }
        return this;
    }

    public B50.C0199e l(java.lang.String str) {
        this.f = str;
        return this;
    }

    public B50.C0199e m(java.util.Map<java.lang.String, java.lang.Object> map) {
        this.g = map;
        return this;
    }

    public B50.C0199e n(java.io.OutputStream outputStream) {
        this.c = outputStream;
        return this;
    }

    public B50.C0199e o(java.lang.String... strArr) {
        this.h = java.util.Arrays.asList(strArr);
        return this;
    }

    public B50.C0199e p(java.lang.String str) {
        this.e = str;
        return this;
    }

    public B50.C0199e q(e60.M m) {
        if (m == null) {
            throw new java.lang.IllegalArgumentException();
        }
        this.d = m;
        c(true);
        return this;
    }

    public final <T extends java.io.Closeable> java.io.OutputStream s(B50.C0199e.a<T> aVar) throws java.io.IOException {
        m60.J j2;
        java.lang.Throwable th = null;
        try {
            try {
                t60.C1601g c1601g = new t60.C1601g(this.a);
                try {
                    m60.O o = new m60.O(c1601g.a0());
                    try {
                        java.io.Closeable closeableA = aVar.a(this.c, this.g);
                        try {
                            java.lang.String str = this.e;
                            if (str == null) {
                                str = "";
                            }
                            e60.I i = new e60.I();
                            e60.V vA0 = c1601g.a0();
                            m60.J jI2 = o.I2(o.B2(this.d));
                            c1601g.F1(g(jI2));
                            if (!this.h.isEmpty()) {
                                c1601g.Q1(u60.i.c(this.h));
                            }
                            if (str.endsWith(K50.c.r)) {
                                j2 = jI2;
                                aVar.b(closeableA, jI2, str.replaceAll("[/]+$", K50.c.r), e60.AbstractC0773A.j, null);
                            } else {
                                j2 = jI2;
                            }
                            while (c1601g.k1()) {
                                java.lang.String str2 = str + c1601g.m0();
                                e60.AbstractC0773A abstractC0773AZ = c1601g.z(0);
                                if (c1601g.e1()) {
                                    c1601g.c();
                                }
                                if (abstractC0773AZ == e60.AbstractC0773A.n) {
                                    abstractC0773AZ = e60.AbstractC0773A.j;
                                }
                                e60.AbstractC0773A abstractC0773A = abstractC0773AZ;
                                if (abstractC0773A == e60.AbstractC0773A.j) {
                                    aVar.b(closeableA, j2, java.lang.String.valueOf(str2) + K50.c.r, abstractC0773A, null);
                                } else {
                                    c1601g.X(i, 0);
                                    aVar.b(closeableA, j2, str2, abstractC0773A, vA0.V(i));
                                }
                            }
                            java.io.OutputStream outputStream = this.c;
                            if (closeableA != null) {
                                closeableA.close();
                            }
                            o.close();
                            c1601g.close();
                            this.c.close();
                            return outputStream;
                        } finally {
                        }
                    } catch (java.lang.Throwable th2) {
                        if (0 == 0) {
                            th = th2;
                        } else if (null != th2) {
                            th.addSuppressed(th2);
                        }
                        o.close();
                        throw th;
                    }
                } catch (java.lang.Throwable th3) {
                    if (0 == 0) {
                        th = th3;
                    } else if (null != th3) {
                        th.addSuppressed(th3);
                    }
                    c1601g.close();
                    throw th;
                }
            } catch (java.lang.Throwable th4) {
                if (0 == 0) {
                    throw th4;
                }
                if (null == th4) {
                    throw null;
                }
                try {
                    th.addSuppressed(th4);
                    throw null;
                } catch (java.lang.Throwable th5) {
                    this.c.close();
                    throw th5;
                }
            }
        } catch (java.io.IOException e) {
            throw new C50.p(P50.a.d().V3, e);
        }
    }
}
