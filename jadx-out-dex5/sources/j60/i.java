package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {

    public static class a extends java.lang.IllegalStateException {
        public a(java.lang.String str) {
            super(str);
        }

        public a(java.lang.String str, java.lang.Object... objArr) {
            super(java.lang.String.format(str, objArr));
        }
    }

    public static J60.c a(java.util.Collection<H60.j> collection, java.util.Collection<H60.j> collection2) {
        J60.c cVar = new J60.c();
        for (H60.j jVar : collection) {
            java.util.Iterator<H60.j> it = collection2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    cVar.add(jVar);
                    break;
                }
                if (jVar.equals(it.next())) {
                    break;
                }
            }
        }
        return cVar;
    }

    public static J60.c b(J60.d dVar, H60.j jVar) {
        F60.f.m(dVar);
        F60.f.m(jVar);
        return J60.a.a(dVar, jVar);
    }

    public static J60.c c(java.lang.String str, H60.j jVar) {
        F60.f.j(str);
        return b(J60.h.v(str), jVar);
    }

    public static J60.c d(java.lang.String str, java.lang.Iterable<H60.j> iterable) {
        F60.f.j(str);
        F60.f.m(iterable);
        J60.d dVarV = J60.h.v(str);
        J60.c cVar = new J60.c();
        java.util.IdentityHashMap identityHashMap = new java.util.IdentityHashMap();
        java.util.Iterator<H60.j> it = iterable.iterator();
        while (it.hasNext()) {
            java.util.Iterator<H60.j> it2 = b(dVarV, it.next()).iterator();
            while (it2.hasNext()) {
                H60.j next = it2.next();
                if (identityHashMap.put(next, java.lang.Boolean.TRUE) == null) {
                    cVar.add(next);
                }
            }
        }
        return cVar;
    }

    @javax.annotation.Nullable
    public static H60.j e(java.lang.String str, H60.j jVar) {
        F60.f.j(str);
        return J60.a.b(J60.h.v(str), jVar);
    }
}
