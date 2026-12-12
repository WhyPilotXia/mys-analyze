package I60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public final java.util.Set<I60.b.d> a;
    public final java.util.Map<I60.b.d, java.util.Set<I60.b.a>> b;
    public final java.util.Map<I60.b.d, java.util.Map<I60.b.a, I60.b.C0032b>> c;
    public final java.util.Map<I60.b.d, java.util.Map<I60.b.a, java.util.Set<I60.b.c>>> d;
    public boolean e;

    public static class a extends I60.b.e {
        public a(java.lang.String str) {
            super(str);
        }

        public static I60.b.a a(java.lang.String str) {
            return new I60.b.a(str);
        }
    }

    /* renamed from: I60.b$b, reason: collision with other inner class name */
    public static class C0032b extends I60.b.e {
        public C0032b(java.lang.String str) {
            super(str);
        }

        public static I60.b.C0032b a(java.lang.String str) {
            return new I60.b.C0032b(str);
        }
    }

    public static class c extends I60.b.e {
        public c(java.lang.String str) {
            super(str);
        }

        public static I60.b.c a(java.lang.String str) {
            return new I60.b.c(str);
        }
    }

    public static class d extends I60.b.e {
        public d(java.lang.String str) {
            super(str);
        }

        public static I60.b.d a(java.lang.String str) {
            return new I60.b.d(str);
        }
    }

    public static abstract class e {
        public final java.lang.String a;

        public e(java.lang.String str) {
            F60.f.m(str);
            this.a = str;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            I60.b.e eVar = (I60.b.e) obj;
            java.lang.String str = this.a;
            return str == null ? eVar.a == null : str.equals(eVar.a);
        }

        public int hashCode() {
            java.lang.String str = this.a;
            return 31 + (str == null ? 0 : str.hashCode());
        }

        public java.lang.String toString() {
            return this.a;
        }
    }

    public b() {
        this.a = new java.util.HashSet();
        this.b = new java.util.HashMap();
        this.c = new java.util.HashMap();
        this.d = new java.util.HashMap();
        this.e = false;
    }

    public static I60.b e() {
        return new I60.b().d("a", "b", "blockquote", C20.f.g, "cite", Mt.a.e, "dd", "dl", "dt", "em", "i", "li", "ol", "p", "pre", "q", "small", "span", "strike", "strong", "sub", "sup", "u", "ul").a("a", "href").a("blockquote", "cite").a("q", "cite").c("a", "href", org.eclipse.jgit.transport.N.k, "http", "https", "mailto").c("blockquote", "cite", "http", "https").c("cite", "cite", "http", "https").b("a", "rel", "nofollow");
    }

    public static I60.b f() {
        return e().d("img").a("img", "align", "alt", "height", "src", "title", "width").c("img", "src", "http", "https");
    }

    public static I60.b k() {
        return new I60.b();
    }

    public static I60.b m() {
        return new I60.b().d("a", "b", "blockquote", C20.f.g, "caption", "cite", Mt.a.e, "col", "colgroup", "dd", "div", "dl", "dt", "em", "h1", "h2", "h3", "h4", "h5", "h6", "i", "img", "li", "ol", "p", "pre", "q", "small", "span", "strike", "strong", "sub", "sup", "table", "tbody", "td", "tfoot", "th", "thead", "tr", "u", "ul").a("a", "href", "title").a("blockquote", "cite").a("col", "span", "width").a("colgroup", "span", "width").a("img", "align", "alt", "height", "src", "title", "width").a("ol", "start", "type").a("q", "cite").a("table", "summary", "width").a("td", "abbr", "axis", "colspan", "rowspan", "width").a("th", "abbr", "axis", "colspan", "rowspan", "scope", "width").a("ul", "type").c("a", "href", org.eclipse.jgit.transport.N.k, "http", "https", "mailto").c("blockquote", "cite", "http", "https").c("cite", "cite", "http", "https").c("img", "src", "http", "https").c("q", "cite", "http", "https");
    }

    public static I60.b r() {
        return new I60.b().d("b", "em", "i", "strong", "u");
    }

    public I60.b a(java.lang.String str, java.lang.String... strArr) {
        F60.f.j(str);
        F60.f.m(strArr);
        F60.f.g(strArr.length > 0, "No attribute names supplied.");
        I60.b.d dVarA = I60.b.d.a(str);
        this.a.add(dVarA);
        java.util.HashSet hashSet = new java.util.HashSet();
        for (java.lang.String str2 : strArr) {
            F60.f.j(str2);
            hashSet.add(I60.b.a.a(str2));
        }
        if (this.b.containsKey(dVarA)) {
            this.b.get(dVarA).addAll(hashSet);
        } else {
            this.b.put(dVarA, hashSet);
        }
        return this;
    }

    public I60.b b(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        F60.f.j(str);
        F60.f.j(str2);
        F60.f.j(str3);
        I60.b.d dVarA = I60.b.d.a(str);
        this.a.add(dVarA);
        I60.b.a aVarA = I60.b.a.a(str2);
        I60.b.C0032b c0032bA = I60.b.C0032b.a(str3);
        if (this.c.containsKey(dVarA)) {
            this.c.get(dVarA).put(aVarA, c0032bA);
        } else {
            java.util.HashMap map = new java.util.HashMap();
            map.put(aVarA, c0032bA);
            this.c.put(dVarA, map);
        }
        return this;
    }

    public I60.b c(java.lang.String str, java.lang.String str2, java.lang.String... strArr) {
        java.util.Map<I60.b.a, java.util.Set<I60.b.c>> map;
        java.util.Set<I60.b.c> set;
        F60.f.j(str);
        F60.f.j(str2);
        F60.f.m(strArr);
        I60.b.d dVarA = I60.b.d.a(str);
        I60.b.a aVarA = I60.b.a.a(str2);
        if (this.d.containsKey(dVarA)) {
            map = this.d.get(dVarA);
        } else {
            java.util.HashMap map2 = new java.util.HashMap();
            this.d.put(dVarA, map2);
            map = map2;
        }
        if (map.containsKey(aVarA)) {
            set = map.get(aVarA);
        } else {
            java.util.HashSet hashSet = new java.util.HashSet();
            map.put(aVarA, hashSet);
            set = hashSet;
        }
        for (java.lang.String str3 : strArr) {
            F60.f.j(str3);
            set.add(I60.b.c.a(str3));
        }
        return this;
    }

    public I60.b d(java.lang.String... strArr) {
        F60.f.m(strArr);
        for (java.lang.String str : strArr) {
            F60.f.j(str);
            this.a.add(I60.b.d.a(str));
        }
        return this;
    }

    public H60.b g(java.lang.String str) {
        H60.b bVar = new H60.b();
        I60.b.d dVarA = I60.b.d.a(str);
        if (this.c.containsKey(dVarA)) {
            for (java.util.Map.Entry<I60.b.a, I60.b.C0032b> entry : this.c.get(dVarA).entrySet()) {
                bVar.L(entry.getKey().toString(), entry.getValue().toString());
            }
        }
        return bVar;
    }

    public boolean h(java.lang.String str, H60.j jVar, H60.a aVar) {
        I60.b.d dVarA = I60.b.d.a(str);
        I60.b.a aVarA = I60.b.a.a(aVar.getKey());
        java.util.Set<I60.b.a> set = this.b.get(dVarA);
        if (set != null && set.contains(aVarA)) {
            if (!this.d.containsKey(dVarA)) {
                return true;
            }
            java.util.Map<I60.b.a, java.util.Set<I60.b.c>> map = this.d.get(dVarA);
            return !map.containsKey(aVarA) || s(jVar, aVar, map.get(aVarA));
        }
        if (this.c.get(dVarA) != null) {
            H60.b bVarG = g(str);
            java.lang.String key = aVar.getKey();
            if (bVarG.C(key)) {
                return bVarG.w(key).equals(aVar.getValue());
            }
        }
        return !str.equals(":all") && h(":all", jVar, aVar);
    }

    public boolean i(java.lang.String str) {
        return this.a.contains(I60.b.d.a(str));
    }

    public final boolean j(java.lang.String str) {
        return str.startsWith("#") && !str.matches(".*\\s.*");
    }

    public I60.b l(boolean z) {
        this.e = z;
        return this;
    }

    public I60.b n(java.lang.String str, java.lang.String... strArr) {
        F60.f.j(str);
        F60.f.m(strArr);
        F60.f.g(strArr.length > 0, "No attribute names supplied.");
        I60.b.d dVarA = I60.b.d.a(str);
        java.util.HashSet hashSet = new java.util.HashSet();
        for (java.lang.String str2 : strArr) {
            F60.f.j(str2);
            hashSet.add(I60.b.a.a(str2));
        }
        if (this.a.contains(dVarA) && this.b.containsKey(dVarA)) {
            java.util.Set<I60.b.a> set = this.b.get(dVarA);
            set.removeAll(hashSet);
            if (set.isEmpty()) {
                this.b.remove(dVarA);
            }
        }
        if (str.equals(":all")) {
            for (I60.b.d dVar : this.b.keySet()) {
                java.util.Set<I60.b.a> set2 = this.b.get(dVar);
                set2.removeAll(hashSet);
                if (set2.isEmpty()) {
                    this.b.remove(dVar);
                }
            }
        }
        return this;
    }

    public I60.b o(java.lang.String str, java.lang.String str2) {
        F60.f.j(str);
        F60.f.j(str2);
        I60.b.d dVarA = I60.b.d.a(str);
        if (this.a.contains(dVarA) && this.c.containsKey(dVarA)) {
            I60.b.a aVarA = I60.b.a.a(str2);
            java.util.Map<I60.b.a, I60.b.C0032b> map = this.c.get(dVarA);
            map.remove(aVarA);
            if (map.isEmpty()) {
                this.c.remove(dVarA);
            }
        }
        return this;
    }

    public I60.b p(java.lang.String str, java.lang.String str2, java.lang.String... strArr) {
        F60.f.j(str);
        F60.f.j(str2);
        F60.f.m(strArr);
        I60.b.d dVarA = I60.b.d.a(str);
        I60.b.a aVarA = I60.b.a.a(str2);
        F60.f.g(this.d.containsKey(dVarA), "Cannot remove a protocol that is not set.");
        java.util.Map<I60.b.a, java.util.Set<I60.b.c>> map = this.d.get(dVarA);
        F60.f.g(map.containsKey(aVarA), "Cannot remove a protocol that is not set.");
        java.util.Set<I60.b.c> set = map.get(aVarA);
        for (java.lang.String str3 : strArr) {
            F60.f.j(str3);
            set.remove(I60.b.c.a(str3));
        }
        if (set.isEmpty()) {
            map.remove(aVarA);
            if (map.isEmpty()) {
                this.d.remove(dVarA);
            }
        }
        return this;
    }

    public I60.b q(java.lang.String... strArr) {
        F60.f.m(strArr);
        for (java.lang.String str : strArr) {
            F60.f.j(str);
            I60.b.d dVarA = I60.b.d.a(str);
            if (this.a.remove(dVarA)) {
                this.b.remove(dVarA);
                this.c.remove(dVarA);
                this.d.remove(dVarA);
            }
        }
        return this;
    }

    public final boolean s(H60.j jVar, H60.a aVar, java.util.Set<I60.b.c> set) {
        java.lang.String strB = jVar.b(aVar.getKey());
        if (strB.length() == 0) {
            strB = aVar.getValue();
        }
        if (!this.e) {
            aVar.setValue(strB);
        }
        java.util.Iterator<I60.b.c> it = set.iterator();
        while (it.hasNext()) {
            java.lang.String string = it.next().toString();
            if (!string.equals("#")) {
                if (G60.d.a(strB).startsWith(string + ":")) {
                    return true;
                }
            } else if (j(strB)) {
                return true;
            }
        }
        return false;
    }

    public b(I60.b bVar) {
        this();
        this.a.addAll(bVar.a);
        for (java.util.Map.Entry<I60.b.d, java.util.Set<I60.b.a>> entry : bVar.b.entrySet()) {
            this.b.put(entry.getKey(), new java.util.HashSet(entry.getValue()));
        }
        for (java.util.Map.Entry<I60.b.d, java.util.Map<I60.b.a, I60.b.C0032b>> entry2 : bVar.c.entrySet()) {
            this.c.put(entry2.getKey(), new java.util.HashMap(entry2.getValue()));
        }
        for (java.util.Map.Entry<I60.b.d, java.util.Map<I60.b.a, java.util.Set<I60.b.c>>> entry3 : bVar.d.entrySet()) {
            java.util.HashMap map = new java.util.HashMap();
            for (java.util.Map.Entry<I60.b.a, java.util.Set<I60.b.c>> entry4 : entry3.getValue().entrySet()) {
                map.put(entry4.getKey(), new java.util.HashSet(entry4.getValue()));
            }
            this.d.put(entry3.getKey(), map);
        }
        this.e = bVar.e;
    }
}
