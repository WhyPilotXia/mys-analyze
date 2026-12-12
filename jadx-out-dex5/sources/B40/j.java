package b40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j implements b40.h {
    public static final P30.q S;
    public static final c40.C0547b T;

    static {
        P30.q qVar = new P30.q("127.0.0.255", 0, "no-host");
        S = qVar;
        T = new c40.C0547b(qVar);
    }

    public static P30.q a(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        P30.q qVar = (P30.q) iVar.a(b40.h.s);
        if (qVar == null || !S.equals(qVar)) {
            return qVar;
        }
        return null;
    }

    public static c40.C0547b b(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        c40.C0547b c0547b = (c40.C0547b) iVar.a(b40.h.u);
        if (c0547b == null || !T.equals(c0547b)) {
            return c0547b;
        }
        return null;
    }

    public static java.net.InetAddress c(w40.i iVar) {
        if (iVar != null) {
            return (java.net.InetAddress) iVar.a(b40.h.t);
        }
        throw new java.lang.IllegalArgumentException("Parameters must not be null.");
    }

    public static void d(w40.i iVar, P30.q qVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        iVar.e(b40.h.s, qVar);
    }

    public static void e(w40.i iVar, c40.C0547b c0547b) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        iVar.e(b40.h.u, c0547b);
    }

    public static void f(w40.i iVar, java.net.InetAddress inetAddress) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters must not be null.");
        }
        iVar.e(b40.h.t, inetAddress);
    }
}
