package V30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends V30.j {
    public static final java.lang.String h = "OPTIONS";

    public f() {
    }

    public java.util.Set<java.lang.String> H(P30.w wVar) throws P30.G {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        P30.InterfaceC0309i interfaceC0309iW = wVar.w(P30.p.g);
        java.util.HashSet hashSet = new java.util.HashSet();
        while (interfaceC0309iW.hasNext()) {
            for (P30.InterfaceC0307g interfaceC0307g : interfaceC0309iW.a0().a()) {
                hashSet.add(interfaceC0307g.getName());
            }
        }
        return hashSet;
    }

    @Override // V30.j, V30.l
    public java.lang.String getMethod() {
        return h;
    }

    public f(java.net.URI uri) {
        G(uri);
    }

    public f(java.lang.String str) {
        G(java.net.URI.create(str));
    }
}
