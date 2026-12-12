package m40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r extends m40.AbstractC1130f {
    public static final java.lang.String g = "1.3.6.1.5.5.2";

    public r(boolean z) {
        super(z);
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

    @Override // m40.AbstractC1130f
    public byte[] m(byte[] bArr, java.lang.String str) throws org.ietf.jgss.GSSException {
        return l(bArr, new org.ietf.jgss.Oid("1.3.6.1.5.5.2"), str);
    }

    public r() {
        super(false);
    }
}
