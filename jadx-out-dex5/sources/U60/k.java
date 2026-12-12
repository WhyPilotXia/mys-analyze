package u60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends u60.l {
    public final int c;

    public k(int i) {
        this.c = i;
    }

    @Override // u60.l
    /* renamed from: a */
    public u60.l clone() {
        return this;
    }

    @Override // u60.l
    public boolean b(t60.C1601g c1601g) {
        G50.j jVarL;
        G50.k kVar = (G50.k) c1601g.v0(this.c, G50.k.class);
        return kVar == null || (jVarL = kVar.L()) == null || !jVarL.z();
    }

    @Override // u60.l
    public boolean e() {
        return false;
    }

    @Override // u60.l
    public java.lang.String toString() {
        return "SkipWorkTree(" + this.c + ")";
    }
}
