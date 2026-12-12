package e60;

/* renamed from: e60.u, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0804u {
    public final java.util.List<e60.C0803t> a;
    public final java.util.Map<java.lang.Object, java.lang.Object> b = new java.util.concurrent.ConcurrentHashMap(16, 0.75f, 1);
    public final e60.C0804u c;
    public volatile java.util.List<e60.C0803t> d;
    public volatile e60.C0804u.c e;

    /* renamed from: e60.u$a */
    public static class a extends java.util.AbstractSet<java.lang.String> {
        public final java.util.Map<java.lang.String, java.lang.String> a;

        /* renamed from: e60.u$a$a, reason: collision with other inner class name */
        public class C0126a implements java.util.Iterator<java.lang.String> {
            public final /* synthetic */ java.util.Iterator b;

            public C0126a(java.util.Iterator it) {
                this.b = it;
            }

            @Override // java.util.Iterator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public java.lang.String next() {
                return (java.lang.String) this.b.next();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new java.lang.UnsupportedOperationException();
            }
        }

        public a(java.util.Map<java.lang.String, java.lang.String> map) {
            this.a = map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(java.lang.Object obj) {
            if (!(obj instanceof java.lang.String)) {
                return false;
            }
            java.lang.String str = (java.lang.String) obj;
            return this.a.containsKey(str) || this.a.containsKey(v60.e0.l(str));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public java.util.Iterator<java.lang.String> iterator() {
            return new e60.C0804u.a.C0126a(this.a.values().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }
    }

    /* renamed from: e60.u$b */
    public static class b implements java.util.Comparator<e60.C0803t> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e60.C0803t c0803t, e60.C0803t c0803t2) {
            return e60.C0804u.b(c0803t.b, c0803t.c, c0803t.d, c0803t2.b, c0803t2.c, c0803t2.d);
        }

        public /* synthetic */ b(e60.C0804u.b bVar) {
            this();
        }
    }

    /* renamed from: e60.u$c */
    public static class c {
        public final e60.C0804u.a a;
        public final java.util.Map<java.lang.String, java.util.Set<java.lang.String>> b;

        public c(e60.C0804u c0804u) {
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
            java.util.HashMap map = new java.util.HashMap();
            while (c0804u != null) {
                for (e60.C0803t c0803t : c0804u.a) {
                    java.lang.String str = c0803t.b;
                    if (str != null) {
                        java.lang.String strL = v60.e0.l(str);
                        if (!linkedHashMap.containsKey(strL)) {
                            linkedHashMap.put(strL, c0803t.b);
                        }
                        if (c0803t.c != null) {
                            java.util.Set linkedHashSet = (java.util.Set) map.get(strL);
                            if (linkedHashSet == null) {
                                linkedHashSet = new java.util.LinkedHashSet();
                                map.put(strL, linkedHashSet);
                            }
                            linkedHashSet.add(c0803t.c);
                        }
                    }
                }
                c0804u = c0804u.c;
            }
            this.a = new e60.C0804u.a(linkedHashMap);
            this.b = map;
        }
    }

    public C0804u(java.util.List<e60.C0803t> list, e60.C0804u c0804u) {
        this.a = list;
        this.c = c0804u;
    }

    public static int b(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6) {
        int iC;
        int iB = v60.e0.b(str, str4);
        if (iB != 0) {
            return iB;
        }
        if (str2 == null && str5 != null) {
            return -1;
        }
        if (str2 == null || str5 != null) {
            return (str2 == null || (iC = v60.e0.c(str2, str5)) == 0) ? v60.e0.b(str3, str6) : iC;
        }
        return 1;
    }

    public static java.util.List<e60.C0803t> m(java.util.List<e60.C0803t> list) {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        for (e60.C0803t c0803t : list) {
            if (c0803t.b != null && c0803t.d != null) {
                arrayList.add(c0803t);
            }
        }
        java.util.Collections.sort(arrayList, new e60.C0804u.b(null));
        return arrayList;
    }

    public final int c(java.util.List<e60.C0803t> list, int i, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        while (i < list.size() && list.get(i).e(str, str2, str3)) {
            i++;
        }
        return i;
    }

    public final int d(java.util.List<e60.C0803t> list, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = (i + size) >>> 1;
            e60.C0803t c0803t = list.get(i2);
            int iB = b(str, str2, str3, c0803t.b, c0803t.c, c0803t.d);
            if (iB < 0) {
                size = i2;
            } else {
                if (iB == 0) {
                    return e(list, i2, str, str2, str3);
                }
                i = i2 + 1;
            }
        }
        return -(i + 1);
    }

    public final int e(java.util.List<e60.C0803t> list, int i, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        while (i > 0 && list.get(i - 1).e(str, str2, str3)) {
            i--;
        }
        return i;
    }

    public java.lang.String[] f(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.util.List<e60.C0803t> listN = n();
        int iD = d(listN, str, str2, str3);
        if (iD < 0) {
            return null;
        }
        int iC = c(listN, iD, str, str2, str3);
        java.lang.String[] strArr = new java.lang.String[iC - iD];
        int i = 0;
        while (iD < iC) {
            strArr[i] = listN.get(iD).e;
            i++;
            iD++;
        }
        return strArr;
    }

    public java.util.Set<java.lang.String> g(java.lang.String str, java.lang.String str2) {
        return h(str, str2, false);
    }

    public java.util.Set<java.lang.String> h(java.lang.String str, java.lang.String str2, boolean z) {
        return new e60.C0804u.a(i(str, str2, z));
    }

    public final java.util.Map<java.lang.String, java.lang.String> i(java.lang.String str, java.lang.String str2, boolean z) {
        e60.C0804u c0804u;
        java.util.List<e60.C0803t> listN = n();
        int iD = d(listN, str, str2, "");
        if (iD < 0) {
            iD = -(iD + 1);
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        while (iD < listN.size()) {
            int i = iD + 1;
            e60.C0803t c0803t = listN.get(iD);
            if (!c0803t.d(str, str2)) {
                break;
            }
            java.lang.String str3 = c0803t.d;
            if (str3 != null) {
                java.lang.String strL = v60.e0.l(str3);
                if (!linkedHashMap.containsKey(strL)) {
                    linkedHashMap.put(strL, c0803t.d);
                }
            }
            iD = i;
        }
        if (z && (c0804u = this.c) != null) {
            linkedHashMap.putAll(c0804u.i(str, str2, z));
        }
        return linkedHashMap;
    }

    public java.util.Set<java.lang.String> j() {
        return l().a;
    }

    public java.util.Set<java.lang.String> k(java.lang.String str) {
        java.util.Map<java.lang.String, java.util.Set<java.lang.String>> map = l().b;
        java.util.Set<java.lang.String> set = map.get(str);
        if (set == null) {
            set = map.get(v60.e0.l(str));
        }
        return set == null ? java.util.Collections.emptySet() : java.util.Collections.unmodifiableSet(set);
    }

    public final e60.C0804u.c l() {
        e60.C0804u.c cVar = this.e;
        if (cVar != null) {
            return cVar;
        }
        e60.C0804u.c cVar2 = new e60.C0804u.c(this);
        this.e = cVar2;
        return cVar2;
    }

    public final java.util.List<e60.C0803t> n() {
        java.util.List<e60.C0803t> list = this.d;
        if (list != null) {
            return list;
        }
        java.util.List<e60.C0803t> listM = m(this.a);
        this.d = listM;
        return listM;
    }
}
