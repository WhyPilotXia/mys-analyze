package W30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public static long a(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        java.lang.Long l = (java.lang.Long) iVar.a("http.conn-manager.timeout");
        return l != null ? l.longValue() : w40.h.a(iVar);
    }

    public static java.lang.String b(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        java.lang.String str = (java.lang.String) iVar.a(W30.c.j);
        return str == null ? W30.e.e : str;
    }

    public static boolean c(w40.i iVar) {
        if (iVar != null) {
            return iVar.j(W30.c.i, true);
        }
        throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
    }

    public static boolean d(w40.i iVar) {
        if (iVar != null) {
            return iVar.j(W30.c.e, true);
        }
        throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void e(w40.i iVar, boolean z) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.i(W30.c.i, z);
    }

    public static void f(w40.i iVar, long j) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.g("http.conn-manager.timeout", j);
    }

    public static void g(w40.i iVar, java.lang.String str) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.e(W30.c.j, str);
    }

    public static void h(w40.i iVar, boolean z) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.i(W30.c.e, z);
    }
}
