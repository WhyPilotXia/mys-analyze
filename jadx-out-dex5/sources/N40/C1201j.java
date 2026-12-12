package n40;

@Q30.b
/* renamed from: n40.j, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1201j implements T30.r<java.lang.String> {
    @Override // T30.r
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public java.lang.String a(P30.w wVar) throws java.io.IOException {
        P30.L lR = wVar.r();
        P30.InterfaceC0313m interfaceC0313mC = wVar.c();
        if (lR.getStatusCode() >= 300) {
            z40.d.a(interfaceC0313mC);
            throw new T30.l(lR.getStatusCode(), lR.b());
        }
        if (interfaceC0313mC == null) {
            return null;
        }
        return z40.d.f(interfaceC0313mC);
    }
}
