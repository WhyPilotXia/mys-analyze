package d60;

/* renamed from: d60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0694a implements org.eclipse.jgit.transport.InterfaceC1333g1 {
    public static final java.lang.String g = "";
    public final java.io.File b;
    public final java.io.File c;
    public final java.lang.String d;
    public java.time.Instant e;
    public d60.C0694a.c f = new d60.C0694a.c(null);

    /* renamed from: d60.a$a, reason: collision with other inner class name */
    public static class C0121a implements org.eclipse.jgit.transport.InterfaceC1333g1.b {
        public static final java.util.Set<java.lang.String> d;
        public static final java.util.Set<java.lang.String> e;
        public java.util.Map<java.lang.String, java.lang.String> a;
        public java.util.Map<java.lang.String, java.util.List<java.lang.String>> b;
        public java.util.Map<java.lang.String, java.util.List<java.lang.String>> c;

        static {
            java.util.Comparator comparator = java.lang.String.CASE_INSENSITIVE_ORDER;
            java.util.TreeSet treeSet = new java.util.TreeSet(comparator);
            d = treeSet;
            treeSet.add(org.eclipse.jgit.transport.C1336h1.i);
            treeSet.add(org.eclipse.jgit.transport.C1336h1.u);
            treeSet.add(org.eclipse.jgit.transport.C1336h1.x);
            treeSet.add(org.eclipse.jgit.transport.C1336h1.F);
            treeSet.add(org.eclipse.jgit.transport.C1336h1.G);
            java.util.TreeSet treeSet2 = new java.util.TreeSet(comparator);
            e = treeSet2;
            treeSet2.add(org.eclipse.jgit.transport.C1336h1.h);
            treeSet2.add(org.eclipse.jgit.transport.C1336h1.n);
            treeSet2.add(org.eclipse.jgit.transport.C1336h1.G);
            treeSet2.add(org.eclipse.jgit.transport.C1336h1.J);
        }

        public static boolean c(java.lang.String str) {
            return e.contains(str.toUpperCase(java.util.Locale.ROOT));
        }

        @Override // org.eclipse.jgit.transport.InterfaceC1333g1.b
        public java.util.List<java.lang.String> a(java.lang.String str) {
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> map = this.c;
            java.util.List<java.lang.String> list = map != null ? map.get(str) : null;
            if (list == null) {
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> map2 = this.b;
                list = map2 != null ? map2.get(str) : null;
            }
            return (list == null || list.isEmpty()) ? new java.util.ArrayList() : new java.util.ArrayList(list);
        }

        @Override // org.eclipse.jgit.transport.InterfaceC1333g1.b
        @A50.a
        public java.util.Map<java.lang.String, java.util.List<java.lang.String>> b() {
            if (this.c == null && this.b == null) {
                return java.util.Collections.emptyMap();
            }
            java.util.TreeMap treeMap = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> map = this.b;
            if (map != null) {
                treeMap.putAll(map);
            }
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> map2 = this.c;
            if (map2 != null) {
                treeMap.putAll(map2);
            }
            return java.util.Collections.unmodifiableMap(treeMap);
        }

        public void d(d60.C0694a.C0121a c0121a) {
            if (c0121a == null) {
                return;
            }
            if (c0121a.a != null) {
                if (this.a == null) {
                    this.a = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
                }
                for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : c0121a.a.entrySet()) {
                    if (!this.a.containsKey(entry.getKey())) {
                        this.a.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (c0121a.c != null) {
                if (this.c == null) {
                    this.c = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
                }
                for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry2 : c0121a.c.entrySet()) {
                    if (!this.c.containsKey(entry2.getKey())) {
                        this.c.put(entry2.getKey(), entry2.getValue());
                    }
                }
            }
            if (c0121a.b != null) {
                if (this.b == null) {
                    this.b = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
                }
                for (java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>> entry3 : c0121a.b.entrySet()) {
                    java.util.List<java.lang.String> list = this.b.get(entry3.getKey());
                    if (list == null) {
                        this.b.put(entry3.getKey(), new java.util.ArrayList(entry3.getValue()));
                    } else {
                        list.addAll(entry3.getValue());
                    }
                }
            }
        }

        public final java.util.List<java.lang.String> e(java.util.List<java.lang.String> list, java.io.File file) {
            java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
            java.util.Iterator<java.lang.String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(d60.C0694a.o(it.next(), file).getPath());
            }
            return arrayList;
        }

        public void f(java.lang.String str, java.lang.String str2) {
            if (str2 == null) {
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> map = this.b;
                if (map != null) {
                    map.remove(str);
                }
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> map2 = this.c;
                if (map2 != null) {
                    map2.remove(str);
                }
                java.util.Map<java.lang.String, java.lang.String> map3 = this.a;
                if (map3 != null) {
                    map3.remove(str);
                    return;
                }
                return;
            }
            if (!d.contains(str)) {
                if (this.a == null) {
                    this.a = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
                }
                if (this.a.containsKey(str)) {
                    return;
                }
                this.a.put(str, str2);
                return;
            }
            if (this.b == null) {
                this.b = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
            }
            java.util.List<java.lang.String> arrayList = this.b.get(str);
            if (arrayList == null) {
                arrayList = new java.util.ArrayList<>(4);
                this.b.put(str, arrayList);
            }
            arrayList.add(str2);
        }

        public void g(java.lang.String str, java.util.List<java.lang.String> list) {
            if (list.isEmpty()) {
                return;
            }
            if (!d.contains(str)) {
                if (this.c == null) {
                    this.c = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
                }
                if (this.c.containsKey(str)) {
                    return;
                }
                this.c.put(str, list);
                return;
            }
            if (this.b == null) {
                this.b = new java.util.TreeMap(java.lang.String.CASE_INSENSITIVE_ORDER);
            }
            java.util.List<java.lang.String> list2 = this.b.get(str);
            if (list2 != null) {
                list2.addAll(list);
            } else {
                this.b.put(str, new java.util.ArrayList(list));
            }
        }

        @Override // org.eclipse.jgit.transport.InterfaceC1333g1.b
        @A50.a
        public java.util.Map<java.lang.String, java.lang.String> getOptions() {
            java.util.Map<java.lang.String, java.lang.String> map = this.a;
            return map == null ? java.util.Collections.emptyMap() : java.util.Collections.unmodifiableMap(map);
        }

        @Override // org.eclipse.jgit.transport.InterfaceC1333g1.b
        public java.lang.String getValue(java.lang.String str) {
            java.util.Map<java.lang.String, java.lang.String> map = this.a;
            java.lang.String str2 = map != null ? map.get(str) : null;
            if (str2 != null) {
                return str2;
            }
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> map2 = this.c;
            java.util.List<java.lang.String> list = map2 != null ? map2.get(str) : null;
            if (list == null) {
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> map3 = this.b;
                list = map3 != null ? map3.get(str) : null;
            }
            return (list == null || list.isEmpty()) ? str2 : list.get(0);
        }

        public final java.util.List<java.lang.String> h(java.util.List<java.lang.String> list, java.lang.String str, d60.C0694a.b bVar) {
            java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
            java.util.Iterator<java.lang.String> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(bVar.a(it.next(), str));
            }
            return arrayList;
        }

        public void i(java.lang.String str, int i, java.lang.String str2, java.lang.String str3, java.io.File file) {
            java.util.List<java.lang.String> list;
            if (i < 0) {
                i = d60.C0694a.k(getValue(org.eclipse.jgit.transport.C1336h1.A));
            }
            if (i < 0) {
                i = 22;
            }
            int i2 = i;
            if (str2 == null || str2.isEmpty()) {
                str2 = getValue(org.eclipse.jgit.transport.C1336h1.I);
            }
            d60.C0694a.b bVar = new d60.C0694a.b(str, i2, (str2 == null || str2.isEmpty()) ? str3 : str2, str3, file);
            java.util.Map<java.lang.String, java.lang.String> map = this.a;
            if (map != null) {
                java.lang.String str4 = map.get(org.eclipse.jgit.transport.C1336h1.r);
                if (str4 == null || str4.isEmpty()) {
                    this.a.put(org.eclipse.jgit.transport.C1336h1.r, str);
                } else {
                    java.lang.String strA = bVar.a(str4, "h");
                    this.a.put(org.eclipse.jgit.transport.C1336h1.r, strA);
                    bVar.b('h', strA);
                }
            }
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> map2 = this.b;
            if (map2 != null) {
                java.util.List<java.lang.String> list2 = map2.get(org.eclipse.jgit.transport.C1336h1.u);
                if (list2 != null) {
                    this.b.put(org.eclipse.jgit.transport.C1336h1.u, e(h(list2, "dhlru", bVar), file));
                }
                java.util.List<java.lang.String> list3 = this.b.get(org.eclipse.jgit.transport.C1336h1.i);
                if (list3 != null) {
                    this.b.put(org.eclipse.jgit.transport.C1336h1.i, e(h(list3, "dhlru", bVar), file));
                }
            }
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> map3 = this.c;
            if (map3 != null && (list = map3.get(org.eclipse.jgit.transport.C1336h1.J)) != null) {
                this.c.put(org.eclipse.jgit.transport.C1336h1.J, e(list, file));
            }
            java.util.Map<java.lang.String, java.lang.String> map4 = this.a;
            if (map4 != null) {
                java.lang.String str5 = map4.get(org.eclipse.jgit.transport.C1336h1.t);
                if (str5 != null) {
                    this.a.put(org.eclipse.jgit.transport.C1336h1.t, d60.C0694a.o(bVar.a(str5, "dhlru"), file).getPath());
                }
                java.lang.String str6 = this.a.get(org.eclipse.jgit.transport.C1336h1.m);
                if (str6 != null) {
                    this.a.put(org.eclipse.jgit.transport.C1336h1.m, d60.C0694a.o(bVar.a(str6, "ChLlnpru"), file).getPath());
                }
                java.lang.String str7 = this.a.get(org.eclipse.jgit.transport.C1336h1.w);
                if (str7 != null) {
                    this.a.put(org.eclipse.jgit.transport.C1336h1.w, bVar.a(str7, "CdhlnprTu"));
                }
                java.lang.String str8 = this.a.get(org.eclipse.jgit.transport.C1336h1.E);
                if (str8 != null) {
                    this.a.put(org.eclipse.jgit.transport.C1336h1.E, bVar.a(str8, "Cdhlnpru"));
                }
                java.lang.String str9 = this.a.get(org.eclipse.jgit.transport.C1336h1.C);
                if (str9 != null) {
                    this.a.put(org.eclipse.jgit.transport.C1336h1.C, bVar.a(str9, "hpr"));
                }
            }
        }

        public java.lang.String toString() {
            return "HostEntry [options=" + this.a + ", multiOptions=" + this.b + ", listOptions=" + this.c + "]";
        }
    }

    /* renamed from: d60.a$b */
    public static class b {
        public final java.util.Map<java.lang.Character, java.lang.String> a;

        public b(java.lang.String str, int i, java.lang.String str2, java.lang.String str3, java.io.File file) {
            java.util.HashMap map = new java.util.HashMap();
            this.a = map;
            map.put('%', "%");
            map.put('d', file.getPath());
            map.put('h', str);
            java.lang.String strH = v60.g0.i().h();
            map.put('l', strH);
            int iIndexOf = strH.indexOf(46);
            map.put('L', iIndexOf > 0 ? strH.substring(0, iIndexOf) : strH);
            map.put('n', str);
            map.put('p', java.lang.Integer.toString(i));
            map.put('r', str2 == null ? "" : str2);
            map.put('u', str3);
            map.put('C', a("%l%h%p%r", "hlpr"));
            map.put('T', "NONE");
        }

        public java.lang.String a(java.lang.String str, java.lang.String str2) {
            int i;
            if (str == null || str.length() <= 1 || str.indexOf(37) < 0) {
                return str;
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            int length = str.length();
            int i2 = 0;
            while (i2 < length) {
                int iIndexOf = str.indexOf(37, i2);
                if (iIndexOf < 0 || (i = iIndexOf + 1) >= length) {
                    sb.append(str.substring(i2));
                    break;
                }
                char cCharAt = str.charAt(i);
                java.lang.String str3 = (cCharAt == '%' || str2.indexOf(cCharAt) >= 0) ? this.a.get(java.lang.Character.valueOf(cCharAt)) : null;
                if (str3 == null) {
                    sb.append(str.substring(i2, iIndexOf + 2));
                } else {
                    sb.append(str.substring(i2, iIndexOf));
                    sb.append(str3);
                }
                i2 = iIndexOf + 2;
            }
            return sb.toString();
        }

        public void b(char c, java.lang.String str) {
            this.a.put(java.lang.Character.valueOf(c), str);
            if ("lhpr".indexOf(c) >= 0) {
                this.a.put('C', a("%l%h%p%r", "hlpr"));
            }
        }
    }

    public C0694a(@A50.a java.io.File file, @A50.a java.io.File file2, @A50.a java.lang.String str) {
        this.b = file;
        this.c = file2;
        this.d = str;
    }

    public static java.lang.String c(java.lang.String str) {
        return (str.startsWith(q20.g.g) && str.endsWith(q20.g.g) && str.length() > 1) ? str.substring(1, str.length() - 1) : str;
    }

    public static boolean d(java.lang.String str) {
        if (str == null) {
            return false;
        }
        return org.eclipse.jgit.transport.C1336h1.K.equals(str) || org.eclipse.jgit.transport.C1336h1.L.equals(str) || "true".equals(str);
    }

    public static boolean f(java.lang.String str, java.lang.String str2) {
        return str.startsWith("!") ? !j(str.substring(1), str2) : j(str, str2);
    }

    public static boolean j(java.lang.String str, java.lang.String str2) {
        if (str.indexOf(42) < 0 && str.indexOf(63) < 0) {
            return str.equals(str2);
        }
        try {
            J50.c cVar = new J50.c(str, (java.lang.Character) null);
            cVar.a(str2);
            return cVar.j();
        } catch (H50.r unused) {
            return false;
        }
    }

    public static int k(java.lang.String str) {
        if (str == null) {
            return -1;
        }
        try {
            return java.lang.Integer.parseUnsignedInt(str);
        } catch (java.lang.NumberFormatException unused) {
            return -1;
        }
    }

    public static java.lang.String m(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (!java.lang.Character.isSpaceChar(str.charAt(i))) {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    public static java.io.File o(java.lang.String str, java.io.File file) {
        if (!str.startsWith("~/")) {
            if (!str.startsWith("~" + java.io.File.separator)) {
                java.io.File file2 = new java.io.File(str);
                return file2.isAbsolute() ? file2 : new java.io.File(file, str);
            }
        }
        return new java.io.File(file, str.substring(2));
    }

    public java.lang.String e() {
        return this.d;
    }

    @Override // org.eclipse.jgit.transport.InterfaceC1333g1
    @A50.a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public d60.C0694a.C0121a a(@A50.a java.lang.String str, int i, java.lang.String str2) {
        d60.C0694a.c cVarL = l();
        java.lang.String strN = n(str, i, str2);
        d60.C0694a.C0121a c0121a = cVarL.b.get(strN);
        if (c0121a != null) {
            return c0121a;
        }
        d60.C0694a.C0121a c0121a2 = new d60.C0694a.C0121a();
        c0121a2.d(cVarL.a.get(""));
        for (java.util.Map.Entry<java.lang.String, d60.C0694a.C0121a> entry : cVarL.a.entrySet()) {
            if (f(entry.getKey(), str)) {
                c0121a2.d(entry.getValue());
            }
        }
        c0121a2.i(str, i, str2, this.d, this.b);
        cVarL.b.put(strN, c0121a2);
        return c0121a2;
    }

    public final java.util.Map<java.lang.String, d60.C0694a.C0121a> h(java.io.BufferedReader bufferedReader) throws java.io.IOException {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.ArrayList arrayList = new java.util.ArrayList(4);
        d60.C0694a.C0121a c0121a = new d60.C0694a.C0121a();
        arrayList.add(c0121a);
        linkedHashMap.put("", c0121a);
        while (true) {
            java.lang.String line = bufferedReader.readLine();
            if (line == null) {
                return linkedHashMap;
            }
            java.lang.String strTrim = line.trim();
            if (!strTrim.isEmpty() && !strTrim.startsWith("#")) {
                java.lang.String[] strArrSplit = strTrim.split("[ \t]*[= \t]", 2);
                java.lang.String strC = c(strArrSplit[0].trim());
                java.lang.String strTrim2 = strArrSplit.length > 1 ? strArrSplit[1].trim() : "";
                if (v60.e0.d("Host", strC)) {
                    arrayList.clear();
                    for (java.lang.String str : i(strTrim2)) {
                        if (str != null && !str.isEmpty()) {
                            d60.C0694a.C0121a c0121a2 = (d60.C0694a.C0121a) linkedHashMap.get(str);
                            if (c0121a2 == null) {
                                c0121a2 = new d60.C0694a.C0121a();
                                linkedHashMap.put(str, c0121a2);
                            }
                            arrayList.add(c0121a2);
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    if (d60.C0694a.C0121a.c(strC)) {
                        java.util.List<java.lang.String> listQ = q(strC, i(strTrim2));
                        java.util.Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((d60.C0694a.C0121a) it.next()).g(strC, listQ);
                        }
                    } else if (!strTrim2.isEmpty()) {
                        java.lang.String strP = p(strC, c(strTrim2));
                        java.util.Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((d60.C0694a.C0121a) it2.next()).f(strC, strP);
                        }
                    }
                }
            }
        }
    }

    public final java.util.List<java.lang.String> i(java.lang.String str) {
        int iIndexOf;
        java.util.ArrayList arrayList = new java.util.ArrayList(4);
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (java.lang.Character.isSpaceChar(str.charAt(i))) {
                i++;
            } else {
                if (str.charAt(i) == '\"') {
                    int i2 = i + 1;
                    iIndexOf = str.indexOf(34, i2);
                    if (iIndexOf < i2) {
                        break;
                    }
                    arrayList.add(str.substring(i2, iIndexOf));
                } else {
                    iIndexOf = i + 1;
                    while (iIndexOf < length && !java.lang.Character.isSpaceChar(str.charAt(iIndexOf))) {
                        iIndexOf++;
                    }
                    arrayList.add(str.substring(i, iIndexOf));
                }
                i = iIndexOf + 1;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized d60.C0694a.c l() {
        try {
            java.time.Instant instantE = v60.AbstractC1745f.f.E(this.c);
            if (!instantE.equals(this.e)) {
                java.lang.Throwable th = null;
                d60.C0694a.c cVar = new d60.C0694a.c(0 == true ? 1 : 0);
                try {
                    java.io.BufferedReader bufferedReaderNewBufferedReader = java.nio.file.Files.newBufferedReader(this.c.toPath(), java.nio.charset.StandardCharsets.UTF_8);
                    try {
                        cVar.a = h(bufferedReaderNewBufferedReader);
                        if (bufferedReaderNewBufferedReader != null) {
                            bufferedReaderNewBufferedReader.close();
                        }
                        this.e = instantE;
                        this.f = cVar;
                    } catch (java.lang.Throwable th2) {
                        if (bufferedReaderNewBufferedReader != null) {
                            bufferedReaderNewBufferedReader.close();
                        }
                        throw th2;
                    }
                } catch (java.lang.Throwable th3) {
                    if (0 == 0) {
                        throw th3;
                    }
                    if (null == th3) {
                        throw null;
                    }
                    try {
                        th.addSuppressed(th3);
                        throw null;
                    } catch (java.io.IOException | java.lang.RuntimeException unused) {
                    }
                }
            }
        } finally {
        }
        return this.f;
    }

    @A50.a
    public final java.lang.String n(@A50.a java.lang.String str, int i, java.lang.String str2) {
        if (i > 0) {
            str = java.lang.String.valueOf(str) + f40.C0860a.d + java.lang.Integer.toString(i);
        }
        if (str2 == null || str2.isEmpty()) {
            return str;
        }
        return str2 + '@' + str;
    }

    public java.lang.String p(java.lang.String str, java.lang.String str2) {
        return java.lang.String.CASE_INSENSITIVE_ORDER.compare(str, org.eclipse.jgit.transport.C1336h1.B) == 0 ? m(str2) : str2;
    }

    public java.util.List<java.lang.String> q(java.lang.String str, java.util.List<java.lang.String> list) {
        return list;
    }

    public java.lang.String toString() {
        return "OpenSshConfig [home=" + this.b + ", configFile=" + this.c + ", lastModified=" + this.e + ", state=" + this.f + "]";
    }

    /* renamed from: d60.a$c */
    public static class c {
        public java.util.Map<java.lang.String, d60.C0694a.C0121a> a;
        public java.util.Map<java.lang.String, d60.C0694a.C0121a> b;

        public c() {
            this.a = new java.util.LinkedHashMap();
            this.b = new java.util.HashMap();
        }

        public java.lang.String toString() {
            return "State [entries=" + this.a + ", hosts=" + this.b + "]";
        }

        public /* synthetic */ c(d60.C0694a.c cVar) {
            this();
        }
    }
}
