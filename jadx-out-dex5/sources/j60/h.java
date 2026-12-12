package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h {
    public static final java.lang.String[] d = {",", ">", R60.h.Y1, "~", org.eclipse.jgit.transport.M.c};
    public static final java.lang.String[] e = {"=", "!=", "^=", "$=", "*=", "~="};
    public static final java.util.regex.Pattern f = java.util.regex.Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
    public static final java.util.regex.Pattern g = java.util.regex.Pattern.compile("([+-])?(\\d+)");
    public static final /* synthetic */ boolean h = false;
    public final org.jsoup.parser.j a;
    public final java.lang.String b;
    public final java.util.List<J60.d> c = new java.util.ArrayList();

    public h(java.lang.String str) {
        F60.f.j(str);
        java.lang.String strTrim = str.trim();
        this.b = strTrim;
        this.a = new org.jsoup.parser.j(strTrim);
    }

    public static J60.d v(java.lang.String str) {
        try {
            return new J60.h(str).u();
        } catch (java.lang.IllegalArgumentException e2) {
            throw new J60.i.a(e2.getMessage());
        }
    }

    public final void a() {
        this.c.add(new J60.d.C0275a());
    }

    public final void b() {
        org.jsoup.parser.j jVar = new org.jsoup.parser.j(this.a.c('[', ']'));
        java.lang.String strK = jVar.k(e);
        F60.f.j(strK);
        jVar.m();
        if (jVar.o()) {
            if (strK.startsWith("^")) {
                this.c.add(new J60.d.C0042d(strK.substring(1)));
                return;
            } else {
                this.c.add(new J60.d.C0276b(strK));
                return;
            }
        }
        if (jVar.p("=")) {
            this.c.add(new J60.d.C0278e(strK, jVar.v()));
            return;
        }
        if (jVar.p("!=")) {
            this.c.add(new J60.d.C0282i(strK, jVar.v()));
            return;
        }
        if (jVar.p("^=")) {
            this.c.add(new J60.d.C0283j(strK, jVar.v()));
            return;
        }
        if (jVar.p("$=")) {
            this.c.add(new J60.d.C0280g(strK, jVar.v()));
        } else if (jVar.p("*=")) {
            this.c.add(new J60.d.C0279f(strK, jVar.v()));
        } else {
            if (!jVar.p("~=")) {
                throw new J60.i.a("Could not parse attribute query '%s': unexpected token at '%s'", this.b, jVar.v());
            }
            this.c.add(new J60.d.C0281h(strK, java.util.regex.Pattern.compile(jVar.v())));
        }
    }

    public final void c() {
        java.lang.String strH = this.a.h();
        F60.f.j(strH);
        this.c.add(new J60.d.C0284k(strH.trim()));
    }

    public final void d() {
        java.lang.String strH = this.a.h();
        F60.f.j(strH);
        this.c.add(new J60.d.r(strH));
    }

    public final void e() {
        java.lang.String strB = G60.d.b(this.a.i());
        F60.f.j(strB);
        if (strB.startsWith("*|")) {
            this.c.add(new J60.b.C0041b(new J60.d.N(strB.substring(2)), new J60.d.O(strB.replace("*|", ":"))));
        } else {
            if (strB.contains("|")) {
                strB = strB.replace("|", ":");
            }
            this.c.add(new J60.d.N(strB));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(char c) {
        J60.d aVar;
        J60.d dVar;
        boolean z;
        J60.d aVar2;
        J60.d dVar2;
        J60.b.C0041b c0041b;
        this.a.m();
        J60.d dVarV = v(h());
        if (this.c.size() == 1) {
            aVar = this.c.get(0);
            if ((aVar instanceof J60.b.C0041b) && c != ',') {
                z = true;
                dVar = aVar;
                aVar = ((J60.b.C0041b) aVar).c();
            }
            this.c.clear();
            if (c != ' ') {
                aVar2 = new J60.b.a(new J60.j.e(aVar), dVarV);
            } else if (c == '>') {
                aVar2 = new J60.b.a(new J60.j.b(aVar), dVarV);
            } else if (c == '~') {
                aVar2 = new J60.b.a(new J60.j.f(aVar), dVarV);
            } else {
                if (c != '+') {
                    if (c != ',') {
                        throw new J60.i.a("Unknown combinator '%s'", java.lang.Character.valueOf(c));
                    }
                    if (aVar instanceof J60.b.C0041b) {
                        c0041b = (J60.b.C0041b) aVar;
                    } else {
                        J60.b.C0041b c0041b2 = new J60.b.C0041b();
                        c0041b2.e(aVar);
                        c0041b = c0041b2;
                    }
                    c0041b.e(dVarV);
                    dVar2 = c0041b;
                    if (z) {
                        ((J60.b.C0041b) dVar).b(dVar2);
                    } else {
                        dVar = dVar2;
                    }
                    this.c.add(dVar);
                }
                aVar2 = new J60.b.a(new J60.j.c(aVar), dVarV);
            }
            dVar2 = aVar2;
            if (z) {
            }
            this.c.add(dVar);
        }
        aVar = new J60.b.a(this.c);
        dVar = aVar;
        z = false;
        this.c.clear();
        if (c != ' ') {
        }
        dVar2 = aVar2;
        if (z) {
        }
        this.c.add(dVar);
    }

    public final int g() {
        java.lang.String strTrim = this.a.d(")").trim();
        F60.f.g(G60.f.i(strTrim), "Index must be numeric");
        return java.lang.Integer.parseInt(strTrim);
    }

    public final java.lang.String h() {
        java.lang.StringBuilder sbB = G60.f.b();
        while (!this.a.o()) {
            if (this.a.q("(")) {
                sbB.append("(");
                sbB.append(this.a.c('(', ')'));
                sbB.append(")");
            } else if (this.a.q("[")) {
                sbB.append("[");
                sbB.append(this.a.c('[', ']'));
                sbB.append("]");
            } else if (!this.a.s(d)) {
                sbB.append(this.a.f());
            } else {
                if (sbB.length() > 0) {
                    break;
                }
                this.a.f();
            }
        }
        return G60.f.q(sbB);
    }

    public final void i(boolean z) {
        java.lang.String str = z ? ":containsOwn" : ":contains";
        this.a.g(str);
        java.lang.String strX = org.jsoup.parser.j.x(this.a.c('(', ')'));
        F60.f.k(strX, str + "(text) query must not be empty");
        this.c.add(z ? new J60.d.C0286m(strX) : new J60.d.C0287n(strX));
    }

    public final void j() {
        this.a.g(":containsData");
        java.lang.String strX = org.jsoup.parser.j.x(this.a.c('(', ')'));
        F60.f.k(strX, ":containsData(text) query must not be empty");
        this.c.add(new J60.d.C0285l(strX));
    }

    public final void k(boolean z) {
        java.lang.String str = z ? ":containsWholeOwnText" : ":containsWholeText";
        this.a.g(str);
        java.lang.String strX = org.jsoup.parser.j.x(this.a.c('(', ')'));
        F60.f.k(strX, str + "(text) query must not be empty");
        this.c.add(z ? new J60.d.C0288o(strX) : new J60.d.p(strX));
    }

    public final void l(boolean z, boolean z2) throws java.lang.NumberFormatException {
        java.lang.String strB = G60.d.b(this.a.d(")"));
        java.util.regex.Matcher matcher = f.matcher(strB);
        java.util.regex.Matcher matcher2 = g.matcher(strB);
        int i = 2;
        int i2 = 1;
        if (!"odd".equals(strB)) {
            if ("even".equals(strB)) {
                i2 = 0;
            } else if (matcher.matches()) {
                int i3 = matcher.group(3) != null ? java.lang.Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                i2 = matcher.group(4) != null ? java.lang.Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                i = i3;
            } else {
                if (!matcher2.matches()) {
                    throw new J60.i.a("Could not parse nth-index '%s': unexpected format", strB);
                }
                i2 = java.lang.Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i = 0;
            }
        }
        if (z2) {
            if (z) {
                this.c.add(new J60.d.D(i, i2));
                return;
            } else {
                this.c.add(new J60.d.E(i, i2));
                return;
            }
        }
        if (z) {
            this.c.add(new J60.d.C(i, i2));
        } else {
            this.c.add(new J60.d.B(i, i2));
        }
    }

    public final void m() throws java.lang.NumberFormatException {
        if (this.a.p("#")) {
            d();
            return;
        }
        if (this.a.p(".")) {
            c();
            return;
        }
        if (this.a.u() || this.a.q("*|")) {
            e();
            return;
        }
        if (this.a.q("[")) {
            b();
            return;
        }
        if (this.a.p(R60.h.X1)) {
            a();
            return;
        }
        if (this.a.p(":lt(")) {
            q();
            return;
        }
        if (this.a.p(":gt(")) {
            p();
            return;
        }
        if (this.a.p(":eq(")) {
            o();
            return;
        }
        if (this.a.q(":has(")) {
            n();
            return;
        }
        if (this.a.q(":contains(")) {
            i(false);
            return;
        }
        if (this.a.q(":containsOwn(")) {
            i(true);
            return;
        }
        if (this.a.q(":containsWholeText(")) {
            k(false);
            return;
        }
        if (this.a.q(":containsWholeOwnText(")) {
            k(true);
            return;
        }
        if (this.a.q(":containsData(")) {
            j();
            return;
        }
        if (this.a.q(":matches(")) {
            r(false);
            return;
        }
        if (this.a.q(":matchesOwn(")) {
            r(true);
            return;
        }
        if (this.a.q(":matchesWholeText(")) {
            s(false);
            return;
        }
        if (this.a.q(":matchesWholeOwnText(")) {
            s(true);
            return;
        }
        if (this.a.q(":not(")) {
            t();
            return;
        }
        if (this.a.p(":nth-child(")) {
            l(false, false);
            return;
        }
        if (this.a.p(":nth-last-child(")) {
            l(true, false);
            return;
        }
        if (this.a.p(":nth-of-type(")) {
            l(false, true);
            return;
        }
        if (this.a.p(":nth-last-of-type(")) {
            l(true, true);
            return;
        }
        if (this.a.p(":first-child")) {
            this.c.add(new J60.d.x());
            return;
        }
        if (this.a.p(":last-child")) {
            this.c.add(new J60.d.z());
            return;
        }
        if (this.a.p(":first-of-type")) {
            this.c.add(new J60.d.y());
            return;
        }
        if (this.a.p(":last-of-type")) {
            this.c.add(new J60.d.A());
            return;
        }
        if (this.a.p(":only-child")) {
            this.c.add(new J60.d.F());
            return;
        }
        if (this.a.p(":only-of-type")) {
            this.c.add(new J60.d.G());
            return;
        }
        if (this.a.p(":empty")) {
            this.c.add(new J60.d.w());
        } else if (this.a.p(":root")) {
            this.c.add(new J60.d.H());
        } else {
            if (!this.a.p(":matchText")) {
                throw new J60.i.a("Could not parse query '%s': unexpected token at '%s'", this.b, this.a.v());
            }
            this.c.add(new J60.d.I());
        }
    }

    public final void n() {
        this.a.g(":has");
        java.lang.String strC = this.a.c('(', ')');
        F60.f.k(strC, ":has(selector) sub-select must not be empty");
        this.c.add(new J60.j.a(v(strC)));
    }

    public final void o() {
        this.c.add(new J60.d.s(g()));
    }

    public final void p() {
        this.c.add(new J60.d.u(g()));
    }

    public final void q() {
        this.c.add(new J60.d.v(g()));
    }

    public final void r(boolean z) {
        java.lang.String str = z ? ":matchesOwn" : ":matches";
        this.a.g(str);
        java.lang.String strC = this.a.c('(', ')');
        F60.f.k(strC, str + "(regex) query must not be empty");
        this.c.add(z ? new J60.d.K(java.util.regex.Pattern.compile(strC)) : new J60.d.J(java.util.regex.Pattern.compile(strC)));
    }

    public final void s(boolean z) {
        java.lang.String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
        this.a.g(str);
        java.lang.String strC = this.a.c('(', ')');
        F60.f.k(strC, str + "(regex) query must not be empty");
        this.c.add(z ? new J60.d.L(java.util.regex.Pattern.compile(strC)) : new J60.d.M(java.util.regex.Pattern.compile(strC)));
    }

    public final void t() {
        this.a.g(":not");
        java.lang.String strC = this.a.c('(', ')');
        F60.f.k(strC, ":not(selector) subselect must not be empty");
        this.c.add(new J60.j.d(v(strC)));
    }

    public java.lang.String toString() {
        return this.b;
    }

    public J60.d u() throws java.lang.NumberFormatException {
        this.a.m();
        if (this.a.s(d)) {
            this.c.add(new J60.j.g());
            f(this.a.f());
        } else {
            m();
        }
        while (!this.a.o()) {
            boolean zM = this.a.m();
            if (this.a.s(d)) {
                f(this.a.f());
            } else if (zM) {
                f(' ');
            } else {
                m();
            }
        }
        return this.c.size() == 1 ? this.c.get(0) : new J60.b.a(this.c);
    }
}
