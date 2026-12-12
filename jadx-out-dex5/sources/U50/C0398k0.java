package U50;

/* renamed from: U50.k0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0398k0 extends U50.AbstractC0377a {
    public static final int l = 10;
    public final ee.m d;
    public final ee.m e;
    public final ee.m f;
    public final ee.m g;
    public final v60.C1741b<U50.C0398k0.b> h;
    public final java.util.LinkedList<U50.AbstractC0377a.C0066a> i;
    public java.util.List<U50.C0398k0.c> j;
    public final e60.N<U50.C0398k0.b> k;

    /* renamed from: U50.k0$a */
    public class a extends e60.N.b {
        public a(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
        }
    }

    /* renamed from: U50.k0$b */
    public static final class b extends e60.N.b {
        public final int l;
        public int m;

        public b(e60.AbstractC0782b abstractC0782b, int i) {
            super(abstractC0782b);
            this.l = i;
        }
    }

    /* renamed from: U50.k0$c */
    public static final class c {
        public final long a;
        public final ee.m b;
        public final int c;
        public final int d;

        public c(long j, ee.m mVar, int i, int i2) {
            this.a = j;
            this.b = mVar;
            this.c = i;
            this.d = i2;
        }

        public ee.m a() {
            return this.b;
        }

        public int b() {
            return this.d;
        }

        public long c() {
            return this.a;
        }

        public int d() {
            return this.c;
        }
    }

    public C0398k0(java.util.List<W50.p> list) {
        super(new e60.N());
        this.i = new java.util.LinkedList<>();
        this.j = new java.util.ArrayList();
        e60.N<U50.C0398k0.b> n = new e60.N<>();
        this.k = n;
        v60.C1741b<U50.C0398k0.b> c1741b = new v60.C1741b<>(list.size());
        this.h = c1741b;
        F(c1741b, n, list);
        int iMax = java.lang.Math.max(4, (c1741b.size() / 64) / 3);
        this.d = new ee.m(iMax);
        this.e = new ee.m(iMax);
        this.f = new ee.m(iMax);
        this.g = new ee.m(iMax);
        for (int i = 0; i < list.size(); i++) {
            int iU0 = list.get(i).U0();
            if (iU0 == 1) {
                this.d.x0(i);
            } else if (iU0 == 2) {
                this.e.x0(i);
            } else if (iU0 == 3) {
                this.f.x0(i);
            } else {
                if (iU0 != 4) {
                    throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().F, java.lang.String.valueOf(iU0)));
                }
                this.g.x0(i);
            }
        }
        this.d.M0();
        this.e.M0();
        this.f.M0();
        this.g.M0();
    }

    public static /* synthetic */ int C(W50.p pVar, W50.p pVar2) {
        return java.lang.Long.signum(pVar.S0() - pVar2.S0());
    }

    public static void F(v60.C1741b<U50.C0398k0.b> c1741b, e60.N<U50.C0398k0.b> n, java.util.List<W50.p> list) {
        for (int i = 0; i < list.size(); i++) {
            n.c(new U50.C0398k0.b(list.get(i), i));
        }
        java.util.Collections.sort(list, new java.util.Comparator() { // from class: U50.j0
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return U50.C0398k0.C((W50.p) obj, (W50.p) obj2);
            }
        });
        for (int i2 = 0; i2 < list.size(); i2++) {
            U50.C0398k0.b bVar = (U50.C0398k0.b) n.i(list.get(i2));
            bVar.m = i2;
            c1741b.add(bVar);
        }
    }

    public ee.m A() {
        return this.g;
    }

    public ee.m B() {
        return this.e;
    }

    public void D(W50.c cVar, e60.InterfaceC0794j.a aVar, int i) {
        ee.m mVarX = aVar.x();
        mVarX.M0();
        this.i.add(new U50.AbstractC0377a.C0066a(cVar, mVarX, null, i));
        if (this.i.size() > 10) {
            this.j.add(t(this.i.pollFirst()));
        }
        if (cVar.T0()) {
            q(cVar, aVar, i);
        }
    }

    public void E(int i) {
        n().clear();
        this.j = new java.util.ArrayList(i);
    }

    @Override // U50.AbstractC0394i0
    public int c(e60.AbstractC0782b abstractC0782b) {
        U50.C0398k0.b bVar = (U50.C0398k0.b) this.k.i(abstractC0782b);
        if (bVar == null) {
            return -1;
        }
        return bVar.m;
    }

    @Override // U50.AbstractC0377a, U50.AbstractC0394i0
    public /* bridge */ /* synthetic */ ee.m d(e60.AbstractC0782b abstractC0782b) {
        return super.d(abstractC0782b);
    }

    @Override // U50.AbstractC0394i0
    public int g() {
        return this.i.size() + this.j.size();
    }

    @Override // U50.AbstractC0394i0
    public e60.M h(int i) throws java.lang.IllegalArgumentException {
        U50.C0398k0.b bVar = this.h.get(i);
        if (bVar != null) {
            return bVar;
        }
        throw new java.lang.IllegalArgumentException();
    }

    @Override // U50.AbstractC0394i0
    public int i() {
        return this.h.size();
    }

    @Override // U50.AbstractC0394i0
    public ee.m k(ee.m mVar, int i) {
        if (i == 1) {
            return v().z(mVar);
        }
        if (i == 2) {
            return B().z(mVar);
        }
        if (i == 3) {
            return u().z(mVar);
        }
        if (i == 4) {
            return A().z(mVar);
        }
        throw new java.lang.IllegalArgumentException();
    }

    public void q(e60.AbstractC0782b abstractC0782b, e60.InterfaceC0794j.a aVar, int i) {
        r(abstractC0782b, aVar.x(), i);
    }

    public void r(e60.AbstractC0782b abstractC0782b, ee.m mVar, int i) {
        mVar.M0();
        n().c(new U50.AbstractC0377a.C0066a(abstractC0782b, mVar, null, i));
    }

    public final U50.C0398k0.c t(U50.AbstractC0377a.C0066a c0066a) {
        ee.m mVarQ0 = c0066a.Q0();
        java.util.Iterator<U50.AbstractC0377a.C0066a> it = this.i.iterator();
        ee.m mVar = mVarQ0;
        int i = 0;
        int i2 = 1;
        while (it.hasNext()) {
            ee.m mVarN0 = it.next().Q0().N0(c0066a.Q0());
            if (mVarN0.c() < mVar.c()) {
                i = i2;
                mVar = mVarN0;
            }
            i2++;
        }
        if (((U50.C0398k0.b) this.k.i(c0066a)) == null) {
            throw new java.lang.IllegalStateException();
        }
        mVar.M0();
        return new U50.C0398k0.c(r0.l, mVar, i, c0066a.T0());
    }

    public ee.m u() {
        return this.f;
    }

    public ee.m v() {
        return this.d;
    }

    public java.util.List<U50.C0398k0.c> w() {
        while (!this.i.isEmpty()) {
            this.j.add(t(this.i.pollFirst()));
        }
        java.util.Collections.reverse(this.j);
        return this.j;
    }

    public e60.N<e60.N.b> y() {
        e60.N<e60.N.b> n = new e60.N<>();
        java.util.Iterator<U50.C0398k0.b> it = this.h.iterator();
        while (it.hasNext()) {
            n.c(new U50.C0398k0.a(it.next()));
        }
        return n;
    }

    public int z() {
        return 1;
    }
}
