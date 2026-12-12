package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static final /* synthetic */ boolean a = false;

    public static J60.e.a a(J60.e eVar, H60.p pVar) {
        H60.p pVarO = pVar;
        int i = 0;
        while (pVarO != null) {
            J60.e.a aVarA = eVar.a(pVarO, i);
            if (aVarA == J60.e.a.STOP) {
                return aVarA;
            }
            if (aVarA != J60.e.a.CONTINUE || pVarO.p() <= 0) {
                while (pVarO.L() == null && i > 0) {
                    J60.e.a aVar = J60.e.a.CONTINUE;
                    if ((aVarA == aVar || aVarA == J60.e.a.SKIP_CHILDREN) && (aVarA = eVar.b(pVarO, i)) == J60.e.a.STOP) {
                        return aVarA;
                    }
                    H60.p pVarU = pVarO.U();
                    i--;
                    if (aVarA == J60.e.a.REMOVE) {
                        pVarO.X();
                    }
                    aVarA = aVar;
                    pVarO = pVarU;
                }
                if ((aVarA == J60.e.a.CONTINUE || aVarA == J60.e.a.SKIP_CHILDREN) && (aVarA = eVar.b(pVarO, i)) == J60.e.a.STOP) {
                    return aVarA;
                }
                if (pVarO == pVar) {
                    return aVarA;
                }
                H60.p pVarL = pVarO.L();
                if (aVarA == J60.e.a.REMOVE) {
                    pVarO.X();
                }
                pVarO = pVarL;
            } else {
                pVarO = pVarO.o(0);
                i++;
            }
        }
        return J60.e.a.CONTINUE;
    }

    public static void b(J60.e eVar, J60.c cVar) {
        F60.f.m(eVar);
        F60.f.m(cVar);
        java.util.Iterator<H60.j> it = cVar.iterator();
        while (it.hasNext() && a(eVar, it.next()) != J60.e.a.STOP) {
        }
    }

    public static void c(J60.g gVar, H60.p pVar) {
        F60.f.m(gVar);
        F60.f.m(pVar);
        H60.p pVarO = pVar;
        int i = 0;
        while (pVarO != null) {
            H60.p pVarU = pVarO.U();
            int iP = pVarU != null ? pVarU.p() : 0;
            H60.p pVarL = pVarO.L();
            gVar.a(pVarO, i);
            if (pVarU != null && !pVarO.F()) {
                if (iP == pVarU.p()) {
                    pVarO = pVarU.o(pVarO.i0());
                } else if (pVarL == null) {
                    i--;
                    pVarO = pVarU;
                } else {
                    pVarO = pVarL;
                }
            }
            if (pVarO.p() > 0) {
                pVarO = pVarO.o(0);
                i++;
            } else {
                while (pVarO.L() == null && i > 0) {
                    gVar.b(pVarO, i);
                    pVarO = pVarO.U();
                    i--;
                }
                gVar.b(pVarO, i);
                if (pVarO == pVar) {
                    return;
                } else {
                    pVarO = pVarO.L();
                }
            }
        }
    }

    public static void d(J60.g gVar, J60.c cVar) {
        F60.f.m(gVar);
        F60.f.m(cVar);
        java.util.Iterator<H60.j> it = cVar.iterator();
        while (it.hasNext()) {
            c(gVar, it.next());
        }
    }
}
