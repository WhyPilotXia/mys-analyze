package org.greenrobot.greendao.rx;

@org.greenrobot.greendao.annotation.apihint.Experimental
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class RxDao<T, K> extends org.greenrobot.greendao.rx.RxBase {
    private final org.greenrobot.greendao.AbstractDao<T, K> dao;

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public RxDao(org.greenrobot.greendao.AbstractDao<T, K> abstractDao) {
        this(abstractDao, null);
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Long> count() {
        return wrap(new java.util.concurrent.Callable<java.lang.Long>() { // from class: org.greenrobot.greendao.rx.RxDao.23
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public java.lang.Long call() throws java.lang.Exception {
                return java.lang.Long.valueOf(org.greenrobot.greendao.rx.RxDao.this.dao.count());
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Void> delete(final T t) {
        return wrap(new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.greenrobot.greendao.rx.RxDao.16
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.delete(t);
                return null;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Void> deleteAll() {
        return wrap(new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.greenrobot.greendao.rx.RxDao.18
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.deleteAll();
                return null;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Void> deleteByKey(final K k) {
        return wrap(new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.greenrobot.greendao.rx.RxDao.17
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.deleteByKey(k);
                return null;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Void> deleteByKeyInTx(final java.lang.Iterable<K> iterable) {
        return wrap(new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.greenrobot.greendao.rx.RxDao.21
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.deleteByKeyInTx(iterable);
                return null;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Void> deleteInTx(final java.lang.Iterable<T> iterable) {
        return wrap(new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.greenrobot.greendao.rx.RxDao.19
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.deleteInTx(iterable);
                return null;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public org.greenrobot.greendao.AbstractDao<T, K> getDao() {
        return this.dao;
    }

    @Override // org.greenrobot.greendao.rx.RxBase
    @org.greenrobot.greendao.annotation.apihint.Experimental
    public /* bridge */ /* synthetic */ rx.Scheduler getScheduler() {
        return super.getScheduler();
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<T> insert(final T t) {
        return (rx.Observable<T>) wrap(new java.util.concurrent.Callable<T>() { // from class: org.greenrobot.greendao.rx.RxDao.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.insert(t);
                return (T) t;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Iterable<T>> insertInTx(final java.lang.Iterable<T> iterable) {
        return (rx.Observable<java.lang.Iterable<T>>) wrap(new java.util.concurrent.Callable<java.lang.Iterable<T>>() { // from class: org.greenrobot.greendao.rx.RxDao.5
            @Override // java.util.concurrent.Callable
            public java.lang.Iterable<T> call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.insertInTx(iterable);
                return iterable;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<T> insertOrReplace(final T t) {
        return (rx.Observable<T>) wrap(new java.util.concurrent.Callable<T>() { // from class: org.greenrobot.greendao.rx.RxDao.7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.insertOrReplace(t);
                return (T) t;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Iterable<T>> insertOrReplaceInTx(final java.lang.Iterable<T> iterable) {
        return (rx.Observable<java.lang.Iterable<T>>) wrap(new java.util.concurrent.Callable<java.lang.Iterable<T>>() { // from class: org.greenrobot.greendao.rx.RxDao.8
            @Override // java.util.concurrent.Callable
            public java.lang.Iterable<T> call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.insertOrReplaceInTx(iterable);
                return iterable;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<T> load(final K k) {
        return (rx.Observable<T>) wrap(new java.util.concurrent.Callable<T>() { // from class: org.greenrobot.greendao.rx.RxDao.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                return (T) org.greenrobot.greendao.rx.RxDao.this.dao.load(k);
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.util.List<T>> loadAll() {
        return (rx.Observable<java.util.List<T>>) wrap(new java.util.concurrent.Callable<java.util.List<T>>() { // from class: org.greenrobot.greendao.rx.RxDao.1
            @Override // java.util.concurrent.Callable
            public java.util.List<T> call() throws java.lang.Exception {
                return org.greenrobot.greendao.rx.RxDao.this.dao.loadAll();
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<T> refresh(final T t) {
        return (rx.Observable<T>) wrap(new java.util.concurrent.Callable<T>() { // from class: org.greenrobot.greendao.rx.RxDao.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.refresh(t);
                return (T) t;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<T> save(final T t) {
        return (rx.Observable<T>) wrap(new java.util.concurrent.Callable<T>() { // from class: org.greenrobot.greendao.rx.RxDao.10
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.save(t);
                return (T) t;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Iterable<T>> saveInTx(final java.lang.Iterable<T> iterable) {
        return (rx.Observable<java.lang.Iterable<T>>) wrap(new java.util.concurrent.Callable<java.lang.Iterable<T>>() { // from class: org.greenrobot.greendao.rx.RxDao.11
            @Override // java.util.concurrent.Callable
            public java.lang.Iterable<T> call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.saveInTx(iterable);
                return iterable;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<T> update(final T t) {
        return (rx.Observable<T>) wrap(new java.util.concurrent.Callable<T>() { // from class: org.greenrobot.greendao.rx.RxDao.13
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.update(t);
                return (T) t;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Iterable<T>> updateInTx(final java.lang.Iterable<T> iterable) {
        return (rx.Observable<java.lang.Iterable<T>>) wrap(new java.util.concurrent.Callable<java.lang.Iterable<T>>() { // from class: org.greenrobot.greendao.rx.RxDao.14
            @Override // java.util.concurrent.Callable
            public java.lang.Iterable<T> call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.updateInTx(iterable);
                return iterable;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public RxDao(org.greenrobot.greendao.AbstractDao<T, K> abstractDao, rx.Scheduler scheduler) {
        super(scheduler);
        this.dao = abstractDao;
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Void> deleteByKeyInTx(final K... kArr) {
        return wrap(new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.greenrobot.greendao.rx.RxDao.22
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.deleteByKeyInTx(kArr);
                return null;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Void> deleteInTx(final T... tArr) {
        return wrap(new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.greenrobot.greendao.rx.RxDao.20
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.deleteInTx(tArr);
                return null;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Object[]> insertInTx(final T... tArr) {
        return wrap(new java.util.concurrent.Callable<java.lang.Object[]>() { // from class: org.greenrobot.greendao.rx.RxDao.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public java.lang.Object[] call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.insertInTx(tArr);
                return tArr;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Object[]> insertOrReplaceInTx(final T... tArr) {
        return wrap(new java.util.concurrent.Callable<java.lang.Object[]>() { // from class: org.greenrobot.greendao.rx.RxDao.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public java.lang.Object[] call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.insertOrReplaceInTx(tArr);
                return tArr;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Object[]> saveInTx(final T... tArr) {
        return wrap(new java.util.concurrent.Callable<java.lang.Object[]>() { // from class: org.greenrobot.greendao.rx.RxDao.12
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public java.lang.Object[] call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.saveInTx(tArr);
                return tArr;
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Object[]> updateInTx(final T... tArr) {
        return wrap(new java.util.concurrent.Callable<java.lang.Object[]>() { // from class: org.greenrobot.greendao.rx.RxDao.15
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public java.lang.Object[] call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxDao.this.dao.updateInTx(tArr);
                return tArr;
            }
        });
    }
}
