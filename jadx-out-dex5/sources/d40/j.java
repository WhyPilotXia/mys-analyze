package d40;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j {
    public final java.util.concurrent.ConcurrentHashMap<java.lang.String, d40.f> a = new java.util.concurrent.ConcurrentHashMap<>();

    public final d40.f a(java.lang.String str) {
        if (str != null) {
            return this.a.get(str);
        }
        throw new java.lang.IllegalArgumentException("Name must not be null.");
    }

    public final d40.f b(P30.q qVar) {
        if (qVar != null) {
            return c(qVar.c());
        }
        throw new java.lang.IllegalArgumentException("Host must not be null.");
    }

    public final d40.f c(java.lang.String str) {
        d40.f fVarA = a(str);
        if (fVarA != null) {
            return fVarA;
        }
        throw new java.lang.IllegalStateException("Scheme '" + str + "' not registered.");
    }

    public final java.util.List<java.lang.String> d() {
        return new java.util.ArrayList(this.a.keySet());
    }

    public final d40.f e(d40.f fVar) {
        if (fVar != null) {
            return this.a.put(fVar.b(), fVar);
        }
        throw new java.lang.IllegalArgumentException("Scheme must not be null.");
    }

    public void f(java.util.Map<java.lang.String, d40.f> map) {
        if (map == null) {
            return;
        }
        this.a.clear();
        this.a.putAll(map);
    }

    public final d40.f g(java.lang.String str) {
        if (str != null) {
            return this.a.remove(str);
        }
        throw new java.lang.IllegalArgumentException("Name must not be null.");
    }
}
