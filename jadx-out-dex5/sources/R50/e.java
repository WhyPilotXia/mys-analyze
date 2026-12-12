package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public final R50.h a;
    public final java.util.concurrent.ConcurrentMap<java.lang.String, R50.d> b = new java.util.concurrent.ConcurrentHashMap();
    public final java.util.concurrent.locks.Lock c = new java.util.concurrent.locks.ReentrantLock(true);

    public e(R50.h hVar) {
        this.a = hVar;
    }

    public static java.lang.String a(e60.n0 n0Var) {
        if (n0Var instanceof T50.Y) {
            return ((T50.Y) n0Var).Z2().a();
        }
        if (n0Var.B() != null) {
            return n0Var.B().toURI().toString();
        }
        throw new java.lang.IllegalArgumentException();
    }

    public R50.d b(e60.n0 n0Var) throws java.net.URISyntaxException {
        java.lang.String strA = a(n0Var);
        R50.d dVar = this.b.get(strA);
        return dVar != null ? dVar : c(strA, n0Var);
    }

    public final R50.d c(java.lang.String str, e60.n0 n0Var) throws java.net.URISyntaxException {
        this.c.lock();
        try {
            R50.d dVar = this.b.get(str);
            if (dVar != null) {
                return dVar;
            }
            R50.d dVarA = this.a.a(n0Var);
            this.b.put(str, dVarA);
            return dVarA;
        } finally {
            this.c.unlock();
        }
    }
}
