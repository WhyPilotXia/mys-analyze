package org.greenrobot.greendao.rx;

@org.greenrobot.greendao.annotation.apihint.Internal
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
class RxUtils {
    @org.greenrobot.greendao.annotation.apihint.Internal
    public static <T> rx.Observable<T> fromCallable(final java.util.concurrent.Callable<T> callable) {
        return rx.Observable.defer(new rx.functions.Func0<rx.Observable<T>>() { // from class: org.greenrobot.greendao.rx.RxUtils.1
            public rx.Observable<T> call() {
                try {
                    return rx.Observable.just(callable.call());
                } catch (java.lang.Exception e) {
                    return rx.Observable.error(e);
                }
            }
        });
    }
}
