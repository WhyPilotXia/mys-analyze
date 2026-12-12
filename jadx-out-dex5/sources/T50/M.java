package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class M extends e60.V implements W50.o {
    public static final int k = 256;
    public static final java.util.Comparator<T50.M.c<?>> l = new java.util.Comparator() { // from class: T50.K
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return T50.M.m1((T50.M.c) obj, (T50.M.c) obj2);
        }
    };
    public static final java.util.Comparator<T50.C0350s> m = new java.util.Comparator() { // from class: T50.L
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            return T50.M.u1((T50.C0350s) obj, (T50.C0350s) obj2);
        }
    };
    public static final java.util.Comparator<T50.G> n = java.util.Comparator.comparing(new T50.C0352u(), T50.B.D());
    public final T50.AbstractC0348p d;
    public java.util.zip.Inflater f;
    public T50.C0337e g;
    public T50.C0336d h;
    public T50.G i;
    public boolean j;
    public final byte[] c = new byte[20];
    public final T50.N.a e = new T50.N.a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements e60.InterfaceC0784c<T> {
        public T50.M.c<T> a;
        public final /* synthetic */ java.util.Iterator c;
        public final /* synthetic */ java.io.IOException d;

        public a(java.util.Iterator it, java.io.IOException iOException) {
            this.c = it;
            this.d = iOException;
        }

        @Override // e60.InterfaceC0784c
        public e60.M a() {
            return this.a.a;
        }

        @Override // e60.InterfaceC0788e
        public boolean cancel(boolean z) {
            return true;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // e60.InterfaceC0784c
        public e60.M getCurrent() {
            return this.a.a;
        }

        @Override // e60.InterfaceC0784c
        public boolean next() throws java.io.IOException {
            if (this.c.hasNext()) {
                this.a = (T50.M.c) this.c.next();
                return true;
            }
            java.io.IOException iOException = this.d;
            if (iOException == null) {
                return false;
            }
            throw iOException;
        }

        @Override // e60.InterfaceC0784c
        public e60.U open() throws java.io.IOException {
            T50.M.c<T> cVar = this.a;
            T50.G g = cVar.b;
            if (g != null) {
                return g.O(T50.M.this, cVar.c);
            }
            throw new H50.C0260v(this.a.a, P50.a.d().Vc);
        }

        @Override // e60.InterfaceC0788e
        public void release() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements e60.InterfaceC0786d<T> {
        public T50.M.c<T> a;
        public long b;
        public final /* synthetic */ java.util.Iterator d;
        public final /* synthetic */ java.io.IOException e;

        public b(java.util.Iterator it, java.io.IOException iOException) {
            this.d = it;
            this.e = iOException;
        }

        @Override // e60.InterfaceC0786d
        public e60.M a() {
            return this.a.a;
        }

        @Override // e60.InterfaceC0788e
        public boolean cancel(boolean z) {
            return true;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // e60.InterfaceC0786d
        public e60.M getCurrent() {
            return this.a.a;
        }

        @Override // e60.InterfaceC0786d
        public long getSize() {
            return this.b;
        }

        @Override // e60.InterfaceC0786d
        public boolean next() throws java.io.IOException {
            if (!this.d.hasNext()) {
                java.io.IOException iOException = this.e;
                if (iOException == null) {
                    return false;
                }
                throw iOException;
            }
            T50.M.c<T> cVar = (T50.M.c) this.d.next();
            this.a = cVar;
            T50.G g = cVar.b;
            if (g == null) {
                throw new H50.C0260v(this.a.a, P50.a.d().Vc);
            }
            this.b = g.z(T50.M.this, cVar.c);
            return true;
        }

        @Override // e60.InterfaceC0788e
        public void release() {
        }
    }

    public M(T50.AbstractC0348p abstractC0348p) {
        this.d = abstractC0348p;
        this.a = abstractC0348p.t().c();
    }

    public static /* synthetic */ int m1(T50.M.c cVar, T50.M.c cVar2) {
        int i = cVar.d - cVar2.d;
        return i == 0 ? java.lang.Long.signum(cVar.c - cVar2.c) : i;
    }

    public static boolean p0(java.lang.Iterable<W50.p> iterable) {
        java.util.Iterator<W50.p> it = iterable.iterator();
        while (it.hasNext()) {
            if (!((T50.C0350s) it.next()).K1()) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ int u1(T50.C0350s c0350s, T50.C0350s c0350s2) {
        return java.lang.Long.signum(c0350s.S0() - c0350s2.S0());
    }

    public static e60.U v0(e60.U u, e60.AbstractC0782b abstractC0782b, int i) throws H50.C0253n {
        if (i == -1 || u.h() == i) {
            return u;
        }
        throw new H50.C0253n(abstractC0782b.e(), i);
    }

    @Override // e60.V
    public boolean B(e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        T50.G g = this.i;
        if (g != null && !Q1(g) && this.i.F(this, abstractC0782b)) {
            return true;
        }
        T50.AbstractC0348p.b bVarR = this.d.r();
        if (e1(bVarR, abstractC0782b)) {
            return true;
        }
        if (!bVarR.b()) {
            return false;
        }
        this.e.a++;
        return e1(this.d.G(bVarR), abstractC0782b);
    }

    public final e60.U B1(T50.AbstractC0348p.b bVar, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        e60.U uV;
        for (T50.G g : bVar.a) {
            if (g != this.i && !Q1(g) && (uV = g.v(this, abstractC0782b)) != null) {
                this.i = g;
                return uV;
            }
        }
        return null;
    }

    public void E1(T50.AbstractC0335c abstractC0335c, long j) throws java.io.IOException {
        T50.C0337e c0337e = this.g;
        if (c0337e == null || !c0337e.b(abstractC0335c.b, j)) {
            this.g = null;
            this.g = abstractC0335c.e(j, this);
        }
    }

    public final <T extends e60.M> java.lang.Iterable<T50.M.c<T>> F0(java.lang.Iterable<T> iterable) throws java.io.IOException {
        java.util.LinkedList linkedList = new java.util.LinkedList();
        java.util.Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next());
        }
        T50.AbstractC0348p.b bVarR = this.d.r();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        M0(bVarR, linkedList, arrayList);
        if (!linkedList.isEmpty() && bVarR.b()) {
            this.e.a++;
            M0(this.d.G(bVarR), linkedList, arrayList);
        }
        java.util.Iterator<T> it2 = linkedList.iterator();
        while (it2.hasNext()) {
            arrayList.add(new T50.M.c<>(it2.next()));
        }
        java.util.Collections.sort(arrayList, l);
        return arrayList;
    }

    public final void F1() {
        java.util.zip.Inflater inflater = this.f;
        if (inflater == null) {
            this.f = e60.H.a();
        } else {
            inflater.reset();
        }
    }

    public T50.C0337e H1(T50.G g, long j, long j2) throws java.io.IOException {
        E1(g, j);
        if (this.g.b(g.b, j + (j2 - 1))) {
            return this.g;
        }
        return null;
    }

    public final java.util.List<T50.C0350s> I0(T50.G g, java.lang.Iterable<W50.p> iterable, boolean z) throws java.io.IOException {
        v60.C1741b c1741b = new v60.C1741b();
        U50.AbstractC0411r0 abstractC0411r0D = g.D(this);
        java.util.Iterator<W50.p> it = iterable.iterator();
        while (it.hasNext()) {
            T50.C0350s c0350s = (T50.C0350s) it.next();
            if (!z || !c0350s.K1()) {
                long jD = abstractC0411r0D.d(c0350s);
                if (0 < jD && !g.H(jD)) {
                    c0350s.W0(jD);
                    c1741b.add(c0350s);
                }
            }
        }
        return c1741b;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T extends e60.M> void M0(T50.AbstractC0348p.b bVar, java.util.Collection<T> collection, java.util.List<T50.M.c<T>> list) {
        T t;
        long jU;
        T50.G[] gArr = bVar.a;
        if (gArr.length == 0) {
            return;
        }
        T50.G g = gArr[0];
        java.util.Iterator<T> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            T next = it.next();
            if (!Q1(g)) {
                try {
                    jU = g.u(this, next);
                } catch (java.io.IOException unused) {
                }
                if (0 < jU) {
                    list.add(new T50.M.c<>(next, i, g, jU));
                    it.remove();
                }
            }
            int i2 = 0;
            while (true) {
                if (i2 < gArr.length) {
                    if (i2 == i) {
                        t = next;
                    } else {
                        T50.G g2 = gArr[i2];
                        if (!Q1(g2)) {
                            try {
                                long jU2 = g2.u(this, next);
                                if (0 < jU2) {
                                    t = next;
                                    try {
                                        list.add(new T50.M.c<>(next, i2, g2, jU2));
                                        it.remove();
                                        i = i2;
                                        g = g2;
                                        break;
                                    } catch (java.io.IOException unused2) {
                                        continue;
                                    }
                                }
                            } catch (java.io.IOException unused3) {
                            }
                        }
                    }
                    i2++;
                    next = t;
                }
            }
        }
        this.i = g;
    }

    public final void O1(T50.AbstractC0348p.b bVar, e60.C0780a c0780a, java.util.HashSet<e60.M> hashSet) throws java.io.IOException {
        for (T50.G g : bVar.a) {
            if (!Q1(g)) {
                g.W(this, hashSet, c0780a, 256);
                if (hashSet.size() >= 256) {
                    return;
                }
            }
        }
    }

    @Override // e60.V
    public e60.V Q() {
        return this.d.g();
    }

    public final boolean Q1(T50.G g) {
        return this.j && g.I();
    }

    @Override // e60.V
    public <T extends e60.M> e60.InterfaceC0784c<T> R(java.lang.Iterable<T> iterable, boolean z) {
        java.lang.Iterable<T50.M.c<T>> iterableEmptyList;
        try {
            iterableEmptyList = F0(iterable);
            e = null;
        } catch (java.io.IOException e) {
            e = e;
            iterableEmptyList = java.util.Collections.emptyList();
        }
        return new T50.M.a(iterableEmptyList.iterator(), e);
    }

    public final java.util.List<T50.G> R0() throws java.io.IOException {
        T50.G[] gArrS = this.d.s();
        java.util.ArrayList arrayList = new java.util.ArrayList(gArrS.length);
        for (T50.G g : gArrS) {
            if (g.C().q() == T50.AbstractC0348p.d.UNREACHABLE_GARBAGE) {
                arrayList.add(g);
            }
        }
        return arrayList;
    }

    public T50.C0336d U0() {
        if (this.h == null) {
            this.h = new T50.C0336d(this);
        }
        return this.h;
    }

    public T50.N W0() {
        return new T50.N(this.e);
    }

    @Override // e60.V
    public e60.U X(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
        e60.U uV;
        T50.G g = this.i;
        if (g != null && !Q1(g) && (uV = this.i.v(this, abstractC0782b)) != null) {
            return v0(uV, abstractC0782b, i);
        }
        T50.AbstractC0348p.b bVarR = this.d.r();
        e60.U uB1 = B1(bVarR, abstractC0782b);
        if (uB1 != null) {
            return v0(uB1, abstractC0782b, i);
        }
        if (bVarR.b()) {
            this.e.a++;
            e60.U uB12 = B1(this.d.G(bVarR), abstractC0782b);
            if (uB12 != null) {
                return v0(uB12, abstractC0782b, i);
            }
        }
        if (i == -1) {
            throw new H50.C0260v(abstractC0782b.e(), P50.a.d().Vc);
        }
        throw new H50.C0260v(abstractC0782b.e(), i);
    }

    public final java.util.List<T50.G> Y1() throws java.io.IOException {
        T50.G[] gArrS = this.d.s();
        java.util.ArrayList arrayList = new java.util.ArrayList(gArrS.length);
        for (T50.G g : gArrS) {
            if (g.C().q() != T50.AbstractC0348p.d.UNREACHABLE_GARBAGE) {
                arrayList.add(g);
            }
        }
        java.util.Collections.sort(arrayList, n);
        return arrayList;
    }

    @Override // W50.o
    public void a(W50.v vVar, e60.Y y, java.lang.Iterable<W50.p> iterable) throws java.io.IOException {
        b2(vVar, y, iterable, Y1(), false);
        java.util.List<T50.G> listR0 = R0();
        if (listR0.isEmpty() || !p0(iterable)) {
            return;
        }
        b2(vVar, y, iterable, listR0, true);
    }

    @Override // e60.V
    public java.util.Collection<e60.M> a0(e60.C0780a c0780a) throws java.io.IOException {
        if (c0780a.g()) {
            return java.util.Collections.singleton(c0780a.p());
        }
        java.util.HashSet<e60.M> hashSet = new java.util.HashSet<>(4);
        T50.AbstractC0348p.b bVarR = this.d.r();
        O1(bVarR, c0780a, hashSet);
        if (hashSet.size() < 256 && bVarR.b()) {
            this.e.a++;
            O1(this.d.G(bVarR), c0780a, hashSet);
        }
        return hashSet;
    }

    public final long a1(T50.AbstractC0348p.b bVar, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        for (T50.G g : bVar.a) {
            if (g != this.i && !Q1(g)) {
                long jA = g.A(this, abstractC0782b);
                if (0 <= jA) {
                    this.i = g;
                    return jA;
                }
            }
        }
        return -1L;
    }

    @Override // W50.o
    public java.util.Collection<W50.d> b(e60.InterfaceC0794j.b bVar) throws java.io.IOException {
        for (T50.G g : this.d.s()) {
            if (bVar.s(g.w(this))) {
                return java.util.Collections.singletonList(new T50.C0342j(g));
            }
        }
        return java.util.Collections.emptyList();
    }

    public final void b2(W50.v vVar, e60.Y y, java.lang.Iterable<W50.p> iterable, java.util.List<T50.G> list, boolean z) throws java.io.IOException {
        for (T50.G g : list) {
            java.util.List<T50.C0350s> listI0 = I0(g, iterable, z);
            if (!listI0.isEmpty()) {
                java.util.Collections.sort(listI0, m);
                U50.A0 a0E = g.E(this);
                T50.r rVar = new T50.r(g);
                for (T50.C0350s c0350s : listI0) {
                    g.V(rVar, c0350s.S0(), this, a0E);
                    c0350s.W0(0L);
                    vVar.B2(c0350s, rVar);
                    if (!c0350s.K1()) {
                        c0350s.L1();
                        y.update(1);
                    }
                }
            }
        }
    }

    @Override // W50.o
    public void c(W50.r rVar, W50.d dVar) throws java.io.IOException {
        ((T50.C0342j) dVar).d(rVar, this);
    }

    public T50.O c1() {
        return this.d.t();
    }

    @Override // e60.V, java.lang.AutoCloseable
    public void close() {
        this.i = null;
        this.g = null;
        this.h = null;
        try {
            e60.H.c(this.f);
        } finally {
            this.f = null;
        }
    }

    @Override // W50.o
    public void e(W50.r rVar, java.util.List<W50.p> list) throws java.io.IOException {
        java.util.Iterator<W50.p> it = list.iterator();
        while (it.hasNext()) {
            rVar.r(it.next());
        }
    }

    public final boolean e1(T50.AbstractC0348p.b bVar, e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        for (T50.G g : bVar.a) {
            if (g != this.i && !Q1(g) && g.F(this, abstractC0782b)) {
                this.i = g;
                return true;
            }
        }
        return false;
    }

    @Override // W50.o
    public void f(W50.r rVar, W50.p pVar, boolean z) throws java.lang.UnsupportedOperationException, java.io.IOException, H50.L {
        T50.C0350s c0350s = (T50.C0350s) pVar;
        c0350s.E.o(rVar, c0350s, z, this);
    }

    public void f2() {
        this.g = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        r6 = r5.e;
        r6.j += r2;
        r6.k += T50.AbstractC0335c.c(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int g1(T50.G g, long j, byte[] bArr, boolean z) throws java.util.zip.DataFormatException, java.io.IOException {
        long jNanoTime = java.lang.System.nanoTime();
        F1();
        E1(g, j);
        long jF = j + this.g.f(j, this.f);
        int i = 0;
        while (true) {
            int iInflate = this.f.inflate(bArr, i, bArr.length - i);
            i += iInflate;
            if (this.f.finished() || (z && i == bArr.length)) {
                break;
            }
            if (this.f.needsInput()) {
                E1(g, jF);
                jF += this.g.f(jF, this.f);
            } else if (iInflate == 0) {
                throw new java.util.zip.DataFormatException();
            }
        }
    }

    @Override // e60.V
    public void k0(boolean z) {
        this.j = z;
    }

    public java.util.zip.Inflater k1() {
        F1();
        return this.f;
    }

    @Override // e60.V
    public e60.InterfaceC0794j o() throws java.io.IOException {
        for (T50.G g : this.d.s()) {
            U50.AbstractC0394i0 abstractC0394i0W = g.w(this);
            if (abstractC0394i0W != null) {
                return new U50.C0381c(abstractC0394i0W);
            }
        }
        return null;
    }

    @Override // e60.V
    public long s(e60.AbstractC0782b abstractC0782b, int i) throws java.io.IOException {
        T50.G g = this.i;
        if (g != null && !Q1(g)) {
            long jA = this.i.A(this, abstractC0782b);
            if (0 <= jA) {
                return jA;
            }
        }
        T50.AbstractC0348p.b bVarR = this.d.r();
        long jA1 = a1(bVarR, abstractC0782b);
        if (0 <= jA1) {
            return jA1;
        }
        if (bVarR.b()) {
            long jA12 = a1(bVarR, abstractC0782b);
            if (0 <= jA12) {
                return jA12;
            }
        }
        if (i == -1) {
            throw new H50.C0260v(abstractC0782b.e(), P50.a.d().Vc);
        }
        throw new H50.C0260v(abstractC0782b.e(), i);
    }

    @Override // e60.V
    public <T extends e60.M> e60.InterfaceC0786d<T> w(java.lang.Iterable<T> iterable, boolean z) {
        java.lang.Iterable<T50.M.c<T>> iterableEmptyList;
        try {
            iterableEmptyList = F0(iterable);
            e = null;
        } catch (java.io.IOException e) {
            e = e;
            iterableEmptyList = java.util.Collections.emptyList();
        }
        return new T50.M.b(iterableEmptyList.iterator(), e);
    }

    public int w0(T50.AbstractC0335c abstractC0335c, long j, byte[] bArr, int i, int i2) throws java.io.IOException {
        if (i2 == 0) {
            return 0;
        }
        long j2 = abstractC0335c.f;
        if (0 <= j2 && j2 <= j) {
            return 0;
        }
        int i3 = i2;
        long j3 = j2;
        long j4 = j;
        int i4 = i;
        do {
            E1(abstractC0335c, j4);
            int iD = this.g.d(j4, bArr, i4, i3);
            j4 += iD;
            i4 += iD;
            i3 -= iD;
            if (j3 < 0) {
                j3 = abstractC0335c.f;
            }
            if (i3 <= 0) {
                break;
            }
        } while (j4 < j3);
        return i2 - i3;
    }

    @Override // W50.o
    /* renamed from: w1, reason: merged with bridge method [inline-methods] */
    public T50.C0350s d(e60.AbstractC0782b abstractC0782b, int i) {
        return new T50.C0350s(abstractC0782b, i);
    }

    @Override // e60.V
    public java.util.Set<e60.M> x() {
        return java.util.Collections.emptySet();
    }

    public static class c<T extends e60.M> {
        public final T a;
        public final T50.G b;
        public final long c;
        public final int d;

        public c(T t, int i, T50.G g, long j) {
            this.a = t;
            this.b = g;
            this.c = j;
            this.d = i;
        }

        public c(T t) {
            this.a = t;
            this.b = null;
            this.c = 0L;
            this.d = 0;
        }
    }
}
