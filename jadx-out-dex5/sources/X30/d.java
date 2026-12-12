package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements P30.v {
    public final N30.a a = N30.i.q(getClass());

    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws java.lang.IllegalStateException, P30.C0315o, java.io.IOException {
        java.net.URI uri;
        P30.InterfaceC0306f interfaceC0306fC;
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        if (tVar.z().getMethod().equalsIgnoreCase("CONNECT")) {
            return;
        }
        T30.h hVar = (T30.h) interfaceC1890f.b(X30.a.e);
        if (hVar == null) {
            this.a.o("Cookie store not specified in HTTP context");
            return;
        }
        g40.C0968j c0968j = (g40.C0968j) interfaceC1890f.b(X30.a.b);
        if (c0968j == null) {
            this.a.o("CookieSpec registry not specified in HTTP context");
            return;
        }
        P30.q qVar = (P30.q) interfaceC1890f.b(y40.InterfaceC1888d.d);
        if (qVar == null) {
            this.a.o("Target host not set in the context");
            return;
        }
        a40.p pVar = (a40.p) interfaceC1890f.b(y40.InterfaceC1888d.a);
        if (pVar == null) {
            this.a.o("HTTP connection not set in the context");
            return;
        }
        java.lang.String strB = W30.f.b(tVar.getParams());
        if (this.a.f()) {
            this.a.o("CookieSpec selected: " + strB);
        }
        if (tVar instanceof V30.l) {
            uri = ((V30.l) tVar).k();
        } else {
            try {
                uri = new java.net.URI(tVar.z().getUri());
            } catch (java.net.URISyntaxException e) {
                throw new P30.H("Invalid request URI: " + tVar.z().getUri(), e);
            }
        }
        java.lang.String strA = qVar.a();
        int iB = qVar.b();
        boolean z = false;
        if (iB < 0) {
            if (pVar.n().c() == 1) {
                iB = pVar.p();
            } else {
                java.lang.String strC = qVar.c();
                iB = strC.equalsIgnoreCase("http") ? 80 : strC.equalsIgnoreCase("https") ? 443 : 0;
            }
        }
        g40.C0963e c0963e = new g40.C0963e(strA, iB, uri.getPath(), pVar.h());
        g40.InterfaceC0966h interfaceC0966hB = c0968j.b(strB, tVar.getParams());
        java.util.ArrayList<g40.InterfaceC0960b> arrayList = new java.util.ArrayList(hVar.b());
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.Date date = new java.util.Date();
        for (g40.InterfaceC0960b interfaceC0960b : arrayList) {
            if (interfaceC0960b.k(date)) {
                if (this.a.f()) {
                    this.a.o("Cookie " + interfaceC0960b + " expired");
                }
            } else if (interfaceC0966hB.b(interfaceC0960b, c0963e)) {
                if (this.a.f()) {
                    this.a.o("Cookie " + interfaceC0960b + " match " + c0963e);
                }
                arrayList2.add(interfaceC0960b);
            }
        }
        if (!arrayList2.isEmpty()) {
            java.util.Iterator<P30.InterfaceC0306f> it = interfaceC0966hB.e(arrayList2).iterator();
            while (it.hasNext()) {
                tVar.s(it.next());
            }
        }
        int version = interfaceC0966hB.getVersion();
        if (version > 0) {
            for (g40.InterfaceC0960b interfaceC0960b2 : arrayList2) {
                if (version != interfaceC0960b2.getVersion() || !(interfaceC0960b2 instanceof g40.m)) {
                    z = true;
                }
            }
            if (z && (interfaceC0306fC = interfaceC0966hB.c()) != null) {
                tVar.s(interfaceC0306fC);
            }
        }
        interfaceC1890f.a(X30.a.c, interfaceC0966hB);
        interfaceC1890f.a(X30.a.d, c0963e);
    }
}
