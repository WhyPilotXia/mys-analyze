package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Y extends B50.C<org.eclipse.jgit.transport.W0> {
    public java.lang.String c;
    public org.eclipse.jgit.transport.G1 d;
    public B50.Y.a e;

    public enum a {
        FETCH,
        PUSH;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static B50.Y.a[] valuesCustom() {
            B50.Y.a[] aVarArrValuesCustom = values();
            int length = aVarArrValuesCustom.length;
            B50.Y.a[] aVarArr = new B50.Y.a[length];
            java.lang.System.arraycopy(aVarArrValuesCustom, 0, aVarArr, 0, length);
            return aVarArr;
        }
    }

    public Y(e60.n0 n0Var) {
        super(n0Var);
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public org.eclipse.jgit.transport.W0 call() throws C50.AbstractC0228i {
        a();
        try {
            e60.u0 u0VarZ = this.a.z();
            org.eclipse.jgit.transport.W0 w0 = new org.eclipse.jgit.transport.W0(u0VarZ, this.c);
            if (this.e == B50.Y.a.PUSH) {
                java.util.List<org.eclipse.jgit.transport.G1> listH = w0.h();
                if (listH.size() > 1) {
                    throw new C50.p("remote.newtest.pushurl has multiple values");
                }
                if (listH.size() == 1) {
                    w0.r(listH.get(0));
                }
                w0.c(this.d);
            } else {
                java.util.List<org.eclipse.jgit.transport.G1> listM = w0.m();
                if (listM.size() > 1) {
                    throw new C50.p("remote.newtest.url has multiple values");
                }
                if (listM.size() == 1) {
                    w0.s(listM.get(0));
                }
                w0.d(this.d);
            }
            w0.D(u0VarZ);
            u0VarZ.j0();
            return w0;
        } catch (java.io.IOException e) {
            e = e;
            throw new C50.p(e.getMessage(), e);
        } catch (java.net.URISyntaxException e2) {
            e = e2;
            throw new C50.p(e.getMessage(), e);
        }
    }

    @java.lang.Deprecated
    public void f(java.lang.String str) {
        this.c = str;
    }

    @java.lang.Deprecated
    public void g(boolean z) {
        if (z) {
            k(B50.Y.a.PUSH);
        } else {
            k(B50.Y.a.FETCH);
        }
    }

    public B50.Y h(java.lang.String str) {
        this.c = str;
        return this;
    }

    public B50.Y i(org.eclipse.jgit.transport.G1 g1) {
        this.d = g1;
        return this;
    }

    @java.lang.Deprecated
    public void j(org.eclipse.jgit.transport.G1 g1) {
        this.d = g1;
    }

    public B50.Y k(B50.Y.a aVar) {
        this.e = aVar;
        return this;
    }
}
