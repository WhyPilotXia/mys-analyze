package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class n extends F50.b {
    @Override // F50.b
    public <S extends F50.t> F50.h e(F50.u<? super S> uVar, S s, S s2) {
        F50.k kVar = new F50.k(uVar, s, s2);
        F50.j<S> jVarC = kVar.c();
        F50.i<S> iVarA = kVar.a();
        F50.i<S> iVarB = kVar.b();
        F50.h hVar = new F50.h();
        h(hVar, jVarC, iVarA, iVarB, new F50.g(0, s.a(), 0, s2.a()));
        return hVar;
    }

    public abstract <S extends F50.t> void h(F50.h hVar, F50.j<S> jVar, F50.i<S> iVar, F50.i<S> iVar2, F50.g gVar);
}
