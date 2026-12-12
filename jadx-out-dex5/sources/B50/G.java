package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class G extends B50.C<java.util.List<j60.C1055f>> {
    public java.lang.String c;

    public G(e60.n0 n0Var) {
        super(n0Var);
        this.c = e60.C0805v.F;
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.util.List<j60.C1055f> call() throws C50.AbstractC0228i {
        a();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        j60.C1057h c1057hK = j60.C1057h.k();
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.a);
            try {
                e60.InterfaceC0783b0 interfaceC0783b0J = this.a.j(this.c);
                if (interfaceC0783b0J != null) {
                    c1057hK = j60.C1057h.m(o.c1(), o.D2(interfaceC0783b0J.a()));
                }
                java.util.Iterator<j60.C1055f> it = c1057hK.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                o.close();
                return arrayList;
            } catch (java.lang.Throwable th2) {
                o.close();
                throw th2;
            }
        } catch (java.lang.Throwable th3) {
            if (0 == 0) {
                throw th3;
            }
            if (null != th3) {
                try {
                    th.addSuppressed(th3);
                } catch (java.io.IOException e) {
                    throw new C50.p(e.getMessage(), e);
                }
            }
            throw null;
        }
    }

    public B50.G f(java.lang.String str) {
        a();
        this.c = str;
        return this;
    }
}
