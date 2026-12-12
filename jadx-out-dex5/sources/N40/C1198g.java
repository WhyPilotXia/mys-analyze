package n40;

@Q30.c
/* renamed from: n40.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1198g implements T30.a {
    public final java.util.HashMap<P30.q, R30.d> a = new java.util.HashMap<>();

    @Override // T30.a
    public void a(P30.q qVar) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP host may not be null");
        }
        this.a.remove(d(qVar));
    }

    @Override // T30.a
    public R30.d b(P30.q qVar) {
        if (qVar != null) {
            return this.a.get(d(qVar));
        }
        throw new java.lang.IllegalArgumentException("HTTP host may not be null");
    }

    @Override // T30.a
    public void c(P30.q qVar, R30.d dVar) {
        if (qVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP host may not be null");
        }
        this.a.put(d(qVar), dVar);
    }

    @Override // T30.a
    public void clear() {
        this.a.clear();
    }

    public P30.q d(P30.q qVar) {
        if (qVar.b() <= 0) {
            return new P30.q(qVar.a(), qVar.c().equalsIgnoreCase("https") ? 443 : 80, qVar.c());
        }
        return qVar;
    }

    public java.lang.String toString() {
        return this.a.toString();
    }
}
