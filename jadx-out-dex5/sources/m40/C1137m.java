package m40;

@Q30.c
/* renamed from: m40.m, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1137m extends m40.AbstractC1125a {
    public final m40.InterfaceC1134j b;
    public m40.C1137m.a c;
    public java.lang.String d;

    /* renamed from: m40.m$a */
    public enum a {
        UNINITIATED,
        CHALLENGE_RECEIVED,
        MSG_TYPE1_GENERATED,
        MSG_TYPE2_RECEVIED,
        MSG_TYPE3_GENERATED,
        FAILED
    }

    public C1137m(m40.InterfaceC1134j interfaceC1134j) {
        if (interfaceC1134j == null) {
            throw new java.lang.IllegalArgumentException("NTLM engine may not be null");
        }
        this.b = interfaceC1134j;
        this.c = m40.C1137m.a.UNINITIATED;
        this.d = null;
    }

    @Override // R30.d
    public java.lang.String a(java.lang.String str) {
        return null;
    }

    @Override // R30.d
    public boolean b() {
        m40.C1137m.a aVar = this.c;
        return aVar == m40.C1137m.a.MSG_TYPE3_GENERATED || aVar == m40.C1137m.a.FAILED;
    }

    @Override // R30.d
    public java.lang.String d() {
        return "ntlm";
    }

    @Override // R30.d
    public P30.InterfaceC0306f e(R30.m mVar, P30.t tVar) throws R30.i {
        java.lang.String strA;
        try {
            R30.p pVar = (R30.p) mVar;
            m40.C1137m.a aVar = this.c;
            if (aVar == m40.C1137m.a.FAILED) {
                throw new R30.i("NTLM authentication failed");
            }
            if (aVar == m40.C1137m.a.CHALLENGE_RECEIVED) {
                strA = this.b.b(pVar.c(), pVar.e());
                this.c = m40.C1137m.a.MSG_TYPE1_GENERATED;
            } else {
                if (aVar != m40.C1137m.a.MSG_TYPE2_RECEVIED) {
                    throw new R30.i("Unexpected state: " + this.c);
                }
                strA = this.b.a(pVar.d(), pVar.a(), pVar.c(), pVar.e(), this.d);
                this.c = m40.C1137m.a.MSG_TYPE3_GENERATED;
            }
            z40.C1928b c1928b = new z40.C1928b(32);
            if (j()) {
                c1928b.c("Proxy-Authorization");
            } else {
                c1928b.c("Authorization");
            }
            c1928b.c(": NTLM ");
            c1928b.c(strA);
            return new v40.C1669r(c1928b);
        } catch (java.lang.ClassCastException unused) {
            throw new R30.n("Credentials cannot be used for NTLM authentication: " + mVar.getClass().getName());
        }
    }

    @Override // R30.d
    public boolean g() {
        return true;
    }

    @Override // R30.d
    public java.lang.String h() {
        return null;
    }

    @Override // m40.AbstractC1125a
    public void k(z40.C1928b c1928b, int i, int i2) throws R30.o {
        java.lang.String strV = c1928b.v(i, i2);
        this.d = strV;
        if (strV.length() == 0) {
            if (this.c == m40.C1137m.a.UNINITIATED) {
                this.c = m40.C1137m.a.CHALLENGE_RECEIVED;
                return;
            } else {
                this.c = m40.C1137m.a.FAILED;
                return;
            }
        }
        m40.C1137m.a aVar = this.c;
        m40.C1137m.a aVar2 = m40.C1137m.a.MSG_TYPE1_GENERATED;
        if (aVar.compareTo(aVar2) < 0) {
            this.c = m40.C1137m.a.FAILED;
            throw new R30.o("Out of sequence NTLM response message");
        }
        if (this.c == aVar2) {
            this.c = m40.C1137m.a.MSG_TYPE2_RECEVIED;
        }
    }
}
