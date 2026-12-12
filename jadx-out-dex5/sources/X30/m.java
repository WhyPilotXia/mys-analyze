package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m implements P30.y {
    public final N30.a a = N30.i.q(getClass());

    public final void a(P30.InterfaceC0309i interfaceC0309i, g40.InterfaceC0966h interfaceC0966h, g40.C0963e c0963e, T30.h hVar) {
        while (interfaceC0309i.hasNext()) {
            P30.InterfaceC0306f interfaceC0306fA0 = interfaceC0309i.a0();
            try {
                for (g40.InterfaceC0960b interfaceC0960b : interfaceC0966h.d(interfaceC0306fA0, c0963e)) {
                    try {
                        interfaceC0966h.a(interfaceC0960b, c0963e);
                        hVar.c(interfaceC0960b);
                        if (this.a.f()) {
                            this.a.o("Cookie accepted: \"" + interfaceC0960b + "\". ");
                        }
                    } catch (g40.k e) {
                        if (this.a.e()) {
                            this.a.n("Cookie rejected: \"" + interfaceC0960b + "\". " + e.getMessage());
                        }
                    }
                }
            } catch (g40.k e2) {
                if (this.a.e()) {
                    this.a.n("Invalid cookie header: \"" + interfaceC0306fA0 + "\". " + e2.getMessage());
                }
            }
        }
    }

    @Override // P30.y
    public void g(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        g40.InterfaceC0966h interfaceC0966h = (g40.InterfaceC0966h) interfaceC1890f.b(X30.a.c);
        if (interfaceC0966h == null) {
            this.a.o("Cookie spec not specified in HTTP context");
            return;
        }
        T30.h hVar = (T30.h) interfaceC1890f.b(X30.a.e);
        if (hVar == null) {
            this.a.o("Cookie store not specified in HTTP context");
            return;
        }
        g40.C0963e c0963e = (g40.C0963e) interfaceC1890f.b(X30.a.d);
        if (c0963e == null) {
            this.a.o("Cookie origin not specified in HTTP context");
            return;
        }
        a(wVar.w("Set-Cookie"), interfaceC0966h, c0963e, hVar);
        if (interfaceC0966h.getVersion() > 0) {
            a(wVar.w("Set-Cookie2"), interfaceC0966h, c0963e, hVar);
        }
    }
}
