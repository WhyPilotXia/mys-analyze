package q40;

@Q30.b
/* renamed from: q40.C, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1446C implements g40.InterfaceC0967i {
    @Override // g40.InterfaceC0967i
    public g40.InterfaceC0966h a(w40.i iVar) {
        if (iVar == null) {
            return new q40.C1445B();
        }
        java.util.Collection collection = (java.util.Collection) iVar.a(h40.InterfaceC0984a.v);
        return new q40.C1445B(collection != null ? (java.lang.String[]) collection.toArray(new java.lang.String[collection.size()]) : null, iVar.j(h40.InterfaceC0984a.w, false));
    }
}
