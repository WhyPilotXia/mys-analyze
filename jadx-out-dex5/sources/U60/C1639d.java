package u60;

/* renamed from: u60.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1639d extends u60.l {
    public static final int c = 0;
    public static final u60.l d = new u60.C1639d();

    @Override // u60.l
    /* renamed from: a */
    public u60.l clone() {
        return this;
    }

    @Override // u60.l
    public boolean b(t60.C1601g c1601g) {
        int iF0 = c1601g.F0();
        if (iF0 == 1) {
            return true;
        }
        int iO0 = c1601g.o0(0);
        for (int i = 1; i < iF0; i++) {
            G50.k kVar = (G50.k) c1601g.v0(0, G50.k.class);
            G50.k kVar2 = (G50.k) c1601g.v0(i, G50.k.class);
            if (kVar != null && kVar2 != null) {
                G50.j jVarL = kVar.L();
                G50.j jVarL2 = kVar2.L();
                if (jVarL != null && jVarL2 != null) {
                    if (jVarL.v() != jVarL2.v()) {
                        return true;
                    }
                    if (jVarL.v()) {
                        return false;
                    }
                }
            }
            if (c1601g.o0(i) != iO0 || !c1601g.I0(i, 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // u60.l
    public boolean e() {
        return false;
    }

    @Override // u60.l
    public java.lang.String toString() {
        return "INTERINDEX_DIFF";
    }
}
