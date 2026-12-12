package G50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e extends G50.k {
    public final G50.f u;

    public e(G50.f fVar) {
        super(fVar.f());
        this.u = fVar;
    }

    @Override // t60.AbstractC1595a
    public boolean B() {
        return this.p < this.k.r();
    }

    @Override // t60.AbstractC1595a
    public void J() throws H50.C0247h {
        G50.m mVar = this.s;
        if (mVar != null) {
            this.u.r(this.p, mVar.g());
        } else {
            this.u.r(this.p, 1);
        }
        C(1);
    }

    @Override // t60.AbstractC1595a
    public void K() {
        int i = this.p;
        int iR = this.k.r();
        if (i < iR) {
            this.u.r(i, iR - i);
        }
    }

    @Override // G50.k, t60.AbstractC1595a
    public t60.AbstractC1595a d(e60.V v) throws java.io.IOException {
        G50.m mVar = this.s;
        if (mVar != null) {
            return new G50.e(this, mVar);
        }
        throw new H50.C0253n(l(), e60.C0805v.h);
    }

    public e(G50.e eVar, G50.m mVar) {
        super(eVar, mVar);
        this.u = eVar.u;
    }
}
