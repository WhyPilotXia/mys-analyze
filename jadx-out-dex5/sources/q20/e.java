package q20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public static final java.util.Map<q20.d, java.util.Set<java.lang.String>> e;
    public final q20.C1438b a;
    public final q20.d b;
    public final q20.h c;
    public final boolean d;

    public static class a implements java.lang.CharSequence {
        public final /* synthetic */ java.lang.CharSequence a;
        public final /* synthetic */ java.lang.CharSequence[][] b;

        public a(java.lang.CharSequence charSequence, java.lang.CharSequence[][] charSequenceArr) {
            this.a = charSequence;
            this.b = charSequenceArr;
        }

        @Override // java.lang.CharSequence
        public char charAt(int i) {
            return this.a.charAt(i);
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.a.length();
        }

        @Override // java.lang.CharSequence
        public java.lang.CharSequence subSequence(int i, int i2) {
            if (i == i2) {
                return "";
            }
            int i3 = i2 - 1;
            java.lang.CharSequence charSequence = this.b[i][i3];
            if (charSequence != null) {
                return charSequence;
            }
            java.lang.CharSequence charSequenceSubSequence = this.a.subSequence(i, i2);
            this.b[i][i3] = charSequenceSubSequence;
            return charSequenceSubSequence;
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[q20.d.values().length];
            a = iArr;
            try {
                iArr[q20.d.SEPHARDIC.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                a[q20.d.ASHKENAZI.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                a[q20.d.GENERIC.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public static final class c {
        public final java.util.Set<q20.g.k> a;

        public /* synthetic */ c(java.util.Set set, q20.e.a aVar) {
            this(set);
        }

        public static q20.e.c c(q20.C1439c.AbstractC0168c abstractC0168c) {
            return new q20.e.c(java.util.Collections.singleton(new q20.g.k("", abstractC0168c)));
        }

        public q20.e.c a(java.lang.CharSequence charSequence) {
            java.util.HashSet hashSet = new java.util.HashSet();
            java.util.Iterator<q20.g.k> it = this.a.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().c(charSequence));
            }
            return new q20.e.c(hashSet);
        }

        public q20.e.c b(q20.g.l lVar) {
            java.util.HashSet hashSet = new java.util.HashSet();
            for (q20.g.k kVar : this.a) {
                java.util.Iterator<q20.g.k> it = lVar.a().iterator();
                while (it.hasNext()) {
                    q20.g.k kVarF = kVar.f(it.next());
                    if (!kVarF.d().d()) {
                        hashSet.add(kVarF);
                    }
                }
            }
            return new q20.e.c(hashSet);
        }

        public java.util.Set<q20.g.k> d() {
            return this.a;
        }

        public java.lang.String e() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            for (q20.g.k kVar : this.a) {
                if (sb.length() > 0) {
                    sb.append("|");
                }
                sb.append(kVar.e());
            }
            return sb.toString();
        }

        public c(java.util.Set<q20.g.k> set) {
            this.a = set;
        }
    }

    public static final class d {
        public final java.util.List<q20.g> a;
        public final java.lang.CharSequence b;
        public q20.e.c c;
        public int d;
        public boolean e;

        public d(java.util.List<q20.g> list, java.lang.CharSequence charSequence, q20.e.c cVar, int i) {
            if (list == null) {
                throw new java.lang.NullPointerException("The finalRules argument must not be null");
            }
            this.a = list;
            this.c = cVar;
            this.b = charSequence;
            this.d = i;
        }

        public int a() {
            return this.d;
        }

        public q20.e.c b() {
            return this.c;
        }

        public q20.e.d c() {
            int i = 0;
            this.e = false;
            java.util.Iterator<q20.g> it = this.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                q20.g next = it.next();
                int length = next.l().length();
                if (next.s(this.b, this.d)) {
                    this.c = this.c.b(next.m());
                    this.e = true;
                    i = length;
                    break;
                }
                i = length;
            }
            this.d += this.e ? i : 1;
            return this;
        }

        public boolean d() {
            return this.e;
        }
    }

    static {
        java.util.EnumMap enumMap = new java.util.EnumMap(q20.d.class);
        e = enumMap;
        enumMap.put((java.util.EnumMap) q20.d.ASHKENAZI, (q20.d) java.util.Collections.unmodifiableSet(new java.util.HashSet(java.util.Arrays.asList("bar", "ben", "da", "de", "van", "von"))));
        enumMap.put((java.util.EnumMap) q20.d.SEPHARDIC, (q20.d) java.util.Collections.unmodifiableSet(new java.util.HashSet(java.util.Arrays.asList("al", "el", "da", "dal", "de", "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"))));
        enumMap.put((java.util.EnumMap) q20.d.GENERIC, (q20.d) java.util.Collections.unmodifiableSet(new java.util.HashSet(java.util.Arrays.asList("da", "dal", "de", "del", "dela", "de la", "della", "des", "di", "do", "dos", "du", "van", "von"))));
    }

    public e(q20.d dVar, q20.h hVar, boolean z) {
        q20.h hVar2 = q20.h.RULES;
        if (hVar == hVar2) {
            throw new java.lang.IllegalArgumentException("ruleType must not be " + hVar2);
        }
        this.b = dVar;
        this.c = hVar;
        this.d = z;
        this.a = q20.C1438b.c(dVar);
    }

    public static java.lang.CharSequence b(java.lang.CharSequence charSequence) {
        return new q20.e.a(charSequence, (java.lang.CharSequence[][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) java.lang.CharSequence.class, charSequence.length(), charSequence.length()));
    }

    public static java.lang.String i(java.lang.Iterable<java.lang.String> iterable, java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator<java.lang.String> it = iterable.iterator();
        if (it.hasNext()) {
            sb.append(it.next());
        }
        while (it.hasNext()) {
            sb.append(str);
            sb.append(it.next());
        }
        return sb.toString();
    }

    public final q20.e.c a(q20.e.c cVar, java.util.List<q20.g> list) {
        if (list == null) {
            throw new java.lang.NullPointerException("finalRules can not be null");
        }
        if (list.isEmpty()) {
            return cVar;
        }
        java.util.TreeSet treeSet = new java.util.TreeSet(q20.g.k.c);
        for (q20.g.k kVar : cVar.d()) {
            q20.e.c cVarC = q20.e.c.c(kVar.d());
            java.lang.CharSequence charSequenceB = b(kVar.e());
            int iA = 0;
            while (iA < charSequenceB.length()) {
                q20.e.d dVarC = new q20.e.d(list, charSequenceB, cVarC, iA).c();
                boolean zD = dVarC.d();
                q20.e.c cVarB = dVarC.b();
                q20.e.c cVarA = !zD ? cVarB.a(charSequenceB.subSequence(iA, iA + 1)) : cVarB;
                iA = dVarC.a();
                cVarC = cVarA;
            }
            treeSet.addAll(cVarC.d());
        }
        return new q20.e.c(treeSet, null);
    }

    public java.lang.String c(java.lang.String str) {
        return d(str, this.a.b(str));
    }

    public java.lang.String d(java.lang.String str, q20.C1439c.AbstractC0168c abstractC0168c) {
        java.lang.String strI;
        java.util.List<q20.g> listJ = q20.g.j(this.b, q20.h.RULES, abstractC0168c);
        java.util.List<q20.g> listI = q20.g.i(this.b, this.c, qs.Q0.c);
        java.util.List<q20.g> listJ2 = q20.g.j(this.b, this.c, abstractC0168c);
        java.lang.String strTrim = str.toLowerCase(java.util.Locale.ENGLISH).replace(Y30.f.h, ' ').trim();
        int iA = 0;
        if (this.b == q20.d.GENERIC) {
            if (strTrim.length() >= 2 && strTrim.substring(0, 2).equals("d'")) {
                java.lang.String strSubstring = strTrim.substring(2);
                return "(" + c(strSubstring) + ")-(" + c("d" + strSubstring) + ")";
            }
            for (java.lang.String str2 : e.get(this.b)) {
                if (strTrim.startsWith(str2 + org.eclipse.jgit.transport.M.c)) {
                    java.lang.String strSubstring2 = strTrim.substring(str2.length() + 1);
                    return "(" + c(strSubstring2) + ")-(" + c(str2 + strSubstring2) + ")";
                }
            }
        }
        java.util.List listAsList = java.util.Arrays.asList(strTrim.split(org.eclipse.jgit.transport.j2.g.p));
        java.util.ArrayList<java.lang.String> arrayList = new java.util.ArrayList();
        int i = q20.e.b.a[this.b.ordinal()];
        if (i == 1) {
            java.util.Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                java.lang.String[] strArrSplit = ((java.lang.String) it.next()).split("'");
                arrayList.add(strArrSplit[strArrSplit.length - 1]);
            }
            arrayList.removeAll(e.get(this.b));
        } else if (i == 2) {
            arrayList.addAll(listAsList);
            arrayList.removeAll(e.get(this.b));
        } else {
            if (i != 3) {
                throw new java.lang.IllegalStateException("Unreachable case: " + this.b);
            }
            arrayList.addAll(listAsList);
        }
        if (this.d) {
            strI = i(arrayList, org.eclipse.jgit.transport.M.c);
        } else {
            if (arrayList.size() != 1) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                for (java.lang.String str3 : arrayList) {
                    sb.append("-");
                    sb.append(c(str3));
                }
                return sb.substring(1);
            }
            strI = (java.lang.String) listAsList.iterator().next();
        }
        q20.e.c cVarC = q20.e.c.c(abstractC0168c);
        java.lang.CharSequence charSequenceB = b(strI);
        while (iA < charSequenceB.length()) {
            q20.e.d dVarC = new q20.e.d(listJ, charSequenceB, cVarC, iA).c();
            iA = dVarC.a();
            cVarC = dVarC.b();
        }
        return a(a(cVarC, listI), listJ2).e();
    }

    public q20.C1438b e() {
        return this.a;
    }

    public q20.d f() {
        return this.b;
    }

    public q20.h g() {
        return this.c;
    }

    public boolean h() {
        return this.d;
    }
}
