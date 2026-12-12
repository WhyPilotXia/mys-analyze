package org.jsoup.parser;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static final org.jsoup.parser.f c = new org.jsoup.parser.f(false, false);
    public static final org.jsoup.parser.f d = new org.jsoup.parser.f(true, true);
    public final boolean a;
    public final boolean b;

    public f(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static java.lang.String a(java.lang.String str) {
        return G60.d.a(str.trim());
    }

    public java.lang.String b(java.lang.String str) {
        java.lang.String strTrim = str.trim();
        return !this.b ? G60.d.a(strTrim) : strTrim;
    }

    @javax.annotation.Nullable
    public H60.b c(@javax.annotation.Nullable H60.b bVar) {
        if (bVar != null && !this.b) {
            bVar.J();
        }
        return bVar;
    }

    public java.lang.String d(java.lang.String str) {
        java.lang.String strTrim = str.trim();
        return !this.a ? G60.d.a(strTrim) : strTrim;
    }

    public boolean e() {
        return this.b;
    }

    public boolean f() {
        return this.a;
    }

    public f(org.jsoup.parser.f fVar) {
        this(fVar.a, fVar.b);
    }
}
