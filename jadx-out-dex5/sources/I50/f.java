package I50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f {
    public final java.util.concurrent.ConcurrentMap<java.lang.Class<? extends I50.j>, java.util.concurrent.CopyOnWriteArrayList<I50.e>> a = new java.util.concurrent.ConcurrentHashMap();

    public final void a(I50.e eVar) {
        java.util.concurrent.CopyOnWriteArrayList<I50.e> copyOnWriteArrayListPutIfAbsent;
        java.util.concurrent.CopyOnWriteArrayList<I50.e> copyOnWriteArrayList = this.a.get(eVar.b);
        if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = this.a.putIfAbsent(eVar.b, (copyOnWriteArrayList = new java.util.concurrent.CopyOnWriteArrayList<>()))) != null) {
            copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
        }
        copyOnWriteArrayList.add(eVar);
    }

    public I50.e b(I50.b bVar) {
        return d(I50.b.class, bVar);
    }

    public I50.e c(I50.d dVar) {
        return d(I50.d.class, dVar);
    }

    public <T extends I50.j> I50.e d(java.lang.Class<T> cls, T t) {
        I50.e eVar = new I50.e(this, cls, t);
        a(eVar);
        return eVar;
    }

    public I50.e e(I50.h hVar) {
        return d(I50.h.class, hVar);
    }

    public I50.e f(I50.l lVar) {
        return d(I50.l.class, lVar);
    }

    public void g(I50.i iVar) {
        java.util.concurrent.CopyOnWriteArrayList<I50.e> copyOnWriteArrayList = this.a.get(iVar.b());
        if (copyOnWriteArrayList != null) {
            java.util.Iterator<I50.e> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                iVar.a(it.next().c);
            }
        }
    }

    public void h(I50.e eVar) {
        java.util.concurrent.CopyOnWriteArrayList<I50.e> copyOnWriteArrayList = this.a.get(eVar.b);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(eVar);
        }
    }
}
