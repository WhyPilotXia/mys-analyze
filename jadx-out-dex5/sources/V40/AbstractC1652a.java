package v40;

@Q30.c
/* renamed from: v40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1652a implements P30.s {
    public v40.C1670s a;
    public w40.i b;

    public AbstractC1652a(w40.i iVar) {
        this.a = new v40.C1670s();
        this.b = iVar;
    }

    @Override // P30.s
    public void A(java.lang.String str) {
        if (str == null) {
            return;
        }
        P30.InterfaceC0309i interfaceC0309iJ = this.a.j();
        while (interfaceC0309iJ.hasNext()) {
            if (str.equalsIgnoreCase(interfaceC0309iJ.a0().getName())) {
                interfaceC0309iJ.remove();
            }
        }
    }

    @Override // P30.s
    public P30.InterfaceC0306f B(java.lang.String str) {
        return this.a.g(str);
    }

    @Override // P30.s
    public P30.InterfaceC0306f[] C() {
        return this.a.e();
    }

    @Override // P30.s
    public void addHeader(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Header name may not be null");
        }
        this.a.a(new v40.C1653b(str, str2));
    }

    @Override // P30.s
    public void f(P30.InterfaceC0306f[] interfaceC0306fArr) {
        this.a.m(interfaceC0306fArr);
    }

    @Override // P30.s
    public w40.i getParams() {
        if (this.b == null) {
            this.b = new w40.C1777b();
        }
        return this.b;
    }

    @Override // P30.s
    public void j(P30.InterfaceC0306f interfaceC0306f) {
        this.a.l(interfaceC0306f);
    }

    @Override // P30.s
    public boolean l(java.lang.String str) {
        return this.a.c(str);
    }

    @Override // P30.s
    public void m(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Header name may not be null");
        }
        this.a.n(new v40.C1653b(str, str2));
    }

    @Override // P30.s
    public P30.InterfaceC0306f o(java.lang.String str) {
        return this.a.i(str);
    }

    @Override // P30.s
    public P30.InterfaceC0309i p() {
        return this.a.j();
    }

    @Override // P30.s
    public P30.InterfaceC0306f[] q(java.lang.String str) {
        return this.a.h(str);
    }

    @Override // P30.s
    public void s(P30.InterfaceC0306f interfaceC0306f) {
        this.a.a(interfaceC0306f);
    }

    @Override // P30.s
    public void u(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.b = iVar;
    }

    @Override // P30.s
    public P30.InterfaceC0309i w(java.lang.String str) {
        return this.a.k(str);
    }

    @Override // P30.s
    public void y(P30.InterfaceC0306f interfaceC0306f) {
        this.a.n(interfaceC0306f);
    }

    public AbstractC1652a() {
        this(null);
    }
}
