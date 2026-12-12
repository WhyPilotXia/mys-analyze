package n40;

@Q30.b
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class s extends n40.AbstractC1193b {
    @Override // T30.b
    public java.util.Map<java.lang.String, P30.InterfaceC0306f> a(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws R30.o {
        if (wVar != null) {
            return f(wVar.q("Proxy-Authenticate"));
        }
        throw new java.lang.IllegalArgumentException("HTTP response may not be null");
    }

    @Override // T30.b
    public boolean c(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) {
        if (wVar != null) {
            return wVar.r().getStatusCode() == 407;
        }
        throw new java.lang.IllegalArgumentException("HTTP response may not be null");
    }

    @Override // n40.AbstractC1193b
    public java.util.List<java.lang.String> e(P30.w wVar, y40.InterfaceC1890f interfaceC1890f) {
        java.util.List<java.lang.String> list = (java.util.List) wVar.getParams().a(S30.a.c);
        return list != null ? list : super.e(wVar, interfaceC1890f);
    }
}
