package i40;

@Q30.b
/* renamed from: i40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1019g implements java.io.Serializable {
    public static final long c = -7768694718232371896L;
    public static final i40.C1019g d;
    public static final i40.C1019g e;
    public static final i40.C1019g f;
    public static final i40.C1019g g;
    public static final i40.C1019g h;
    public static final i40.C1019g i;
    public static final i40.C1019g j;
    public static final i40.C1019g k;
    public static final i40.C1019g l;
    public static final i40.C1019g m;
    public static final i40.C1019g n;
    public static final i40.C1019g o;
    public static final i40.C1019g p;
    public static final i40.C1019g q;
    public final java.lang.String a;
    public final java.nio.charset.Charset b;

    static {
        java.nio.charset.Charset charset = P30.C0303c.g;
        d = d("application/atom+xml", charset);
        e = d("application/x-www-form-urlencoded", charset);
        f = d("application/json", P30.C0303c.e);
        i40.C1019g c1019gD = d("application/octet-stream", null);
        g = c1019gD;
        h = d("application/svg+xml", charset);
        i = d("application/xhtml+xml", charset);
        j = d("application/xml", charset);
        k = d(F60.e.g, charset);
        l = d("text/html", charset);
        i40.C1019g c1019gD2 = d("text/plain", charset);
        m = c1019gD2;
        n = d("text/xml", charset);
        o = d("*/*", null);
        p = c1019gD2;
        q = c1019gD;
    }

    public C1019g(java.lang.String str, java.nio.charset.Charset charset) {
        this.a = str;
        this.b = charset;
    }

    public static i40.C1019g a(P30.InterfaceC0307g interfaceC0307g) {
        java.lang.String name = interfaceC0307g.getName();
        P30.E eB = interfaceC0307g.b("charset");
        return c(name, eB != null ? eB.getValue() : null);
    }

    public static i40.C1019g b(java.lang.String str) {
        return new i40.C1019g(str, null);
    }

    public static i40.C1019g c(java.lang.String str, java.lang.String str2) throws java.nio.charset.UnsupportedCharsetException {
        return d(str, (str2 == null || str2.length() <= 0) ? null : java.nio.charset.Charset.forName(str2));
    }

    public static i40.C1019g d(java.lang.String str, java.nio.charset.Charset charset) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("MIME type may not be null");
        }
        java.lang.String lowerCase = str.trim().toLowerCase(java.util.Locale.US);
        if (lowerCase.length() == 0) {
            throw new java.lang.IllegalArgumentException("MIME type may not be empty");
        }
        if (j(lowerCase)) {
            return new i40.C1019g(lowerCase, charset);
        }
        throw new java.lang.IllegalArgumentException("MIME type may not contain reserved characters");
    }

    public static i40.C1019g e(P30.InterfaceC0313m interfaceC0313m) throws P30.G, java.nio.charset.UnsupportedCharsetException {
        P30.InterfaceC0306f interfaceC0306fA;
        if (interfaceC0313m != null && (interfaceC0306fA = interfaceC0313m.a()) != null) {
            P30.InterfaceC0307g[] interfaceC0307gArrA = interfaceC0306fA.a();
            if (interfaceC0307gArrA.length > 0) {
                return a(interfaceC0307gArrA[0]);
            }
        }
        return null;
    }

    public static i40.C1019g h(P30.InterfaceC0313m interfaceC0313m) throws P30.G, java.nio.charset.UnsupportedCharsetException {
        i40.C1019g c1019gE = e(interfaceC0313m);
        return c1019gE != null ? c1019gE : p;
    }

    public static i40.C1019g i(java.lang.String str) throws P30.G, java.nio.charset.UnsupportedCharsetException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Content type may not be null");
        }
        P30.InterfaceC0307g[] interfaceC0307gArrH = v40.C1658g.h(str, null);
        if (interfaceC0307gArrH.length > 0) {
            return a(interfaceC0307gArrH[0]);
        }
        throw new P30.G("Invalid content type: " + str);
    }

    public static boolean j(java.lang.String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\"' || cCharAt == ',' || cCharAt == ';') {
                return false;
            }
        }
        return true;
    }

    public java.nio.charset.Charset f() {
        return this.b;
    }

    public java.lang.String g() {
        return this.a;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.a);
        if (this.b != null) {
            sb.append(y40.C1889e.E);
            sb.append(this.b.name());
        }
        return sb.toString();
    }
}
