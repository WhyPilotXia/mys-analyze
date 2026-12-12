package q20;

/* renamed from: q20.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1438b {
    public static final java.util.Map<q20.d, q20.C1438b> c = new java.util.EnumMap(q20.d.class);
    public static final java.lang.String d = "org/apache/commons/codec/language/bm/lang.txt";
    public final q20.C1439c a;
    public final java.util.List<q20.C1438b.C0167b> b;

    /* renamed from: q20.b$b, reason: collision with other inner class name */
    public static final class C0167b {
        public final boolean a;
        public final java.util.Set<java.lang.String> b;
        public final java.util.regex.Pattern c;

        public boolean c(java.lang.String str) {
            return this.c.matcher(str).find();
        }

        public C0167b(java.util.regex.Pattern pattern, java.util.Set<java.lang.String> set, boolean z) {
            this.c = pattern;
            this.b = set;
            this.a = z;
        }
    }

    static {
        for (q20.d dVar : q20.d.values()) {
            c.put(dVar, d(d, q20.C1439c.b(dVar)));
        }
    }

    public C1438b(java.util.List<q20.C1438b.C0167b> list, q20.C1439c c1439c) {
        this.b = java.util.Collections.unmodifiableList(list);
        this.a = c1439c;
    }

    public static q20.C1438b c(q20.d dVar) {
        return c.get(dVar);
    }

    public static q20.C1438b d(java.lang.String str, q20.C1439c c1439c) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.io.InputStream resourceAsStream = q20.C1438b.class.getClassLoader().getResourceAsStream(str);
        if (resourceAsStream == null) {
            throw new java.lang.IllegalStateException("Unable to resolve required resource:org/apache/commons/codec/language/bm/lang.txt");
        }
        java.util.Scanner scanner = new java.util.Scanner(resourceAsStream, "UTF-8");
        while (true) {
            boolean z = false;
            while (scanner.hasNextLine()) {
                java.lang.String strNextLine = scanner.nextLine();
                if (z) {
                    if (strNextLine.endsWith(q20.f.c)) {
                        break;
                    }
                } else if (strNextLine.startsWith("/*")) {
                    z = true;
                } else {
                    int iIndexOf = strNextLine.indexOf("//");
                    java.lang.String strTrim = (iIndexOf >= 0 ? strNextLine.substring(0, iIndexOf) : strNextLine).trim();
                    if (strTrim.length() != 0) {
                        java.lang.String[] strArrSplit = strTrim.split(org.eclipse.jgit.transport.j2.g.p);
                        if (strArrSplit.length != 3) {
                            java.lang.System.err.println("Warning: malformed line '" + strNextLine + "'");
                        } else {
                            arrayList.add(new q20.C1438b.C0167b(java.util.regex.Pattern.compile(strArrSplit[0]), new java.util.HashSet(java.util.Arrays.asList(strArrSplit[1].split("\\+"))), strArrSplit[2].equals("true")));
                        }
                    }
                }
            }
            return new q20.C1438b(arrayList, c1439c);
        }
    }

    public java.lang.String a(java.lang.String str) {
        q20.C1439c.AbstractC0168c abstractC0168cB = b(str);
        return abstractC0168cB.e() ? abstractC0168cB.c() : q20.C1439c.b;
    }

    public q20.C1439c.AbstractC0168c b(java.lang.String str) {
        java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ENGLISH);
        java.util.HashSet hashSet = new java.util.HashSet(this.a.c());
        for (q20.C1438b.C0167b c0167b : this.b) {
            if (c0167b.c(lowerCase)) {
                if (c0167b.a) {
                    hashSet.retainAll(c0167b.b);
                } else {
                    hashSet.removeAll(c0167b.b);
                }
            }
        }
        q20.C1439c.AbstractC0168c abstractC0168cB = q20.C1439c.AbstractC0168c.b(hashSet);
        return abstractC0168cB.equals(q20.C1439c.d) ? q20.C1439c.e : abstractC0168cB;
    }
}
