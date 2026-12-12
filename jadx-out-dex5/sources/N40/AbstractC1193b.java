package n40;

@Q30.b
@java.lang.Deprecated
/* renamed from: n40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1193b implements T30.b {
    public static final java.util.List<java.lang.String> b = java.util.Collections.unmodifiableList(java.util.Arrays.asList(W30.b.d, W30.b.a, W30.b.b, W30.b.c));
    public final N30.a a = N30.i.q(getClass());

    @Override // T30.b
    public R30.d b(java.util.Map<java.lang.String, P30.InterfaceC0306f> map, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws R30.i {
        R30.d dVarA;
        R30.f fVar = (R30.f) interfaceC1890f.b(X30.a.f);
        if (fVar == null) {
            throw new java.lang.IllegalStateException("AuthScheme registry not set in HTTP context");
        }
        java.util.List<java.lang.String> listE = e(wVar, interfaceC1890f);
        if (listE == null) {
            listE = b;
        }
        if (this.a.f()) {
            this.a.o("Authentication schemes in the order of preference: " + listE);
        }
        java.util.Iterator<java.lang.String> it = listE.iterator();
        while (true) {
            if (!it.hasNext()) {
                dVarA = null;
                break;
            }
            java.lang.String next = it.next();
            if (map.get(next.toLowerCase(java.util.Locale.ENGLISH)) != null) {
                if (this.a.f()) {
                    this.a.o(next + " authentication scheme selected");
                }
                try {
                    dVarA = fVar.a(next, wVar.getParams());
                    break;
                } catch (java.lang.IllegalStateException unused) {
                    if (this.a.e()) {
                        this.a.n("Authentication scheme " + next + " not supported");
                    }
                }
            } else if (this.a.f()) {
                this.a.o("Challenge for " + next + " authentication scheme not available");
            }
        }
        if (dVarA != null) {
            return dVarA;
        }
        throw new R30.i("Unable to respond to any of these challenges: " + map);
    }

    public java.util.List<java.lang.String> d() {
        return b;
    }

    public java.util.List<java.lang.String> e(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) {
        return d();
    }

    public java.util.Map<java.lang.String, P30.InterfaceC0306f> f(P30.InterfaceC0306f[] interfaceC0306fArr) throws R30.o {
        z40.C1928b c1928b;
        int iB;
        java.util.HashMap map = new java.util.HashMap(interfaceC0306fArr.length);
        for (P30.InterfaceC0306f interfaceC0306f : interfaceC0306fArr) {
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
}
