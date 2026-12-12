package x40;

@Q30.d
/* renamed from: x40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1861a<T, C, E extends x40.e<T, C>> implements x40.InterfaceC1863c<T, E>, x40.InterfaceC1864d<T> {
    public final java.util.concurrent.locks.Lock a;
    public final x40.InterfaceC1862b<T, C> b;
    public final java.util.Map<T, x40.h<T, C, E>> c;
    public final java.util.Set<E> d;
    public final java.util.LinkedList<E> e;
    public final java.util.LinkedList<x40.f<E>> f;
    public final java.util.Map<T, java.lang.Integer> g;
    public volatile boolean h;
    public volatile int i;
    public volatile int j;

    /* renamed from: x40.a$a, reason: collision with other inner class name */
    public class C0186a extends x40.h<T, C, E> {
        public final /* synthetic */ java.lang.Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0186a(java.lang.Object obj, java.lang.Object obj2) {
            super(obj);
            this.e = obj2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // x40.h
        public E b(C c) {
            return (E) x40.AbstractC1861a.this.n(this.e, c);
        }
    }

    /* renamed from: x40.a$b */
    public class b extends x40.f<E> {
        public final /* synthetic */ java.lang.Object g;
        public final /* synthetic */ java.lang.Object h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(java.util.concurrent.locks.Lock lock, Z30.c cVar, java.lang.Object obj, java.lang.Object obj2) {
            super(lock, cVar);
            this.g = obj;
            this.h = obj2;
        }

        @Override // x40.f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public E b(long j, java.util.concurrent.TimeUnit timeUnit) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.io.IOException {
            return (E) x40.AbstractC1861a.this.q(this.g, this.h, j, timeUnit, this);
        }
    }

    public AbstractC1861a(x40.InterfaceC1862b<T, C> interfaceC1862b, int i, int i2) {
        if (interfaceC1862b == null) {
            throw new java.lang.IllegalArgumentException("Connection factory may not null");
        }
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Max per route value may not be negative or zero");
        }
        if (i2 <= 0) {
            throw new java.lang.IllegalArgumentException("Max total value may not be negative or zero");
        }
        this.a = new java.util.concurrent.locks.ReentrantLock();
        this.b = interfaceC1862b;
        this.c = new java.util.HashMap();
        this.d = new java.util.HashSet();
        this.e = new java.util.LinkedList<>();
        this.f = new java.util.LinkedList<>();
        this.g = new java.util.HashMap();
        this.i = i;
        this.j = i2;
    }

    @Override // x40.InterfaceC1864d
    public int b() {
        this.a.lock();
        try {
            return this.i;
        } finally {
            this.a.unlock();
        }
    }

    @Override // x40.InterfaceC1863c
    public java.util.concurrent.Future<E> c(T t, java.lang.Object obj, Z30.c<E> cVar) {
        if (t == null) {
            throw new java.lang.IllegalArgumentException("Route may not be null");
        }
        if (this.h) {
            throw new java.lang.IllegalStateException("Connection pool shut down");
        }
        return new x40.AbstractC1861a.b(this.a, cVar, t, obj);
    }

    @Override // x40.InterfaceC1864d
    public void d(int i) {
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Max value may not be negative or zero");
        }
        this.a.lock();
        try {
            this.i = i;
        } finally {
            this.a.unlock();
        }
    }

    @Override // x40.InterfaceC1864d
    public int e() {
        this.a.lock();
        try {
            return this.j;
        } finally {
            this.a.unlock();
        }
    }

    @Override // x40.InterfaceC1864d
    public x40.g f() {
        this.a.lock();
        try {
            return new x40.g(this.d.size(), this.f.size(), this.e.size(), this.j);
        } finally {
            this.a.unlock();
        }
    }

    @Override // x40.InterfaceC1864d
    public int g(T t) {
        if (t == null) {
            throw new java.lang.IllegalArgumentException("Route may not be null");
        }
        this.a.lock();
        try {
            return o(t);
        } finally {
            this.a.unlock();
        }
    }

    @Override // x40.InterfaceC1864d
    public void i(T t, int i) {
        if (t == null) {
            throw new java.lang.IllegalArgumentException("Route may not be null");
        }
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Max value may not be negative or zero");
        }
        this.a.lock();
        try {
            this.g.put(t, java.lang.Integer.valueOf(i));
        } finally {
            this.a.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        this.a.lock();
        try {
            java.util.Iterator<E> it = this.e.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (next.k(jCurrentTimeMillis)) {
                    next.a();
                    x40.h hVarP = p(next.f());
                    hVarP.m(next);
                    it.remove();
                    t(hVarP);
                }
            }
        } finally {
            this.a.unlock();
        }
    }

    @Override // x40.InterfaceC1864d
    public x40.g k(T t) {
        if (t == null) {
            throw new java.lang.IllegalArgumentException("Route may not be null");
        }
        this.a.lock();
        try {
            x40.h<T, C, E> hVarP = p(t);
            return new x40.g(hVarP.h(), hVarP.i(), hVarP.e(), o(t));
        } finally {
            this.a.unlock();
        }
    }

    @Override // x40.InterfaceC1864d
    public void l(int i) {
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Max value may not be negative or zero");
        }
        this.a.lock();
        try {
            this.j = i;
        } finally {
            this.a.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void m(long j, java.util.concurrent.TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new java.lang.IllegalArgumentException("Time unit must not be null.");
        }
        long millis = timeUnit.toMillis(j);
        if (millis < 0) {
            millis = 0;
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() - millis;
        this.a.lock();
        try {
            java.util.Iterator<E> it = this.e.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (next.h() <= jCurrentTimeMillis) {
                    next.a();
                    x40.h hVarP = p(next.f());
                    hVarP.m(next);
                    it.remove();
                    t(hVarP);
                }
            }
        } finally {
            this.a.unlock();
        }
    }

    public abstract E n(T t, C c);

    public final int o(T t) {
        java.lang.Integer num = this.g.get(t);
        return num != null ? num.intValue() : this.i;
    }

    public final x40.h<T, C, E> p(T t) {
        x40.h<T, C, E> hVar = this.c.get(t);
        if (hVar != null) {
            return hVar;
        }
        x40.AbstractC1861a.C0186a c0186a = new x40.AbstractC1861a.C0186a(t, t);
        this.c.put(t, c0186a);
        return c0186a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final E q(T t, java.lang.Object obj, long j, java.util.concurrent.TimeUnit timeUnit, x40.f<E> fVar) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.io.IOException {
        E e = null;
        java.util.Date date = j > 0 ? new java.util.Date(java.lang.System.currentTimeMillis() + timeUnit.toMillis(j)) : null;
        this.a.lock();
        try {
            x40.h hVarP = p(t);
            while (e == null) {
                if (this.h) {
                    throw new java.lang.IllegalStateException("Connection pool shut down");
                }
                while (true) {
                    e = (E) hVarP.f(obj);
                    if (e == null) {
                        break;
                    }
                    if (!e.j() && !e.k(java.lang.System.currentTimeMillis())) {
                        break;
                    }
                    e.a();
                    this.e.remove(e);
                    hVarP.c(e, false);
                }
                if (e != null) {
                    this.e.remove(e);
                    this.d.add(e);
                    return e;
                }
                int iO = o(t);
                int iMax = java.lang.Math.max(0, (hVarP.d() + 1) - iO);
                if (iMax > 0) {
                    for (int i = 0; i < iMax; i++) {
                        x40.e eVarG = hVarP.g();
                        if (eVarG == null) {
                            break;
                        }
                        eVarG.a();
                        this.e.remove(eVarG);
                        hVarP.m(eVarG);
                    }
                }
                if (hVarP.d() < iO) {
                    int iMax2 = java.lang.Math.max(this.j - this.d.size(), 0);
                    if (iMax2 > 0) {
                        if (this.e.size() > iMax2 - 1 && !this.e.isEmpty()) {
                            E eRemoveLast = this.e.removeLast();
                            eRemoveLast.a();
                            p(eRemoveLast.f()).m(eRemoveLast);
                        }
                        E e2 = (E) hVarP.a(this.b.a(t));
                        this.d.add(e2);
                        return e2;
                    }
                }
                try {
                    hVarP.l(fVar);
                    this.f.add(fVar);
                    if (!fVar.a(date) && date != null && date.getTime() <= java.lang.System.currentTimeMillis()) {
                        break;
                    }
                } finally {
                    hVarP.o(fVar);
                    this.f.remove(fVar);
                }
            }
            throw new java.util.concurrent.TimeoutException("Timeout waiting for connection");
        } finally {
            this.a.unlock();
        }
    }

    public boolean r() {
        return this.h;
    }

    public java.util.concurrent.Future<E> s(T t, java.lang.Object obj) {
        return c(t, obj, null);
    }

    public final void t(x40.h<T, C, E> hVar) {
        x40.f<E> fVarK = hVar.k();
        if (fVarK != null) {
            this.f.remove(fVarK);
        } else {
            fVarK = this.f.poll();
        }
        if (fVarK != null) {
            fVarK.c();
        }
    }

    public java.lang.String toString() {
        return "[leased: " + this.d + "][available: " + this.e + "][pending: " + this.f + "]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x40.InterfaceC1863c
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(E e, boolean z) {
        this.a.lock();
        try {
            if (this.d.remove(e)) {
                x40.h hVarP = p(e.f());
                hVarP.c(e, z);
                if (!z || this.h) {
                    e.a();
                } else {
                    this.e.addFirst(e);
                }
                t(hVarP);
            }
            this.a.unlock();
        } catch (java.lang.Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    public void v() throws java.io.IOException {
        if (this.h) {
            return;
        }
        this.h = true;
        this.a.lock();
        try {
            java.util.Iterator<E> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            java.util.Iterator<E> it2 = this.d.iterator();
            while (it2.hasNext()) {
                it2.next().a();
            }
            java.util.Iterator<x40.h<T, C, E>> it3 = this.c.values().iterator();
            while (it3.hasNext()) {
                it3.next().n();
            }
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.a.unlock();
        } catch (java.lang.Throwable th) {
            this.a.unlock();
            throw th;
        }
    }
}
