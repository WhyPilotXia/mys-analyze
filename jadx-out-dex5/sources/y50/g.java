package Y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends e60.h0 {
    public final Y50.e d;

    public g(Y50.e eVar, e60.i0 i0Var, e60.i0 i0Var2) {
        super(i0Var, i0Var2);
        this.d = eVar;
    }

    @Override // e60.h0
    public e60.i0.c b() throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(this.d.H());
            try {
                Y50.d dVar = new Y50.d(this.d);
                dVar.I(c());
                dVar.J(d(), false);
                dVar.O(o);
                e60.InterfaceC0783b0 interfaceC0783b0M = dVar.M(o.c1(), "HEAD");
                e60.InterfaceC0783b0 interfaceC0783b0M2 = dVar.M(o.c1(), this.a.i());
                if (interfaceC0783b0M2 == null) {
                    return e60.i0.c.REJECTED;
                }
                e60.InterfaceC0783b0 interfaceC0783b0J = j(interfaceC0783b0M2);
                java.util.ArrayList arrayList = new java.util.ArrayList(3);
                arrayList.add(new Y50.b(interfaceC0783b0M2, (e60.InterfaceC0783b0) null));
                arrayList.add(new Y50.b((e60.InterfaceC0783b0) null, interfaceC0783b0J));
                if (interfaceC0783b0M != null && interfaceC0783b0M.i() && interfaceC0783b0M.getTarget().getName().equals(interfaceC0783b0M2.getName())) {
                    arrayList.add(new Y50.b(interfaceC0783b0M, new e60.w0(interfaceC0783b0M.getName(), interfaceC0783b0J)));
                }
                dVar.N(o, arrayList);
                return Y50.h.S(arrayList.get(1).i(), e60.i0.c.RENAMED);
            } finally {
                o.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            th.addSuppressed(th2);
            throw null;
        }
    }

    public final e60.InterfaceC0783b0 j(e60.InterfaceC0783b0 interfaceC0783b0) {
        java.lang.String strI = this.b.i();
        if (interfaceC0783b0.i()) {
            return new e60.w0(strI, interfaceC0783b0.getTarget());
        }
        e60.M mD = interfaceC0783b0.d();
        return mD != null ? new e60.O.b(interfaceC0783b0.c(), strI, interfaceC0783b0.a(), mD) : new e60.O.a(interfaceC0783b0.c(), strI, interfaceC0783b0.a());
    }
}
