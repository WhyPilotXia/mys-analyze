package m40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class q extends m40.AbstractC1125a {
    public final java.util.Map<java.lang.String, java.lang.String> b;

    public q(R30.k kVar) {
        super(kVar);
        this.b = new java.util.HashMap();
    }

    @Override // R30.d
    public java.lang.String a(java.lang.String str) {
        if (str == null) {
            return null;
        }
        return this.b.get(str.toLowerCase(java.util.Locale.ENGLISH));
    }

    @Override // R30.d
    public java.lang.String h() {
        return a("realm");
    }

    @Override // m40.AbstractC1125a
    public void k(z40.C1928b c1928b, int i, int i2) throws P30.G, R30.o {
        P30.InterfaceC0307g[] interfaceC0307gArrA = v40.C1658g.a.a(c1928b, new v40.C1675x(i, c1928b.s()));
        if (interfaceC0307gArrA.length == 0) {
            throw new R30.o("Authentication challenge is empty");
        }
        this.b.clear();
        for (P30.InterfaceC0307g interfaceC0307g : interfaceC0307gArrA) {
            this.b.put(interfaceC0307g.getName(), interfaceC0307g.getValue());
        }
    }

    public java.util.Map<java.lang.String, java.lang.String> l() {
        return this.b;
    }

    public q() {
        this(null);
    }
}
