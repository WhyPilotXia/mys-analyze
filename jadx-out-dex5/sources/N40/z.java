package n40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z implements T30.t {
    public static java.security.Principal b(R30.h hVar) {
        R30.m mVarD;
        R30.d dVarB = hVar.b();
        if (dVarB == null || !dVarB.b() || !dVarB.g() || (mVarD = hVar.d()) == null) {
            return null;
        }
        return mVarD.b();
    }

    @Override // T30.t
    public java.lang.Object a(y40.InterfaceC1890f interfaceC1890f) {
        java.security.Principal principalB;
        javax.net.ssl.SSLSession sSLSessionQ;
        R30.h hVar = (R30.h) interfaceC1890f.b(X30.a.i);
        if (hVar != null) {
            principalB = b(hVar);
            if (principalB == null) {
                principalB = b((R30.h) interfaceC1890f.b(X30.a.j));
            }
        } else {
            principalB = null;
        }
        if (principalB != null) {
            return principalB;
        }
        a40.p pVar = (a40.p) interfaceC1890f.b(y40.InterfaceC1888d.a);
        return (!pVar.isOpen() || (sSLSessionQ = pVar.q()) == null) ? principalB : sSLSessionQ.getLocalPrincipal();
    }
}
