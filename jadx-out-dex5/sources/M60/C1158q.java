package m60;

/* renamed from: m60.q, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1158q extends m60.AbstractC1161u {
    public final m60.AbstractC1161u g;

    public C1158q(m60.AbstractC1161u abstractC1161u) {
        super(abstractC1161u.a);
        this.g = abstractC1161u;
    }

    @Override // m60.AbstractC1161u
    public m60.F a() throws java.io.IOException {
        m60.F fA;
        do {
            fA = this.g.a();
            if (fA == null) {
                return null;
            }
        } while ((fA.l & 4) != 0);
        return fA;
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return this.g.b();
    }
}
