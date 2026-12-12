package org.greenrobot.greendao.rx;

@org.greenrobot.greendao.annotation.apihint.Experimental
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class RxTransaction extends org.greenrobot.greendao.rx.RxBase {
    private final org.greenrobot.greendao.AbstractDaoSession daoSession;

    public RxTransaction(org.greenrobot.greendao.AbstractDaoSession abstractDaoSession) {
        this.daoSession = abstractDaoSession;
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public <T> rx.Observable<T> call(final java.util.concurrent.Callable<T> callable) {
        return wrap(new java.util.concurrent.Callable<T>() { // from class: org.greenrobot.greendao.rx.RxTransaction.2
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                return (T) org.greenrobot.greendao.rx.RxTransaction.this.daoSession.callInTx(callable);
            }
        });
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public org.greenrobot.greendao.AbstractDaoSession getDaoSession() {
        return this.daoSession;
    }

    @Override // org.greenrobot.greendao.rx.RxBase
    @org.greenrobot.greendao.annotation.apihint.Experimental
    public /* bridge */ /* synthetic */ rx.Scheduler getScheduler() {
        return super.getScheduler();
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.lang.Void> run(final java.lang.Runnable runnable) {
        return wrap(new java.util.concurrent.Callable<java.lang.Void>() { // from class: org.greenrobot.greendao.rx.RxTransaction.1
            @Override // java.util.concurrent.Callable
            public java.lang.Void call() throws java.lang.Exception {
                org.greenrobot.greendao.rx.RxTransaction.this.daoSession.runInTx(runnable);
                return null;
            }
        });
    }

    public RxTransaction(org.greenrobot.greendao.AbstractDaoSession abstractDaoSession, rx.Scheduler scheduler) {
        super(scheduler);
        this.daoSession = abstractDaoSession;
    }
}
