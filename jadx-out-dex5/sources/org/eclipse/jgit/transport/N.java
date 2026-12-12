package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N {
    public static final java.lang.String k = "ftp";
    public static final java.lang.String l = "http";
    public static final java.lang.String m = "followRedirects";
    public static final java.lang.String n = "maxRedirects";
    public static final java.lang.String o = "postBuffer";
    public static final java.lang.String p = "sslVerify";
    public static final java.lang.String q = "userAgent";
    public static final java.lang.String r = "extraHeader";
    public static final java.lang.String s = "cookieFile";
    public static final java.lang.String t = "saveCookies";
    public static final java.lang.String u = "cookieFileCacheLimit";
    public static final int v = 10;
    public static final java.lang.String w = "http.maxRedirects";
    public static final int x = 5;
    public static final java.lang.String z = "GIT_HTTP_USER_AGENT";
    public int a;
    public boolean b;
    public org.eclipse.jgit.transport.N.b c;
    public int d;
    public java.lang.String e;
    public java.util.List<java.lang.String> f;
    public java.lang.String g;
    public boolean h;
    public int i;
    public static final R60.c j = R60.e.l(org.eclipse.jgit.transport.N.class);
    public static final int y = new org.eclipse.jgit.transport.N.a().get().intValue();

    public class a implements java.util.function.Supplier<java.lang.Integer> {
        @Override // java.util.function.Supplier
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public java.lang.Integer get() {
            java.lang.String strM = v60.g0.i().m(org.eclipse.jgit.transport.N.w);
            int i = 5;
            if (strM == null) {
                return i;
            }
            try {
                return java.lang.Integer.valueOf(java.lang.Integer.parseUnsignedInt(strM));
            } catch (java.lang.NumberFormatException unused) {
                org.eclipse.jgit.transport.N.j.i(java.text.MessageFormat.format(P50.a.d().s6, org.eclipse.jgit.transport.N.w, strM, i));
                return i;
            }
        }
    }

    public enum b implements e60.r.a {
        TRUE("true"),
        INITIAL("initial"),
        FALSE("false");

        private final java.lang.String configValue;

        b(java.lang.String str) {
            this.configValue = str;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static org.eclipse.jgit.transport.N.b[] valuesCustom() {
            org.eclipse.jgit.transport.N.b[] bVarArrValuesCustom = values();
            int length = bVarArrValuesCustom.length;
            org.eclipse.jgit.transport.N.b[] bVarArr = new org.eclipse.jgit.transport.N.b[length];
            java.lang.System.arraycopy(bVarArrValuesCustom, 0, bVarArr, 0, length);
            return bVarArr;
        }

        @Override // e60.r.a
        public boolean matchConfigValue(java.lang.String str) {
            return this.configValue.equals(str);
        }

        @Override // e60.r.a
        public java.lang.String toConfigValue() {
            return this.configValue;
        }
    }

    public N(e60.r rVar, org.eclipse.jgit.transport.G1 g1) {
        n(rVar, g1);
    }

    public static java.lang.String p(java.lang.String str) {
        int i;
        int length = str.length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length);
        sb.append('/');
        int i2 = 0;
        if (length > 0 && str.charAt(0) == '/') {
            i2 = 1;
        }
        while (i2 < length) {
            int iIndexOf = str.indexOf(47, i2);
            if (iIndexOf < 0) {
                iIndexOf = length;
            }
            if (iIndexOf != i2 && (iIndexOf != (i = i2 + 1) || str.charAt(i2) != '.')) {
                if (iIndexOf == i2 + 2 && str.charAt(i2) == '.' && str.charAt(i) == '.') {
                    int length2 = sb.length() - 2;
                    while (length2 >= 0 && sb.charAt(length2) != '/') {
                        length2--;
                    }
                    if (length2 < 0) {
                        j.i(java.text.MessageFormat.format(P50.a.d().X4, str));
                        return null;
                    }
                    sb.setLength(length2 + 1);
                } else {
                    sb.append((java.lang.CharSequence) str, i2, java.lang.Math.min(length, iIndexOf + 1));
                }
            }
            i2 = iIndexOf + 1;
        }
        if (sb.length() > 1 && sb.charAt(sb.length() - 1) == '/' && length > 0 && str.charAt(length - 1) != '/') {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public static int q(java.lang.String str, java.lang.String str2) {
        java.lang.String strP = p(str2);
        if (strP == null || !str.startsWith(strP)) {
            return -1;
        }
        int length = str.length();
        int length2 = strP.length();
        if (length2 == length || strP.charAt(length2 - 1) == '/' || (length2 < length && str.charAt(length2) == '/')) {
            return length2;
        }
        return -1;
    }

    public final boolean b(java.lang.String str, java.lang.String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }

    public final int c(int i, java.lang.String str) {
        if (i >= 0) {
            return i;
        }
        if (k.equalsIgnoreCase(str)) {
            return 21;
        }
        return "http".equalsIgnoreCase(str) ? 80 : 443;
    }

    public final int d(java.lang.String[] strArr) {
        for (int length = strArr.length - 1; length >= 0; length--) {
            if (strArr[length] == null) {
                return length;
            }
        }
        return -1;
    }

    public final java.lang.String e(java.util.Set<java.lang.String> set, org.eclipse.jgit.transport.G1 g1) {
        boolean z2;
        int iQ;
        java.lang.String strH = g1.h();
        boolean zE = v60.e0.e(strH);
        java.lang.String str = null;
        if (!zE && (strH = p(strH)) == null) {
            return null;
        }
        int i = -1;
        boolean z3 = false;
        for (java.lang.String str2 : set) {
            try {
                org.eclipse.jgit.transport.G1 g12 = new org.eclipse.jgit.transport.G1(str2);
                if (b(g1.k(), g12.k()) && b(g1.e(), g12.e()) && c(g1.i(), g1.k()) == c(g12.i(), g12.k())) {
                    if (g12.l() == null) {
                        z2 = false;
                    } else if (g12.l().equals(g1.l())) {
                        z2 = true;
                    }
                    java.lang.String strH2 = g12.h();
                    if (v60.e0.e(strH2)) {
                        iQ = 0;
                    } else if (!zE && (iQ = q(strH, strH2)) >= 0) {
                    }
                    if (iQ > i || (!z3 && z2 && iQ >= 0 && iQ == i)) {
                        str = str2;
                        i = iQ;
                        z3 = z2;
                    }
                }
            } catch (java.net.URISyntaxException unused) {
                j.i(java.text.MessageFormat.format(P50.a.d().Y4, str2));
            }
        }
        return str;
    }

    public java.lang.String f() {
        return this.g;
    }

    public int g() {
        return this.i;
    }

    @A50.a
    public java.util.List<java.lang.String> h() {
        java.util.List<java.lang.String> list = this.f;
        return list == null ? java.util.Collections.emptyList() : list;
    }

    public org.eclipse.jgit.transport.N.b i() {
        return this.c;
    }

    public int j() {
        return this.d;
    }

    public int k() {
        return this.a;
    }

    public boolean l() {
        return this.h;
    }

    public java.lang.String m() {
        return this.e;
    }

    public final void n(e60.r rVar, org.eclipse.jgit.transport.G1 g1) {
        int iS = rVar.s("http", o, 1048576);
        boolean zP = rVar.p("http", p, true);
        org.eclipse.jgit.transport.N.b bVar = (org.eclipse.jgit.transport.N.b) rVar.r(org.eclipse.jgit.transport.N.b.valuesCustom(), "http", null, m, org.eclipse.jgit.transport.N.b.INITIAL);
        int i = y;
        int iS2 = rVar.s("http", n, i);
        int i2 = iS2 < 0 ? i : iS2;
        java.lang.String strG = rVar.G("http", null, q);
        if (strG != null) {
            strG = org.eclipse.jgit.transport.h2.a(strG);
        }
        this.e = strG;
        java.lang.String[] strArrH = rVar.H("http", null, r);
        int iD = d(strArrH) + 1;
        if (iD > 0) {
            strArrH = (java.lang.String[]) java.util.Arrays.copyOfRange(strArrH, iD, strArrH.length);
        }
        this.f = java.util.Arrays.asList(strArrH);
        this.g = rVar.G("http", null, s);
        this.h = rVar.p("http", t, false);
        this.i = rVar.s("http", u, 10);
        java.lang.String strE = e(rVar.I("http"), g1);
        if (strE != null) {
            int iT = rVar.t("http", strE, o, iS);
            zP = rVar.o("http", strE, p, zP);
            bVar = (org.eclipse.jgit.transport.N.b) rVar.r(org.eclipse.jgit.transport.N.b.valuesCustom(), "http", strE, m, bVar);
            int iT2 = rVar.t("http", strE, n, i2);
            if (iT2 >= 0) {
                i2 = iT2;
            }
            java.lang.String strG2 = rVar.G("http", strE, q);
            if (strG2 != null) {
                this.e = org.eclipse.jgit.transport.h2.a(strG2);
            }
            java.lang.String[] strArrH2 = rVar.H("http", strE, r);
            if (strArrH2.length > 0) {
                int iD2 = d(strArrH2) + 1;
                if (iD2 > 0) {
                    strArrH2 = (java.lang.String[]) java.util.Arrays.copyOfRange(strArrH2, iD2, strArrH2.length);
                }
                this.f = java.util.Arrays.asList(strArrH2);
            }
            java.lang.String strG3 = rVar.G("http", strE, s);
            if (strG3 != null) {
                this.g = strG3;
            }
            this.h = rVar.o("http", strE, t, this.h);
            iS = iT;
        }
        java.lang.String strT = v60.g0.i().t(z);
        if (!v60.e0.e(strT)) {
            this.e = org.eclipse.jgit.transport.h2.a(strT);
        }
        this.a = iS;
        this.b = zP;
        this.c = bVar;
        this.d = i2;
    }

    public boolean o() {
        return this.b;
    }

    public N(org.eclipse.jgit.transport.G1 g1) {
        try {
            n(v60.g0.i().s(), g1);
        } catch (H50.C0246g | java.io.IOException e) {
            j.b(e.getMessage(), e);
            n(new e60.r(), g1);
        }
    }
}
