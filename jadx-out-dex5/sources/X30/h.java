package X30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h implements P30.v {
    @Override // P30.v
    public void process(P30.t tVar, y40.InterfaceC1890f interfaceC1890f) throws P30.C0315o, java.io.IOException {
        java.util.Collection collection;
        if (tVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP request may not be null");
        }
        if (tVar.z().getMethod().equalsIgnoreCase("CONNECT") || (collection = (java.util.Collection) tVar.getParams().a(W30.c.l)) == null) {
            return;
        }
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            tVar.s((P30.InterfaceC0306f) it.next());
        }
    }
}
