package q40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class p extends q40.AbstractC1448b {
    public static java.lang.String j(g40.C0963e c0963e) {
        return c0963e.a();
    }

    public static java.lang.String k(g40.C0963e c0963e) {
        java.lang.String strB = c0963e.b();
        int iLastIndexOf = strB.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            return strB;
        }
        if (iLastIndexOf == 0) {
            iLastIndexOf = 1;
        }
        return strB.substring(0, iLastIndexOf);
    }

    @Override // g40.InterfaceC0966h
    public void a(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) throws g40.k {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        java.util.Iterator<g40.InterfaceC0961c> it = h().iterator();
        while (it.hasNext()) {
            it.next().a(interfaceC0960b, c0963e);
        }
    }

    @Override // g40.InterfaceC0966h
    public boolean b(g40.InterfaceC0960b interfaceC0960b, g40.C0963e c0963e) {
        if (interfaceC0960b == null) {
            throw new java.lang.IllegalArgumentException("Cookie may not be null");
        }
        if (c0963e == null) {
            throw new java.lang.IllegalArgumentException("Cookie origin may not be null");
        }
        java.util.Iterator<g40.InterfaceC0961c> it = h().iterator();
        while (it.hasNext()) {
            if (!it.next().b(interfaceC0960b, c0963e)) {
                return false;
            }
        }
        return true;
    }

    public java.util.List<g40.InterfaceC0960b> l(P30.InterfaceC0307g[] interfaceC0307gArr, g40.C0963e c0963e) throws g40.k {
        java.util.ArrayList arrayList = new java.util.ArrayList(interfaceC0307gArr.length);
        for (P30.InterfaceC0307g interfaceC0307g : interfaceC0307gArr) {
            java.lang.String name = interfaceC0307g.getName();
            java.lang.String value = interfaceC0307g.getValue();
            if (name == null || name.length() == 0) {
                throw new g40.k("Cookie name may not be empty");
            }
            q40.C1450d c1450d = new q40.C1450d(name, value);
            c1450d.A(k(c0963e));
            c1450d.z(j(c0963e));
            P30.E[] parameters = interfaceC0307g.getParameters();
            for (int length = parameters.length - 1; length >= 0; length--) {
                P30.E e = parameters[length];
                java.lang.String lowerCase = e.getName().toLowerCase(java.util.Locale.ENGLISH);
                c1450d.m(lowerCase, e.getValue());
                g40.InterfaceC0961c interfaceC0961cF = f(lowerCase);
                if (interfaceC0961cF != null) {
                    interfaceC0961cF.c(c1450d, e.getValue());
                }
            }
            arrayList.add(c1450d);
        }
        return arrayList;
    }
}
