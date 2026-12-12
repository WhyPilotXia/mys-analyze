package l40;

@Q30.b
/* renamed from: l40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1104c implements P30.InterfaceC0302b {
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
    
        if (java.lang.Integer.parseInt(r0[0].getValue()) < 0) goto L16;
     */
    @Override // P30.InterfaceC0302b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) {
        if (wVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP response may not be null.");
        }
        if (interfaceC1890f == null) {
            throw new java.lang.IllegalArgumentException("HTTP context may not be null.");
        }
        P30.I iA = wVar.r().a();
        P30.InterfaceC0306f interfaceC0306fB = wVar.B("Transfer-Encoding");
        if (interfaceC0306fB != null) {
            if (!y40.C1889e.r.equalsIgnoreCase(interfaceC0306fB.getValue())) {
                return false;
            }
        } else if (b(wVar)) {
            P30.InterfaceC0306f[] interfaceC0306fArrQ = wVar.q("Content-Length");
            if (interfaceC0306fArrQ.length == 1) {
            }
            return false;
        }
        P30.InterfaceC0309i interfaceC0309iW = wVar.w("Connection");
        if (!interfaceC0309iW.hasNext()) {
            interfaceC0309iW = wVar.w(X30.g.b);
        }
        if (interfaceC0309iW.hasNext()) {
            try {
                P30.M mC = c(interfaceC0309iW);
                boolean z = false;
                while (mC.hasNext()) {
                    java.lang.String strNextToken = mC.nextToken();
                    if (y40.C1889e.p.equalsIgnoreCase(strNextToken)) {
                        return false;
                    }
                    if (y40.C1889e.q.equalsIgnoreCase(strNextToken)) {
                        z = true;
                    }
                }
                if (z) {
                    return true;
                }
            } catch (P30.G unused) {
                return false;
            }
        }
        return !iA.h(P30.B.h);
    }

    public final boolean b(P30.w wVar) {
        int statusCode = wVar.r().getStatusCode();
        return (statusCode < 200 || statusCode == 204 || statusCode == 304 || statusCode == 205) ? false : true;
    }

    public P30.M c(P30.InterfaceC0309i interfaceC0309i) {
        return new v40.C1668q(interfaceC0309i);
    }
}
