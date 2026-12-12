package n40;

@Q30.b
/* renamed from: n40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1196e implements T30.c {
    public static final java.util.List<java.lang.String> e = java.util.Collections.unmodifiableList(java.util.Arrays.asList(W30.b.d, W30.b.e, W30.b.a, W30.b.b, W30.b.c));
    public final N30.a a = N30.i.q(getClass());
    public final int b;
    public final java.lang.String c;
    public final java.lang.String d;

    public C1196e(int i, java.lang.String str, java.lang.String str2) {
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    @Override // T30.c
    public void a(P30.q qVar, R30.d dVar, y40.InterfaceC1890f interfaceC1890f) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Host may not be null");
        }
        if (dVar == null) {
            throw new java.lang.IllegalArgumentException("Auth scheme may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        if (f(dVar)) {
            T30.a c1198g = (T30.a) interfaceC1890f.b(X30.a.h);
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
        R30.f fVar = (R30.f) interfaceC1890f.b(X30.a.f);
        if (fVar == null) {
            this.a.o("Auth scheme registry not set in the context");
            return linkedList;
        }
        T30.i iVar = (T30.i) interfaceC1890f.b(X30.a.g);
        if (iVar == null) {
            this.a.o("Credentials provider not set in the context");
            return linkedList;
        }
        java.util.List<java.lang.String> list = (java.util.List) wVar.getParams().a(this.d);
        if (list == null) {
            list = e;
        }
        if (this.a.f()) {
            this.a.o("Authentication schemes in the order of preference: " + list);
        }
        for (java.lang.String str : list) {
            P30.InterfaceC0306f interfaceC0306f = map.get(str.toLowerCase(java.util.Locale.US));
            if (interfaceC0306f != null) {
                try {
                    R30.d dVarA = fVar.a(str, wVar.getParams());
                    dVarA.c(interfaceC0306f);
                    R30.m mVarA = iVar.a(new R30.g(qVar.a(), qVar.b(), dVarA.h(), dVarA.d()));
                    if (mVarA != null) {
                        linkedList.add(new R30.b(dVarA, mVarA));
                    }
                } catch (java.lang.IllegalStateException unused) {
                    if (this.a.e()) {
                        this.a.n("Authentication scheme " + str + " not supported");
                    }
                }
            } else if (this.a.f()) {
                this.a.o("Challenge for " + str + " authentication scheme not available");
            }
        }
        return linkedList;
    }

    @Override // T30.c
    public void c(P30.q qVar, R30.d dVar, y40.InterfaceC1890f interfaceC1890f) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("Host may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        T30.a aVar = (T30.a) interfaceC1890f.b(X30.a.h);
        if (aVar != null) {
            if (this.a.f()) {
                this.a.o("Clearing cached auth scheme for " + qVar);
            }
            aVar.a(qVar);
        }
    }

    @Override // T30.c
    public java.util.Map<java.lang.String, P30.InterfaceC0306f> d(P30.q qVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws R30.o {
        z40.C1928b c1928b;
        int iB;
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        P30.InterfaceC0306f[] interfaceC0306fArrQ = wVar.q(this.c);
        java.util.HashMap map = new java.util.HashMap(interfaceC0306fArrQ.length);
        for (P30.InterfaceC0306f interfaceC0306f : interfaceC0306fArrQ) {
            if (interfaceC0306f instanceof P30.InterfaceC0305e) {
                P30.InterfaceC0305e interfaceC0305e = (P30.InterfaceC0305e) interfaceC0306f;
                c1928b = interfaceC0305e.getBuffer();
                iB = interfaceC0305e.b();
            } else {
                java.lang.String value = interfaceC0306f.getValue();
                if (value == null) {
                    throw new R30.o("Header value is null");
                }
                c1928b = new z40.C1928b(value.length());
                c1928b.c(value);
                iB = 0;
            }
            while (iB < c1928b.s() && y40.C1889e.a(c1928b.k(iB))) {
                iB++;
            }
            int i = iB;
            while (i < c1928b.s() && !y40.C1889e.a(c1928b.k(i))) {
                i++;
            }
            map.put(c1928b.u(iB, i).toLowerCase(java.util.Locale.US), interfaceC0306f);
        }
        return map;
    }

    @Override // T30.c
    public boolean e(P30.q qVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) {
        if (wVar != null) {
            return wVar.r().getStatusCode() == this.b;
        }
        throw new java.lang.IllegalArgumentException("HTTP response may not be null");
    }

    public boolean f(R30.d dVar) {
        if (dVar == null || !dVar.b()) {
            return false;
        }
        java.lang.String strD = dVar.d();
        return strD.equalsIgnoreCase(W30.b.c) || strD.equalsIgnoreCase(W30.b.b);
    }
}
