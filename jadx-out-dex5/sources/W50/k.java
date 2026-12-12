package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k implements java.util.concurrent.Callable<java.lang.Object> {
    public static final long e = 9437184;
    public final W50.k.a a;
    public final java.util.LinkedList<W50.k.b> b = new java.util.LinkedList<>();
    public e60.V c;
    public W50.l d;

    public static final class a {
        public static final int l = 52428800;
        public final java.util.List<W50.k> a;
        public final int b;
        public final p60.C1432a c;
        public final e60.V d;
        public final W50.f e;
        public final e60.z0 f;
        public final W50.p[] g;
        public final int h;
        public final int i;
        public long j;
        public long k;

        public a(int i, p60.C1432a c1432a, e60.V v, W50.f fVar, e60.z0 z0Var, W50.p[] pVarArr, int i2, int i3) {
            this.a = new java.util.ArrayList(i);
            this.b = i;
            this.c = c1432a;
            this.d = v;
            this.e = fVar;
            this.f = z0Var;
            this.g = pVarArr;
            this.h = i2;
            this.i = i3;
        }

        public static /* synthetic */ int d(W50.k.c cVar, W50.k.c cVar2) {
            return cVar.b.a - cVar2.b.a;
        }

        public final java.util.ArrayList<W50.k.c> b() {
            java.util.ArrayList<W50.k.c> arrayList = new java.util.ArrayList<>(this.b);
            int i = this.h;
            int iL1 = this.g[i].l1();
            long jB = W50.k.b(this.g[i]);
            this.j = jB;
            for (int i2 = i + 1; i2 < this.i; i2++) {
                W50.p pVar = this.g[i2];
                if (iL1 != pVar.l1()) {
                    if (p60.C1432a.N < jB) {
                        if (arrayList.size() < this.b) {
                            arrayList.add(new W50.k.c(jB, new W50.k.b(i, i2)));
                            if (arrayList.size() == this.b) {
                                java.util.Collections.sort(arrayList);
                            }
                        } else if (arrayList.get(0).a < jB) {
                            W50.k.c cVar = new W50.k.c(jB, new W50.k.b(i, i2));
                            arrayList.set(0, cVar);
                            if (cVar.compareTo(arrayList.get(1)) > 0) {
                                java.util.Collections.sort(arrayList);
                            }
                        }
                    }
                    jB = 0;
                    iL1 = pVar.l1();
                    i = i2;
                }
                long jB2 = W50.k.b(pVar);
                jB += jB2;
                this.j += jB2;
            }
            java.util.Collections.sort(arrayList, new java.util.Comparator() { // from class: W50.j
                @Override // java.util.Comparator
                public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                    return W50.k.a.d((W50.k.c) obj, (W50.k.c) obj2);
                }
            });
            this.k = 1L;
            while (true) {
                long j = this.j;
                long j2 = this.k;
                if (W50.k.e > j / j2) {
                    return arrayList;
                }
                this.k = j2 << 10;
            }
        }

        public int c() {
            long j = this.j;
            long j2 = this.k;
            int i = (int) (j / j2);
            return j % j2 != 0 ? i + 1 : i;
        }

        public void e() {
            long jB;
            java.util.ArrayList<W50.k.c> arrayListB = b();
            java.util.Iterator<W50.k.c> it = arrayListB.iterator();
            long jMax = java.lang.Math.max(this.j / this.b, 1L);
            int i = this.h;
            int i2 = 0;
            while (i < this.i) {
                W50.k kVar = new W50.k(this);
                if (it.hasNext()) {
                    W50.k.c next = it.next();
                    jB = next.a;
                    kVar.a(next.b);
                } else {
                    jB = 0;
                }
                int i3 = i2;
                int i4 = i;
                while (jB < jMax && i < this.i) {
                    if (i3 >= arrayListB.size() || i != arrayListB.get(i3).b.a) {
                        jB += W50.k.b(this.g[i]);
                        i++;
                    } else {
                        if (i4 < i) {
                            kVar.a(new W50.k.b(i4, i));
                        }
                        i4 = arrayListB.get(i3).b.b;
                        i3++;
                        i = i4;
                    }
                }
                if (i4 < i) {
                    int iL1 = this.g[i - 1].l1();
                    while (i < this.i && iL1 == this.g[i].l1()) {
                        i++;
                    }
                    kVar.a(new W50.k.b(i4, i));
                }
                if (!kVar.b.isEmpty()) {
                    this.a.add(kVar);
                }
                i2 = i3;
            }
            while (it.hasNext()) {
                W50.k.c next2 = it.next();
                W50.k kVar2 = new W50.k(this);
                kVar2.a(next2.b);
                this.a.add(kVar2);
            }
        }

        public synchronized W50.l f(W50.k kVar) {
            W50.k kVar2;
            W50.k.b bVar;
            do {
                int iA = 0;
                kVar2 = null;
                bVar = null;
                for (W50.k kVar3 : this.a) {
                    W50.k.b bVarE = kVar3.e();
                    if (bVarE != null && iA < bVarE.a()) {
                        iA = bVarE.a();
                        kVar2 = kVar3;
                        bVar = bVarE;
                    }
                }
                if (kVar2 == null) {
                    return null;
                }
            } while (!kVar2.g(bVar));
            return kVar.c(bVar);
        }
    }

    public static final class b {
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public final int a() {
            return this.b - this.a;
        }
    }

    public static final class c implements java.lang.Comparable<W50.k.c> {
        public final long a;
        public final W50.k.b b;

        public c(long j, W50.k.b bVar) {
            this.a = j;
            this.b = bVar;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(W50.k.c cVar) {
            int iSignum = java.lang.Long.signum(this.a - cVar.a);
            return iSignum != 0 ? iSignum : this.b.a - cVar.b.a;
        }
    }

    public k(W50.k.a aVar) {
        this.a = aVar;
    }

    public static int b(W50.p pVar) {
        if (pVar.p1() || pVar.d1()) {
            return 0;
        }
        return pVar.m1();
    }

    public void a(W50.k.b bVar) {
        if (!this.b.isEmpty()) {
            W50.k.b last = this.b.getLast();
            if (last.b == bVar.a) {
                this.b.removeLast();
                this.b.add(new W50.k.b(last.a, bVar.b));
                return;
            }
        }
        this.b.add(bVar);
    }

    public W50.l c(W50.k.b bVar) {
        W50.k.a aVar = this.a;
        W50.l lVar = new W50.l(aVar.c, aVar.e, this.c, aVar.f, aVar.k, aVar.g, bVar.a, bVar.b);
        synchronized (this) {
            this.d = lVar;
        }
        return lVar;
    }

    @Override // java.util.concurrent.Callable
    public java.lang.Object call() throws java.lang.Exception {
        W50.l lVarC;
        this.c = this.a.d.Q();
        while (true) {
            try {
                synchronized (this) {
                    if (this.b.isEmpty()) {
                        break;
                    }
                    lVarC = c(this.b.removeFirst());
                }
                f(lVarC);
            } finally {
                this.a.f.e();
                this.c.close();
                this.c = null;
            }
        }
        while (true) {
            W50.l lVarF = this.a.f(this);
            if (lVarF == null) {
                return null;
            }
            f(lVarF);
        }
    }

    public synchronized W50.k.b e() {
        if (!this.b.isEmpty()) {
            return this.b.getLast();
        }
        W50.l lVar = this.d;
        return lVar != null ? lVar.n() : null;
    }

    public final void f(W50.l lVar) throws java.io.IOException {
        try {
            lVar.o();
            synchronized (this) {
                this.d = null;
            }
        } catch (java.lang.Throwable th) {
            synchronized (this) {
                this.d = null;
                throw th;
            }
        }
    }

    public synchronized boolean g(W50.k.b bVar) {
        if (this.b.isEmpty() || this.b.getLast().a != bVar.a) {
            W50.l lVar = this.d;
            return lVar != null ? lVar.r(bVar) : false;
        }
        this.b.removeLast();
        return true;
    }
}
