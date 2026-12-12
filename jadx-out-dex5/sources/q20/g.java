package q20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public static final java.lang.String f = "ALL";
    public static final java.lang.String g = "\"";
    public static final java.lang.String h = "#include";
    public final q20.g.n a;
    public final java.lang.String b;
    public final q20.g.l c;
    public final q20.g.n d;
    public static final q20.g.n e = new q20.g.b();
    public static final java.util.Map<q20.d, java.util.Map<q20.h, java.util.Map<java.lang.String, java.util.List<q20.g>>>> i = new java.util.EnumMap(q20.d.class);

    public static class a implements q20.g.n {
        public java.util.regex.Pattern a;
        public final /* synthetic */ java.lang.String b;

        public a(java.lang.String str) {
            this.b = str;
            this.a = java.util.regex.Pattern.compile(str);
        }

        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return this.a.matcher(charSequence).find();
        }
    }

    public static class b implements q20.g.n {
        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return true;
        }
    }

    public static class c extends q20.g {
        public final int j;
        public final java.lang.String k;
        public final /* synthetic */ int l;
        public final /* synthetic */ java.lang.String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(java.lang.String str, java.lang.String str2, java.lang.String str3, q20.g.l lVar, int i, java.lang.String str4) {
            super(str, str2, str3, lVar);
            this.l = i;
            this.m = str4;
            this.j = i;
            this.k = str4;
        }

        public java.lang.String toString() {
            return "Rule{line=" + this.j + ", loc='" + this.k + '\'' + org.slf4j.helpers.i.b;
        }
    }

    public static class d implements q20.g.n {
        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return charSequence.length() == 0;
        }
    }

    public static class e implements q20.g.n {
        public final /* synthetic */ java.lang.String a;

        public e(java.lang.String str) {
            this.a = str;
        }

        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return charSequence.equals(this.a);
        }
    }

    public static class f implements q20.g.n {
        public final /* synthetic */ java.lang.String a;

        public f(java.lang.String str) {
            this.a = str;
        }

        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return q20.g.t(charSequence, this.a);
        }
    }

    /* renamed from: q20.g$g, reason: collision with other inner class name */
    public static class C0169g implements q20.g.n {
        public final /* synthetic */ java.lang.String a;

        public C0169g(java.lang.String str) {
            this.a = str;
        }

        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return q20.g.h(charSequence, this.a);
        }
    }

    public static class h implements q20.g.n {
        public final /* synthetic */ java.lang.String a;
        public final /* synthetic */ boolean b;

        public h(java.lang.String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return charSequence.length() == 1 && q20.g.d(this.a, charSequence.charAt(0)) == this.b;
        }
    }

    public static class i implements q20.g.n {
        public final /* synthetic */ java.lang.String a;
        public final /* synthetic */ boolean b;

        public i(java.lang.String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return charSequence.length() > 0 && q20.g.d(this.a, charSequence.charAt(0)) == this.b;
        }
    }

    public static class j implements q20.g.n {
        public final /* synthetic */ java.lang.String a;
        public final /* synthetic */ boolean b;

        public j(java.lang.String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        @Override // q20.g.n
        public boolean a(java.lang.CharSequence charSequence) {
            return charSequence.length() > 0 && q20.g.d(this.a, charSequence.charAt(charSequence.length() - 1)) == this.b;
        }
    }

    public static final class k implements q20.g.l {
        public static final java.util.Comparator<q20.g.k> c = new q20.g.k.a();
        public final java.lang.CharSequence a;
        public final q20.C1439c.AbstractC0168c b;

        public static class a implements java.util.Comparator<q20.g.k> {
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(q20.g.k kVar, q20.g.k kVar2) {
                for (int i = 0; i < kVar.a.length(); i++) {
                    if (i >= kVar2.a.length()) {
                        return 1;
                    }
                    int iCharAt = kVar.a.charAt(i) - kVar2.a.charAt(i);
                    if (iCharAt != 0) {
                        return iCharAt;
                    }
                }
                return kVar.a.length() < kVar2.a.length() ? -1 : 0;
            }
        }

        public k(java.lang.CharSequence charSequence, q20.C1439c.AbstractC0168c abstractC0168c) {
            this.a = charSequence;
            this.b = abstractC0168c;
        }

        @Override // q20.g.l
        public java.lang.Iterable<q20.g.k> a() {
            return java.util.Collections.singleton(this);
        }

        public q20.g.k c(java.lang.CharSequence charSequence) {
            return new q20.g.k(this.a.toString() + charSequence.toString(), this.b);
        }

        public q20.C1439c.AbstractC0168c d() {
            return this.b;
        }

        public java.lang.CharSequence e() {
            return this.a;
        }

        public q20.g.k f(q20.g.k kVar) {
            return new q20.g.k(this.a.toString() + kVar.a.toString(), this.b.f(kVar.b));
        }
    }

    public interface l {
        java.lang.Iterable<q20.g.k> a();
    }

    public static final class m implements q20.g.l {
        public final java.util.List<q20.g.k> a;

        public m(java.util.List<q20.g.k> list) {
            this.a = list;
        }

        @Override // q20.g.l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public java.util.List<q20.g.k> a() {
            return this.a;
        }
    }

    public interface n {
        boolean a(java.lang.CharSequence charSequence);
    }

    static {
        for (q20.d dVar : q20.d.values()) {
            java.util.EnumMap enumMap = new java.util.EnumMap(q20.h.class);
            for (q20.h hVar : q20.h.values()) {
                java.util.HashMap map = new java.util.HashMap();
                for (java.lang.String str : q20.C1439c.b(dVar).c()) {
                    try {
                        map.put(str, q(g(dVar, hVar, str), e(dVar, hVar, str)));
                    } catch (java.lang.IllegalStateException e2) {
                        throw new java.lang.IllegalStateException("Problem processing " + e(dVar, hVar, str), e2);
                    }
                }
                if (!hVar.equals(q20.h.RULES)) {
                    map.put(qs.Q0.c, q(g(dVar, hVar, qs.Q0.c), e(dVar, hVar, qs.Q0.c)));
                }
                enumMap.put((java.util.EnumMap) hVar, (q20.h) java.util.Collections.unmodifiableMap(map));
            }
            i.put(dVar, java.util.Collections.unmodifiableMap(enumMap));
        }
    }

    public g(java.lang.String str, java.lang.String str2, java.lang.String str3, q20.g.l lVar) {
        this.b = str;
        this.a = r(str2 + "$");
        this.d = r("^" + str3);
        this.c = lVar;
    }

    public static boolean d(java.lang.CharSequence charSequence, char c2) {
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (charSequence.charAt(i2) == c2) {
                return true;
            }
        }
        return false;
    }

    public static java.lang.String e(q20.d dVar, q20.h hVar, java.lang.String str) {
        return java.lang.String.format("org/apache/commons/codec/language/bm/%s_%s_%s.txt", dVar.getName(), hVar.getName(), str);
    }

    public static java.util.Scanner f(java.lang.String str) {
        java.lang.String str2 = java.lang.String.format("org/apache/commons/codec/language/bm/%s.txt", str);
        java.io.InputStream resourceAsStream = q20.C1439c.class.getClassLoader().getResourceAsStream(str2);
        if (resourceAsStream != null) {
            return new java.util.Scanner(resourceAsStream, "UTF-8");
        }
        throw new java.lang.IllegalArgumentException("Unable to load resource: " + str2);
    }

    public static java.util.Scanner g(q20.d dVar, q20.h hVar, java.lang.String str) {
        java.lang.String strE = e(dVar, hVar, str);
        java.io.InputStream resourceAsStream = q20.C1439c.class.getClassLoader().getResourceAsStream(strE);
        if (resourceAsStream != null) {
            return new java.util.Scanner(resourceAsStream, "UTF-8");
        }
        throw new java.lang.IllegalArgumentException("Unable to load resource: " + strE);
    }

    public static boolean h(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        int length = charSequence.length() - 1;
        for (int length2 = charSequence2.length() - 1; length2 >= 0; length2--) {
            if (charSequence.charAt(length) != charSequence2.charAt(length2)) {
                return false;
            }
            length--;
        }
        return true;
    }

    public static java.util.List<q20.g> i(q20.d dVar, q20.h hVar, java.lang.String str) {
        java.util.List<q20.g> list = i.get(dVar).get(hVar).get(str);
        if (list != null) {
            return list;
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("No rules found for %s, %s, %s.", dVar.getName(), hVar.getName(), str));
    }

    public static java.util.List<q20.g> j(q20.d dVar, q20.h hVar, q20.C1439c.AbstractC0168c abstractC0168c) {
        return i(dVar, hVar, abstractC0168c.e() ? abstractC0168c.c() : q20.C1439c.b);
    }

    public static q20.g.k o(java.lang.String str) {
        int iIndexOf = str.indexOf("[");
        if (iIndexOf < 0) {
            return new q20.g.k(str, q20.C1439c.e);
        }
        if (str.endsWith("]")) {
            return new q20.g.k(str.substring(0, iIndexOf), q20.C1439c.AbstractC0168c.b(new java.util.HashSet(java.util.Arrays.asList(str.substring(iIndexOf + 1, str.length() - 1).split("[+]")))));
        }
        throw new java.lang.IllegalArgumentException("Phoneme expression contains a '[' but does not end in ']'");
    }

    public static q20.g.l p(java.lang.String str) {
        if (!str.startsWith("(")) {
            return o(str);
        }
        if (!str.endsWith(")")) {
            throw new java.lang.IllegalArgumentException("Phoneme starts with '(' so must end with ')'");
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.String strSubstring = str.substring(1, str.length() - 1);
        for (java.lang.String str2 : strSubstring.split("[|]")) {
            arrayList.add(o(str2));
        }
        if (strSubstring.startsWith("|") || strSubstring.endsWith("|")) {
            arrayList.add(new q20.g.k("", q20.C1439c.e));
        }
        return new q20.g.m(arrayList);
    }

    public static java.util.List<q20.g> q(java.util.Scanner scanner, java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i2 = 0;
        boolean z = false;
        while (scanner.hasNextLine()) {
            i2++;
            java.lang.String strNextLine = scanner.nextLine();
            if (z) {
                if (strNextLine.endsWith(q20.f.c)) {
                    z = false;
                }
            } else if (strNextLine.startsWith("/*")) {
                z = true;
            } else {
                int iIndexOf = strNextLine.indexOf("//");
                java.lang.String strTrim = (iIndexOf >= 0 ? strNextLine.substring(0, iIndexOf) : strNextLine).trim();
                if (strTrim.length() == 0) {
                    continue;
                } else if (strTrim.startsWith(h)) {
                    java.lang.String strTrim2 = strTrim.substring(8).trim();
                    if (strTrim2.contains(org.eclipse.jgit.transport.M.c)) {
                        java.lang.System.err.println("Warining: malformed import statement: " + strNextLine);
                    } else {
                        arrayList.addAll(q(f(strTrim2), str + "->" + strTrim2));
                    }
                } else {
                    java.lang.String[] strArrSplit = strTrim.split(org.eclipse.jgit.transport.j2.g.p);
                    if (strArrSplit.length != 4) {
                        java.lang.System.err.println("Warning: malformed rule statement split into " + strArrSplit.length + " parts: " + strNextLine);
                    } else {
                        try {
                            arrayList.add(new q20.g.c(u(strArrSplit[0]), u(strArrSplit[1]), u(strArrSplit[2]), p(u(strArrSplit[3])), i2, str));
                        } catch (java.lang.IllegalArgumentException e2) {
                            throw new java.lang.IllegalStateException("Problem parsing line " + i2, e2);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static q20.g.n r(java.lang.String str) {
        boolean zStartsWith = str.startsWith("^");
        boolean zEndsWith = str.endsWith("$");
        int length = str.length();
        if (zEndsWith) {
            length--;
        }
        java.lang.String strSubstring = str.substring(zStartsWith ? 1 : 0, length);
        if (strSubstring.contains("[")) {
            boolean zStartsWith2 = strSubstring.startsWith("[");
            boolean zEndsWith2 = strSubstring.endsWith("]");
            if (zStartsWith2 && zEndsWith2) {
                java.lang.String strSubstring2 = strSubstring.substring(1, strSubstring.length() - 1);
                if (!strSubstring2.contains("[")) {
                    boolean zStartsWith3 = strSubstring2.startsWith("^");
                    if (zStartsWith3) {
                        strSubstring2 = strSubstring2.substring(1);
                    }
                    boolean z = !zStartsWith3;
                    if (zStartsWith && zEndsWith) {
                        return new q20.g.h(strSubstring2, z);
                    }
                    if (zStartsWith) {
                        return new q20.g.i(strSubstring2, z);
                    }
                    if (zEndsWith) {
                        return new q20.g.j(strSubstring2, z);
                    }
                }
            }
        } else {
            if (zStartsWith && zEndsWith) {
                return strSubstring.length() == 0 ? new q20.g.d() : new q20.g.e(strSubstring);
            }
            if ((zStartsWith || zEndsWith) && strSubstring.length() == 0) {
                return e;
            }
            if (zStartsWith) {
                return new q20.g.f(strSubstring);
            }
            if (zEndsWith) {
                return new q20.g.C0169g(strSubstring);
            }
        }
        return new q20.g.a(str);
    }

    public static boolean t(java.lang.CharSequence charSequence, java.lang.CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        for (int i2 = 0; i2 < charSequence2.length(); i2++) {
            if (charSequence.charAt(i2) != charSequence2.charAt(i2)) {
                return false;
            }
        }
        return true;
    }

    public static java.lang.String u(java.lang.String str) {
        if (str.startsWith(g)) {
            str = str.substring(1);
        }
        return str.endsWith(g) ? str.substring(0, str.length() - 1) : str;
    }

    public q20.g.n k() {
        return this.a;
    }

    public java.lang.String l() {
        return this.b;
    }

    public q20.g.l m() {
        return this.c;
    }

    public q20.g.n n() {
        return this.d;
    }

    public boolean s(java.lang.CharSequence charSequence, int i2) {
        if (i2 < 0) {
            throw new java.lang.IndexOutOfBoundsException("Can not match pattern at negative indexes");
        }
        int length = this.b.length() + i2;
        if (length > charSequence.length()) {
            return false;
        }
        return charSequence.subSequence(i2, length).equals(this.b) && this.d.a(charSequence.subSequence(length, charSequence.length())) && this.a.a(charSequence.subSequence(0, i2));
    }
}
