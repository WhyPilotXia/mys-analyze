package T50;

/* renamed from: T50.p, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0348p extends e60.L {
    public static final T50.AbstractC0348p.b e = new T50.AbstractC0348p.a(new T50.G[0], new T50.U[0]);
    public final T50.Y b;
    public T50.O c;
    public final java.util.concurrent.atomic.AtomicReference<T50.AbstractC0348p.b> a = new java.util.concurrent.atomic.AtomicReference<>(e);
    public java.util.Comparator<T50.B> d = T50.B.A();

    /* renamed from: T50.p$a */
    public class a extends T50.AbstractC0348p.b {
        public a(T50.G[] gArr, T50.U[] uArr) {
            super(gArr, uArr);
        }

        @Override // T50.AbstractC0348p.b
        public void a() {
        }

        @Override // T50.AbstractC0348p.b
        public boolean b() {
            return true;
        }

        @Override // T50.AbstractC0348p.b
        public void d() {
        }
    }

    /* renamed from: T50.p$b */
    public static abstract class b {
        public final T50.G[] a;
        public final T50.U[] b;
        public long c = -1;

        public b(T50.G[] gArr, T50.U[] uArr) {
            this.a = gArr;
            this.b = uArr;
        }

        public abstract void a();

        public abstract boolean b();

        public long c() {
            long jMax = 0;
            if (this.c < 0) {
                for (T50.G g : this.a) {
                    jMax = java.lang.Math.max(jMax, g.C().m());
                }
                this.c = jMax;
            }
            return this.c;
        }

        public abstract void d();
    }

    /* renamed from: T50.p$c */
    public static final class c extends T50.AbstractC0348p.b {
        public volatile boolean d;

        public c(T50.G[] gArr, T50.U[] uArr) {
            super(gArr, uArr);
        }

        @Override // T50.AbstractC0348p.b
        public void a() {
            this.d = false;
        }

        @Override // T50.AbstractC0348p.b
        public boolean b() {
            return this.d;
        }

        @Override // T50.AbstractC0348p.b
        public void d() {
            this.d = true;
        }
    }

    public AbstractC0348p(T50.Y y, T50.O o) {
        this.b = y;
        this.c = o;
    }

    public static java.util.Map<T50.B, T50.G> C(T50.AbstractC0348p.b bVar) {
        java.util.HashMap map = new java.util.HashMap();
        for (T50.G g : bVar.a) {
            if (!g.f()) {
                map.put(g.c, g);
            }
        }
        return map;
    }

    public static java.util.Map<T50.B, T50.U> E(T50.AbstractC0348p.b bVar) {
        java.util.HashMap map = new java.util.HashMap();
        for (T50.U u : bVar.b) {
            if (!u.f()) {
                map.put(u.c, u);
            }
        }
        return map;
    }

    @Override // e60.L
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public T50.M g() {
        return new T50.M(this);
    }

    public abstract T50.g0 B(T50.B b2, W50.q qVar) throws java.io.IOException;

    public java.util.Comparator<T50.U> D() {
        return java.util.Comparator.comparing(new java.util.function.Function() { // from class: T50.o
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return ((T50.U) obj).k();
            }
        }, T50.B.C());
    }

    public abstract void F(java.util.Collection<T50.B> collection);

    public T50.AbstractC0348p.b G(T50.AbstractC0348p.b bVar) throws java.io.IOException {
        T50.AbstractC0348p.b bVar2;
        T50.AbstractC0348p.b bVarH;
        synchronized (this.a) {
            do {
                try {
                    bVar2 = this.a.get();
                    if (bVar2 != bVar) {
                        return bVar2;
                    }
                    bVarH = H(bVar2);
                    if (bVarH == bVar2) {
                        return bVarH;
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            } while (!B.s0.a(this.a, bVar2, bVarH));
            v().o(new T50.I());
            return bVarH;
        }
    }

    public final T50.AbstractC0348p.b H(T50.AbstractC0348p.b bVar) throws java.io.IOException {
        T50.C0338f c0338fL = T50.C0338f.l();
        java.util.Map<T50.B, T50.G> mapC = C(bVar);
        java.util.Map<T50.B, T50.U> mapE = E(bVar);
        java.util.List<T50.B> listX = x();
        java.util.Collections.sort(listX, this.d);
        java.util.ArrayList arrayList = new java.util.ArrayList(listX.size());
        java.util.ArrayList arrayList2 = new java.util.ArrayList(listX.size());
        boolean z = false;
        for (T50.B b2 : listX) {
            T50.G gRemove = mapC.remove(b2);
            if (gRemove != null) {
                arrayList.add(gRemove);
            } else if (b2.v(W50.q.d)) {
                arrayList.add(new T50.G(c0338fL, b2));
                z = true;
            }
            T50.U uRemove = mapE.remove(b2);
            if (uRemove != null) {
                arrayList2.add(uRemove);
            } else if (b2.v(W50.q.h)) {
                arrayList2.add(new T50.U(c0338fL, b2));
                z = true;
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            T50.AbstractC0348p.b bVar2 = e;
            return new T50.AbstractC0348p.c(bVar2.a, bVar2.b);
        }
        if (z) {
            java.util.Collections.sort(arrayList2, D());
            return new T50.AbstractC0348p.c((T50.G[]) arrayList.toArray(new T50.G[0]), (T50.U[]) arrayList2.toArray(new T50.U[0]));
        }
        bVar.a();
        return bVar;
    }

    public void I(java.util.Comparator<T50.B> comparator) {
        this.d = comparator;
    }

    public abstract T50.AbstractC0351t J(T50.B b2, W50.q qVar) throws java.io.IOException;

    @Override // e60.L
    public void a() {
        this.a.set(e);
    }

    @Override // e60.L
    public e60.T f() {
        return new T50.C0346n(this);
    }

    public void j(T50.G g) throws java.io.IOException {
        T50.AbstractC0348p.b bVar;
        T50.G[] gArr;
        do {
            bVar = this.a.get();
            if (bVar == e) {
                T50.AbstractC0348p.b bVarG = G(bVar);
                for (T50.G g2 : bVarG.a) {
                    if (g2.b.equals(g.b)) {
                        return;
                    }
                }
                bVar = bVarG;
            }
            T50.G[] gArr2 = bVar.a;
            gArr = new T50.G[gArr2.length + 1];
            gArr[0] = g;
            java.lang.System.arraycopy(gArr2, 0, gArr, 1, gArr2.length);
        } while (!B.s0.a(this.a, bVar, new T50.AbstractC0348p.c(gArr, bVar.b)));
    }

    public void k(T50.B b2, java.util.Set<T50.B> set) throws java.io.IOException {
        T50.AbstractC0348p.b bVar;
        java.util.ArrayList arrayList;
        do {
            bVar = this.a.get();
            if (bVar == e) {
                T50.AbstractC0348p.b bVarG = G(bVar);
                for (T50.U u : bVarG.b) {
                    if (u.k().equals(b2)) {
                        return;
                    }
                }
                bVar = bVarG;
            }
            arrayList = new java.util.ArrayList(bVar.b.length + 1);
            for (T50.U u2 : bVar.b) {
                if (!set.contains(u2.k())) {
                    arrayList.add(u2);
                }
            }
            arrayList.add(new T50.U(b2));
        } while (!B.s0.a(this.a, bVar, new T50.AbstractC0348p.c(bVar.a, (T50.U[]) arrayList.toArray(new T50.U[0]))));
    }

    public void l() {
        this.a.set(e);
    }

    public void m(java.util.Collection<T50.B> collection, java.util.Collection<T50.B> collection2) throws java.io.IOException {
        n(collection, collection2);
        v().o(new T50.I());
    }

    public abstract void n(java.util.Collection<T50.B> collection, java.util.Collection<T50.B> collection2) throws java.io.IOException;

    public T50.AbstractC0348p.b o() {
        return this.a.get();
    }

    public T50.G[] p() {
        return o().a;
    }

    public T50.U[] q() {
        return o().b;
    }

    public T50.AbstractC0348p.b r() throws java.io.IOException {
        return G(e);
    }

    public T50.G[] s() throws java.io.IOException {
        return r().a;
    }

    public T50.O t() {
        return this.c;
    }

    public T50.U[] u() throws java.io.IOException {
        return r().b;
    }

    public T50.Y v() {
        return this.b;
    }

    public boolean w(e60.AbstractC0782b abstractC0782b, boolean z) throws java.io.IOException {
        try {
            T50.M mG = g();
            try {
                mG.k0(z);
                boolean zB = mG.B(abstractC0782b);
                mG.close();
                return zB;
            } finally {
            }
        } finally {
        }
    }

    public abstract java.util.List<T50.B> x() throws java.io.IOException;

    public abstract T50.B y(T50.AbstractC0348p.d dVar) throws java.io.IOException;

    public T50.B z(T50.AbstractC0348p.d dVar, long j) throws java.io.IOException {
        T50.B bY = y(dVar);
        bY.G(j);
        return bY;
    }

    /* renamed from: T50.p$d */
    public enum d {
        INSERT,
        RECEIVE,
        COMPACT,
        GC,
        GC_REST,
        GC_TXN,
        UNREACHABLE_GARBAGE;

        public static final java.util.Comparator<T50.AbstractC0348p.d> DEFAULT_COMPARATOR = new T50.AbstractC0348p.d.a().a(INSERT, RECEIVE).a(COMPACT).a(GC).a(GC_REST).a(GC_TXN).a(UNREACHABLE_GARBAGE).b();

        /* renamed from: T50.p$d$a */
        public static class a {
            public final java.util.Map<T50.AbstractC0348p.d, java.lang.Integer> a = new java.util.HashMap();
            public int b;

            public T50.AbstractC0348p.d.a a(T50.AbstractC0348p.d... dVarArr) {
                for (T50.AbstractC0348p.d dVar : dVarArr) {
                    this.a.put(dVar, java.lang.Integer.valueOf(this.b));
                }
                this.b++;
                return this;
            }

            public java.util.Comparator<T50.AbstractC0348p.d> b() {
                return new T50.AbstractC0348p.d.b(this.a, null);
            }
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static T50.AbstractC0348p.d[] valuesCustom() {
            T50.AbstractC0348p.d[] dVarArrValuesCustom = values();
            int length = dVarArrValuesCustom.length;
            T50.AbstractC0348p.d[] dVarArr = new T50.AbstractC0348p.d[length];
            java.lang.System.arraycopy(dVarArrValuesCustom, 0, dVarArr, 0, length);
            return dVarArr;
        }

        /* renamed from: T50.p$d$b */
        public static class b implements java.util.Comparator<T50.AbstractC0348p.d> {
            public final java.util.Map<T50.AbstractC0348p.d, java.lang.Integer> a;

            public b(java.util.Map<T50.AbstractC0348p.d, java.lang.Integer> map) {
                if (!map.keySet().equals(new java.util.HashSet(java.util.Arrays.asList(T50.AbstractC0348p.d.valuesCustom())))) {
                    throw new java.lang.IllegalArgumentException();
                }
                this.a = new java.util.HashMap(map);
            }

            @Override // java.util.Comparator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public int compare(T50.AbstractC0348p.d dVar, T50.AbstractC0348p.d dVar2) {
                return this.a.get(dVar).compareTo(this.a.get(dVar2));
            }

            public final /* synthetic */ java.lang.String c(T50.AbstractC0348p.d dVar) {
                return dVar + "=" + this.a.get(dVar);
            }

            public java.lang.String toString() {
                return (java.lang.String) java.util.Arrays.stream(T50.AbstractC0348p.d.valuesCustom()).map(new java.util.function.Function() { // from class: T50.q
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return this.a.c((T50.AbstractC0348p.d) obj);
                    }
                }).collect(java.util.stream.Collectors.joining(org.slf4j.helpers.c.f, getClass().getSimpleName() + "{", "}"));
            }

            public /* synthetic */ b(java.util.Map map, T50.AbstractC0348p.d.b bVar) {
                this(map);
            }
        }
    }
}
