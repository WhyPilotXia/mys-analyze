package org.greenrobot.greendao.rx;

@org.greenrobot.greendao.annotation.apihint.Experimental
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class RxQuery<T> extends org.greenrobot.greendao.rx.RxBase {
    private final org.greenrobot.greendao.query.Query<T> query;

    public RxQuery(org.greenrobot.greendao.query.Query<T> query) {
        this.query = query;
    }

    @Override // org.greenrobot.greendao.rx.RxBase
    @org.greenrobot.greendao.annotation.apihint.Experimental
    public /* bridge */ /* synthetic */ rx.Scheduler getScheduler() {
        return super.getScheduler();
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<java.util.List<T>> list() {
        return (rx.Observable<java.util.List<T>>) wrap(new java.util.concurrent.Callable<java.util.List<T>>() { // from class: org.greenrobot.greendao.rx.RxQuery.1
            @Override // java.util.concurrent.Callable
            public java.util.List<T> call() throws java.lang.Exception {
                return org.greenrobot.greendao.rx.RxQuery.this.query.forCurrentThread().list();
            }
        });
    }

    public rx.Observable<T> oneByOne() {
        return (rx.Observable<T>) wrap(rx.Observable.create(new rx.Observable.OnSubscribe<T>() { // from class: org.greenrobot.greendao.rx.RxQuery.3
            public void call(rx.Subscriber<? super T> subscriber) {
                try {
                    org.greenrobot.greendao.query.LazyList<T> lazyListListLazyUncached = org.greenrobot.greendao.rx.RxQuery.this.query.forCurrentThread().listLazyUncached();
                    try {
                        java.util.Iterator<T> it = lazyListListLazyUncached.iterator();
                        while (it.hasNext()) {
                            T next = it.next();
                            if (subscriber.isUnsubscribed()) {
                                break;
                            } else {
                                subscriber.onNext(next);
                            }
                        }
                        lazyListListLazyUncached.close();
                        if (subscriber.isUnsubscribed()) {
                            return;
                        }
                        subscriber.onCompleted();
                    } catch (java.lang.Throwable th) {
                        lazyListListLazyUncached.close();
                        throw th;
                    }
                } catch (java.lang.Throwable th2) {
                    rx.exceptions.Exceptions.throwIfFatal(th2);
                    subscriber.onError(th2);
                }
            }
        }));
    }

    @org.greenrobot.greendao.annotation.apihint.Experimental
    public rx.Observable<T> unique() {
        return (rx.Observable<T>) wrap(new java.util.concurrent.Callable<T>() { // from class: org.greenrobot.greendao.rx.RxQuery.2
            @Override // java.util.concurrent.Callable
            public T call() throws java.lang.Exception {
                return org.greenrobot.greendao.rx.RxQuery.this.query.forCurrentThread().unique();
            }
        });
    }

    public RxQuery(org.greenrobot.greendao.query.Query<T> query, rx.Scheduler scheduler) {
        super(scheduler);
        this.query = query;
    }
}
