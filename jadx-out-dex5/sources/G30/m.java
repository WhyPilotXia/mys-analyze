package G30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m {
    public final java.nio.ByteOrder a;
    public final G30.i b;
    public final java.util.Map<java.lang.Integer, G30.i> c;
    public final java.util.List<G30.m.a> d = new java.util.ArrayList();
    public final java.util.List<G30.a> e = new java.util.ArrayList();

    public static class a {
        public final G30.k a;
        public final G30.j b;

        public a(G30.k kVar, G30.j jVar) {
            this.b = jVar;
            this.a = kVar;
        }
    }

    public m(java.nio.ByteOrder byteOrder, G30.i iVar, java.util.Map<java.lang.Integer, G30.i> map) {
        this.a = byteOrder;
        this.b = iVar;
        this.c = map;
    }

    public void a(G30.k kVar, G30.j jVar) {
        this.d.add(new G30.m.a(kVar, jVar));
    }

    public void b(G30.a aVar) {
        this.e.add(aVar);
    }

    public void c(java.nio.ByteOrder byteOrder) throws Z20.i {
        for (G30.m.a aVar : this.d) {
            aVar.b.f(C30.a.g.f(java.lang.Integer.valueOf((int) aVar.a.c()), byteOrder));
        }
        for (G30.a aVar2 : this.e) {
            int i = 0;
            while (true) {
                G30.k[] kVarArr = aVar2.c;
                if (i < kVarArr.length) {
                    aVar2.a[i] = (int) kVarArr[i].c();
                    i++;
                }
            }
            aVar2.b.f(C30.a.g.f(aVar2.a, byteOrder));
        }
    }
}
