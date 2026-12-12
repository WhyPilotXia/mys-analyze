package D50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static final java.lang.String f = "[ \t\r]";
    public final java.lang.String a;
    public final java.util.List<D50.a> b;
    public final boolean c;
    public final boolean d;
    public final N50.b e;

    public g(java.lang.String str, java.lang.String str2) {
        this.b = f(str2);
        if (str.endsWith(K50.c.r)) {
            str = str.substring(0, str.length() - 1);
            this.d = true;
        } else {
            this.d = false;
        }
        int iIndexOf = str.indexOf(47);
        if (iIndexOf < 0) {
            this.c = true;
        } else if (iIndexOf == 0) {
            this.c = false;
        } else {
            this.c = false;
            str = K50.c.r + str;
        }
        N50.b bVarG = N50.b.a;
        try {
            bVarG = O50.d.g(str, '/', this.d);
        } catch (H50.r unused) {
        }
        this.e = bVarG;
        this.a = str;
    }

    public static java.util.List<D50.a> f(java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str2 : str.split(f)) {
            java.lang.String strTrim = str2.trim();
            if (strTrim.length() != 0) {
                if (strTrim.startsWith("-")) {
                    if (strTrim.length() > 1) {
                        arrayList.add(new D50.a(strTrim.substring(1), D50.a.EnumC0012a.UNSET));
                    }
                } else if (!strTrim.startsWith("!")) {
                    int iIndexOf = strTrim.indexOf(61);
                    if (iIndexOf == -1) {
                        arrayList.add(new D50.a(strTrim, D50.a.EnumC0012a.SET));
                    } else {
                        java.lang.String strSubstring = strTrim.substring(0, iIndexOf);
                        if (strSubstring.length() > 0) {
                            arrayList.add(new D50.a(strSubstring, strTrim.substring(iIndexOf + 1)));
                        }
                    }
                } else if (strTrim.length() > 1) {
                    arrayList.add(new D50.a(strTrim.substring(1), D50.a.EnumC0012a.UNSPECIFIED));
                }
            }
        }
        return arrayList;
    }

    public java.util.List<D50.a> a() {
        return java.util.Collections.unmodifiableList(this.b);
    }

    public java.lang.String b() {
        return this.a;
    }

    public boolean c() {
        return this.d;
    }

    public boolean d(java.lang.String str, boolean z) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.e.b(str, z, true);
    }

    public boolean e() {
        return this.c;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(this.a);
        for (D50.a aVar : this.b) {
            sb.append(org.eclipse.jgit.transport.M.c);
            sb.append(aVar);
        }
        return sb.toString();
    }
}
