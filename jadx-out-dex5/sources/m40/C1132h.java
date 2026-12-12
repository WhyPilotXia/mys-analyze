package m40;

/* renamed from: m40.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1132h extends m40.AbstractC1130f {
    public static final java.lang.String g = "1.2.840.113554.1.2.2";

    public C1132h(boolean z) {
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
        return W30.b.e;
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
        return l(bArr, new org.ietf.jgss.Oid("1.2.840.113554.1.2.2"), str);
    }

    public C1132h() {
        super(false);
    }
}
