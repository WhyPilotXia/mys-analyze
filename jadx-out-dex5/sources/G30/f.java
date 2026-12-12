package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends G30.b {
    public f() {
    }

    @Override // G30.b
    public void g(java.io.OutputStream outputStream, G30.l lVar) throws Z20.i, java.io.IOException {
        G30.m mVarF = f(lVar);
        java.util.List<G30.k> listQ = lVar.q(mVarF);
        k(listQ);
        mVarF.c(this.a);
        l(new b30.e(outputStream, this.a), listQ);
    }

    public final void k(java.util.List<G30.k> list) {
        int iE = 8;
        for (G30.k kVar : list) {
            kVar.d(iE);
            int iB = kVar.b();
            iE = iE + iB + G30.b.e(iB);
        }
    }

    public final void l(b30.e eVar, java.util.List<G30.k> list) throws Z20.i, java.io.IOException {
        i(eVar);
        for (G30.k kVar : list) {
            kVar.e(eVar);
            int iE = G30.b.e(kVar.b());
            for (int i = 0; i < iE; i++) {
                eVar.write(0);
            }
        }
    }

    public f(java.nio.ByteOrder byteOrder) {
        super(byteOrder);
    }
}
