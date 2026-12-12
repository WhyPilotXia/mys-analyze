package R30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    public final R30.d a;
    public final R30.m b;

    public b(R30.d dVar, R30.m mVar) {
        if (dVar == null) {
            throw new java.lang.IllegalArgumentException("Auth scheme may not be null");
        }
        if (mVar == null) {
            throw new java.lang.IllegalArgumentException("User credentials may not be null");
        }
        this.a = dVar;
        this.b = mVar;
    }

    public R30.d a() {
        return this.a;
    }

    public R30.m b() {
        return this.b;
    }

    public java.lang.String toString() {
        return this.a.toString();
    }
}
