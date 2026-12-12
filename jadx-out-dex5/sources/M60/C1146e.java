package m60;

/* renamed from: m60.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1146e implements m60.x {
    public final m60.y a;

    public C1146e(m60.y yVar) {
        this.a = yVar;
    }

    @Override // m60.x
    public java.util.Optional<m60.J> a(java.util.Collection<m60.J> collection, java.util.stream.Stream<m60.J> stream) throws java.io.IOException {
        try {
            java.util.ArrayList arrayList = new java.util.ArrayList(collection);
            m60.y yVar = this.a;
            final e60.InterfaceC0794j.b bVar = null;
            m60.C1144c c1144c = new m60.C1144c(yVar, yVar.c1().o(), null);
            java.util.Iterator<m60.J> it = stream.iterator();
            while (it.hasNext()) {
                e60.InterfaceC0794j.b bVarA = c1144c.a(java.util.Arrays.asList(it.next()), bVar, true);
                if (bVar != null) {
                    bVarA = bVar.a((e60.InterfaceC0794j.a) bVarA);
                }
                bVar = bVarA;
                bVar.getClass();
                arrayList.removeIf(new java.util.function.Predicate() { // from class: m60.d
                    @Override // java.util.function.Predicate
                    public final boolean test(java.lang.Object obj) {
                        return bVar.o((m60.J) obj);
                    }
                });
                if (arrayList.isEmpty()) {
                    return java.util.Optional.empty();
                }
            }
            return java.util.Optional.of((m60.J) arrayList.get(0));
        } catch (H50.C0253n e) {
            e = e;
            throw new java.lang.IllegalStateException(e);
        } catch (H50.C0260v e2) {
            e = e2;
            throw new java.lang.IllegalStateException(e);
        }
    }
}
