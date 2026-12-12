package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k {
    public static final char u = 65533;
    public static final char[] v;
    public static final int w = 128;
    public static final int[] x = {8364, M60.a.l, 8218, P30.A.u, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, n50.C1207b.c, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, P20.a.s, 382, 376};
    public static final int y = -1;
    public static final /* synthetic */ boolean z = false;
    public final org.jsoup.parser.a a;
    public final org.jsoup.parser.e b;

    @javax.annotation.Nullable
    public java.lang.String o;

    @javax.annotation.Nullable
    public java.lang.String p;
    public int q;
    public org.jsoup.parser.l c = org.jsoup.parser.l.Data;

    @javax.annotation.Nullable
    public org.jsoup.parser.i d = null;
    public boolean e = false;

    @javax.annotation.Nullable
    public java.lang.String f = null;
    public final java.lang.StringBuilder g = new java.lang.StringBuilder(1024);
    public java.lang.StringBuilder h = new java.lang.StringBuilder(1024);
    public org.jsoup.parser.i.h i = new org.jsoup.parser.i.h();
    public org.jsoup.parser.i.g j = new org.jsoup.parser.i.g();
    public org.jsoup.parser.i.AbstractC0159i k = this.i;
    public org.jsoup.parser.i.c l = new org.jsoup.parser.i.c();
    public org.jsoup.parser.i.e m = new org.jsoup.parser.i.e();
    public org.jsoup.parser.i.d n = new org.jsoup.parser.i.d();
    public int r = -1;
    public final int[] s = new int[1];
    public final int[] t = new int[2];

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[org.jsoup.parser.l.values().length];
            a = iArr;
            try {
                iArr[org.jsoup.parser.l.TagOpen.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[org.jsoup.parser.l.Data.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        v = cArr;
        java.util.Arrays.sort(cArr);
    }

    public k(org.jsoup.parser.a aVar, org.jsoup.parser.e eVar) {
        this.a = aVar;
        this.b = eVar;
    }

    public org.jsoup.parser.i A() {
        while (!this.e) {
            this.c.read(this, this.a);
        }
        java.lang.StringBuilder sb = this.g;
        if (sb.length() != 0) {
            java.lang.String string = sb.toString();
            sb.delete(0, sb.length());
            org.jsoup.parser.i.c cVarT = this.l.t(string);
            this.f = null;
            return cVarT;
        }
        java.lang.String str = this.f;
        if (str == null) {
            this.e = false;
            return this.d;
        }
        org.jsoup.parser.i.c cVarT2 = this.l.t(str);
        this.f = null;
        return cVarT2;
    }

    public void B(org.jsoup.parser.l lVar) {
        int i = org.jsoup.parser.k.a.a[lVar.ordinal()];
        if (i == 1) {
            this.q = this.a.Q();
        } else if (i == 2 && this.r == -1) {
            this.r = this.a.Q();
        }
        this.c = lVar;
    }

    public java.lang.String C(boolean z2) throws java.io.IOException {
        java.lang.StringBuilder sbB = G60.f.b();
        while (!this.a.x()) {
            sbB.append(this.a.p('&'));
            if (this.a.G('&')) {
                this.a.g();
                int[] iArrE = e(null, z2);
                if (iArrE == null || iArrE.length == 0) {
                    sbB.append('&');
                } else {
                    sbB.appendCodePoint(iArrE[0]);
                    if (iArrE.length == 2) {
                        sbB.appendCodePoint(iArrE[1]);
                    }
                }
            }
        }
        return G60.f.q(sbB);
    }

    public void a(org.jsoup.parser.l lVar) {
        B(lVar);
        this.a.a();
    }

    @javax.annotation.Nullable
    public java.lang.String b() {
        return this.o;
    }

    public java.lang.String c() {
        if (this.p == null) {
            this.p = "</" + this.o;
        }
        return this.p;
    }

    public final void d(java.lang.String str, java.lang.Object... objArr) {
        if (this.b.c()) {
            this.b.add(new org.jsoup.parser.d(this.a, java.lang.String.format("Invalid character reference: " + str, objArr)));
        }
    }

    @javax.annotation.Nullable
    public int[] e(@javax.annotation.Nullable java.lang.Character ch, boolean z2) {
        int iIntValue;
        if (this.a.x()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.a.v()) || this.a.J(v)) {
            return null;
        }
        int[] iArr = this.s;
        this.a.D();
        if (this.a.E("#")) {
            boolean zF = this.a.F("X");
            org.jsoup.parser.a aVar = this.a;
            java.lang.String strK = zF ? aVar.k() : aVar.j();
            if (strK.length() == 0) {
                d("numeric reference with no numerals", new java.lang.Object[0]);
                this.a.T();
                return null;
            }
            this.a.X();
            if (!this.a.E(";")) {
                d("missing semicolon on [&#%s]", strK);
            }
            try {
                iIntValue = java.lang.Integer.valueOf(strK, zF ? 16 : 10).intValue();
            } catch (java.lang.NumberFormatException unused) {
                iIntValue = -1;
            }
            if (iIntValue == -1 || ((iIntValue >= 55296 && iIntValue <= 57343) || iIntValue > 1114111)) {
                d("character [%s] outside of valid range", java.lang.Integer.valueOf(iIntValue));
                iArr[0] = 65533;
            } else {
                if (iIntValue >= 128) {
                    int[] iArr2 = x;
                    if (iIntValue < iArr2.length + 128) {
                        d("character [%s] is not a valid unicode code point", java.lang.Integer.valueOf(iIntValue));
                        iIntValue = iArr2[iIntValue - 128];
                    }
                }
                iArr[0] = iIntValue;
            }
            return iArr;
        }
        java.lang.String strM = this.a.m();
        boolean zG = this.a.G(v40.C1658g.b);
        if (!H60.k.i(strM) && (!H60.k.j(strM) || !zG)) {
            this.a.T();
            if (zG) {
                d("invalid named reference [%s]", strM);
            }
            return null;
        }
        if (z2 && (this.a.N() || this.a.L() || this.a.I('=', Y30.f.h, '_'))) {
            this.a.T();
            return null;
        }
        this.a.X();
        if (!this.a.E(";")) {
            d("missing semicolon on [&%s]", strM);
        }
        int iD = H60.k.d(strM, this.t);
        if (iD == 1) {
            iArr[0] = this.t[0];
            return iArr;
        }
        if (iD == 2) {
            return this.t;
        }
        F60.f.c("Unexpected characters returned for " + strM);
        return this.t;
    }

    public void f() {
        this.n.o();
        this.n.g = true;
    }

    public void g() {
        this.n.o();
    }

    public void h() {
        this.m.o();
    }

    public org.jsoup.parser.i.AbstractC0159i i(boolean z2) {
        org.jsoup.parser.i.AbstractC0159i abstractC0159iO = z2 ? this.i.o() : this.j.o();
        this.k = abstractC0159iO;
        return abstractC0159iO;
    }

    public void j() {
        org.jsoup.parser.i.p(this.h);
    }

    public boolean k() {
        return true;
    }

    public void l(char c) {
        if (this.f == null) {
            this.f = java.lang.String.valueOf(c);
        } else {
            if (this.g.length() == 0) {
                this.g.append(this.f);
            }
            this.g.append(c);
        }
        this.l.r(this.r);
        this.l.g(this.a.Q());
    }

    public void m(java.lang.String str) {
        if (this.f == null) {
            this.f = str;
        } else {
            if (this.g.length() == 0) {
                this.g.append(this.f);
            }
            this.g.append(str);
        }
        this.l.r(this.r);
        this.l.g(this.a.Q());
    }

    public void n(java.lang.StringBuilder sb) {
        if (this.f == null) {
            this.f = sb.toString();
        } else {
            if (this.g.length() == 0) {
                this.g.append(this.f);
            }
            this.g.append((java.lang.CharSequence) sb);
        }
        this.l.r(this.r);
        this.l.g(this.a.Q());
    }

    public void o(org.jsoup.parser.i iVar) {
        F60.f.d(this.e);
        this.d = iVar;
        this.e = true;
        iVar.r(this.q);
        iVar.g(this.a.Q());
        this.r = -1;
        org.jsoup.parser.i.j jVar = iVar.a;
        if (jVar == org.jsoup.parser.i.j.StartTag) {
            this.o = ((org.jsoup.parser.i.h) iVar).e;
            this.p = null;
        } else if (jVar == org.jsoup.parser.i.j.EndTag) {
            org.jsoup.parser.i.g gVar = (org.jsoup.parser.i.g) iVar;
            if (gVar.F()) {
                w("Attributes incorrectly present on end tag [/%s]", gVar.K());
            }
        }
    }

    public void p(char[] cArr) {
        m(java.lang.String.valueOf(cArr));
    }

    public void q(int[] iArr) {
        m(new java.lang.String(iArr, 0, iArr.length));
    }

    public void r() {
        o(this.n);
    }

    public void s() {
        o(this.m);
    }

    public void t() {
        this.k.D();
        o(this.k);
    }

    public void u(org.jsoup.parser.l lVar) {
        if (this.b.c()) {
            this.b.add(new org.jsoup.parser.d(this.a, "Unexpectedly reached end of file (EOF) in input state [%s]", lVar));
        }
    }

    public void v(java.lang.String str) {
        if (this.b.c()) {
            this.b.add(new org.jsoup.parser.d(this.a, str));
        }
    }

    public void w(java.lang.String str, java.lang.Object... objArr) {
        if (this.b.c()) {
            this.b.add(new org.jsoup.parser.d(this.a, str, objArr));
        }
    }

    public void x(org.jsoup.parser.l lVar) {
        if (this.b.c()) {
            org.jsoup.parser.e eVar = this.b;
            org.jsoup.parser.a aVar = this.a;
            eVar.add(new org.jsoup.parser.d(aVar, "Unexpected character '%s' in input state [%s]", java.lang.Character.valueOf(aVar.v()), lVar));
        }
    }

    public org.jsoup.parser.l y() {
        return this.c;
    }

    public boolean z() {
        return this.o != null && this.k.H().equalsIgnoreCase(this.o);
    }
}
