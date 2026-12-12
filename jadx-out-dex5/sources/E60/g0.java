package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class g0 {
    public static final java.lang.String[] a = {"", e60.C0805v.G, e60.C0805v.D, e60.C0805v.B, e60.C0805v.C};
    public static final int b = 5;
    public static final java.lang.String c = "";

    @A50.b
    public static e60.InterfaceC0783b0 i(java.util.Map<java.lang.String, e60.InterfaceC0783b0> map, java.lang.String str) {
        for (java.lang.String str2 : a) {
            e60.InterfaceC0783b0 interfaceC0783b0 = map.get(java.lang.String.valueOf(str2) + str);
            if (interfaceC0783b0 != null) {
                return interfaceC0783b0;
            }
        }
        return null;
    }

    public static /* synthetic */ boolean w(java.lang.String str, java.util.Map.Entry entry) {
        return ((java.lang.String) entry.getKey()).startsWith(str);
    }

    public static /* synthetic */ e60.InterfaceC0783b0 x(java.util.Map.Entry entry) {
        return (e60.InterfaceC0783b0) entry.getValue();
    }

    public static /* synthetic */ boolean y(e60.M m, e60.InterfaceC0783b0 interfaceC0783b0) {
        return m.w(interfaceC0783b0.a()) || m.w(interfaceC0783b0.d());
    }

    @A50.a
    public abstract e60.h0 A(java.lang.String str, java.lang.String str2) throws java.io.IOException;

    @A50.a
    public abstract e60.i0 B(java.lang.String str, boolean z) throws java.io.IOException;

    @A50.a
    public abstract e60.InterfaceC0783b0 C(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException;

    public boolean D() {
        return false;
    }

    public void E() {
    }

    public abstract void d();

    public abstract void e() throws java.io.IOException;

    @A50.b
    public abstract e60.InterfaceC0783b0 f(java.lang.String str) throws java.io.IOException;

    @A50.a
    public java.util.Map<java.lang.String, e60.InterfaceC0783b0> g(java.lang.String... strArr) throws java.io.IOException {
        java.util.HashMap map = new java.util.HashMap(strArr.length);
        for (java.lang.String str : strArr) {
            e60.InterfaceC0783b0 interfaceC0783b0F = f(str);
            if (interfaceC0783b0F != null) {
                map.put(str, interfaceC0783b0F);
            }
        }
        return map;
    }

    @A50.b
    public final e60.InterfaceC0783b0 h(java.lang.String str) throws java.io.IOException {
        java.lang.String[] strArr = new java.lang.String[a.length];
        int i = 0;
        while (true) {
            java.lang.String[] strArr2 = a;
            if (i >= strArr2.length) {
                return j(strArr);
            }
            strArr[i] = java.lang.String.valueOf(strArr2[i]) + str;
            i++;
        }
    }

    @A50.b
    public e60.InterfaceC0783b0 j(java.lang.String... strArr) throws java.io.IOException {
        for (java.lang.String str : strArr) {
            e60.InterfaceC0783b0 interfaceC0783b0F = f(str);
            if (interfaceC0783b0F != null) {
                return interfaceC0783b0F;
            }
        }
        return null;
    }

    @A50.a
    public abstract java.util.List<e60.InterfaceC0783b0> k() throws java.io.IOException;

    @A50.a
    public java.util.Collection<java.lang.String> l(java.lang.String str) throws java.io.IOException {
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapO = o("");
        int iLastIndexOf = str.lastIndexOf(47);
        while (iLastIndexOf > 0) {
            java.lang.String strSubstring = str.substring(0, iLastIndexOf);
            if (mapO.containsKey(strSubstring)) {
                return java.util.Collections.singletonList(strSubstring);
            }
            iLastIndexOf = str.lastIndexOf(47, iLastIndexOf - 1);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.String str2 = str + '/';
        for (java.lang.String str3 : mapO.keySet()) {
            if (str3.startsWith(str2)) {
                arrayList.add(str3);
            }
        }
        return arrayList;
    }

    @A50.b
    @java.lang.Deprecated
    public final e60.InterfaceC0783b0 m(java.lang.String str) throws java.io.IOException {
        return h(str);
    }

    @A50.a
    public java.util.List<e60.InterfaceC0783b0> n() throws java.io.IOException {
        return p("");
    }

    @A50.a
    @java.lang.Deprecated
    public abstract java.util.Map<java.lang.String, e60.InterfaceC0783b0> o(java.lang.String str) throws java.io.IOException;

    @A50.a
    public java.util.List<e60.InterfaceC0783b0> p(java.lang.String str) throws java.io.IOException {
        java.util.List list;
        int iLastIndexOf = str.lastIndexOf(47);
        java.util.Map<java.lang.String, e60.InterfaceC0783b0> mapO = iLastIndexOf == -1 ? o("") : o(str.substring(0, iLastIndexOf + 1));
        int i = iLastIndexOf + 1;
        if (i == str.length()) {
            list = (java.util.List) mapO.values().stream().collect(java.util.stream.Collectors.toList());
        } else {
            final java.lang.String strSubstring = str.substring(i);
            list = (java.util.List) mapO.entrySet().stream().filter(new java.util.function.Predicate() { // from class: e60.d0
                @Override // java.util.function.Predicate
                public final boolean test(java.lang.Object obj) {
                    return e60.g0.w(strSubstring, (java.util.Map.Entry) obj);
                }
            }).map(new java.util.function.Function() { // from class: e60.e0
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return e60.g0.x((java.util.Map.Entry) obj);
                }
            }).collect(java.util.stream.Collectors.toList());
        }
        return java.util.Collections.unmodifiableList(list);
    }

    @A50.a
    public java.util.List<e60.InterfaceC0783b0> q(java.lang.String... strArr) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : strArr) {
            arrayList.addAll(p(str));
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    @A50.a
    public java.util.Set<e60.InterfaceC0783b0> r(final e60.M m) throws java.io.IOException {
        return (java.util.Set) n().stream().filter(new java.util.function.Predicate() { // from class: e60.f0
            @Override // java.util.function.Predicate
            public final boolean test(java.lang.Object obj) {
                return e60.g0.y(m, (e60.InterfaceC0783b0) obj);
            }
        }).collect(java.util.stream.Collectors.toSet());
    }

    public boolean s() throws java.io.IOException {
        return false;
    }

    public boolean t() throws java.io.IOException {
        return !n().isEmpty();
    }

    public boolean u() {
        return false;
    }

    public abstract boolean v(java.lang.String str) throws java.io.IOException;

    @A50.a
    public e60.C0792h z() {
        return new e60.C0792h(this);
    }
}
