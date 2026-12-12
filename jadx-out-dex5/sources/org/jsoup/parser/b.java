package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends org.jsoup.parser.m {
    public static final java.lang.String[] A = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
    public static final java.lang.String[] B = {"ol", "ul"};
    public static final java.lang.String[] C = {"button"};
    public static final java.lang.String[] D = {"html", "table"};
    public static final java.lang.String[] E = {"optgroup", "option"};
    public static final java.lang.String[] F = {"dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc"};
    public static final java.lang.String[] G = {"caption", "colgroup", "dd", "dt", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final java.lang.String[] H = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", C20.f.g, "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", B50.S.F, "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};
    public static final int I = 100;
    public static final int J = 256;
    public static final int K = 12;
    public static final /* synthetic */ boolean L = false;
    public org.jsoup.parser.c m;
    public org.jsoup.parser.c n;
    public boolean o;

    @javax.annotation.Nullable
    public H60.j p;

    @javax.annotation.Nullable
    public H60.m q;

    @javax.annotation.Nullable
    public H60.j r;
    public java.util.ArrayList<H60.j> s;
    public java.util.ArrayList<org.jsoup.parser.c> t;
    public java.util.List<java.lang.String> u;
    public org.jsoup.parser.i.g v;
    public boolean w;
    public boolean x;
    public boolean y;
    public java.lang.String[] z = {null};

    private void i0(H60.p pVar, @javax.annotation.Nullable org.jsoup.parser.i iVar) {
        H60.m mVar;
        if (this.e.isEmpty()) {
            this.d.x0(pVar);
        } else if (l0() && G60.f.d(a().d2(), org.jsoup.parser.c.z.A)) {
            g0(pVar);
        } else {
            a().x0(pVar);
        }
        if (pVar instanceof H60.j) {
            H60.j jVar = (H60.j) pVar;
            if (jVar.D2().f() && (mVar = this.q) != null) {
                mVar.Q2(jVar);
            }
        }
        j(pVar, iVar);
    }

    public static boolean x0(java.util.ArrayList<H60.j> arrayList, H60.j jVar) {
        int size = arrayList.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        while (i >= i2) {
            if (arrayList.get(i) == jVar) {
                return true;
            }
            i--;
        }
        return false;
    }

    public void A(java.lang.String str) {
        G(str);
        if (!str.equals(a().d2())) {
            C(W0());
        }
        B0(str);
    }

    public void A0(java.lang.String str) {
        for (int size = this.e.size() - 1; size >= 0 && !this.e.get(size).d2().equals(str); size--) {
            this.e.remove(size);
        }
    }

    @javax.annotation.Nullable
    public org.jsoup.parser.c B() {
        if (this.t.size() <= 0) {
            return null;
        }
        return this.t.get(r0.size() - 1);
    }

    @javax.annotation.Nullable
    public H60.j B0(java.lang.String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            H60.j jVar = this.e.get(size);
            this.e.remove(size);
            if (jVar.d2().equals(str)) {
                org.jsoup.parser.i iVar = this.g;
                if (iVar instanceof org.jsoup.parser.i.g) {
                    i(jVar, iVar);
                }
                return jVar;
            }
        }
        return null;
    }

    public void C(org.jsoup.parser.c cVar) {
        if (this.a.a().c()) {
            this.a.a().add(new org.jsoup.parser.d(this.b, "Unexpected %s token [%s] when in state [%s]", this.g.s(), this.g, cVar));
        }
    }

    public void C0(java.lang.String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            H60.j jVar = this.e.get(size);
            this.e.remove(size);
            if (G60.f.d(jVar.d2(), strArr)) {
                return;
            }
        }
    }

    public void D(boolean z) {
        this.w = z;
    }

    @javax.annotation.Nullable
    public org.jsoup.parser.c D0() {
        if (this.t.size() <= 0) {
            return null;
        }
        return this.t.remove(r0.size() - 1);
    }

    public boolean E() {
        return this.w;
    }

    public int E0(H60.j jVar) {
        for (int i = 0; i < this.s.size(); i++) {
            if (jVar == this.s.get(i)) {
                return i;
            }
        }
        return -1;
    }

    public void F() {
        H(false);
    }

    public boolean F0(org.jsoup.parser.i iVar, org.jsoup.parser.c cVar) {
        this.g = iVar;
        return cVar.process(iVar, this);
    }

    public void G(java.lang.String str) {
        while (G60.f.d(a().d2(), F)) {
            if (str != null && b(str)) {
                return;
            } else {
                z0();
            }
        }
    }

    public void G0(H60.j jVar) {
        this.e.add(jVar);
    }

    public void H(boolean z) {
        java.lang.String[] strArr = z ? G : F;
        while (G60.f.d(a().d2(), strArr)) {
            z0();
        }
    }

    public void H0(H60.j jVar) {
        u(jVar);
        this.s.add(jVar);
    }

    public H60.j I(java.lang.String str) {
        for (int size = this.s.size() - 1; size >= 0; size--) {
            H60.j jVar = this.s.get(size);
            if (jVar == null) {
                return null;
            }
            if (jVar.d2().equals(str)) {
                return jVar;
            }
        }
        return null;
    }

    public void I0(org.jsoup.parser.c cVar) {
        this.t.add(cVar);
    }

    public java.lang.String J() {
        return this.f;
    }

    public void J0(H60.j jVar, int i) {
        u(jVar);
        try {
            this.s.add(i, jVar);
        } catch (java.lang.IndexOutOfBoundsException unused) {
            this.s.add(jVar);
        }
    }

    public H60.f K() {
        return this.d;
    }

    public void K0() {
        H60.j jVarQ0;
        if (this.e.size() > 256 || (jVarQ0 = q0()) == null || v0(jVarQ0)) {
            return;
        }
        int size = this.s.size();
        int i = size - 12;
        if (i < 0) {
            i = 0;
        }
        boolean z = true;
        int i2 = size - 1;
        int i3 = i2;
        while (i3 != i) {
            i3--;
            jVarQ0 = this.s.get(i3);
            if (jVarQ0 == null || v0(jVarQ0)) {
                z = false;
                break;
            }
        }
        while (true) {
            if (!z) {
                i3++;
                jVarQ0 = this.s.get(i3);
            }
            F60.f.m(jVarQ0);
            H60.j jVar = new H60.j(r(jVarQ0.d2(), this.h), null, jVarQ0.j().clone());
            a0(jVar);
            this.s.set(i3, jVar);
            if (i3 == i2) {
                return;
            } else {
                z = false;
            }
        }
    }

    @javax.annotation.Nullable
    public H60.m L() {
        return this.q;
    }

    public void L0(H60.j jVar) {
        for (int size = this.s.size() - 1; size >= 0; size--) {
            if (this.s.get(size) == jVar) {
                this.s.remove(size);
                return;
            }
        }
    }

    @javax.annotation.Nullable
    public H60.j M(java.lang.String str) {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        while (i >= i2) {
            H60.j jVar = this.e.get(i);
            if (jVar.d2().equals(str)) {
                return jVar;
            }
            i--;
        }
        return null;
    }

    public boolean M0(H60.j jVar) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (this.e.get(size) == jVar) {
                this.e.remove(size);
                return true;
            }
        }
        return false;
    }

    public H60.j N() {
        return this.p;
    }

    public H60.j N0() {
        int size = this.s.size();
        if (size > 0) {
            return this.s.remove(size - 1);
        }
        return null;
    }

    public java.util.List<java.lang.String> O() {
        return this.u;
    }

    public void O0(H60.j jVar, H60.j jVar2) {
        P0(this.s, jVar, jVar2);
    }

    public java.util.ArrayList<H60.j> P() {
        return this.e;
    }

    public final void P0(java.util.ArrayList<H60.j> arrayList, H60.j jVar, H60.j jVar2) {
        int iLastIndexOf = arrayList.lastIndexOf(jVar);
        F60.f.f(iLastIndexOf != -1);
        arrayList.set(iLastIndexOf, jVar2);
    }

    public boolean Q(java.lang.String str) {
        return T(str, C);
    }

    public void Q0(H60.j jVar, H60.j jVar2) {
        P0(this.e, jVar, jVar2);
    }

    public boolean R(java.lang.String str) {
        return T(str, B);
    }

    public void R0() {
        if (!w0("body")) {
            this.e.add(this.d.Q2());
        }
        Y0(org.jsoup.parser.c.InBody);
    }

    public boolean S(java.lang.String str) {
        return T(str, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x014a A[LOOP:0: B:10:0x0023->B:101:0x014a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x010d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x012e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean S0() {
        char c;
        int size = this.e.size();
        int i = size - 1;
        int i2 = i >= 256 ? size - 257 : 0;
        org.jsoup.parser.c cVar = this.m;
        if (this.e.size() == 0) {
            Y0(org.jsoup.parser.c.InBody);
        }
        boolean z = false;
        while (true) {
            if (i >= i2) {
                H60.j jVar = this.e.get(i);
                if (i == i2) {
                    if (this.y) {
                        jVar = this.r;
                    }
                    z = true;
                }
                java.lang.String strD2 = jVar != null ? jVar.d2() : "";
                strD2.hashCode();
                switch (strD2.hashCode()) {
                    case -1644953643:
                        if (strD2.equals("frameset")) {
                            c = 0;
                        }
                        switch (c) {
                            case 0:
                                Y0(org.jsoup.parser.c.InFrameset);
                                break;
                            case 1:
                                org.jsoup.parser.c cVarB = B();
                                F60.f.n(cVarB, "Bug: no template insertion mode on stack!");
                                Y0(cVarB);
                                break;
                            case 2:
                                Y0(org.jsoup.parser.c.InSelect);
                                break;
                            case 3:
                                Y0(org.jsoup.parser.c.InColumnGroup);
                                break;
                            case 4:
                            case 5:
                                if (!z) {
                                    Y0(org.jsoup.parser.c.InCell);
                                    break;
                                }
                                break;
                            case 6:
                                Y0(org.jsoup.parser.c.InRow);
                                break;
                            case 7:
                                Y0(org.jsoup.parser.c.InBody);
                                break;
                            case '\b':
                                if (!z) {
                                    Y0(org.jsoup.parser.c.InHead);
                                    break;
                                }
                                break;
                            case '\t':
                                Y0(this.p == null ? org.jsoup.parser.c.BeforeHead : org.jsoup.parser.c.AfterHead);
                                break;
                            case '\n':
                                Y0(org.jsoup.parser.c.InTable);
                                break;
                            case 11:
                            case '\f':
                            case '\r':
                                Y0(org.jsoup.parser.c.InTableBody);
                                break;
                            case 14:
                                Y0(org.jsoup.parser.c.InCaption);
                                break;
                        }
                        if (!z) {
                            Y0(org.jsoup.parser.c.InBody);
                            break;
                        } else {
                            i--;
                        }
                        break;
                    case -1321546630:
                        if (strD2.equals("template")) {
                            c = 1;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case -906021636:
                        if (strD2.equals("select")) {
                            c = 2;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case -636197633:
                        if (strD2.equals("colgroup")) {
                            c = 3;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 3696:
                        if (strD2.equals("td")) {
                            c = 4;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 3700:
                        if (strD2.equals("th")) {
                            c = 5;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 3710:
                        if (strD2.equals("tr")) {
                            c = 6;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 3029410:
                        if (strD2.equals("body")) {
                            c = 7;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 3198432:
                        if (strD2.equals(B50.S.F)) {
                            c = '\b';
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 3213227:
                        if (strD2.equals("html")) {
                            c = '\t';
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 110115790:
                        if (strD2.equals("table")) {
                            c = '\n';
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 110157846:
                        if (strD2.equals("tbody")) {
                            c = 11;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 110277346:
                        if (strD2.equals("tfoot")) {
                            c = '\f';
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 110326868:
                        if (strD2.equals("thead")) {
                            c = '\r';
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                    case 552573414:
                        if (strD2.equals("caption")) {
                            c = 14;
                        }
                        switch (c) {
                        }
                        if (!z) {
                        }
                        break;
                }
                c = 65535;
                switch (c) {
                }
                if (!z) {
                }
            }
        }
        return this.m != cVar;
    }

    public boolean T(java.lang.String str, java.lang.String[] strArr) {
        return W(str, A, strArr);
    }

    public void T0(H60.m mVar) {
        this.q = mVar;
    }

    public boolean U(java.lang.String[] strArr) {
        return X(strArr, A, null);
    }

    public void U0(boolean z) {
        this.x = z;
    }

    public boolean V(java.lang.String str) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            java.lang.String strD2 = this.e.get(size).d2();
            if (strD2.equals(str)) {
                return true;
            }
            if (!G60.f.d(strD2, E)) {
                return false;
            }
        }
        F60.f.c("Should not be reachable");
        return false;
    }

    public void V0(H60.j jVar) {
        this.p = jVar;
    }

    public final boolean W(java.lang.String str, java.lang.String[] strArr, java.lang.String[] strArr2) {
        java.lang.String[] strArr3 = this.z;
        strArr3[0] = str;
        return X(strArr3, strArr, strArr2);
    }

    public org.jsoup.parser.c W0() {
        return this.m;
    }

    public final boolean X(java.lang.String[] strArr, java.lang.String[] strArr2, java.lang.String[] strArr3) {
        int size = this.e.size();
        int i = size - 1;
        int i2 = i > 100 ? size + org.chromium.net.M.h4 : 0;
        while (i >= i2) {
            java.lang.String strD2 = this.e.get(i).d2();
            if (G60.f.d(strD2, strArr)) {
                return true;
            }
            if (G60.f.d(strD2, strArr2)) {
                return false;
            }
            if (strArr3 != null && G60.f.d(strD2, strArr3)) {
                return false;
            }
            i--;
        }
        return false;
    }

    public int X0() {
        return this.t.size();
    }

    public boolean Y(java.lang.String str) {
        return W(str, D, null);
    }

    public void Y0(org.jsoup.parser.c cVar) {
        this.m = cVar;
    }

    public H60.j Z(org.jsoup.parser.i.h hVar) {
        if (hVar.F() && !hVar.o.isEmpty() && hVar.o.u(this.h) > 0) {
            e("Dropped duplicate attribute(s) in tag [%s]", hVar.f);
        }
        if (!hVar.G()) {
            H60.j jVar = new H60.j(r(hVar.H(), this.h), null, this.h.c(hVar.o));
            b0(jVar, hVar);
            return jVar;
        }
        H60.j jVarE0 = e0(hVar);
        this.e.add(jVarE0);
        this.c.B(org.jsoup.parser.l.Data);
        this.c.o(this.v.o().I(jVarE0.F2()));
        return jVarE0;
    }

    public void a0(H60.j jVar) {
        i0(jVar, null);
        this.e.add(jVar);
    }

    public final void b0(H60.j jVar, @javax.annotation.Nullable org.jsoup.parser.i iVar) {
        i0(jVar, iVar);
        this.e.add(jVar);
    }

    @Override // org.jsoup.parser.m
    public org.jsoup.parser.f c() {
        return org.jsoup.parser.f.c;
    }

    public void c0(org.jsoup.parser.i.c cVar) {
        H60.j jVarA = a();
        java.lang.String strD2 = jVarA.d2();
        java.lang.String strU = cVar.u();
        H60.p cVar2 = cVar.h() ? new H60.c(strU) : g(strD2) ? new H60.e(strU) : new H60.t(strU);
        jVarA.x0(cVar2);
        j(cVar2, cVar);
    }

    public void d0(org.jsoup.parser.i.d dVar) {
        i0(new H60.d(dVar.w()), dVar);
    }

    public H60.j e0(org.jsoup.parser.i.h hVar) {
        org.jsoup.parser.h hVarR = r(hVar.H(), this.h);
        H60.j jVar = new H60.j(hVarR, null, this.h.c(hVar.o));
        i0(jVar, hVar);
        if (hVar.G()) {
            if (!hVarR.i()) {
                hVarR.o();
            } else if (!hVarR.e()) {
                this.c.w("Tag [%s] cannot be self closing; not a void tag", hVarR.l());
            }
        }
        return jVar;
    }

    @Override // org.jsoup.parser.m
    @javax.annotation.ParametersAreNonnullByDefault
    public void f(java.io.Reader reader, java.lang.String str, org.jsoup.parser.g gVar) {
        super.f(reader, str, gVar);
        this.m = org.jsoup.parser.c.Initial;
        this.n = null;
        this.o = false;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = new java.util.ArrayList<>();
        this.t = new java.util.ArrayList<>();
        this.u = new java.util.ArrayList();
        this.v = new org.jsoup.parser.i.g();
        this.w = true;
        this.x = false;
        this.y = false;
    }

    public H60.m f0(org.jsoup.parser.i.h hVar, boolean z, boolean z2) {
        H60.m mVar = new H60.m(r(hVar.H(), this.h), null, this.h.c(hVar.o));
        if (!z2 || !w0("template")) {
            T0(mVar);
        }
        i0(mVar, hVar);
        if (z) {
            this.e.add(mVar);
        }
        return mVar;
    }

    @Override // org.jsoup.parser.m
    public boolean g(java.lang.String str) {
        return str.equals("script") || str.equals("style");
    }

    public void g0(H60.p pVar) {
        H60.j jVarT;
        H60.j jVarM = M("table");
        boolean z = false;
        if (jVarM == null) {
            jVarT = this.e.get(0);
        } else if (jVarM.T() != null) {
            jVarT = jVarM.T();
            z = true;
        } else {
            jVarT = t(jVarM);
        }
        if (!z) {
            jVarT.x0(pVar);
        } else {
            F60.f.m(jVarM);
            jVarM.m(pVar);
        }
    }

    public void h0() {
        this.s.add(null);
    }

    public void j0(H60.j jVar, H60.j jVar2) {
        int iLastIndexOf = this.e.lastIndexOf(jVar);
        F60.f.f(iLastIndexOf != -1);
        this.e.add(iLastIndexOf + 1, jVar2);
    }

    public H60.j k0(java.lang.String str) {
        H60.j jVar = new H60.j(r(str, this.h), null);
        a0(jVar);
        return jVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    @Override // org.jsoup.parser.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.util.List<H60.p> l(java.lang.String str, @javax.annotation.Nullable H60.j jVar, java.lang.String str2, org.jsoup.parser.g gVar) {
        H60.j jVar2;
        this.m = org.jsoup.parser.c.Initial;
        f(new java.io.StringReader(str), str2, gVar);
        this.r = jVar;
        char c = 1;
        this.y = true;
        if (jVar != null) {
            if (jVar.S() != null) {
                this.d.l3(jVar.S().k3());
            }
            java.lang.String strD2 = jVar.d2();
            strD2.hashCode();
            switch (strD2.hashCode()) {
                case -1321546630:
                    if (!strD2.equals("template")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case -1191214428:
                    if (!strD2.equals("iframe")) {
                    }
                    break;
                case -1003243718:
                    if (strD2.equals("textarea")) {
                        c = 2;
                        break;
                    }
                    break;
                case -907685685:
                    if (strD2.equals("script")) {
                        c = 3;
                        break;
                    }
                    break;
                case 118807:
                    if (strD2.equals("xml")) {
                        c = 4;
                        break;
                    }
                    break;
                case 109780401:
                    if (strD2.equals("style")) {
                        c = 5;
                        break;
                    }
                    break;
                case 110371416:
                    if (strD2.equals("title")) {
                        c = 6;
                        break;
                    }
                    break;
                case 1192721831:
                    if (strD2.equals("noframes")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1551550924:
                    if (strD2.equals("noscript")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 1973234167:
                    if (strD2.equals("plaintext")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 2115613112:
                    if (strD2.equals("noembed")) {
                        c = '\n';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.c.B(org.jsoup.parser.l.Data);
                    I0(org.jsoup.parser.c.InTemplate);
                    break;
                case 1:
                case 4:
                case 5:
                case 7:
                case '\n':
                    this.c.B(org.jsoup.parser.l.Rawtext);
                    break;
                case 2:
                case 6:
                    this.c.B(org.jsoup.parser.l.Rcdata);
                    break;
                case 3:
                    this.c.B(org.jsoup.parser.l.ScriptData);
                    break;
                case '\b':
                    this.c.B(org.jsoup.parser.l.Data);
                    break;
                case '\t':
                    this.c.B(org.jsoup.parser.l.PLAINTEXT);
                    break;
                default:
                    this.c.B(org.jsoup.parser.l.Data);
                    break;
            }
            jVar2 = new H60.j(r(strD2, this.h), str2);
            this.d.x0(jVar2);
            this.e.add(jVar2);
            S0();
            H60.j jVarT = jVar;
            while (true) {
                if (jVarT != null) {
                    if (jVarT instanceof H60.m) {
                        this.q = (H60.m) jVarT;
                    } else {
                        jVarT = jVarT.T();
                    }
                }
            }
        } else {
            jVar2 = null;
        }
        q();
        if (jVar == null) {
            return this.d.q();
        }
        java.util.List<H60.p> listJ0 = jVar2.j0();
        if (!listJ0.isEmpty()) {
            jVar2.P1(-1, listJ0);
        }
        return jVar2.q();
    }

    public boolean l0() {
        return this.x;
    }

    @Override // org.jsoup.parser.m
    public boolean m(org.jsoup.parser.i iVar) {
        this.g = iVar;
        return this.m.process(iVar, this);
    }

    public boolean m0() {
        return this.y;
    }

    public boolean n0(H60.j jVar) {
        return x0(this.s, jVar);
    }

    public final boolean o0(H60.j jVar, H60.j jVar2) {
        return jVar.d2().equals(jVar2.d2()) && jVar.j().equals(jVar2.j());
    }

    @Override // org.jsoup.parser.m
    public /* bridge */ /* synthetic */ boolean p(java.lang.String str, H60.b bVar) {
        return super.p(str, bVar);
    }

    public boolean p0(H60.j jVar) {
        return G60.f.d(jVar.d2(), H);
    }

    public H60.j q0() {
        if (this.s.size() <= 0) {
            return null;
        }
        return this.s.get(r0.size() - 1);
    }

    public void r0() {
        this.n = this.m;
    }

    public void s0(H60.j jVar) {
        if (this.o) {
            return;
        }
        java.lang.String strB = jVar.b("href");
        if (strB.length() != 0) {
            this.f = strB;
            this.o = true;
            this.d.e0(strB);
        }
    }

    @javax.annotation.Nullable
    public H60.j t(H60.j jVar) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            if (this.e.get(size) == jVar) {
                return this.e.get(size - 1);
            }
        }
        return null;
    }

    @Override // org.jsoup.parser.m
    /* renamed from: t0, reason: merged with bridge method [inline-methods] */
    public org.jsoup.parser.b h() {
        return new org.jsoup.parser.b();
    }

    public java.lang.String toString() {
        return "TreeBuilder{currentToken=" + this.g + ", state=" + this.m + ", currentElement=" + a() + org.slf4j.helpers.i.b;
    }

    public void u(H60.j jVar) {
        int size = this.s.size();
        int i = size - 13;
        int i2 = 0;
        if (i < 0) {
            i = 0;
        }
        for (int i3 = size - 1; i3 >= i; i3--) {
            H60.j jVar2 = this.s.get(i3);
            if (jVar2 == null) {
                return;
            }
            if (o0(jVar, jVar2)) {
                i2++;
            }
            if (i2 == 3) {
                this.s.remove(i3);
                return;
            }
        }
    }

    public void u0() {
        this.u = new java.util.ArrayList();
    }

    public void v() {
        while (!this.s.isEmpty() && N0() != null) {
        }
    }

    public boolean v0(H60.j jVar) {
        return x0(this.e, jVar);
    }

    public final void w(java.lang.String... strArr) {
        for (int size = this.e.size() - 1; size >= 0; size--) {
            H60.j jVar = this.e.get(size);
            if (G60.f.c(jVar.d2(), strArr) || jVar.d2().equals("html")) {
                return;
            }
            this.e.remove(size);
        }
    }

    public boolean w0(java.lang.String str) {
        return M(str) != null;
    }

    public void x() {
        w("tbody", "tfoot", "thead", "template");
    }

    public void y() {
        w("table", "template");
    }

    public org.jsoup.parser.c y0() {
        return this.n;
    }

    public void z() {
        w("tr", "template");
    }

    public H60.j z0() {
        return this.e.remove(this.e.size() - 1);
    }
}
