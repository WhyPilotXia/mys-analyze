package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c1<T extends f50.a1> {
    public static final /* synthetic */ boolean c = false;
    public final java.lang.Class<T> a;
    public final java.util.Set<org.chromium.base.m> b = java.util.Collections.newSetFromMap(new java.util.WeakHashMap());

    public c1(java.lang.Class<T> clazz) {
        this.a = clazz;
    }

    public final void a() {
        if (Kw.a.a) {
            java.util.Iterator<org.chromium.base.m> it = this.b.iterator();
            while (it.hasNext()) {
                if (it.next().f()) {
                    throw new java.lang.IllegalStateException();
                }
            }
        }
    }

    public final void b(org.chromium.base.m host, T object) {
        java.util.Objects.requireNonNull(object);
        host.j(this, object);
        if (h(host)) {
            return;
        }
        this.b.add(host);
    }

    public final void c(T object) {
        a();
        java.util.Iterator it = new java.util.ArrayList(this.b).iterator();
        while (it.hasNext()) {
            org.chromium.base.m mVar = (org.chromium.base.m) it.next();
            if (object.equals(mVar.d(this))) {
                i(mVar);
            }
        }
    }

    public final void d(org.chromium.base.m host) {
        a();
        java.util.Iterator it = new java.util.ArrayList(this.b).iterator();
        while (it.hasNext()) {
            org.chromium.base.m mVar = (org.chromium.base.m) it.next();
            if (host.equals(mVar)) {
                i(mVar);
            }
        }
    }

    @i.n0
    public int e(T object) {
        a();
        java.util.Iterator<org.chromium.base.m> it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (object.equals(it.next().d(this))) {
                i++;
            }
        }
        return i;
    }

    public final java.lang.Class<T> f() {
        return this.a;
    }

    public final boolean g(T object) {
        return e(object) > 0;
    }

    public final boolean h(org.chromium.base.m host) {
        return j(host) != null;
    }

    public final void i(org.chromium.base.m host) {
        host.h(this);
        this.b.remove(host);
    }

    public final T j(org.chromium.base.m mVar) {
        a();
        java.util.Iterator<org.chromium.base.m> it = this.b.iterator();
        while (it.hasNext()) {
            if (mVar.equals(it.next())) {
                return (T) mVar.d(this);
            }
        }
        return null;
    }
}
