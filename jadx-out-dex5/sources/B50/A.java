package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class A extends B50.C<java.util.Properties> {
    public static final int f = 250;
    public static final int g = 250;
    public e60.Y c;
    public java.util.Date d;
    public p60.C1432a e;

    public A(e60.n0 n0Var) {
        super(n0Var);
        this.e = new p60.C1432a(n0Var);
    }

    public static java.util.Properties l(U50.T.a aVar) {
        java.util.Properties properties = new java.util.Properties();
        properties.put("numberOfLooseObjects", java.lang.Long.valueOf(aVar.c));
        properties.put("numberOfLooseRefs", java.lang.Long.valueOf(aVar.f));
        properties.put("numberOfPackedObjects", java.lang.Long.valueOf(aVar.a));
        properties.put("numberOfPackedRefs", java.lang.Long.valueOf(aVar.g));
        properties.put("numberOfPackFiles", java.lang.Long.valueOf(aVar.b));
        properties.put("sizeOfLooseObjects", java.lang.Long.valueOf(aVar.d));
        properties.put("sizeOfPackedObjects", java.lang.Long.valueOf(aVar.e));
        return properties;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.util.Properties call() throws C50.AbstractC0228i {
        a();
        try {
            e60.n0 n0Var = this.a;
            if (!(n0Var instanceof U50.F)) {
                if (!(n0Var instanceof T50.Y)) {
                    throw new java.lang.UnsupportedOperationException(java.text.MessageFormat.format(P50.a.d().nd, this.a.getClass().toString()));
                }
                T50.C0345m c0345m = new T50.C0345m((T50.Y) n0Var);
                c0345m.C(this.e);
                c0345m.p(this.c);
                return new java.util.Properties();
            }
            U50.T t = new U50.T((U50.F) this.a);
            t.h0(this.e);
            t.k0(this.c);
            java.util.Date date = this.d;
            if (date != null) {
                t.f0(date);
            }
            try {
                t.x();
                return l(t.D());
            } catch (java.text.ParseException e) {
                throw new C50.p(P50.a.d().T4, e);
            }
        } catch (java.io.IOException e2) {
            throw new C50.p(P50.a.d().T4, e2);
        }
    }

    public java.util.Properties f() throws C50.AbstractC0228i {
        try {
            return this.a instanceof U50.F ? l(new U50.T((U50.F) this.a).D()) : new java.util.Properties();
        } catch (java.io.IOException e) {
            throw new C50.p(P50.a.d().K2, e);
        }
    }

    public B50.A g(boolean z) {
        if (z) {
            e60.u0 u0VarZ = this.a.z();
            this.e.S(u0VarZ.s(e60.C0802s.l, e60.C0802s.A0, 250));
            this.e.V(u0VarZ.s(e60.C0802s.l, e60.C0802s.z0, 250));
            this.e.a0(false);
        } else {
            this.e = new p60.C1432a(this.a);
        }
        return this;
    }

    public B50.A h(java.util.Date date) {
        this.d = date;
        return this;
    }

    public B50.A i(boolean z) {
        if (this.e == null) {
            this.e = new p60.C1432a(this.a);
        }
        this.e.X(z);
        return this;
    }

    public B50.A j(e60.Y y) {
        this.c = y;
        return this;
    }

    public B50.A k(boolean z) {
        if (this.e == null) {
            this.e = new p60.C1432a(this.a);
        }
        this.e.Y(z);
        return this;
    }
}
