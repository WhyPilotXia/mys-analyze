package n40;

@Q30.b
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class v implements T30.p {
    public final T30.o a;

    public v(T30.o oVar) {
        this.a = oVar;
    }

    @Override // T30.p
    public boolean a(P30.t tVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.H {
        return this.a.isRedirectRequested(wVar, interfaceC1890f);
    }

    @Override // T30.p
    public V30.l b(P30.t tVar, P30.w wVar, y40.InterfaceC1890f interfaceC1890f) throws P30.H {
        java.net.URI locationURI = this.a.getLocationURI(wVar, interfaceC1890f);
        return tVar.z().getMethod().equalsIgnoreCase("HEAD") ? new V30.e(locationURI) : new V30.d(locationURI);
    }

    public T30.o c() {
        return this.a;
    }
}
