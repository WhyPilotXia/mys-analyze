package r40;

@Q30.b
/* renamed from: r40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1529d implements i40.InterfaceC1017e {
    public final int c;

    public C1529d(int i) {
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e9, code lost:
    
        if (r0 < 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00eb, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ec, code lost:
    
        return -1;
     */
    @Override // i40.InterfaceC1017e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long a(P30.s sVar) throws P30.C0315o, java.lang.NumberFormatException {
        long j;
        if (sVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP message may not be null");
        }
        boolean zD = sVar.getParams().d(w40.InterfaceC1779d.N);
        P30.InterfaceC0306f interfaceC0306fB = sVar.B("Transfer-Encoding");
        if (interfaceC0306fB != null) {
            try {
                P30.InterfaceC0307g[] interfaceC0307gArrA = interfaceC0306fB.a();
                if (zD) {
                    for (P30.InterfaceC0307g interfaceC0307g : interfaceC0307gArrA) {
                        java.lang.String name = interfaceC0307g.getName();
                        if (name != null && name.length() > 0 && !name.equalsIgnoreCase(y40.C1889e.r) && !name.equalsIgnoreCase(y40.C1889e.s)) {
                            throw new P30.H("Unsupported transfer encoding: " + name);
                        }
                    }
                }
                int length = interfaceC0307gArrA.length;
                if (y40.C1889e.s.equalsIgnoreCase(interfaceC0306fB.getValue())) {
                    return -1L;
                }
                if (length > 0 && y40.C1889e.r.equalsIgnoreCase(interfaceC0307gArrA[length - 1].getName())) {
                    return -2L;
                }
                if (zD) {
                    throw new P30.H("Chunk-encoding must be the last one applied");
                }
                return -1L;
            } catch (P30.G e) {
                throw new P30.H("Invalid Transfer-Encoding header value: " + interfaceC0306fB, e);
            }
        }
        if (sVar.B("Content-Length") == null) {
            return this.c;
        }
        P30.InterfaceC0306f[] interfaceC0306fArrQ = sVar.q("Content-Length");
        if (zD && interfaceC0306fArrQ.length > 1) {
            throw new P30.H("Multiple content length headers");
        }
        int length2 = interfaceC0306fArrQ.length - 1;
        while (true) {
            if (length2 < 0) {
                j = -1;
                break;
            }
            P30.InterfaceC0306f interfaceC0306f = interfaceC0306fArrQ[length2];
            try {
                j = java.lang.Long.parseLong(interfaceC0306f.getValue());
                break;
            } catch (java.lang.NumberFormatException unused) {
                if (zD) {
                    throw new P30.H("Invalid content length: " + interfaceC0306f.getValue());
                }
                length2--;
            }
        }
    }

    public C1529d() {
        this(-1);
    }
}
