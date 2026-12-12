package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z implements m60.x {
    public final m60.y a;

    public z(m60.y yVar) {
        this.a = yVar;
    }

    @Override // m60.x
    public java.util.Optional<m60.J> a(java.util.Collection<m60.J> collection, java.util.stream.Stream<m60.J> stream) throws java.io.IOException {
        try {
            this.a.J2();
            this.a.U2(m60.L.TOPO);
            java.util.Iterator<m60.J> it = collection.iterator();
            while (it.hasNext()) {
                this.a.i3(it.next());
            }
            for (m60.J j : stream) {
                this.a.k3(j);
                m60.J jI2 = this.a.I2(j);
                if (jI2 instanceof m60.F) {
                    this.a.k3(((m60.F) jI2).z1());
                }
            }
            m60.F fY2 = this.a.y2();
            if (fY2 != null) {
                return java.util.Optional.of(fY2);
            }
            m60.J jL3 = this.a.l3();
            return jL3 != null ? java.util.Optional.of(jL3) : java.util.Optional.empty();
        } catch (H50.C0260v e) {
            e = e;
            throw new java.lang.IllegalStateException(e);
        } catch (java.io.InvalidObjectException e2) {
            e = e2;
            throw new java.lang.IllegalStateException(e);
        }
    }
}
