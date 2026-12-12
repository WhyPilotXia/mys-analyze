package o50;

/* renamed from: o50.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1246b {
    public static final java.lang.String c = "!#$%&'*+-.^_`|~";
    public final java.lang.String a;
    public int b;

    /* renamed from: o50.b$a */
    public static class a extends java.text.ParseException {
        public a(java.lang.String reason, int offset) {
            super(reason, offset);
        }
    }

    public C1246b(java.lang.String mHeaderValue) {
        this.a = mHeaderValue;
        int iIndexOf = mHeaderValue.indexOf(59);
        this.b = iIndexOf != -1 ? iIndexOf + 1 : mHeaderValue.length();
    }

    public static boolean g(char ch) {
        return ch <= 127;
    }

    public static boolean h(char c2) {
        return (c2 == '\\' || c2 == '\"' || !i(c2)) ? false : true;
    }

    public static boolean i(char c2) {
        return k(c2) || ('!' <= c2 && c2 <= 255 && c2 != 127);
    }

    public static boolean j(char ch) {
        return g(ch) && (java.lang.Character.isLetterOrDigit(ch) || c.indexOf(ch) != -1);
    }

    public static boolean k(char c2) {
        return c2 == '\t' || c2 == ' ';
    }

    public final void a() throws o50.C1246b.a {
        if (!f()) {
            throw new o50.C1246b.a("End of header reached", this.b);
        }
        this.b++;
    }

    public final char b() throws o50.C1246b.a {
        if (f()) {
            return this.a.charAt(this.b);
        }
        throw new o50.C1246b.a("End of header reached", this.b);
    }

    @i.Q
    public java.util.Map.Entry<java.lang.String, java.lang.String> c() throws o50.C1246b.a {
        l();
        java.lang.String strE = e();
        if (b() != '=') {
            throw new o50.C1246b.a("Invalid parameter format: expected = at " + this.b + ": [" + this.a + "]", this.b);
        }
        a();
        java.lang.String strD = b() == '\"' ? d() : e();
        l();
        if (f()) {
            if (b() != ';') {
                throw new o50.C1246b.a("Invalid parameter format: expected ; at " + this.b + ": [" + this.a + "]", this.b);
            }
            a();
        }
        return new java.util.AbstractMap.SimpleEntry(strE, strD);
    }

    public final java.lang.String d() throws o50.C1246b.a {
        int i = this.b;
        if (b() != '\"') {
            throw new o50.C1246b.a("Not a quoted string: expected \" at " + this.b + ": [" + this.a + "]", this.b);
        }
        a();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            boolean z = false;
            while (f()) {
                if (z) {
                    if (!i(b())) {
                        throw new o50.C1246b.a("Invalid character at " + this.b + ": [" + this.a + "]", this.b);
                    }
                    sb.append(b());
                    a();
                } else {
                    if (b() == '\"') {
                        a();
                        return sb.toString();
                    }
                    if (b() == '\\') {
                        a();
                        z = true;
                    } else {
                        if (!h(b())) {
                            throw new o50.C1246b.a("Invalid character at " + this.b + ": [" + this.a + "]", this.b);
                        }
                        sb.append(b());
                        a();
                    }
                }
            }
            throw new o50.C1246b.a("Unterminated quoted string at " + i + ": [" + this.a + "]", i);
        }
    }

    public final java.lang.String e() throws o50.C1246b.a {
        int i = this.b;
        while (f() && j(b())) {
            a();
        }
        int i2 = this.b;
        if (i != i2) {
            return this.a.substring(i, i2);
        }
        throw new o50.C1246b.a("Token not found at position " + i + ": [" + this.a + "]", i);
    }

    public boolean f() {
        return this.b < this.a.length();
    }

    public final void l() throws o50.C1246b.a {
        while (f() && k(b())) {
            a();
        }
    }
}
