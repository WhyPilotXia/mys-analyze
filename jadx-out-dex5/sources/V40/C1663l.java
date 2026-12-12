package v40;

@Q30.b
/* renamed from: v40.l, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1663l implements v40.InterfaceC1674w {
    public static final v40.C1663l b = new v40.C1663l();
    public final P30.I a;

    public C1663l(P30.I i) {
        this.a = i == null ? P30.B.i : i;
    }

    public static final P30.InterfaceC0306f i(java.lang.String str, v40.InterfaceC1674w interfaceC1674w) throws P30.G {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Value to parse may not be null");
        }
        if (interfaceC1674w == null) {
            interfaceC1674w = b;
        }
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        return interfaceC1674w.b(c1928b);
    }

    public static final P30.I j(java.lang.String str, v40.InterfaceC1674w interfaceC1674w) throws P30.G {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Value to parse may not be null.");
        }
        if (interfaceC1674w == null) {
            interfaceC1674w = b;
        }
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        return interfaceC1674w.c(c1928b, new v40.C1675x(0, str.length()));
    }

    public static final P30.K k(java.lang.String str, v40.InterfaceC1674w interfaceC1674w) throws P30.G {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Value to parse may not be null.");
        }
        if (interfaceC1674w == null) {
            interfaceC1674w = b;
        }
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        return interfaceC1674w.e(c1928b, new v40.C1675x(0, str.length()));
    }

    public static final P30.L l(java.lang.String str, v40.InterfaceC1674w interfaceC1674w) throws P30.G {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Value to parse may not be null.");
        }
        if (interfaceC1674w == null) {
            interfaceC1674w = b;
        }
        z40.C1928b c1928b = new z40.C1928b(str.length());
        c1928b.c(str);
        return interfaceC1674w.d(c1928b, new v40.C1675x(0, str.length()));
    }

    @Override // v40.InterfaceC1674w
    public boolean a(z40.C1928b c1928b, v40.C1675x c1675x) {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        int iC = c1675x.c();
        java.lang.String strE = this.a.e();
        int length = strE.length();
        if (c1928b.s() < length + 4) {
            return false;
        }
        if (iC < 0) {
            iC = (c1928b.s() - 4) - length;
        } else if (iC == 0) {
            while (iC < c1928b.s() && y40.C1889e.a(c1928b.k(iC))) {
                iC++;
            }
        }
        int i = iC + length;
        if (i + 4 > c1928b.s()) {
            return false;
        }
        boolean z = true;
        for (int i2 = 0; z && i2 < length; i2++) {
            z = c1928b.k(iC + i2) == strE.charAt(i2);
        }
        if (z) {
            return c1928b.k(i) == '/';
        }
        return z;
    }

    @Override // v40.InterfaceC1674w
    public P30.InterfaceC0306f b(z40.C1928b c1928b) throws P30.G {
        return new v40.C1669r(c1928b);
    }

    @Override // v40.InterfaceC1674w
    public P30.I c(z40.C1928b c1928b, v40.C1675x c1675x) throws P30.G, java.lang.NumberFormatException {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        java.lang.String strE = this.a.e();
        int length = strE.length();
        int iC = c1675x.c();
        int iD = c1675x.d();
        m(c1928b, c1675x);
        int iC2 = c1675x.c();
        int i = iC2 + length;
        if (i + 4 > iD) {
            throw new P30.G("Not a valid protocol version: " + c1928b.u(iC, iD));
        }
        boolean z = true;
        for (int i2 = 0; z && i2 < length; i2++) {
            z = c1928b.k(iC2 + i2) == strE.charAt(i2);
        }
        if (z) {
            z = c1928b.k(i) == '/';
        }
        if (!z) {
            throw new P30.G("Not a valid protocol version: " + c1928b.u(iC, iD));
        }
        int i3 = iC2 + length + 1;
        int iP = c1928b.p(46, i3, iD);
        if (iP == -1) {
            throw new P30.G("Invalid protocol version number: " + c1928b.u(iC, iD));
        }
        try {
            int i4 = java.lang.Integer.parseInt(c1928b.v(i3, iP));
            int i5 = iP + 1;
            int iP2 = c1928b.p(32, i5, iD);
            if (iP2 == -1) {
                iP2 = iD;
            }
            try {
                int i6 = java.lang.Integer.parseInt(c1928b.v(i5, iP2));
                c1675x.e(iP2);
                return f(i4, i6);
            } catch (java.lang.NumberFormatException unused) {
                throw new P30.G("Invalid protocol minor version number: " + c1928b.u(iC, iD));
            }
        } catch (java.lang.NumberFormatException unused2) {
            throw new P30.G("Invalid protocol major version number: " + c1928b.u(iC, iD));
        }
    }

    @Override // v40.InterfaceC1674w
    public P30.L d(z40.C1928b c1928b, v40.C1675x c1675x) throws P30.G, java.lang.NumberFormatException {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        int iC = c1675x.c();
        int iD = c1675x.d();
        try {
            P30.I iC2 = c(c1928b, c1675x);
            m(c1928b, c1675x);
            int iC3 = c1675x.c();
            int iP = c1928b.p(32, iC3, iD);
            if (iP < 0) {
                iP = iD;
            }
            java.lang.String strV = c1928b.v(iC3, iP);
            for (int i = 0; i < strV.length(); i++) {
                if (!java.lang.Character.isDigit(strV.charAt(i))) {
                    throw new P30.G("Status line contains invalid status code: " + c1928b.u(iC, iD));
                }
            }
            try {
                return h(iC2, java.lang.Integer.parseInt(strV), iP < iD ? c1928b.v(iP, iD) : "");
            } catch (java.lang.NumberFormatException unused) {
                throw new P30.G("Status line contains invalid status code: " + c1928b.u(iC, iD));
            }
        } catch (java.lang.IndexOutOfBoundsException unused2) {
            throw new P30.G("Invalid status line: " + c1928b.u(iC, iD));
        }
    }

    @Override // v40.InterfaceC1674w
    public P30.K e(z40.C1928b c1928b, v40.C1675x c1675x) throws P30.G, java.lang.NumberFormatException {
        if (c1928b == null) {
            throw new java.lang.IllegalArgumentException("Char array buffer may not be null");
        }
        if (c1675x == null) {
            throw new java.lang.IllegalArgumentException("Parser cursor may not be null");
        }
        int iC = c1675x.c();
        int iD = c1675x.d();
        try {
            m(c1928b, c1675x);
            int iC2 = c1675x.c();
            int iP = c1928b.p(32, iC2, iD);
            if (iP < 0) {
                throw new P30.G("Invalid request line: " + c1928b.u(iC, iD));
            }
            java.lang.String strV = c1928b.v(iC2, iP);
            c1675x.e(iP);
            m(c1928b, c1675x);
            int iC3 = c1675x.c();
            int iP2 = c1928b.p(32, iC3, iD);
            if (iP2 < 0) {
                throw new P30.G("Invalid request line: " + c1928b.u(iC, iD));
            }
            java.lang.String strV2 = c1928b.v(iC3, iP2);
            c1675x.e(iP2);
            P30.I iC4 = c(c1928b, c1675x);
            m(c1928b, c1675x);
            if (c1675x.a()) {
                return g(strV, strV2, iC4);
            }
            throw new P30.G("Invalid request line: " + c1928b.u(iC, iD));
        } catch (java.lang.IndexOutOfBoundsException unused) {
            throw new P30.G("Invalid request line: " + c1928b.u(iC, iD));
        }
    }

    public P30.I f(int i, int i2) {
        return this.a.b(i, i2);
    }

    public P30.K g(java.lang.String str, java.lang.String str2, P30.I i) {
        return new v40.C1666o(str, str2, i);
    }

    public P30.L h(P30.I i, int i2, java.lang.String str) {
        return new v40.C1667p(i, i2, str);
    }

    public void m(z40.C1928b c1928b, v40.C1675x c1675x) {
        int iC = c1675x.c();
        int iD = c1675x.d();
        while (iC < iD && y40.C1889e.a(c1928b.k(iC))) {
            iC++;
        }
        c1675x.e(iC);
    }

    public C1663l() {
        this(null);
    }
}
