package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class J extends B50.C<java.lang.Iterable<m60.F>> {
    public m60.O c;
    public boolean d;
    public n60.k e;
    public final java.util.List<u60.h> f;
    public final java.util.List<u60.l> g;
    public int h;
    public int i;

    public J(e60.n0 n0Var) {
        super(n0Var);
        this.d = false;
        this.f = new java.util.ArrayList();
        this.g = new java.util.ArrayList();
        this.h = -1;
        this.i = -1;
        this.c = new m60.O(n0Var);
    }

    public B50.J e(e60.AbstractC0782b abstractC0782b) throws H50.C0260v, H50.C0253n {
        return f(true, abstractC0782b);
    }

    public final B50.J f(boolean z, e60.AbstractC0782b abstractC0782b) throws H50.C0260v, C50.p, H50.C0253n {
        a();
        try {
            if (z) {
                m60.O o = this.c;
                o.v2(o.b2(abstractC0782b));
                this.d = true;
            } else {
                m60.O o2 = this.c;
                o2.w2(o2.b2(abstractC0782b));
            }
            return this;
        } catch (H50.C0253n e) {
            throw e;
        } catch (H50.C0260v e2) {
            throw e2;
        } catch (java.io.IOException e3) {
            throw new C50.p(java.text.MessageFormat.format(P50.a.d().j4, abstractC0782b), e3);
        }
    }

    public B50.J g(java.lang.String str) {
        a();
        this.f.add(u60.h.g(str));
        return this;
    }

    public B50.J h(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2) throws H50.C0260v, H50.C0253n {
        return l(abstractC0782b).e(abstractC0782b2);
    }

    public B50.J i() throws java.io.IOException {
        m60.F fD2;
        for (e60.InterfaceC0783b0 interfaceC0783b0C : b().m0().n()) {
            if (!interfaceC0783b0C.e()) {
                interfaceC0783b0C = b().m0().C(interfaceC0783b0C);
            }
            e60.M mD = interfaceC0783b0C.d();
            if (mD == null) {
                mD = interfaceC0783b0C.a();
            }
            try {
                fD2 = this.c.D2(mD);
            } catch (H50.C0253n | H50.C0260v unused) {
                fD2 = null;
            }
            if (fD2 != null) {
                e(fD2);
            }
        }
        return this;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public java.lang.Iterable<m60.F> call() throws H50.J, C50.AbstractC0228i {
        a();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (!this.f.isEmpty()) {
            arrayList.add(u60.AbstractC1636a.g(u60.i.a(this.f), u60.l.b));
        }
        if (!this.g.isEmpty()) {
            java.util.Iterator<u60.l> it = this.g.iterator();
            while (it.hasNext()) {
                arrayList.add(u60.AbstractC1636a.g(it.next(), u60.l.b));
            }
        }
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == 1) {
                arrayList.add(u60.l.b);
            }
            this.c.T2(u60.AbstractC1636a.f(arrayList));
        }
        int i = this.i;
        if (i > -1 && this.h > -1) {
            this.c.R2(n60.AbstractC1209a.f(n60.m.e(i), n60.e.e(this.h)));
        } else if (i > -1) {
            this.c.R2(n60.m.e(i));
        } else {
            int i2 = this.h;
            if (i2 > -1) {
                this.c.R2(n60.e.e(i2));
            }
        }
        if (!this.d) {
            try {
                e60.M mA2 = this.a.A2("HEAD");
                if (mA2 == null) {
                    throw new C50.s(P50.a.d().M7);
                }
                e(mA2);
            } catch (java.io.IOException e) {
                throw new C50.p(P50.a.d().m, e);
            }
        }
        n60.k kVar = this.e;
        if (kVar != null) {
            this.c.R2(kVar);
        }
        c(false);
        return this.c;
    }

    public B50.J k(java.lang.String str) {
        a();
        this.g.add(u60.h.g(str).d());
        return this;
    }

    public B50.J l(e60.AbstractC0782b abstractC0782b) throws H50.C0260v, H50.C0253n {
        return f(false, abstractC0782b);
    }

    public B50.J m(int i) {
        a();
        this.h = i;
        return this;
    }

    public B50.J n(n60.k kVar) {
        a();
        this.e = kVar;
        return this;
    }

    public B50.J o(int i) {
        a();
        this.i = i;
        return this;
    }
}
