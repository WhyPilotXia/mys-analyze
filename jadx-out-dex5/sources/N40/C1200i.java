package n40;

@Q30.d
/* renamed from: n40.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1200i implements T30.i {
    public final java.util.concurrent.ConcurrentHashMap<R30.g, R30.m> a = new java.util.concurrent.ConcurrentHashMap<>();

    public static R30.m c(java.util.Map<R30.g, R30.m> map, R30.g gVar) {
        R30.m mVar = map.get(gVar);
        if (mVar != null) {
            return mVar;
        }
        int i = -1;
        R30.g gVar2 = null;
        for (R30.g gVar3 : map.keySet()) {
            int iE = gVar.e(gVar3);
            if (iE > i) {
                gVar2 = gVar3;
                i = iE;
            }
        }
        return gVar2 != null ? map.get(gVar2) : mVar;
    }

    @Override // T30.i
    public R30.m a(R30.g gVar) {
        if (gVar != null) {
            return c(this.a, gVar);
        }
        throw new java.lang.IllegalArgumentException("Authentication scope may not be null");
    }

    @Override // T30.i
    public void b(R30.g gVar, R30.m mVar) {
        if (gVar == null) {
            throw new java.lang.IllegalArgumentException("Authentication scope may not be null");
        }
        this.a.put(gVar, mVar);
    }

    @Override // T30.i
    public void clear() {
        this.a.clear();
    }

    public java.lang.String toString() {
        return this.a.toString();
    }
}
