package org.greenrobot.greendao.identityscope;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class IdentityScopeLong<T> implements org.greenrobot.greendao.identityscope.IdentityScope<java.lang.Long, T> {
    private final org.greenrobot.greendao.internal.LongHashMap<java.lang.ref.Reference<T>> map = new org.greenrobot.greendao.internal.LongHashMap<>();
    private final java.util.concurrent.locks.ReentrantLock lock = new java.util.concurrent.locks.ReentrantLock();

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void clear() {
        this.lock.lock();
        try {
            this.map.clear();
        } finally {
            this.lock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public /* bridge */ /* synthetic */ boolean detach(java.lang.Long l, java.lang.Object obj) {
        return detach2(l, (java.lang.Long) obj);
    }

    public T get2(long j) {
        this.lock.lock();
        try {
            java.lang.ref.Reference<T> reference = this.map.get(j);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.lock.unlock();
        }
    }

    public T get2NoLock(long j) {
        java.lang.ref.Reference<T> reference = this.map.get(j);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void lock() {
        this.lock.lock();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public /* bridge */ /* synthetic */ void put(java.lang.Long l, java.lang.Object obj) {
        put3(l, (java.lang.Long) obj);
    }

    public void put2(long j, T t) {
        this.lock.lock();
        try {
            this.map.put(j, new java.lang.ref.WeakReference(t));
        } finally {
            this.lock.unlock();
        }
    }

    public void put2NoLock(long j, T t) {
        this.map.put(j, new java.lang.ref.WeakReference(t));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public /* bridge */ /* synthetic */ void putNoLock(java.lang.Long l, java.lang.Object obj) {
        putNoLock2(l, (java.lang.Long) obj);
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void reserveRoom(int i) {
        this.map.reserveRoom(i);
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void unlock() {
        this.lock.unlock();
    }

    /* renamed from: detach, reason: avoid collision after fix types in other method */
    public boolean detach2(java.lang.Long l, T t) {
        this.lock.lock();
        try {
            if (get(l) != t || t == null) {
                this.lock.unlock();
                return false;
            }
            remove(l);
            this.lock.unlock();
            return true;
        } catch (java.lang.Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public T get(java.lang.Long l) {
        return get2(l.longValue());
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public T getNoLock(java.lang.Long l) {
        return get2NoLock(l.longValue());
    }

    /* renamed from: put, reason: avoid collision after fix types in other method */
    public void put3(java.lang.Long l, T t) {
        put2(l.longValue(), t);
    }

    /* renamed from: putNoLock, reason: avoid collision after fix types in other method */
    public void putNoLock2(java.lang.Long l, T t) {
        put2NoLock(l.longValue(), t);
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void remove(java.lang.Long l) {
        this.lock.lock();
        try {
            this.map.remove(l.longValue());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // org.greenrobot.greendao.identityscope.IdentityScope
    public void remove(java.lang.Iterable<java.lang.Long> iterable) {
        this.lock.lock();
        try {
            java.util.Iterator<java.lang.Long> it = iterable.iterator();
            while (it.hasNext()) {
                this.map.remove(it.next().longValue());
            }
        } finally {
            this.lock.unlock();
        }
    }
}
