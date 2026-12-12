package org.greenrobot.greendao.identityscope;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface IdentityScope<K, T> {
    void clear();

    boolean detach(K k, T t);

    T get(K k);

    T getNoLock(K k);

    void lock();

    void put(K k, T t);

    void putNoLock(K k, T t);

    void remove(java.lang.Iterable<K> iterable);

    void remove(K k);

    void reserveRoom(int i);

    void unlock();
}
