package M30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends M30.q {
    public final M30.d b;

    public k(M30.d dVar, int[] iArr) {
        super(iArr);
        this.b = dVar;
    }

    @Override // M30.q, M30.n
    public int a(int i) {
        M30.d dVarA = this.b;
        while (true) {
            M30.e eVar = dVarA.a;
            if (eVar == null) {
                return dVarA.b;
            }
            dVarA = eVar.a(i);
        }
    }
}
