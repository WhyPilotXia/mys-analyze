package q40;

@Q30.c
/* renamed from: q40.B, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1445B extends q40.p {
    public static final g40.C0964f d = new g40.C0964f();
    public static final java.lang.String[] e = {"EEE, dd MMM yyyy HH:mm:ss zzz", q40.r.b, q40.r.c};
    public final java.lang.String[] b;
    public final boolean c;

    public C1445B(java.lang.String[] strArr, boolean z) {
        if (strArr != null) {
            this.b = (java.lang.String[]) strArr.clone();
        } else {
            this.b = e;
        }
        this.c = z;
        i("version", new q40.D());
        i("path", new q40.C1455i());
        i("domain", new q40.C1444A());
        i(g40.InterfaceC0959a.Z3, new q40.C1454h());
        i(g40.InterfaceC0959a.a4, new q40.C1456j());
        i(g40.InterfaceC0959a.b4, new q40.C1451e());
        i(g40.InterfaceC0959a.c4, new q40.C1453g(this.b));
    }

    @Override // q40.p, g40.InterfaceC0966h
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        java.lang.String name = interfaceC0960b.getName();
        if (name.indexOf(32) != -1) {
            throw new g40.C0965g("Cookie name may not contain blanks");
        }
        if (name.startsWith("$")) {
            throw new g40.C0965g("Cookie name may not start with $");
        }
        super.a(interfaceC0960b, c0963e);
    }

    @Override // g40.InterfaceC0966h
    public P30.InterfaceC0306f c() {
        return null;
    }

    @Override // g40.InterfaceC0966h
    public java.util.List<g40.InterfaceC0960b> d(P30.InterfaceC0306f interfaceC0306f, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0306f == null) {
            throw new java.lang.IllegalArgumentException("Header may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        if (interfaceC0306f.getName().equalsIgnoreCase("Set-Cookie")) {
            return l(interfaceC0306f.a(), c0963e);
        }
        throw new g40.k("Unrecognized cookie header '" + interfaceC0306f.toString() + "'");
    }

    @Override // g40.InterfaceC0966h
    public java.util.List<P30.InterfaceC0306f> e(java.util.List<g40.InterfaceC0960b> list) {
        if (list == null) {
            throw new java.lang.IllegalArgumentException("List of cookies may not be null");
        }
        if (list.isEmpty()) {
            throw new java.lang.IllegalArgumentException("List of cookies may not be empty");
        }
        if (list.size() > 1) {
            java.util.ArrayList arrayList = new java.util.ArrayList(list);
            java.util.Collections.sort(arrayList, d);
            list = arrayList;
        }
        return this.c ? n(list) : m(list);
    }

    @Override // g40.InterfaceC0966h
    public int getVersion() {
        return 1;
    }

    public final java.util.List<P30.InterfaceC0306f> m(java.util.List<g40.InterfaceC0960b> list) {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        for (g40.InterfaceC0960b interfaceC0960b : list) {
            int version = interfaceC0960b.getVersion();
            z40.C1928b c1928b = new z40.C1928b(40);
            c1928b.c("Cookie: ");
            c1928b.c("$Version=");
            c1928b.c(java.lang.Integer.toString(version));
            c1928b.c(F60.c.b);
            o(c1928b, interfaceC0960b, version);
            arrayList.add(new v40.C1669r(c1928b));
        }
        return arrayList;
    }

    public final java.util.List<P30.InterfaceC0306f> n(java.util.List<g40.InterfaceC0960b> list) {
        int version = Integer.MAX_VALUE;
        for (g40.InterfaceC0960b interfaceC0960b : list) {
            if (interfaceC0960b.getVersion() < version) {
                version = interfaceC0960b.getVersion();
            }
        }
        z40.C1928b c1928b = new z40.C1928b(list.size() * 40);
        c1928b.c("Cookie");
        c1928b.c(": ");
        c1928b.c("$Version=");
        c1928b.c(java.lang.Integer.toString(version));
        for (g40.InterfaceC0960b interfaceC0960b2 : list) {
            c1928b.c(F60.c.b);
            o(c1928b, interfaceC0960b2, version);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(1);
        arrayList.add(new v40.C1669r(c1928b));
        return arrayList;
    }

    public void o(z40.C1928b c1928b, g40.InterfaceC0960b interfaceC0960b, int i) {
        p(c1928b, interfaceC0960b.getName(), interfaceC0960b.getValue(), i);
        if (interfaceC0960b.getPath() != null && (interfaceC0960b instanceof g40.InterfaceC0959a) && ((g40.InterfaceC0959a) interfaceC0960b).g("path")) {
            c1928b.c(F60.c.b);
            p(c1928b, "$Path", interfaceC0960b.getPath(), i);
        }
        if (interfaceC0960b.i() != null && (interfaceC0960b instanceof g40.InterfaceC0959a) && ((g40.InterfaceC0959a) interfaceC0960b).g("domain")) {
            c1928b.c(F60.c.b);
            p(c1928b, "$Domain", interfaceC0960b.i(), i);
        }
    }

    public void p(z40.C1928b c1928b, java.lang.String str, java.lang.String str2, int i) {
        c1928b.c(str);
        c1928b.c("=");
        if (str2 != null) {
            if (i <= 0) {
                c1928b.c(str2);
                return;
            }
            c1928b.a('\"');
            c1928b.c(str2);
            c1928b.a('\"');
        }
    }

    public java.lang.String toString() {
        return W30.e.c;
    }

    public C1445B() {
        this(null, false);
    }
}
