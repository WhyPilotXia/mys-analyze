package o40;

@Q30.d
/* renamed from: o40.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1239i implements c40.InterfaceC0549d {
    public final d40.j a;

    public C1239i(d40.j jVar) {
        if (jVar == null) {
            throw new java.lang.IllegalArgumentException("SchemeRegistry must not be null.");
        }
        this.a = jVar;
    }

    @Override // c40.InterfaceC0549d
    public c40.C0547b a(P30.q qVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o {
        if (tVar == null) {
            throw new java.lang.IllegalStateException("Request must not be null.");
        }
        c40.C0547b c0547bB = b40.j.b(tVar.getParams());
        if (c0547bB != null) {
            return c0547bB;
        }
        if (qVar == null) {
            throw new java.lang.IllegalStateException("Target host must not be null.");
        }
        java.net.InetAddress inetAddressC = b40.j.c(tVar.getParams());
        P30.q qVarA = b40.j.a(tVar.getParams());
        try {
            boolean zE = this.a.c(qVar.c()).e();
            return qVarA == null ? new c40.C0547b(qVar, inetAddressC, zE) : new c40.C0547b(qVar, inetAddressC, qVarA, zE);
        } catch (java.lang.IllegalStateException e) {
            throw new P30.C0315o(e.getMessage());
        }
    }
}
