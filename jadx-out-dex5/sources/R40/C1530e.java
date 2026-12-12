package r40;

@Q30.b
/* renamed from: r40.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1530e implements i40.InterfaceC1017e {
    public final int c;

    public C1530e(int i) {
        this.c = i;
    }

    @Override // i40.InterfaceC1017e
    public long a(P30.s sVar) throws P30.C0315o, java.lang.NumberFormatException {
        if (sVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP message may not be null");
        }
        P30.InterfaceC0306f interfaceC0306fB = sVar.B("Transfer-Encoding");
        if (interfaceC0306fB != null) {
            java.lang.String value = interfaceC0306fB.getValue();
            if (y40.C1889e.r.equalsIgnoreCase(value)) {
                if (!sVar.a().h(P30.B.h)) {
                    return -2L;
                }
                throw new P30.H("Chunked transfer encoding not allowed for " + sVar.a());
            }
            if (y40.C1889e.s.equalsIgnoreCase(value)) {
                return -1L;
            }
            throw new P30.H("Unsupported transfer encoding: " + value);
        }
        P30.InterfaceC0306f interfaceC0306fB2 = sVar.B("Content-Length");
        if (interfaceC0306fB2 == null) {
            return this.c;
        }
        java.lang.String value2 = interfaceC0306fB2.getValue();
        try {
            long j = java.lang.Long.parseLong(value2);
            if (j >= 0) {
                return j;
            }
            throw new P30.H("Negative content length: " + value2);
        } catch (java.lang.NumberFormatException unused) {
            throw new P30.H("Invalid content length: " + value2);
        }
    }

    public C1530e() {
        this(-1);
    }
}
