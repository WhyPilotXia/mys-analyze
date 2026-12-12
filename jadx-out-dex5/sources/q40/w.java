package q40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w extends q40.p {
    public static final java.lang.String c = "EEE, dd-MMM-yy HH:mm:ss z";
    public final java.lang.String[] b;

    public w(java.lang.String[] strArr) {
        if (strArr != null) {
            this.b = (java.lang.String[]) strArr.clone();
        } else {
            this.b = new java.lang.String[]{c};
        }
        i("path", new q40.C1455i());
        i("domain", new q40.u());
        i(g40.InterfaceC0959a.Z3, new q40.C1454h());
        i(g40.InterfaceC0959a.a4, new q40.C1456j());
        i(g40.InterfaceC0959a.b4, new q40.C1451e());
        i(g40.InterfaceC0959a.c4, new q40.C1453g(this.b));
    }

    @Override // g40.InterfaceC0966h
    public P30.InterfaceC0306f c() {
        return null;
    }

    @Override // g40.InterfaceC0966h
    public java.util.List<g40.InterfaceC0960b> d(P30.InterfaceC0306f interfaceC0306f, g40.C0963e c0963e) throws g40.k {
        z40.C1928b c1928b;
        v40.C1675x c1675x;
        if (interfaceC0306f == null) {
            throw new java.lang.IllegalArgumentException("Header may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        if (!interfaceC0306f.getName().equalsIgnoreCase("Set-Cookie")) {
            throw new g40.k("Unrecognized cookie header '" + interfaceC0306f.toString() + "'");
        }
        q40.v vVar = q40.v.a;
        if (interfaceC0306f instanceof P30.InterfaceC0305e) {
            P30.InterfaceC0305e interfaceC0305e = (P30.InterfaceC0305e) interfaceC0306f;
            c1928b = interfaceC0305e.getBuffer();
            c1675x = new v40.C1675x(interfaceC0305e.b(), c1928b.s());
        } else {
            java.lang.String value = interfaceC0306f.getValue();
            if (value == null) {
                throw new g40.k("Header value is null");
            }
            c1928b = new z40.C1928b(value.length());
            c1928b.c(value);
            c1675x = new v40.C1675x(0, c1928b.s());
        }
        return l(new P30.InterfaceC0307g[]{vVar.a(c1928b, c1675x)}, c0963e);
    }

    @Override // g40.InterfaceC0966h
    public java.util.List<P30.InterfaceC0306f> e(java.util.List<g40.InterfaceC0960b> list) {
        if (list == null) {
            throw new java.lang.IllegalArgumentException("List of cookies may not be null");
        }
        if (list.isEmpty()) {
            throw new java.lang.IllegalArgumentException("List of cookies may not be empty");
        }
        z40.C1928b c1928b = new z40.C1928b(list.size() * 20);
        c1928b.c("Cookie");
        c1928b.c(": ");
        for (int i = 0; i < list.size(); i++) {
            g40.InterfaceC0960b interfaceC0960b = list.get(i);
            if (i > 0) {
                c1928b.c(F60.c.b);
            }
            c1928b.c(interfaceC0960b.getName());
            java.lang.String value = interfaceC0960b.getValue();
            if (value != null) {
                c1928b.c("=");
                c1928b.c(value);
            }
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(1);
        arrayList.add(new v40.C1669r(c1928b));
        return arrayList;
    }

    @Override // g40.InterfaceC0966h
    public int getVersion() {
        return 0;
    }

    public java.lang.String toString() {
        return W30.e.b;
    }

    public w() {
        this(null);
    }
}
