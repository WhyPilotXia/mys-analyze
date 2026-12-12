package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h implements java.lang.Cloneable {
    public static final java.util.Map<java.lang.String, org.jsoup.parser.h> j = new java.util.HashMap();
    public static final java.lang.String[] k;
    public static final java.lang.String[] l;
    public static final java.lang.String[] m;
    public static final java.lang.String[] n;
    public static final java.lang.String[] o;
    public static final java.lang.String[] p;
    public static final java.lang.String[] q;
    public java.lang.String a;
    public java.lang.String b;
    public boolean c = true;
    public boolean d = true;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;
    public boolean h = false;
    public boolean i = false;

    static {
        java.lang.String[] strArr = {"html", B50.S.F, "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", "center", "template", "dir", "applet", "marquee", "listing"};
        k = strArr;
        l = new java.lang.String[]{"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", Mt.a.e, "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "a", "img", C20.f.g, "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", org.chromium.net.AbstractC1305s.a, "strike", "nobr"};
        m = new java.lang.String[]{"meta", "link", "base", "frame", "img", C20.f.g, "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
        n = new java.lang.String[]{"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", org.chromium.net.AbstractC1305s.a};
        o = new java.lang.String[]{"pre", "plaintext", "title", "textarea"};
        p = new java.lang.String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        q = new java.lang.String[]{"input", "keygen", "object", "select", "textarea"};
        for (java.lang.String str : strArr) {
            n(new org.jsoup.parser.h(str));
        }
        for (java.lang.String str2 : l) {
            org.jsoup.parser.h hVar = new org.jsoup.parser.h(str2);
            hVar.c = false;
            hVar.d = false;
            n(hVar);
        }
        for (java.lang.String str3 : m) {
            org.jsoup.parser.h hVar2 = j.get(str3);
            F60.f.m(hVar2);
            hVar2.e = true;
        }
        for (java.lang.String str4 : n) {
            org.jsoup.parser.h hVar3 = j.get(str4);
            F60.f.m(hVar3);
            hVar3.d = false;
        }
        for (java.lang.String str5 : o) {
            org.jsoup.parser.h hVar4 = j.get(str5);
            F60.f.m(hVar4);
            hVar4.g = true;
        }
        for (java.lang.String str6 : p) {
            org.jsoup.parser.h hVar5 = j.get(str6);
            F60.f.m(hVar5);
            hVar5.h = true;
        }
        for (java.lang.String str7 : q) {
            org.jsoup.parser.h hVar6 = j.get(str7);
            F60.f.m(hVar6);
            hVar6.i = true;
        }
    }

    public h(java.lang.String str) {
        this.a = str;
        this.b = G60.d.a(str);
    }

    public static boolean j(java.lang.String str) {
        return j.containsKey(str);
    }

    public static void n(org.jsoup.parser.h hVar) {
        j.put(hVar.a, hVar);
    }

    public static org.jsoup.parser.h p(java.lang.String str) {
        return q(str, org.jsoup.parser.f.d);
    }

    public static org.jsoup.parser.h q(java.lang.String str, org.jsoup.parser.f fVar) {
        F60.f.m(str);
        java.util.Map<java.lang.String, org.jsoup.parser.h> map = j;
        org.jsoup.parser.h hVar = map.get(str);
        if (hVar != null) {
            return hVar;
        }
        java.lang.String strD = fVar.d(str);
        F60.f.j(strD);
        java.lang.String strA = G60.d.a(strD);
        org.jsoup.parser.h hVar2 = map.get(strA);
        if (hVar2 == null) {
            org.jsoup.parser.h hVar3 = new org.jsoup.parser.h(strD);
            hVar3.c = false;
            return hVar3;
        }
        if (!fVar.f() || strD.equals(strA)) {
            return hVar2;
        }
        org.jsoup.parser.h hVarClone = hVar2.clone();
        hVarClone.a = strD;
        return hVarClone;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public org.jsoup.parser.h clone() {
        try {
            return (org.jsoup.parser.h) super.clone();
        } catch (java.lang.CloneNotSupportedException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public boolean b() {
        return this.d;
    }

    public java.lang.String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof org.jsoup.parser.h)) {
            return false;
        }
        org.jsoup.parser.h hVar = (org.jsoup.parser.h) obj;
        return this.a.equals(hVar.a) && this.e == hVar.e && this.d == hVar.d && this.c == hVar.c && this.g == hVar.g && this.f == hVar.f && this.h == hVar.h && this.i == hVar.i;
    }

    public boolean f() {
        return this.h;
    }

    public boolean g() {
        return this.i;
    }

    public boolean h() {
        return !this.c;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }

    public boolean i() {
        return j.containsKey(this.a);
    }

    public boolean k() {
        return this.e || this.f;
    }

    public java.lang.String l() {
        return this.b;
    }

    public boolean m() {
        return this.g;
    }

    public org.jsoup.parser.h o() {
        this.f = true;
        return this;
    }

    public java.lang.String toString() {
        return this.a;
    }
}
