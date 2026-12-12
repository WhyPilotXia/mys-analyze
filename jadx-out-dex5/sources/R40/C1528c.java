package r40;

@Q30.b
/* renamed from: r40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1528c {
    public final i40.InterfaceC1017e a;

    public C1528c(i40.InterfaceC1017e interfaceC1017e) {
        if (interfaceC1017e == null) {
            throw new java.lang.IllegalArgumentException("Content length strategy may not be null");
        }
        this.a = interfaceC1017e;
    }

    public java.io.OutputStream a(u40.g gVar, P30.s sVar) throws P30.C0315o, java.io.IOException {
        long jA = this.a.a(sVar);
        return jA == -2 ? new s40.C1552f(gVar) : jA == -1 ? new s40.C1563q(gVar) : new s40.C1554h(gVar, jA);
    }

    public void b(u40.g gVar, P30.s sVar, P30.InterfaceC0313m interfaceC0313m) throws P30.C0315o, java.io.IOException {
        if (gVar == null) {
            throw new java.lang.IllegalArgumentException("Session output buffer may not be null");
        }
        if (sVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP message may not be null");
        }
        if (interfaceC0313m == null) {
            throw new java.lang.IllegalArgumentException("HTTP entity may not be null");
        }
        java.io.OutputStream outputStreamA = a(gVar, sVar);
        interfaceC0313m.writeTo(outputStreamA);
        outputStreamA.close();
    }
}
