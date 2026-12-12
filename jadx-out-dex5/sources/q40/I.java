package q40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class I extends q40.C1445B {
    public I() {
        this(null, false);
    }

    public static g40.C0963e q(g40.C0963e c0963e) {
        java.lang.String strA = c0963e.a();
        for (int i = 0; i < strA.length(); i++) {
            char cCharAt = strA.charAt(i);
            if (cCharAt == '.' || cCharAt == ':') {
                return c0963e;
            }
        }
        return new g40.C0963e(strA + ".local", c0963e.c(), c0963e.b(), c0963e.d());
    }

    @Override // q40.C1445B, q40.p, g40.InterfaceC0966h
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        super.a(interfaceC0960b, q(c0963e));
    }

    @Override // q40.p, g40.InterfaceC0966h
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e != null) {
            return super.b(interfaceC0960b, q(c0963e));
        }
        throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
    }

    @Override // q40.C1445B, g40.InterfaceC0966h
    public P30.InterfaceC0306f c() {
        z40.C1928b c1928b = new z40.C1928b(40);
        c1928b.c("Cookie2");
        c1928b.c(": ");
        c1928b.c("$Version=");
        c1928b.c(java.lang.Integer.toString(getVersion()));
        return new v40.C1669r(c1928b);
    }

    @Override // q40.C1445B, g40.InterfaceC0966h
    public java.util.List<g40.InterfaceC0960b> d(P30.InterfaceC0306f interfaceC0306f, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0306f == null) {
            throw new java.lang.IllegalArgumentException("Header may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        if (interfaceC0306f.getName().equalsIgnoreCase("Set-Cookie2")) {
            return r(interfaceC0306f.a(), q(c0963e));
        }
        throw new g40.k("Unrecognized cookie header '" + interfaceC0306f.toString() + "'");
    }

    @Override // q40.C1445B, g40.InterfaceC0966h
    public int getVersion() {
        return 1;
    }

    @Override // q40.p
    public java.util.List<g40.InterfaceC0960b> l(P30.InterfaceC0307g[] interfaceC0307gArr, g40.C0963e c0963e) throws g40.k {
        return r(interfaceC0307gArr, q(c0963e));
    }

    @Override // q40.C1445B
    public void o(z40.C1928b c1928b, g40.InterfaceC0960b interfaceC0960b, int i) {
        java.lang.String strB;
        int[] ports;
        super.o(c1928b, interfaceC0960b, i);
        if (!(interfaceC0960b instanceof g40.InterfaceC0959a) || (strB = ((g40.InterfaceC0959a) interfaceC0960b).b(g40.InterfaceC0959a.d4)) == null) {
            return;
        }
        c1928b.c("; $Port");
        c1928b.c("=\"");
        if (strB.trim().length() > 0 && (ports = interfaceC0960b.getPorts()) != null) {
            int length = ports.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 > 0) {
                    c1928b.c(",");
                }
                c1928b.c(java.lang.Integer.toString(ports[i2]));
            }
        }
        c1928b.c(q20.g.g);
    }

    public final java.util.List<g40.InterfaceC0960b> r(P30.InterfaceC0307g[] interfaceC0307gArr, g40.C0963e c0963e) throws g40.k {
        java.util.ArrayList arrayList = new java.util.ArrayList(interfaceC0307gArr.length);
        for (P30.InterfaceC0307g interfaceC0307g : interfaceC0307gArr) {
            java.lang.String name = interfaceC0307g.getName();
            java.lang.String value = interfaceC0307g.getValue();
            if (name == null || name.length() == 0) {
                throw new g40.k("Cookie name may not be empty");
            }
            q40.C1449c c1449c = new q40.C1449c(name, value);
            c1449c.A(q40.p.k(c0963e));
            c1449c.z(q40.p.j(c0963e));
            c1449c.l(new int[]{c0963e.c()});
            P30.E[] parameters = interfaceC0307g.getParameters();
            java.util.HashMap map = new java.util.HashMap(parameters.length);
            for (int length = parameters.length - 1; length >= 0; length--) {
                P30.E e = parameters[length];
                map.put(e.getName().toLowerCase(java.util.Locale.ENGLISH), e);
            }
            java.util.Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                P30.E e2 = (P30.E) ((java.util.Map.Entry) it.next()).getValue();
                java.lang.String lowerCase = e2.getName().toLowerCase(java.util.Locale.ENGLISH);
                c1449c.m(lowerCase, e2.getValue());
                g40.InterfaceC0961c interfaceC0961cF = f(lowerCase);
                if (interfaceC0961cF != null) {
                    interfaceC0961cF.c(c1449c, e2.getValue());
                }
            }
            arrayList.add(c1449c);
        }
        return arrayList;
    }

    @Override // q40.C1445B
    public java.lang.String toString() {
        return W30.e.d;
    }

    public I(java.lang.String[] strArr, boolean z) {
        super(strArr, z);
        i("domain", new q40.G());
        i(g40.InterfaceC0959a.d4, new q40.H());
        i(g40.InterfaceC0959a.e4, new q40.E());
        i(g40.InterfaceC0959a.f4, new q40.F());
        i("version", new q40.K());
    }
}
