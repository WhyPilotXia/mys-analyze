package m40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o extends m40.AbstractC1130f {
    public static final java.lang.String i = "1.3.6.1.5.5.2";
    public static final java.lang.String j = "1.2.840.113554.1.2.2";
    public final N30.a g;
    public final m40.t h;

    public o(m40.t tVar, boolean z) {
        super(z);
        this.g = N30.i.q(getClass());
        this.h = tVar;
    }

    @Override // R30.d
    public java.lang.String a(java.lang.String str) {
        if (str != null) {
            return null;
        }
        throw new java.lang.IllegalArgumentException("Parameter name may not be null");
    }

    @Override // R30.d
    public java.lang.String d() {
        return "Negotiate";
    }

    @Override // m40.AbstractC1130f, R30.d
    public P30.InterfaceC0306f e(R30.m mVar, P30.t tVar) throws R30.i {
        return f(mVar, tVar, null);
    }

    @Override // m40.AbstractC1130f, m40.AbstractC1125a, R30.l
    public P30.InterfaceC0306f f(R30.m mVar, P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws R30.i {
        return super.f(mVar, tVar, interfaceC1890f);
    }

    @Override // R30.d
    public boolean g() {
        return true;
    }

    @Override // R30.d
    public java.lang.String h() {
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.ietf.jgss.GSSException */
    @Override // m40.AbstractC1130f
    public byte[] m(byte[] bArr, java.lang.String str) throws org.ietf.jgss.GSSException {
        boolean z;
        m40.t tVar;
        try {
            bArr = l(bArr, new org.ietf.jgss.Oid("1.3.6.1.5.5.2"), str);
            z = false;
        } catch (org.ietf.jgss.GSSException e) {
            if (e.getMajor() != 2) {
                throw e;
            }
            this.g.o("GSSException BAD_MECH, retry with Kerberos MECH");
            z = true;
        }
        if (!z) {
            return bArr;
        }
        this.g.o("Using Kerberos MECH 1.2.840.113554.1.2.2");
        byte[] bArrL = l(bArr, new org.ietf.jgss.Oid("1.2.840.113554.1.2.2"), str);
        if (bArrL == null || (tVar = this.h) == null) {
            return bArrL;
        }
        try {
            return tVar.a(bArrL);
        } catch (java.io.IOException e2) {
            this.g.h(e2.getMessage(), e2);
            return bArrL;
        }
    }

    public o(m40.t tVar) {
        this(tVar, false);
    }

    public o() {
        this(null, false);
    }
}
