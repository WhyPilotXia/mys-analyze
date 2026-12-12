package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class q {
    public static H60.f.a a(H60.p pVar) {
        H60.f fVarS = pVar.S();
        if (fVarS == null) {
            fVarS = new H60.f("");
        }
        return fVarS.g3();
    }

    public static org.jsoup.parser.g b(H60.p pVar) {
        H60.f fVarS = pVar.S();
        return (fVarS == null || fVarS.j3() == null) ? new org.jsoup.parser.g(new org.jsoup.parser.b()) : fVarS.j3();
    }

    public static <T extends H60.p> java.util.List<T> c(java.lang.String str, H60.j jVar, java.lang.Class<T> cls) {
        F60.f.j(str);
        F60.f.m(jVar);
        F60.f.m(cls);
        F60.h hVarL = new F60.h().l(false);
        return hVarL.q(hVarL.p(str, hVarL.e(hVarL.j(jVar))), cls);
    }
}
