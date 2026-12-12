package Q60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g {

    public static final class a<T> implements java.util.concurrent.Flow.Publisher<T> {
        public final Q60.u<? extends T> a;

        public a(Q60.u<? extends T> uVar) {
            this.a = uVar;
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(java.util.concurrent.Flow.Subscriber<? super T> subscriber) {
            this.a.e(subscriber == null ? null : new Q60.g.C0059g(subscriber));
        }
    }

    public static final class b<T, U> implements java.util.concurrent.Flow.Processor<T, U> {
        public final Q60.t<? super T, ? extends U> a;

        public b(Q60.t<? super T, ? extends U> tVar) {
            this.a = tVar;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(java.lang.Throwable th) {
            this.a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(java.util.concurrent.Flow.Subscription subscription) {
            this.a.onSubscribe(subscription == null ? null : new Q60.g.h(subscription));
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(java.util.concurrent.Flow.Subscriber<? super U> subscriber) {
            this.a.e(subscriber == null ? null : new Q60.g.C0059g(subscriber));
        }
    }

    public static final class c<T> implements java.util.concurrent.Flow.Subscriber<T> {
        public final Q60.v<? super T> a;

        public c(Q60.v<? super T> vVar) {
            this.a = vVar;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(java.lang.Throwable th) {
            this.a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(java.util.concurrent.Flow.Subscription subscription) {
            this.a.onSubscribe(subscription == null ? null : new Q60.g.h(subscription));
        }
    }

    public static final class d implements java.util.concurrent.Flow.Subscription {
        public final Q60.w a;

        public d(Q60.w wVar) {
            this.a = wVar;
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void cancel() {
            this.a.cancel();
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void request(long j) {
            this.a.request(j);
        }
    }

    public static final class e<T> implements Q60.u<T> {
        public final java.util.concurrent.Flow.Publisher<? extends T> a;

        public e(java.util.concurrent.Flow.Publisher<? extends T> publisher) {
            this.a = publisher;
        }

        @Override // Q60.u
        public void e(Q60.v<? super T> vVar) {
            this.a.subscribe(vVar == null ? null : new Q60.g.c(vVar));
        }
    }

    public static final class f<T, U> implements Q60.t<T, U> {
        public final java.util.concurrent.Flow.Processor<? super T, ? extends U> a;

        public f(java.util.concurrent.Flow.Processor<? super T, ? extends U> processor) {
            this.a = processor;
        }

        @Override // Q60.u
        public void e(Q60.v<? super U> vVar) {
            this.a.subscribe(vVar == null ? null : new Q60.g.c(vVar));
        }

        @Override // Q60.v
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // Q60.v
        public void onError(java.lang.Throwable th) {
            this.a.onError(th);
        }

        @Override // Q60.v
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // Q60.v
        public void onSubscribe(Q60.w wVar) {
            this.a.onSubscribe(wVar == null ? null : new Q60.g.d(wVar));
        }
    }

    /* renamed from: Q60.g$g, reason: collision with other inner class name */
    public static final class C0059g<T> implements Q60.v<T> {
        public final java.util.concurrent.Flow.Subscriber<? super T> a;

        public C0059g(java.util.concurrent.Flow.Subscriber<? super T> subscriber) {
            this.a = subscriber;
        }

        @Override // Q60.v
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // Q60.v
        public void onError(java.lang.Throwable th) {
            this.a.onError(th);
        }

        @Override // Q60.v
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // Q60.v
        public void onSubscribe(Q60.w wVar) {
            this.a.onSubscribe(wVar == null ? null : new Q60.g.d(wVar));
        }
    }

    public static final class h implements Q60.w {
        public final java.util.concurrent.Flow.Subscription a;

        public h(java.util.concurrent.Flow.Subscription subscription) {
            this.a = subscription;
        }

        @Override // Q60.w
        public void cancel() {
            this.a.cancel();
        }

        @Override // Q60.w
        public void request(long j) {
            this.a.request(j);
        }
    }

    public g() {
        throw new java.lang.IllegalStateException("No instances!");
    }

    public static <T, U> java.util.concurrent.Flow.Processor<T, U> a(Q60.t<? super T, ? extends U> tVar) {
        java.util.Objects.requireNonNull(tVar, "reactiveStreamsProcessor");
        return tVar instanceof Q60.g.f ? ((Q60.g.f) tVar).a : Q60.e.a(tVar) ? Q60.f.a(tVar) : new Q60.g.b(tVar);
    }

    public static <T> java.util.concurrent.Flow.Publisher<T> b(Q60.u<? extends T> uVar) {
        java.util.Objects.requireNonNull(uVar, "reactiveStreamsPublisher");
        return uVar instanceof Q60.g.e ? ((Q60.g.e) uVar).a : Q60.a.a(uVar) ? Q60.b.a(uVar) : new Q60.g.a(uVar);
    }

    public static <T> java.util.concurrent.Flow.Subscriber<T> c(Q60.v<T> vVar) {
        java.util.Objects.requireNonNull(vVar, "reactiveStreamsSubscriber");
        return vVar instanceof Q60.g.C0059g ? ((Q60.g.C0059g) vVar).a : Q60.c.a(vVar) ? Q60.d.a(vVar) : new Q60.g.c(vVar);
    }

    public static <T, U> Q60.t<T, U> d(java.util.concurrent.Flow.Processor<? super T, ? extends U> processor) {
        java.util.Objects.requireNonNull(processor, "flowProcessor");
        return processor instanceof Q60.g.b ? ((Q60.g.b) processor).a : processor instanceof Q60.t ? (Q60.t) processor : new Q60.g.f(processor);
    }

    public static <T> Q60.u<T> e(java.util.concurrent.Flow.Publisher<? extends T> publisher) {
        java.util.Objects.requireNonNull(publisher, "flowPublisher");
        return publisher instanceof Q60.g.a ? ((Q60.g.a) publisher).a : publisher instanceof Q60.u ? (Q60.u) publisher : new Q60.g.e(publisher);
    }

    public static <T> Q60.v<T> f(java.util.concurrent.Flow.Subscriber<T> subscriber) {
        java.util.Objects.requireNonNull(subscriber, "flowSubscriber");
        return subscriber instanceof Q60.g.c ? ((Q60.g.c) subscriber).a : subscriber instanceof Q60.v ? (Q60.v) subscriber : new Q60.g.C0059g(subscriber);
    }
}
