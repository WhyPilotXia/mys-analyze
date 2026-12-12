package n40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class J extends n40.r {
    public final java.util.Map<java.lang.String, java.lang.Boolean> c;

    public J(int i, boolean z) {
        super(i, z);
        java.util.concurrent.ConcurrentHashMap concurrentHashMap = new java.util.concurrent.ConcurrentHashMap();
        this.c = concurrentHashMap;
        java.lang.Boolean bool = java.lang.Boolean.TRUE;
        concurrentHashMap.put("GET", bool);
        concurrentHashMap.put("HEAD", bool);
        concurrentHashMap.put("PUT", bool);
        concurrentHashMap.put(V30.b.h, bool);
        concurrentHashMap.put(V30.f.h, bool);
        concurrentHashMap.put(V30.k.h, bool);
    }

    @Override // n40.r
    public boolean b(P30.t tVar) {
        java.lang.Boolean bool = this.c.get(tVar.z().getMethod().toUpperCase(java.util.Locale.US));
        return bool != null && bool.booleanValue();
    }

    public J() {
        this(3, false);
    }
}
