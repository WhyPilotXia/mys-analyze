package v40;

@Q30.b
/* renamed from: v40.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1662k implements v40.InterfaceC1673v {
    public static final v40.C1662k a = new v40.C1662k();

    public static final java.lang.String i(P30.InterfaceC0306f interfaceC0306f, v40.InterfaceC1673v interfaceC1673v) {
        if (interfaceC1673v == null) {
            interfaceC1673v = a;
        }
        return interfaceC1673v.a(null, interfaceC0306f).toString();
    }

    public static final java.lang.String j(P30.I i, v40.InterfaceC1673v interfaceC1673v) {
        if (interfaceC1673v == null) {
            interfaceC1673v = a;
        }
        return interfaceC1673v.c(null, i).toString();
    }

    public static final java.lang.String k(P30.K k, v40.InterfaceC1673v interfaceC1673v) {
        if (interfaceC1673v == null) {
            interfaceC1673v = a;
        }
        return interfaceC1673v.b(null, k).toString();
    }

    public static final java.lang.String l(P30.L l, v40.InterfaceC1673v interfaceC1673v) {
        if (interfaceC1673v == null) {
            interfaceC1673v = a;
        }
        return interfaceC1673v.d(null, l).toString();
    }

    @Override // v40.InterfaceC1673v
    public z40.C1928b a(z40.C1928b c1928b, P30.InterfaceC0306f interfaceC0306f) {
        if (interfaceC0306f == null) {
            throw new java.lang.IllegalArgumentException("Header may not be null");
        }
        if (interfaceC0306f instanceof P30.InterfaceC0305e) {
            return ((P30.InterfaceC0305e) interfaceC0306f).getBuffer();
        }
        z40.C1928b c1928bM = m(c1928b);
        e(c1928bM, interfaceC0306f);
        return c1928bM;
    }

    @Override // v40.InterfaceC1673v
    public z40.C1928b b(z40.C1928b c1928b, P30.K k) {
        if (k == null) {
            throw new java.lang.IllegalArgumentException("Request line may not be null");
        }
        z40.C1928b c1928bM = m(c1928b);
        f(c1928bM, k);
        return c1928bM;
    }

    @Override // v40.InterfaceC1673v
    public z40.C1928b c(z40.C1928b c1928b, P30.I i) {
        if (i == null) {
            throw new java.lang.IllegalArgumentException("Protocol version may not be null");
        }
        int iH = h(i);
        if (c1928b == null) {
            c1928b = new z40.C1928b(iH);
        } else {
            c1928b.m(iH);
        }
        c1928b.c(i.e());
        c1928b.a('/');
        c1928b.c(java.lang.Integer.toString(i.c()));
        c1928b.a('.');
        c1928b.c(java.lang.Integer.toString(i.d()));
        return c1928b;
    }

    @Override // v40.InterfaceC1673v
    public z40.C1928b d(z40.C1928b c1928b, P30.L l) {
        if (l == null) {
            throw new java.lang.IllegalArgumentException("Status line may not be null");
        }
        z40.C1928b c1928bM = m(c1928b);
        g(c1928bM, l);
        return c1928bM;
    }

    public void e(z40.C1928b c1928b, P30.InterfaceC0306f interfaceC0306f) {
        java.lang.String name = interfaceC0306f.getName();
        java.lang.String value = interfaceC0306f.getValue();
        int length = name.length() + 2;
        if (value != null) {
            length += value.length();
        }
        c1928b.m(length);
        c1928b.c(name);
        c1928b.c(": ");
        if (value != null) {
            c1928b.c(value);
        }
    }

    public void f(z40.C1928b c1928b, P30.K k) {
        java.lang.String method = k.getMethod();
        java.lang.String uri = k.getUri();
        c1928b.m(method.length() + 1 + uri.length() + 1 + h(k.a()));
        c1928b.c(method);
        c1928b.a(' ');
        c1928b.c(uri);
        c1928b.a(' ');
        c(c1928b, k.a());
    }

    public void g(z40.C1928b c1928b, P30.L l) {
        int iH = h(l.a()) + 5;
        java.lang.String strB = l.b();
        if (strB != null) {
            iH += strB.length();
        }
        c1928b.m(iH);
        c(c1928b, l.a());
        c1928b.a(' ');
        c1928b.c(java.lang.Integer.toString(l.getStatusCode()));
        c1928b.a(' ');
        if (strB != null) {
            c1928b.c(strB);
        }
    }

    public int h(P30.I i) {
        return i.e().length() + 4;
    }

    public z40.C1928b m(z40.C1928b c1928b) {
        if (c1928b == null) {
            return new z40.C1928b(64);
        }
        c1928b.l();
        return c1928b;
    }
}
