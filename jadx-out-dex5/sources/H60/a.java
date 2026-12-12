package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements java.util.Map.Entry<java.lang.String, java.lang.String>, java.lang.Cloneable {
    public static final java.lang.String[] d = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", e60.C0802s.S0, "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
    public static final java.util.regex.Pattern e = java.util.regex.Pattern.compile("[a-zA-Z_:][-a-zA-Z0-9_:.]*");
    public static final java.util.regex.Pattern f = java.util.regex.Pattern.compile("[^-a-zA-Z0-9_:.]");
    public static final java.util.regex.Pattern g = java.util.regex.Pattern.compile("[^\\x00-\\x1f\\x7f-\\x9f \"'/=]+");
    public static final java.util.regex.Pattern h = java.util.regex.Pattern.compile("[\\x00-\\x1f\\x7f-\\x9f \"'/=]");
    public java.lang.String a;

    @javax.annotation.Nullable
    public java.lang.String b;

    @javax.annotation.Nullable
    public H60.b c;

    public a(java.lang.String str, @javax.annotation.Nullable java.lang.String str2) {
        this(str, str2, null);
    }

    public static H60.a b(java.lang.String str, java.lang.String str2) {
        return new H60.a(str, H60.k.m(str2, true), null);
    }

    @javax.annotation.Nullable
    public static java.lang.String d(java.lang.String str, H60.f.a.EnumC0028a enumC0028a) {
        if (enumC0028a == H60.f.a.EnumC0028a.xml) {
            java.util.regex.Pattern pattern = e;
            if (!pattern.matcher(str).matches()) {
                java.lang.String strReplaceAll = f.matcher(str).replaceAll("");
                if (pattern.matcher(strReplaceAll).matches()) {
                    return strReplaceAll;
                }
                return null;
            }
        }
        if (enumC0028a == H60.f.a.EnumC0028a.html) {
            java.util.regex.Pattern pattern2 = g;
            if (!pattern2.matcher(str).matches()) {
                java.lang.String strReplaceAll2 = h.matcher(str).replaceAll("");
                if (pattern2.matcher(strReplaceAll2).matches()) {
                    return strReplaceAll2;
                }
                return null;
            }
        }
        return str;
    }

    public static void i(java.lang.String str, @javax.annotation.Nullable java.lang.String str2, java.lang.Appendable appendable, H60.f.a aVar) throws java.io.IOException {
        java.lang.String strD = d(str, aVar.q());
        if (strD == null) {
            return;
        }
        j(strD, str2, appendable, aVar);
    }

    public static void j(java.lang.String str, @javax.annotation.Nullable java.lang.String str2, java.lang.Appendable appendable, H60.f.a aVar) throws java.io.IOException {
        appendable.append(str);
        if (q(str, str2, aVar)) {
            return;
        }
        appendable.append("=\"");
        H60.k.g(appendable, H60.b.p(str2), aVar, true, false, false, false);
        appendable.append('\"');
    }

    public static boolean k(java.lang.String str) {
        return java.util.Arrays.binarySearch(d, G60.d.a(str)) >= 0;
    }

    public static boolean m(java.lang.String str) {
        return str.startsWith(H60.b.d) && str.length() > 5;
    }

    public static boolean q(java.lang.String str, @javax.annotation.Nullable java.lang.String str2, H60.f.a aVar) {
        return aVar.q() == H60.f.a.EnumC0028a.html && (str2 == null || ((str2.isEmpty() || str2.equalsIgnoreCase(str)) && k(str)));
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public H60.a clone() {
        try {
            return (H60.a) super.clone();
        } catch (java.lang.CloneNotSupportedException e2) {
            throw new java.lang.RuntimeException(e2);
        }
    }

    @Override // java.util.Map.Entry
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public java.lang.String getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public java.lang.String getValue() {
        return H60.b.p(this.b);
    }

    @Override // java.util.Map.Entry
    public boolean equals(@javax.annotation.Nullable java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        H60.a aVar = (H60.a) obj;
        java.lang.String str = this.a;
        if (str == null ? aVar.a != null : !str.equals(aVar.a)) {
            return false;
        }
        java.lang.String str2 = this.b;
        java.lang.String str3 = aVar.b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public boolean f() {
        return this.b != null;
    }

    public java.lang.String g() {
        java.lang.StringBuilder sbB = G60.f.b();
        try {
            h(sbB, new H60.f("").g3());
            return G60.f.q(sbB);
        } catch (java.io.IOException e2) {
            throw new E60.d(e2);
        }
    }

    public void h(java.lang.Appendable appendable, H60.f.a aVar) throws java.io.IOException {
        i(this.a, this.b, appendable, aVar);
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        java.lang.String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        java.lang.String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean l() {
        return m(this.a);
    }

    public void n(java.lang.String str) {
        int iF;
        F60.f.m(str);
        java.lang.String strTrim = str.trim();
        F60.f.j(strTrim);
        H60.b bVar = this.c;
        if (bVar != null && (iF = bVar.F(this.a)) != -1) {
            this.c.b[iF] = strTrim;
        }
        this.a = strTrim;
    }

    @Override // java.util.Map.Entry
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public java.lang.String setValue(@javax.annotation.Nullable java.lang.String str) {
        int iF;
        java.lang.String strV = this.b;
        H60.b bVar = this.c;
        if (bVar != null && (iF = bVar.F(this.a)) != -1) {
            strV = this.c.v(this.a);
            this.c.c[iF] = str;
        }
        this.b = str;
        return H60.b.p(strV);
    }

    public final boolean p(H60.f.a aVar) {
        return q(this.a, this.b, aVar);
    }

    public java.lang.String toString() {
        return g();
    }

    public a(java.lang.String str, @javax.annotation.Nullable java.lang.String str2, @javax.annotation.Nullable H60.b bVar) {
        F60.f.m(str);
        java.lang.String strTrim = str.trim();
        F60.f.j(strTrim);
        this.a = strTrim;
        this.b = str2;
        this.c = bVar;
    }
}
