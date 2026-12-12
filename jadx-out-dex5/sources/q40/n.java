package q40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n implements g40.InterfaceC0967i {
    @Override // g40.InterfaceC0967i
    public g40.InterfaceC0966h a(w40.i iVar) {
        if (iVar == null) {
            return new q40.m();
        }
        java.util.Collection collection = (java.util.Collection) iVar.a(h40.InterfaceC0984a.v);
        return new q40.m(collection != null ? (java.lang.String[]) collection.toArray(new java.lang.String[collection.size()]) : null);
    }
}
