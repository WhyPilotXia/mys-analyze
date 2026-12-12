package b40;

@Q30.b
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e implements b40.InterfaceC0525c {
    public static final int S = 20;
    public static final b40.f T = new b40.e.a();

    public static class a implements b40.f {
        @Override // b40.f
        public int a(c40.C0547b c0547b) {
            return 2;
        }
    }

    public static b40.f a(w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters must not be null.");
        }
        b40.f fVar = (b40.f) iVar.a(b40.InterfaceC0525c.q);
        return fVar == null ? T : fVar;
    }

    public static int b(w40.i iVar) {
        if (iVar != null) {
            return iVar.k(b40.InterfaceC0525c.r, 20);
        }
        throw new java.lang.IllegalArgumentException("HTTP parameters must not be null.");
    }

    public static long c(w40.i iVar) {
        if (iVar != null) {
            return iVar.h("http.conn-manager.timeout", 0L);
        }
        throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void d(w40.i iVar, b40.f fVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters must not be null.");
        }
        iVar.e(b40.InterfaceC0525c.q, fVar);
    }

    public static void e(w40.i iVar, int i) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters must not be null.");
        }
        iVar.b(b40.InterfaceC0525c.r, i);
    }

    public static void f(w40.i iVar, long j) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        iVar.g("http.conn-manager.timeout", j);
    }
}
