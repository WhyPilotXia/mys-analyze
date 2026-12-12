package x40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class h<T, C, E extends x40.e<T, C>> {
    public final T a;
    public final java.util.Set<E> b = new java.util.HashSet();
    public final java.util.LinkedList<E> c = new java.util.LinkedList<>();
    public final java.util.LinkedList<x40.f<E>> d = new java.util.LinkedList<>();

    public h(T t) {
        this.a = t;
    }

    public E a(C c) {
        E e = (E) b(c);
        this.b.add(e);
        return e;
    }

    public abstract E b(C c);

    public void c(E e, boolean z) {
        if (e == null) {
            throw new java.lang.IllegalArgumentException("Pool entry may not be null");
        }
        if (this.b.remove(e)) {
            if (z) {
                this.c.addFirst(e);
            }
        } else {
            throw new java.lang.IllegalStateException("Entry " + e + " has not been leased from this pool");
        }
    }

    public int d() {
        return this.c.size() + this.b.size();
    }

    public int e() {
        return this.c.size();
    }

    public E f(java.lang.Object obj) {
        if (this.c.isEmpty()) {
            return null;
        }
        if (obj != null) {
            java.util.Iterator<E> it = this.c.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (obj.equals(next.g())) {
                    it.remove();
                    this.b.add(next);
                    return next;
                }
            }
        }
        java.util.Iterator<E> it2 = this.c.iterator();
        while (it2.hasNext()) {
            E next2 = it2.next();
            if (next2.g() == null) {
                it2.remove();
                this.b.add(next2);
                return next2;
            }
        }
        return null;
    }

    public E g() {
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.getLast();
    }

    public int h() {
        return this.b.size();
    }

    public int i() {
        return this.d.size();
    }

    public final T j() {
        return this.a;
    }

    public x40.f<E> k() {
        return this.d.poll();
    }

    public void l(x40.f<E> fVar) {
        if (fVar == null) {
            return;
        }
        this.d.add(fVar);
    }

    public boolean m(E e) {
        if (e != null) {
            return this.c.remove(e) || this.b.remove(e);
        }
        throw new java.lang.IllegalArgumentException("Pool entry may not be null");
    }

    public void n() {
        java.util.Iterator<x40.f<E>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
        this.d.clear();
        java.util.Iterator<E> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        this.c.clear();
        java.util.Iterator<E> it3 = this.b.iterator();
        while (it3.hasNext()) {
            it3.next().a();
        }
        this.b.clear();
    }

    public void o(x40.f<E> fVar) {
        if (fVar == null) {
            return;
        }
        this.d.remove(fVar);
    }

    public java.lang.String toString() {
        return "[route: " + this.a + "][leased: " + this.b.size() + "][available: " + this.c.size() + "][pending: " + this.d.size() + "]";
    }
}
