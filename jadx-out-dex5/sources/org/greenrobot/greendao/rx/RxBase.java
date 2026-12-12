package org.greenrobot.greendao.rx;

@org.greenrobot.greendao.annotation.apihint.Internal
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class RxBase {
    protected final rx.Scheduler scheduler;

    public RxBase() {
        this.scheduler = null;
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Scheduler getScheduler() {
        return this.scheduler;
    }

    public <R> rx.Observable<R> wrap(java.util.concurrent.Callable<R> callable) {
        return wrap(org.greenrobot.greendao.rx.RxUtils.fromCallable(callable));
    }

    public <R> rx.Observable<R> wrap(rx.Observable<R> observable) {
        rx.Scheduler scheduler = this.scheduler;
        return scheduler != null ? observable.subscribeOn(scheduler) : observable;
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public RxBase(rx.Scheduler scheduler) {
        this.scheduler = scheduler;
    }
}
