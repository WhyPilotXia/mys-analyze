package m60;

/* renamed from: m60.A, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1139A implements m60.InterfaceC1141C {
    public final boolean a;
    public final m60.O b;

    public C1139A(boolean z, m60.O o) {
        this.a = z;
        this.b = o;
    }

    @Override // m60.InterfaceC1141C
    public java.util.Optional<m60.F> a(java.util.Collection<m60.F> collection, java.util.stream.Stream<m60.F> stream) throws java.io.IOException {
        this.b.J2();
        if (this.a) {
            this.b.U2(m60.L.TOPO);
        }
        java.util.Iterator<m60.F> it = collection.iterator();
        while (it.hasNext()) {
            this.b.v2(it.next());
        }
        java.util.Iterator<m60.F> it2 = stream.iterator();
        while (it2.hasNext()) {
            this.b.w2(it2.next());
        }
        return java.util.Optional.ofNullable(this.b.y2());
    }
}
