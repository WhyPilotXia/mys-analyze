package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class u<P, T> implements k50.InterfaceC1087d<T> {
    public final k50.f<T> a = new k50.f<>();
    public final org.chromium.base.Callback<P> b = new org.chromium.base.Callback() { // from class: k50.t
        @Override // org.chromium.base.Callback
        /* renamed from: onResult */
        public final void d(java.lang.Object obj) {
            this.a.e(obj);
        }
    };
    public final k50.InterfaceC1087d<P> c;
    public final java.util.function.Function<P, T> d;

    public u(k50.InterfaceC1087d<P> parentSupplier, java.util.function.Function<P, T> unwrapFunction) {
        this.c = parentSupplier;
        this.d = unwrapFunction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(P p) {
        this.a.n(this.d.apply(p));
    }

    @Override // k50.InterfaceC1087d
    public void b(org.chromium.base.Callback<T> obs) {
        this.a.b(obs);
        if (this.a.l()) {
            return;
        }
        this.c.b(this.b);
    }

    @Override // k50.InterfaceC1087d
    public T f(org.chromium.base.Callback<T> obs, @k50.InterfaceC1087d.a int behavior) {
        if (!this.a.l()) {
            this.c.g(this.b);
        }
        return this.a.f(obs, behavior);
    }

    @Override // k50.InterfaceC1087d, java.util.function.Supplier
    public T get() {
        return (T) this.d.apply(this.c.get());
    }
}
