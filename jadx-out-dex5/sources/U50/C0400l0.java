package U50;

/* renamed from: U50.l0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0400l0 extends U50.AbstractC0394i0 implements java.lang.Iterable<U50.C0400l0.b> {
    public final U50.AbstractC0377a c;
    public final U50.AbstractC0394i0 d;
    public final U50.C0379b e;
    public final int[] f;

    /* renamed from: U50.l0$a */
    public class a implements java.util.Iterator<U50.C0400l0.b> {
        public U50.C0400l0.b a;
        public final /* synthetic */ java.util.Iterator c;

        public a(java.util.Iterator it) {
            this.c = it;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public U50.C0400l0.b next() {
            if (!hasNext()) {
                throw new java.util.NoSuchElementException();
            }
            U50.C0400l0.b bVar = this.a;
            this.a = null;
            return bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.a == null && this.c.hasNext()) {
                U50.AbstractC0377a.C0066a c0066a = (U50.AbstractC0377a.C0066a) this.c.next();
                if (U50.C0400l0.this.d.c(c0066a) != -1) {
                    this.a = new U50.C0400l0.b(c0066a, c0066a.T0());
                }
            }
            return this.a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    /* renamed from: U50.l0$b */
    public static final class b extends e60.M {
        public final int k;

        public b(e60.AbstractC0782b abstractC0782b, int i) {
            super(abstractC0782b);
            this.k = i;
        }

        public int Q0() {
            return this.k;
        }
    }

    public C0400l0(U50.AbstractC0394i0 abstractC0394i0) {
        this.c = null;
        this.d = abstractC0394i0;
        this.e = null;
        this.f = null;
    }

    public static U50.C0400l0 n(e60.InterfaceC0794j interfaceC0794j, U50.AbstractC0394i0 abstractC0394i0) {
        if (!(interfaceC0794j instanceof U50.C0381c)) {
            return new U50.C0400l0(abstractC0394i0);
        }
        U50.AbstractC0394i0 abstractC0394i0F = ((U50.C0381c) interfaceC0794j).f();
        return !(abstractC0394i0F instanceof U50.AbstractC0377a) ? new U50.C0400l0(abstractC0394i0) : new U50.C0400l0((U50.AbstractC0377a) abstractC0394i0F, abstractC0394i0);
    }

    @Override // U50.AbstractC0394i0
    public int c(e60.AbstractC0782b abstractC0782b) {
        return this.d.c(abstractC0782b);
    }

    @Override // U50.AbstractC0394i0
    public ee.m d(e60.AbstractC0782b abstractC0782b) {
        U50.AbstractC0377a abstractC0377a;
        ee.m mVarD = this.d.d(abstractC0782b);
        if (mVarD != null || (abstractC0377a = this.c) == null) {
            return mVarD;
        }
        U50.AbstractC0377a.C0066a c0066a = (U50.AbstractC0377a.C0066a) abstractC0377a.n().i(abstractC0782b);
        if (c0066a == null || this.d.c(abstractC0782b) == -1) {
            return null;
        }
        this.e.b();
        ee.p pVarF0 = c0066a.S0().f0();
        while (pVarF0.hasNext()) {
            this.e.f(this.f[pVarF0.next()]);
        }
        ee.m mVarG = this.e.g();
        mVarG.M0();
        return mVarG;
    }

    @Override // U50.AbstractC0394i0
    public int g() {
        return 0;
    }

    @Override // U50.AbstractC0394i0
    public e60.M h(int i) throws java.lang.IllegalArgumentException {
        return this.d.h(i);
    }

    @Override // U50.AbstractC0394i0
    public int i() {
        return this.d.i();
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<U50.C0400l0.b> iterator() {
        U50.AbstractC0377a abstractC0377a = this.c;
        return abstractC0377a == null ? java.util.Collections.emptyList().iterator() : new U50.C0400l0.a(abstractC0377a.n().iterator());
    }

    @Override // U50.AbstractC0394i0
    public ee.m k(ee.m mVar, int i) {
        return this.d.k(mVar, i);
    }

    public C0400l0(U50.AbstractC0377a abstractC0377a, U50.AbstractC0394i0 abstractC0394i0) {
        this.c = abstractC0377a;
        this.d = abstractC0394i0;
        this.e = new U50.C0379b(abstractC0394i0.i());
        this.f = new int[abstractC0377a.i()];
        int i = 0;
        while (true) {
            int[] iArr = this.f;
            if (i >= iArr.length) {
                return;
            }
            iArr[i] = abstractC0394i0.c(abstractC0377a.h(i));
            i++;
        }
    }
}
