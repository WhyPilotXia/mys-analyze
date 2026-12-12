package v40;

@Q30.b
/* renamed from: v40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1658g implements v40.InterfaceC1672u {
    public static final v40.C1658g a = new v40.C1658g();
    public static final char b = ';';
    public static final char c = ',';
    public static final char[] d = {b, c};

    public static boolean g(char c2, char[] cArr) {
        if (cArr != null) {
            for (char c3 : cArr) {
                if (c2 == c3) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final P30.InterfaceC0307g[] h(java.lang.String str, v40.InterfaceC1672u interfaceC1672u) throws P30.G {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Value to parse may not be null");
        }
        if (interfaceC1672u == null) {
            interfaceC1672u = a;
        }
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        return interfaceC1672u.a(c1928b, new v40.C1675x(0, str.length()));
    }

    public static final P30.InterfaceC0307g i(java.lang.String str, v40.InterfaceC1672u interfaceC1672u) throws P30.G {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Value to parse may not be null");
        }
        if (interfaceC1672u == null) {
            interfaceC1672u = a;
        }
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        return interfaceC1672u.d(c1928b, new v40.C1675x(0, str.length()));
    }

    public static final P30.E j(java.lang.String str, v40.InterfaceC1672u interfaceC1672u) throws P30.G {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Value to parse may not be null");
        }
        if (interfaceC1672u == null) {
            interfaceC1672u = a;
        }
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        return interfaceC1672u.c(c1928b, new v40.C1675x(0, str.length()));
    }

    public static final P30.E[] l(java.lang.String str, v40.InterfaceC1672u interfaceC1672u) throws P30.G {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Value to parse may not be null");
        }
        if (interfaceC1672u == null) {
            interfaceC1672u = a;
        }
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        return interfaceC1672u.b(c1928b, new v40.C1675x(0, str.length()));
    }

    @Override // v40.InterfaceC1672u
    public P30.InterfaceC0307g[] a(z40.C1928b c1928b, v40.C1675x c1675x) {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (!c1675x.a()) {
            P30.InterfaceC0307g interfaceC0307gD = d(c1928b, c1675x);
            if (interfaceC0307gD.getName().length() != 0 || interfaceC0307gD.getValue() != null) {
                arrayList.add(interfaceC0307gD);
            }
        }
        return (P30.InterfaceC0307g[]) arrayList.toArray(new P30.InterfaceC0307g[arrayList.size()]);
    }

    @Override // v40.InterfaceC1672u
    public P30.E[] b(z40.C1928b c1928b, v40.C1675x c1675x) {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        int iC = c1675x.c();
        int iD = c1675x.d();
        while (iC < iD && y40.C1889e.a(c1928b.k(iC))) {
            iC++;
        }
        c1675x.e(iC);
        if (c1675x.a()) {
            return new P30.E[0];
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (!c1675x.a()) {
            arrayList.add(c(c1928b, c1675x));
            if (c1928b.k(c1675x.c() - 1) == ',') {
                break;
            }
        }
        return (P30.E[]) arrayList.toArray(new P30.E[arrayList.size()]);
    }

    @Override // v40.InterfaceC1672u
    public P30.E c(z40.C1928b c1928b, v40.C1675x c1675x) {
        return k(c1928b, c1675x, d);
    }

    @Override // v40.InterfaceC1672u
    public P30.InterfaceC0307g d(z40.C1928b c1928b, v40.C1675x c1675x) {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        P30.E eC = c(c1928b, c1675x);
        return e(eC.getName(), eC.getValue(), (c1675x.a() || c1928b.k(c1675x.c() + (-1)) == ',') ? null : b(c1928b, c1675x));
    }

    public P30.InterfaceC0307g e(java.lang.String str, java.lang.String str2, P30.E[] eArr) {
        return new v40.C1654c(str, str2, eArr);
    }

    public P30.E f(java.lang.String str, java.lang.String str2) {
        return new v40.C1665n(str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        r5 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public P30.E k(z40.C1928b c1928b, v40.C1675x c1675x, char[] cArr) {
        boolean z;
        boolean z2;
        java.lang.String strV;
        char cK;
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        int iC = c1675x.c();
        int iC2 = c1675x.c();
        int iD = c1675x.d();
        while (true) {
            z = true;
            if (iC >= iD || (cK = c1928b.k(iC)) == '=') {
                break;
            }
            if (g(cK, cArr)) {
                z2 = true;
                break;
            }
            iC++;
        }
        if (iC == iD) {
            strV = c1928b.v(iC2, iD);
            z2 = true;
        } else {
            strV = c1928b.v(iC2, iC);
            iC++;
        }
        if (z2) {
            c1675x.e(iC);
            return f(strV, null);
        }
        int i = iC;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            if (i >= iD) {
                z = z2;
                break;
            }
            char cK2 = c1928b.k(i);
            if (cK2 == '\"' && !z3) {
                z4 = !z4;
            }
            if (!z4 && !z3 && g(cK2, cArr)) {
                break;
            }
            z3 = !z3 && z4 && cK2 == '\\';
            i++;
        }
        while (iC < i && y40.C1889e.a(c1928b.k(iC))) {
            iC++;
        }
        int i2 = i;
        while (i2 > iC && y40.C1889e.a(c1928b.k(i2 - 1))) {
            i2--;
        }
        if (i2 - iC >= 2 && c1928b.k(iC) == '\"' && c1928b.k(i2 - 1) == '\"') {
            iC++;
            i2--;
        }
        java.lang.String strU = c1928b.u(iC, i2);
        if (z) {
            i++;
        }
        c1675x.e(i);
        return f(strV, strU);
    }
}
