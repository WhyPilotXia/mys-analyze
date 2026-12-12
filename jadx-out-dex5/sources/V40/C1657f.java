package v40;

@Q30.b
/* renamed from: v40.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1657f implements v40.InterfaceC1671t {
    public static final v40.C1657f a = new v40.C1657f();
    public static final java.lang.String b = " ;,:@()<>\\\"/[]?={}\t";
    public static final java.lang.String c = "\"\\";

    public static final java.lang.String j(P30.InterfaceC0307g[] interfaceC0307gArr, boolean z, v40.InterfaceC1671t interfaceC1671t) {
        if (interfaceC1671t == null) {
            interfaceC1671t = a;
        }
        return interfaceC1671t.c(null, interfaceC0307gArr, z).toString();
    }

    public static final java.lang.String k(P30.InterfaceC0307g interfaceC0307g, boolean z, v40.InterfaceC1671t interfaceC1671t) {
        if (interfaceC1671t == null) {
            interfaceC1671t = a;
        }
        return interfaceC1671t.a(null, interfaceC0307g, z).toString();
    }

    public static final java.lang.String l(P30.E e, boolean z, v40.InterfaceC1671t interfaceC1671t) {
        if (interfaceC1671t == null) {
            interfaceC1671t = a;
        }
        return interfaceC1671t.b(null, e, z).toString();
    }

    public static final java.lang.String m(P30.E[] eArr, boolean z, v40.InterfaceC1671t interfaceC1671t) {
        if (interfaceC1671t == null) {
            interfaceC1671t = a;
        }
        return interfaceC1671t.d(null, eArr, z).toString();
    }

    @Override // v40.InterfaceC1671t
    public z40.C1928b a(z40.C1928b c1928b, P30.InterfaceC0307g interfaceC0307g, boolean z) {
        if (interfaceC0307g == null) {
            throw new java.lang.IllegalArgumentException("Header element must not be null.");
        }
        int iG = g(interfaceC0307g);
        if (c1928b == null) {
            c1928b = new z40.C1928b(iG);
        } else {
            c1928b.m(iG);
        }
        c1928b.c(interfaceC0307g.getName());
        java.lang.String value = interfaceC0307g.getValue();
        if (value != null) {
            c1928b.a('=');
            e(c1928b, value, z);
        }
        int iC = interfaceC0307g.c();
        if (iC > 0) {
            for (int i = 0; i < iC; i++) {
                c1928b.c(F60.c.b);
                b(c1928b, interfaceC0307g.a(i), z);
            }
        }
        return c1928b;
    }

    @Override // v40.InterfaceC1671t
    public z40.C1928b b(z40.C1928b c1928b, P30.E e, boolean z) {
        if (e == null) {
            throw new java.lang.IllegalArgumentException("NameValuePair must not be null.");
        }
        int iH = h(e);
        if (c1928b == null) {
            c1928b = new z40.C1928b(iH);
        } else {
            c1928b.m(iH);
        }
        c1928b.c(e.getName());
        java.lang.String value = e.getValue();
        if (value != null) {
            c1928b.a('=');
            e(c1928b, value, z);
        }
        return c1928b;
    }

    @Override // v40.InterfaceC1671t
    public z40.C1928b c(z40.C1928b c1928b, P30.InterfaceC0307g[] interfaceC0307gArr, boolean z) {
        if (interfaceC0307gArr == null) {
            throw new java.lang.IllegalArgumentException("Header element array must not be null.");
        }
        int iF = f(interfaceC0307gArr);
        if (c1928b == null) {
            c1928b = new z40.C1928b(iF);
        } else {
            c1928b.m(iF);
        }
        for (int i = 0; i < interfaceC0307gArr.length; i++) {
            if (i > 0) {
                c1928b.c(org.slf4j.helpers.c.f);
            }
            a(c1928b, interfaceC0307gArr[i], z);
        }
        return c1928b;
    }

    @Override // v40.InterfaceC1671t
    public z40.C1928b d(z40.C1928b c1928b, P30.E[] eArr, boolean z) {
        if (eArr == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        int i = i(eArr);
        if (c1928b == null) {
            c1928b = new z40.C1928b(i);
        } else {
            c1928b.m(i);
        }
        for (int i2 = 0; i2 < eArr.length; i2++) {
            if (i2 > 0) {
                c1928b.c(F60.c.b);
            }
            b(c1928b, eArr[i2], z);
        }
        return c1928b;
    }

    public void e(z40.C1928b c1928b, java.lang.String str, boolean z) {
        if (!z) {
            for (int i = 0; i < str.length() && !z; i++) {
                z = n(str.charAt(i));
            }
        }
        if (z) {
            c1928b.a('\"');
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (o(cCharAt)) {
                c1928b.a('\\');
            }
            c1928b.a(cCharAt);
        }
        if (z) {
            c1928b.a('\"');
        }
    }

    public int f(P30.InterfaceC0307g[] interfaceC0307gArr) {
        if (interfaceC0307gArr == null || interfaceC0307gArr.length < 1) {
            return 0;
        }
        int length = (interfaceC0307gArr.length - 1) * 2;
        for (P30.InterfaceC0307g interfaceC0307g : interfaceC0307gArr) {
            length += g(interfaceC0307g);
        }
        return length;
    }

    public int g(P30.InterfaceC0307g interfaceC0307g) {
        if (interfaceC0307g == null) {
            return 0;
        }
        int length = interfaceC0307g.getName().length();
        java.lang.String value = interfaceC0307g.getValue();
        if (value != null) {
            length += value.length() + 3;
        }
        int iC = interfaceC0307g.c();
        if (iC > 0) {
            for (int i = 0; i < iC; i++) {
                length += h(interfaceC0307g.a(i)) + 2;
            }
        }
        return length;
    }

    public int h(P30.E e) {
        if (e == null) {
            return 0;
        }
        int length = e.getName().length();
        java.lang.String value = e.getValue();
        return value != null ? length + value.length() + 3 : length;
    }

    public int i(P30.E[] eArr) {
        if (eArr == null || eArr.length < 1) {
            return 0;
        }
        int length = (eArr.length - 1) * 2;
        for (P30.E e : eArr) {
            length += h(e);
        }
        return length;
    }

    public boolean n(char c2) {
        return b.indexOf(c2) >= 0;
    }

    public boolean o(char c2) {
        return c.indexOf(c2) >= 0;
    }
}
