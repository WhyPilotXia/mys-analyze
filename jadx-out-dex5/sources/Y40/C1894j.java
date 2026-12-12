package y40;

@Q30.b
/* renamed from: y40.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1894j {
    public static final void b(P30.InterfaceC0310j interfaceC0310j) {
        try {
            interfaceC0310j.close();
        } catch (java.io.IOException unused) {
        }
    }

    public boolean a(P30.t tVar, P30.w wVar) {
        int statusCode;
        return ("HEAD".equalsIgnoreCase(tVar.z().getMethod()) || (statusCode = wVar.r().getStatusCode()) < 200 || statusCode == 204 || statusCode == 304 || statusCode == 205) ? false : true;
    }

    public P30.w c(P30.t tVar, P30.InterfaceC0310j interfaceC0310j, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC0310j == null) {
            throw new java.lang.IllegalArgumentException("HTTP connection may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        P30.w wVarN0 = null;
        int statusCode = 0;
        while (true) {
            if (wVarN0 != null && statusCode >= 200) {
                return wVarN0;
            }
            wVarN0 = interfaceC0310j.N0();
            if (a(tVar, wVarN0)) {
                interfaceC0310j.J1(wVarN0);
            }
            statusCode = wVarN0.r().getStatusCode();
        }
    }

    public P30.w d(P30.t tVar, P30.InterfaceC0310j interfaceC0310j, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC0310j == null) {
            throw new java.lang.IllegalArgumentException("HTTP connection may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        interfaceC1890f.a(y40.InterfaceC1888d.a, interfaceC0310j);
        interfaceC1890f.a(y40.InterfaceC1888d.f, java.lang.Boolean.FALSE);
        interfaceC0310j.d2(tVar);
        P30.w wVar = null;
        if (tVar instanceof P30.InterfaceC0314n) {
            P30.I iA = tVar.z().a();
            P30.InterfaceC0314n interfaceC0314n = (P30.InterfaceC0314n) tVar;
            boolean z = true;
            if (interfaceC0314n.e() && !iA.h(P30.B.h)) {
                interfaceC0310j.flush();
                if (interfaceC0310j.t1(tVar.getParams().k(w40.InterfaceC1779d.P, 2000))) {
                    P30.w wVarN0 = interfaceC0310j.N0();
                    if (a(tVar, wVarN0)) {
                        interfaceC0310j.J1(wVarN0);
                    }
                    int statusCode = wVarN0.r().getStatusCode();
                    if (statusCode >= 200) {
                        z = false;
                        wVar = wVarN0;
                    } else if (statusCode != 100) {
                        throw new P30.H("Unexpected response: " + wVarN0.r());
                    }
                }
            }
            if (z) {
                interfaceC0310j.n0(interfaceC0314n);
            }
        }
        interfaceC0310j.flush();
        interfaceC1890f.a(y40.InterfaceC1888d.f, java.lang.Boolean.TRUE);
        return wVar;
    }

    public P30.w e(P30.t tVar, P30.InterfaceC0310j interfaceC0310j, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC0310j == null) {
            throw new java.lang.IllegalArgumentException("Client connection may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        try {
            P30.w wVarD = d(tVar, interfaceC0310j, interfaceC1890f);
            return wVarD == null ? c(tVar, interfaceC0310j, interfaceC1890f) : wVarD;
        } catch (P30.C0315o e) {
            b(interfaceC0310j);
            throw e;
        } catch (java.io.IOException e2) {
            b(interfaceC0310j);
            throw e2;
        } catch (java.lang.RuntimeException e3) {
            b(interfaceC0310j);
            throw e3;
        }
    }

    public void f(P30.w wVar, y40.InterfaceC1893i interfaceC1893i, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null");
        }
        if (interfaceC1893i == null) {
            throw new java.lang.IllegalArgumentException("HTTP processor may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        interfaceC1890f.a(y40.InterfaceC1888d.c, wVar);
        interfaceC1893i.g(wVar, interfaceC1890f);
    }

    public void g(P30.t tVar, y40.InterfaceC1893i interfaceC1893i, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (interfaceC1893i == null) {
            throw new java.lang.IllegalArgumentException("HTTP processor may not be null");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null");
        }
        interfaceC1890f.a(y40.InterfaceC1888d.b, tVar);
        interfaceC1893i.process(tVar, interfaceC1890f);
    }
}
