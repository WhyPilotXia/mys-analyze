package B50;

/* renamed from: B50.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0200f extends B50.C<E50.b> {
    public java.lang.String c;
    public F50.b d;
    public F50.r e;
    public e60.M f;
    public java.util.Collection<e60.M> g;
    public java.lang.Boolean h;

    public C0200f(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public E50.b call() throws C50.AbstractC0228i {
        a();
        java.lang.Throwable th = null;
        try {
            E50.a aVar = new E50.a(this.a, this.c);
            try {
                F50.b bVar = this.d;
                if (bVar != null) {
                    aVar.u1(bVar);
                }
                F50.r rVar = this.e;
                if (rVar != null) {
                    aVar.B1(rVar);
                }
                java.lang.Boolean bool = this.h;
                if (bool != null) {
                    aVar.w1(bool.booleanValue());
                }
                java.util.Collection<e60.M> collection = this.g;
                if (collection != null) {
                    aVar.k1(this.f, collection);
                } else {
                    e60.M m = this.f;
                    if (m != null) {
                        aVar.U0(null, m);
                    } else {
                        aVar.F0();
                    }
                }
                E50.b bVarB = aVar.b();
                aVar.close();
                return bVarB;
            } catch (java.lang.Throwable th2) {
                aVar.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null == th3) {
                throw null;
            }
            try {
                th.addSuppressed(th3);
                throw null;
            } catch (java.io.IOException e) {
                throw new C50.p(e.getMessage(), e);
            }
            throw new C50.p(e.getMessage(), e);
        }
    }

    public B50.C0200f f(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) throws java.io.IOException {
        return g(abstractC0782b, java.util.Collections.singleton(abstractC0782b2.a0()));
    }

    public B50.C0200f g(e60.AbstractC0782b abstractC0782b, java.util.Collection<e60.M> collection) throws java.io.IOException {
        this.f = abstractC0782b.a0();
        this.g = new java.util.ArrayList(collection);
        return this;
    }

    public B50.C0200f h(F50.b bVar) {
        this.d = bVar;
        return this;
    }

    public B50.C0200f i(java.lang.String str) {
        this.c = str;
        return this;
    }

    public B50.C0200f j(boolean z) {
        this.h = java.lang.Boolean.valueOf(z);
        return this;
    }

    public B50.C0200f k(e60.AbstractC0782b abstractC0782b) {
        this.f = abstractC0782b.a0();
        return this;
    }

    public B50.C0200f l(F50.r rVar) {
        this.e = rVar;
        return this;
    }
}
