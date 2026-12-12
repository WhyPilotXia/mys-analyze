package q20;

/* renamed from: q20.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1439c {
    public static final java.lang.String b = "any";
    public static final java.util.Map<q20.d, q20.C1439c> c = new java.util.EnumMap(q20.d.class);
    public static final q20.C1439c.AbstractC0168c d;
    public static final q20.C1439c.AbstractC0168c e;
    public final java.util.Set<java.lang.String> a;

    /* renamed from: q20.c$a */
    public static class a extends q20.C1439c.AbstractC0168c {
        @Override // q20.C1439c.AbstractC0168c
        public boolean a(java.lang.String str) {
            return false;
        }

        @Override // q20.C1439c.AbstractC0168c
        public java.lang.String c() {
            throw new java.util.NoSuchElementException("Can't fetch any language from the empty language set.");
        }

        @Override // q20.C1439c.AbstractC0168c
        public boolean d() {
            return true;
        }

        @Override // q20.C1439c.AbstractC0168c
        public boolean e() {
            return false;
        }

        @Override // q20.C1439c.AbstractC0168c
        public q20.C1439c.AbstractC0168c f(q20.C1439c.AbstractC0168c abstractC0168c) {
            return this;
        }

        public java.lang.String toString() {
            return "NO_LANGUAGES";
        }
    }

    /* renamed from: q20.c$b */
    public static class b extends q20.C1439c.AbstractC0168c {
        @Override // q20.C1439c.AbstractC0168c
        public boolean a(java.lang.String str) {
            return true;
        }

        @Override // q20.C1439c.AbstractC0168c
        public java.lang.String c() {
            throw new java.util.NoSuchElementException("Can't fetch any language from the any language set.");
        }

        @Override // q20.C1439c.AbstractC0168c
        public boolean d() {
            return false;
        }

        @Override // q20.C1439c.AbstractC0168c
        public boolean e() {
            return false;
        }

        @Override // q20.C1439c.AbstractC0168c
        public q20.C1439c.AbstractC0168c f(q20.C1439c.AbstractC0168c abstractC0168c) {
            return abstractC0168c;
        }

        public java.lang.String toString() {
            return "ANY_LANGUAGE";
        }
    }

    /* renamed from: q20.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0168c {
        public static q20.C1439c.AbstractC0168c b(java.util.Set<java.lang.String> set) {
            return set.isEmpty() ? q20.C1439c.d : new q20.C1439c.d(set, null);
        }

        public abstract boolean a(java.lang.String str);

        public abstract java.lang.String c();

        public abstract boolean d();

        public abstract boolean e();

        public abstract q20.C1439c.AbstractC0168c f(q20.C1439c.AbstractC0168c abstractC0168c);
    }

    /* renamed from: q20.c$d */
    public static final class d extends q20.C1439c.AbstractC0168c {
        public final java.util.Set<java.lang.String> a;

        public /* synthetic */ d(java.util.Set set, q20.C1439c.a aVar) {
            this(set);
        }

        @Override // q20.C1439c.AbstractC0168c
        public boolean a(java.lang.String str) {
            return this.a.contains(str);
        }

        @Override // q20.C1439c.AbstractC0168c
        public java.lang.String c() {
            return this.a.iterator().next();
        }

        @Override // q20.C1439c.AbstractC0168c
        public boolean d() {
            return this.a.isEmpty();
        }

        @Override // q20.C1439c.AbstractC0168c
        public boolean e() {
            return this.a.size() == 1;
        }

        @Override // q20.C1439c.AbstractC0168c
        public q20.C1439c.AbstractC0168c f(q20.C1439c.AbstractC0168c abstractC0168c) {
            if (abstractC0168c == q20.C1439c.d) {
                return abstractC0168c;
            }
            if (abstractC0168c == q20.C1439c.e) {
                return this;
            }
            q20.C1439c.d dVar = (q20.C1439c.d) abstractC0168c;
            if (dVar.a.containsAll(this.a)) {
                return this;
            }
            java.util.HashSet hashSet = new java.util.HashSet(this.a);
            hashSet.retainAll(dVar.a);
            return q20.C1439c.AbstractC0168c.b(hashSet);
        }

        public java.util.Set<java.lang.String> g() {
            return this.a;
        }

        public java.lang.String toString() {
            return "Languages(" + this.a.toString() + ")";
        }

        public d(java.util.Set<java.lang.String> set) {
            this.a = java.util.Collections.unmodifiableSet(set);
        }
    }

    static {
        for (q20.d dVar : q20.d.values()) {
            c.put(dVar, a(d(dVar)));
        }
        d = new q20.C1439c.a();
        e = new q20.C1439c.b();
    }

    public C1439c(java.util.Set<java.lang.String> set) {
        this.a = set;
    }

    public static q20.C1439c a(java.lang.String str) {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.io.InputStream resourceAsStream = q20.C1439c.class.getClassLoader().getResourceAsStream(str);
        if (resourceAsStream == null) {
            throw new java.lang.IllegalArgumentException("Unable to resolve required resource: " + str);
        }
        java.util.Scanner scanner = new java.util.Scanner(resourceAsStream, "UTF-8");
        while (true) {
            boolean z = false;
            while (scanner.hasNextLine()) {
                java.lang.String strTrim = scanner.nextLine().trim();
                if (z) {
                    if (strTrim.endsWith(q20.f.c)) {
                        break;
                    }
                } else if (strTrim.startsWith("/*")) {
                    z = true;
                } else if (strTrim.length() > 0) {
                    hashSet.add(strTrim);
                }
            }
            return new q20.C1439c(java.util.Collections.unmodifiableSet(hashSet));
        }
    }

    public static q20.C1439c b(q20.d dVar) {
        return c.get(dVar);
    }

    public static java.lang.String d(q20.d dVar) {
        return java.lang.String.format("org/apache/commons/codec/language/bm/%s_languages.txt", dVar.getName());
    }

    public java.util.Set<java.lang.String> c() {
        return this.a;
    }
}
