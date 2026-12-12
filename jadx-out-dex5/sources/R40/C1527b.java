package r40;

@Q30.b
/* renamed from: r40.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1527b {
    public final i40.InterfaceC1017e a;

    public C1527b(i40.InterfaceC1017e interfaceC1017e) {
        if (interfaceC1017e == null) {
            throw new java.lang.IllegalArgumentException("Content length strategy may not be null");
        }
        this.a = interfaceC1017e;
    }

    public P30.InterfaceC0313m a(u40.f fVar, P30.s sVar) throws P30.C0315o, java.io.IOException {
        if (fVar == null) {
            throw new java.lang.IllegalArgumentException("Session input buffer may not be null");
        }
        if (sVar != null) {
            return b(fVar, sVar);
        }
        throw new java.lang.IllegalArgumentException("HTTP message may not be null");
    }

    public i40.C1014b b(u40.f fVar, P30.s sVar) throws P30.C0315o, java.io.IOException {
        i40.C1014b c1014b = new i40.C1014b();
        long jA = this.a.a(sVar);
        if (jA == -2) {
            c1014b.c(true);
            c1014b.n(-1L);
            c1014b.m(new s40.C1551e(fVar));
        } else if (jA == -1) {
            c1014b.c(false);
            c1014b.n(-1L);
            c1014b.m(new s40.C1562p(fVar));
        } else {
            c1014b.c(false);
            c1014b.n(jA);
            c1014b.m(new s40.C1553g(fVar, jA));
        }
        P30.InterfaceC0306f interfaceC0306fB = sVar.B("Content-Type");
        if (interfaceC0306fB != null) {
            c1014b.h(interfaceC0306fB);
        }
        P30.InterfaceC0306f interfaceC0306fB2 = sVar.B("Content-Encoding");
        if (interfaceC0306fB2 != null) {
            c1014b.d(interfaceC0306fB2);
        }
        return c1014b;
    }
}
