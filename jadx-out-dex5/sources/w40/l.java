package w40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l implements w40.InterfaceC1779d {
    public static java.lang.String a(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        java.lang.String str = (java.lang.String) iVar.a(w40.InterfaceC1779d.K);
        return str == null ? y40.C1889e.t.name() : str;
    }

    public static java.lang.String b(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        java.lang.String str = (java.lang.String) iVar.a(w40.InterfaceC1779d.J);
        return str == null ? y40.C1889e.u.name() : str;
    }

    public static java.nio.charset.CodingErrorAction c(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        java.lang.Object objA = iVar.a(w40.InterfaceC1779d.Q);
        return objA == null ? java.nio.charset.CodingErrorAction.REPORT : (java.nio.charset.CodingErrorAction) objA;
    }

    public static java.nio.charset.CodingErrorAction d(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        java.lang.Object objA = iVar.a(w40.InterfaceC1779d.R);
        return objA == null ? java.nio.charset.CodingErrorAction.REPORT : (java.nio.charset.CodingErrorAction) objA;
    }

    public static java.lang.String e(w40.i iVar) {
        if (iVar != null) {
            return (java.lang.String) iVar.a(w40.InterfaceC1779d.L);
        }
        throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
    }

    public static P30.I f(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        java.lang.Object objA = iVar.a(w40.InterfaceC1779d.I);
        return objA == null ? P30.B.i : (P30.I) objA;
    }

    public static void g(w40.i iVar, java.lang.String str) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.e(w40.InterfaceC1779d.K, str);
    }

    public static void h(w40.i iVar, java.lang.String str) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.e(w40.InterfaceC1779d.J, str);
    }

    public static void i(w40.i iVar, java.nio.charset.CodingErrorAction codingErrorAction) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.e(w40.InterfaceC1779d.Q, codingErrorAction);
    }

    public static void j(w40.i iVar, java.nio.charset.CodingErrorAction codingErrorAction) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may no be null");
        }
        iVar.e(w40.InterfaceC1779d.R, codingErrorAction);
    }

    public static void k(w40.i iVar, boolean z) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.i(w40.InterfaceC1779d.O, z);
    }

    public static void l(w40.i iVar, java.lang.String str) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.e(w40.InterfaceC1779d.L, str);
    }

    public static void m(w40.i iVar, P30.I i) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.e(w40.InterfaceC1779d.I, i);
    }

    public static boolean n(w40.i iVar) {
        if (iVar != null) {
            return iVar.j(w40.InterfaceC1779d.O, false);
        }
        throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
    }
}
