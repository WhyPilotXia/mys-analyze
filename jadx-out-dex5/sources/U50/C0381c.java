package U50;

/* renamed from: U50.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0381c implements e60.InterfaceC0794j {
    public static final int d = 10240;
    public final U50.AbstractC0394i0 a;
    public final U50.C0381c.e b = new U50.C0381c.e(null);
    public final int c;

    /* renamed from: U50.c$a */
    public static final class a extends e60.AbstractC0795k {
        public e60.M a;
        public int b;

        public a() {
        }

        @Override // e60.AbstractC0795k
        public e60.M a() {
            return this.a;
        }

        @Override // e60.AbstractC0795k
        public int b() {
            return this.b;
        }

        public /* synthetic */ a(U50.C0381c.a aVar) {
            this();
        }
    }

    /* renamed from: U50.c$b */
    public static final class b {
        public U50.W a;
        public U50.C0379b b;
        public U50.C0379b c;

        public b() {
            this(new ee.m());
        }

        public void a(ee.m mVar) {
            if (this.b != null || this.c != null) {
                b();
            }
            this.a = this.a.a(mVar);
        }

        public ee.m b() {
            ee.m mVarG;
            U50.C0379b c0379b = this.b;
            ee.m mVar = null;
            if (c0379b != null) {
                mVarG = c0379b.g();
                this.b = null;
            } else {
                mVarG = null;
            }
            U50.C0379b c0379b2 = this.c;
            if (c0379b2 != null) {
                ee.m mVarG2 = c0379b2.g();
                this.c = null;
                mVar = mVarG2;
            }
            if (mVarG != null) {
                d(mVarG);
            }
            if (mVar != null) {
                a(mVar);
            }
            return this.a.e();
        }

        public boolean c(int i) {
            U50.C0379b c0379b = this.c;
            if (c0379b != null && c0379b.d(i)) {
                return false;
            }
            U50.C0379b c0379b2 = this.b;
            if (c0379b2 == null || !c0379b2.d(i)) {
                return this.a.c(i);
            }
            return true;
        }

        public void d(ee.m mVar) {
            if (this.c != null) {
                b();
            }
            this.a = this.a.i(mVar);
        }

        public void e(int i) {
            U50.C0379b c0379b = this.b;
            if (c0379b != null) {
                c0379b.c(i);
            }
            if (this.a.h(i)) {
                if (this.c == null) {
                    this.c = new U50.C0379b(i + 10240);
                }
                this.c.f(i);
            }
        }

        public void f(int i) {
            U50.C0379b c0379b = this.c;
            if (c0379b != null) {
                c0379b.c(i);
            }
            if (this.b == null) {
                this.b = new U50.C0379b(i + 10240);
            }
            this.b.f(i);
        }

        public void g(ee.m mVar) {
            if (this.b != null || this.c != null) {
                b();
            }
            this.a = this.a.j(mVar);
        }

        public b(ee.m mVar) {
            this.a = new U50.W(mVar);
        }
    }

    /* renamed from: U50.c$c, reason: collision with other inner class name */
    public static final class C0067c implements e60.InterfaceC0794j.a {
        public final ee.m a;
        public final U50.C0381c b;

        /* renamed from: U50.c$c$a */
        public class a implements java.util.Iterator<e60.AbstractC0795k> {
            public final U50.C0381c.a a = new U50.C0381c.a(null);
            public int b;
            public ee.p c;
            public final /* synthetic */ ee.p e;
            public final /* synthetic */ ee.p f;
            public final /* synthetic */ ee.p g;
            public final /* synthetic */ ee.p h;

            public a(ee.p pVar, ee.p pVar2, ee.p pVar3, ee.p pVar4, ee.p pVar5) {
                this.e = pVar2;
                this.f = pVar3;
                this.g = pVar4;
                this.h = pVar5;
                this.c = pVar;
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e60.AbstractC0795k next() {
                if (!hasNext()) {
                    throw new java.util.NoSuchElementException();
                }
                int next = this.c.next();
                U50.C0381c c0381c = U50.C0381c.C0067c.this.b;
                int i = c0381c.c;
                if (next < i) {
                    this.a.b = this.b;
                    this.a.a = U50.C0381c.C0067c.this.b.a.h(next);
                } else {
                    U50.C0381c.f fVarC = c0381c.b.c(next - i);
                    this.a.b = fVarC.l;
                    this.a.a = fVarC;
                }
                return this.a;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (!this.c.hasNext()) {
                    if (this.e.hasNext()) {
                        this.b = 1;
                        this.c = this.e;
                    } else if (this.f.hasNext()) {
                        this.b = 2;
                        this.c = this.f;
                    } else if (this.g.hasNext()) {
                        this.b = 3;
                        this.c = this.g;
                    } else {
                        if (!this.h.hasNext()) {
                            return false;
                        }
                        this.b = 4;
                        this.c = this.h;
                    }
                }
                return true;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new java.lang.UnsupportedOperationException();
            }
        }

        public C0067c(ee.m mVar, U50.C0381c c0381c) {
            this.a = mVar;
            this.b = c0381c;
        }

        @Override // e60.InterfaceC0794j.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public U50.C0381c.C0067c f(e60.InterfaceC0794j.a aVar) {
            return new U50.C0381c.C0067c(this.a.D(d(aVar)), this.b);
        }

        public final ee.m d(e60.InterfaceC0794j.a aVar) {
            if (aVar instanceof U50.C0381c.C0067c) {
                U50.C0381c.C0067c c0067c = (U50.C0381c.C0067c) aVar;
                if (c0067c.b == this.b) {
                    return c0067c.a;
                }
                throw new java.lang.IllegalArgumentException();
            }
            if (!(aVar instanceof U50.C0381c.d)) {
                throw new java.lang.IllegalArgumentException();
            }
            U50.C0381c.d dVar = (U50.C0381c.d) aVar;
            if (dVar.b == this.b) {
                return dVar.a.b();
            }
            throw new java.lang.IllegalArgumentException();
        }

        public final ee.p g(int i) {
            return this.b.a.k(this.a, i).f0();
        }

        @Override // e60.InterfaceC0794j.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public U50.C0381c.C0067c a(e60.InterfaceC0794j.a aVar) {
            return new U50.C0381c.C0067c(this.a.m0(d(aVar)), this.b);
        }

        @Override // e60.InterfaceC0794j.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public U50.C0381c.C0067c e(e60.InterfaceC0794j.a aVar) {
            return new U50.C0381c.C0067c(this.a.N0(d(aVar)), this.b);
        }

        @Override // e60.InterfaceC0794j.a, java.lang.Iterable
        public java.util.Iterator<e60.AbstractC0795k> iterator() {
            return new U50.C0381c.C0067c.a(this.a.D(U50.C0381c.h(this.b.c)).f0(), g(1), g(2), g(3), g(4));
        }

        @Override // e60.InterfaceC0794j.a
        public ee.m x() {
            return this.a;
        }
    }

    /* renamed from: U50.c$d */
    public static final class d implements e60.InterfaceC0794j.b {
        public U50.C0381c.b a = new U50.C0381c.b();
        public final U50.C0381c b;

        public d(U50.C0381c c0381c) {
            this.b = c0381c;
        }

        private ee.m i(e60.InterfaceC0794j.a aVar) {
            if (aVar instanceof U50.C0381c.C0067c) {
                U50.C0381c.C0067c c0067c = (U50.C0381c.C0067c) aVar;
                if (c0067c.b == this.b) {
                    return c0067c.a;
                }
                throw new java.lang.IllegalArgumentException();
            }
            if (!(aVar instanceof U50.C0381c.d)) {
                throw new java.lang.IllegalArgumentException();
            }
            U50.C0381c.d dVar = (U50.C0381c.d) aVar;
            if (dVar.b == this.b) {
                return dVar.a.b();
            }
            throw new java.lang.IllegalArgumentException();
        }

        @Override // e60.InterfaceC0794j.b
        public void Q(e60.AbstractC0782b abstractC0782b) {
            int iD = this.b.d(abstractC0782b);
            if (iD >= 0) {
                this.a.e(iD);
            }
        }

        @Override // e60.InterfaceC0794j.b
        public e60.InterfaceC0794j.b X(e60.AbstractC0782b abstractC0782b, int i) {
            this.a.f(this.b.c(abstractC0782b, i));
            return this;
        }

        @Override // e60.InterfaceC0794j.b
        public int e1() {
            return this.a.b().e1();
        }

        @Override // e60.InterfaceC0794j.b, e60.InterfaceC0794j.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public U50.C0381c.d f(e60.InterfaceC0794j.a aVar) {
            this.a.a(i(aVar));
            return this;
        }

        @Override // e60.InterfaceC0794j.b
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public U50.C0381c.C0067c build() {
            return new U50.C0381c.C0067c(this.a.b(), this.b);
        }

        @Override // e60.InterfaceC0794j.a, java.lang.Iterable
        public java.util.Iterator<e60.AbstractC0795k> iterator() {
            return build().iterator();
        }

        @Override // e60.InterfaceC0794j.b
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public U50.C0381c I0() {
            return this.b;
        }

        @Override // e60.InterfaceC0794j.b, e60.InterfaceC0794j.a
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public U50.C0381c.d a(e60.InterfaceC0794j.a aVar) {
            this.a.d(i(aVar));
            return this;
        }

        @Override // e60.InterfaceC0794j.b, e60.InterfaceC0794j.a
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public U50.C0381c.d e(e60.InterfaceC0794j.a aVar) {
            this.a.g(i(aVar));
            return this;
        }

        @Override // e60.InterfaceC0794j.b
        public boolean o(e60.AbstractC0782b abstractC0782b) {
            int iD = this.b.d(abstractC0782b);
            return iD >= 0 && this.a.c(iD);
        }

        @Override // e60.InterfaceC0794j.b
        public boolean s(U50.AbstractC0394i0 abstractC0394i0) {
            if (!this.b.a.equals(abstractC0394i0)) {
                return false;
            }
            ee.m mVarN0 = this.a.b().N0(U50.C0381c.h(this.b.c));
            ee.p pVarF0 = mVarN0.f0();
            if (pVarF0.hasNext() && pVarF0.next() < this.b.c) {
                return false;
            }
            this.a = new U50.C0381c.b(mVarN0);
            return true;
        }

        @Override // e60.InterfaceC0794j.a
        public ee.m x() {
            return build().x();
        }
    }

    /* renamed from: U50.c$f */
    public static final class f extends e60.N.b {
        public final int l;
        public final int m;

        public f(e60.AbstractC0782b abstractC0782b, int i, int i2) {
            super(abstractC0782b);
            this.l = i;
            this.m = i2;
        }
    }

    public C0381c(U50.AbstractC0394i0 abstractC0394i0) {
        this.a = abstractC0394i0;
        this.c = abstractC0394i0.i();
    }

    public static final ee.m h(int i) {
        ee.m mVar = new ee.m();
        mVar.u(true, i / 64);
        int i2 = i % 64;
        if (i2 > 0) {
            mVar.y((1 << i2) - 1, i2);
        }
        return mVar;
    }

    public int c(e60.AbstractC0782b abstractC0782b, int i) {
        int iD = d(abstractC0782b);
        return iD < 0 ? this.b.a(abstractC0782b, i) + this.c : iD;
    }

    public int d(e60.AbstractC0782b abstractC0782b) {
        int iC = this.a.c(abstractC0782b);
        if (iC >= 0) {
            return iC;
        }
        int iB = this.b.b(abstractC0782b);
        return iB >= 0 ? iB + this.c : iB;
    }

    @Override // e60.InterfaceC0794j
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public U50.C0381c.C0067c b(e60.AbstractC0782b abstractC0782b) {
        ee.m mVarD = this.a.d(abstractC0782b);
        if (mVarD == null) {
            return null;
        }
        return new U50.C0381c.C0067c(mVarD, this);
    }

    public U50.AbstractC0394i0 f() {
        return this.a;
    }

    @Override // e60.InterfaceC0794j
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public U50.C0381c.d a() {
        return new U50.C0381c.d(this);
    }

    /* renamed from: U50.c$e */
    public static final class e {
        public final e60.N<U50.C0381c.f> a;
        public final v60.C1741b<U50.C0381c.f> b;

        public e() {
            this.a = new e60.N<>();
            this.b = new v60.C1741b<>();
        }

        public int a(e60.AbstractC0782b abstractC0782b, int i) {
            U50.C0381c.f fVar = new U50.C0381c.f(abstractC0782b, i, this.b.size());
            this.b.add(fVar);
            this.a.c(fVar);
            return fVar.m;
        }

        public int b(e60.AbstractC0782b abstractC0782b) {
            U50.C0381c.f fVar = (U50.C0381c.f) this.a.i(abstractC0782b);
            if (fVar == null) {
                return -1;
            }
            return fVar.m;
        }

        public U50.C0381c.f c(int i) {
            try {
                U50.C0381c.f fVar = this.b.get(i);
                if (fVar != null) {
                    return fVar;
                }
                throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().o8, java.lang.String.valueOf(i)));
            } catch (java.lang.IndexOutOfBoundsException e) {
                throw new java.lang.IllegalArgumentException(e);
            }
        }

        public /* synthetic */ e(U50.C0381c.e eVar) {
            this();
        }
    }
}
