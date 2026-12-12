package n40;

@Q30.b
@java.lang.Deprecated
/* renamed from: n40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1195d implements T30.c {
    public final N30.a a = N30.i.q(getClass());
    public final T30.b b;

    public C1195d(T30.b bVar) {
        this.b = bVar;
    }

    private boolean g(R30.d dVar) {
        if (dVar == null || !dVar.b()) {
            return false;
        }
        java.lang.String strD = dVar.d();
        return strD.equalsIgnoreCase(W30.b.c) || strD.equalsIgnoreCase(W30.b.b);
    }

    @Override // T30.c
    public void a(P30.q qVar, R30.d dVar, y40.InterfaceC1890f interfaceC1890f) {
        T30.a c1198g = (T30.a) interfaceC1890f.b(X30.a.h);
        if (g(dVar)) {
            if (c1198g == null) {
                c1198g = new n40.C1198g();
                interfaceC1890f.a(X30.a.h, c1198g);
            }
            if (this.a.f()) {
                this.a.o("Caching '" + dVar.d() + "' auth scheme for " + qVar);
            }
            c1198g.c(qVar, dVar);
        }
    }

    @Override // T30.c
    public java.util.Queue<R30.b> b(java.util.Map<java.lang.String, P30.InterfaceC0306f> map, P30.q qVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws R30.o {
        if (map == null) {
            throw new java.lang.IllegalArgumentException("Map of auth challenges may not be null");
        }
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Host may not be null");
        }
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        java.util.LinkedList linkedList = new java.util.LinkedList();
        T30.i iVar = (T30.i) interfaceC1890f.b(X30.a.g);
        if (iVar == null) {
            this.a.o("Credentials provider not set in the context");
            return linkedList;
        }
        try {
            R30.d dVarB = this.b.b(map, wVar, interfaceC1890f);
            dVarB.c(map.get(dVarB.d().toLowerCase(java.util.Locale.US)));
            R30.m mVarA = iVar.a(new R30.g(qVar.a(), qVar.b(), dVarB.h(), dVarB.d()));
            if (mVarA != null) {
                linkedList.add(new R30.b(dVarB, mVarA));
            }
            return linkedList;
        } catch (R30.i e) {
            if (this.a.e()) {
                this.a.l(e.getMessage(), e);
            }
            return linkedList;
        }
    }

    @Override // T30.c
    public void c(P30.q qVar, R30.d dVar, y40.InterfaceC1890f interfaceC1890f) {
        T30.a aVar = (T30.a) interfaceC1890f.b(X30.a.h);
        if (aVar == null) {
            return;
        }
        if (this.a.f()) {
            this.a.o("Removing from cache '" + dVar.d() + "' auth scheme for " + qVar);
        }
        aVar.a(qVar);
    }

    @Override // T30.c
    public java.util.Map<java.lang.String, P30.InterfaceC0306f> d(P30.q qVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws R30.o {
        return this.b.a(wVar, interfaceC1890f);
    }

    @Override // T30.c
    public boolean e(P30.q qVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) {
        return this.b.c(wVar, interfaceC1890f);
    }

    public T30.b f() {
        return this.b;
    }
}
