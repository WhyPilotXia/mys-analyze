package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class j extends n60.k {
    public final java.lang.String f;
    public final java.util.regex.Matcher g;

    public j(java.lang.String str, boolean z, boolean z2, int i) {
        if (str.length() == 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().E0);
        }
        this.f = str;
        if (z) {
            if (!str.startsWith("^") && !str.startsWith(T20.r.p)) {
                str = T20.r.p + str;
            }
            if (!str.endsWith("$") && !str.endsWith(T20.r.p)) {
                str = str + T20.r.p;
            }
        }
        this.g = java.util.regex.Pattern.compile(z2 ? e(str) : str, i).matcher("");
    }

    public static final java.lang.String e(java.lang.String str) {
        byte[] bArrB = e60.C0805v.b(str);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(bArrB.length);
        for (byte b : bArrB) {
            sb.append((char) (b & v60.C1740a.b));
        }
        return sb.toString();
    }

    @Override // n60.k
    public boolean b(m60.O o, m60.F f) throws java.io.IOException {
        return this.g.reset(g(f)).matches();
    }

    @Override // n60.k
    public boolean d() {
        return true;
    }

    public java.lang.String f() {
        return this.f;
    }

    public abstract java.lang.CharSequence g(m60.F f);

    @Override // n60.k
    public java.lang.String toString() {
        return java.lang.String.valueOf(super.toString()) + "(\"" + this.f + "\")";
    }
}
