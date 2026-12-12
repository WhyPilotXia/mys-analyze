package wt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j implements wt.f {

    @D60.l
    public final java.util.Map<java.lang.Class<?>, java.util.Set<Ky.V<java.lang.String, javax.inject.Provider<?>>>> a = new java.util.LinkedHashMap();

    @D60.l
    public final java.util.concurrent.locks.ReentrantReadWriteLock b = new java.util.concurrent.locks.ReentrantReadWriteLock();

    @Override // wt.f
    public <T> void a(@D60.l yt.p pVar, @D60.l javax.inject.Provider<? extends T> provider) {
        kotlin.jvm.internal.K.p(pVar, "serviceMeta");
        kotlin.jvm.internal.K.p(provider, "serviceProvider");
        java.util.concurrent.locks.ReentrantReadWriteLock reentrantReadWriteLock = this.b;
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            java.lang.Class<?> clsG = pVar.g();
            java.lang.String strH = pVar.h();
            if (this.a.containsKey(clsG)) {
                java.util.Set<Ky.V<java.lang.String, javax.inject.Provider<?>>> linkedHashSet = this.a.get(clsG);
                if (linkedHashSet == null) {
                    linkedHashSet = new java.util.LinkedHashSet<>();
                }
                linkedHashSet.add(Ky.r0.a(strH, provider));
            } else {
                java.util.Map<java.lang.Class<?>, java.util.Set<Ky.V<java.lang.String, javax.inject.Provider<?>>>> map = this.a;
                java.util.LinkedHashSet linkedHashSet2 = new java.util.LinkedHashSet();
                linkedHashSet2.add(Ky.r0.a(strH, provider));
                map.put(clsG, linkedHashSet2);
                Ky.N0 n0 = Ky.N0.a;
            }
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } catch (java.lang.Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @Override // wt.f
    @D60.m
    public <T> T h(@D60.l java.lang.Class<T> cls, @D60.l java.lang.String str) {
        T next;
        javax.inject.Provider provider;
        kotlin.jvm.internal.K.p(cls, "serviceClazz");
        kotlin.jvm.internal.K.p(str, "name");
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock lock = this.b.readLock();
        lock.lock();
        try {
            java.util.Set<Ky.V<java.lang.String, javax.inject.Provider<?>>> set = this.a.get(cls);
            T t = null;
            if (set != null) {
                java.util.Iterator<T> it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.K.g(((Ky.V) next).e(), str)) {
                        break;
                    }
                }
                Ky.V v = (Ky.V) next;
                if (v != null && (provider = (javax.inject.Provider) v.f()) != null) {
                    t = (T) provider.get();
                }
            }
            lock.unlock();
            return t;
        } catch (java.lang.Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // wt.f
    @D60.m
    public <T> java.util.Set<T> j(@D60.l java.lang.Class<T> cls) {
        java.util.Set<T> setD6;
        kotlin.jvm.internal.K.p(cls, "serviceClazz");
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock lock = this.b.readLock();
        lock.lock();
        try {
            java.util.Set<Ky.V<java.lang.String, javax.inject.Provider<?>>> set = this.a.get(cls);
            if (set != null) {
                java.util.Set<Ky.V<java.lang.String, javax.inject.Provider<?>>> set2 = set;
                java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(set2, 10));
                java.util.Iterator<T> it = set2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((javax.inject.Provider) ((Ky.V) it.next()).f()).get());
                }
                setD6 = Ny.S.d6(arrayList);
            } else {
                setD6 = null;
            }
            java.util.Set<T> set3 = setD6 instanceof java.util.Set ? setD6 : null;
            lock.unlock();
            return set3;
        } catch (java.lang.Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
