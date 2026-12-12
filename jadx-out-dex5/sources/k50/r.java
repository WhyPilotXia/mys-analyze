package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r<P, T> implements k50.InterfaceC1087d<T> {
    public final k50.f<T> a = new k50.f<>();
    public final org.chromium.base.Callback<P> b = new org.chromium.base.Callback() { // from class: k50.p
        @Override // org.chromium.base.Callback
        /* renamed from: onResult */
        public final void d(java.lang.Object obj) {
            this.a.k(obj);
        }
    };
    public final org.chromium.base.Callback<T> c = new org.chromium.base.Callback() { // from class: k50.q
        @Override // org.chromium.base.Callback
        /* renamed from: onResult */
        public final void d(java.lang.Object obj) {
            this.a.l(obj);
        }
    };
    public final k50.InterfaceC1087d<P> d;
    public final java.util.function.Function<P, k50.InterfaceC1087d<T>> e;
    public k50.InterfaceC1087d<T> f;

    public r(k50.InterfaceC1087d<P> parentSupplier, java.util.function.Function<P, k50.InterfaceC1087d<T>> unwrapFunction) {
        this.d = parentSupplier;
        this.e = unwrapFunction;
    }

    @Override // k50.InterfaceC1087d
    public void b(org.chromium.base.Callback<T> obs) {
        this.a.b(obs);
        if (this.a.l()) {
            return;
        }
        this.d.b(this.b);
        k50.InterfaceC1087d<T> interfaceC1087d = this.f;
        if (interfaceC1087d != null) {
            interfaceC1087d.b(this.c);
            this.f = null;
        }
    }

    @Override // k50.InterfaceC1087d
    public T f(org.chromium.base.Callback<T> obs, @k50.InterfaceC1087d.a int behavior) {
        if (!this.a.l()) {
            k(this.d.c(this.b));
        }
        return this.a.f(obs, behavior);
    }

    @Override // k50.InterfaceC1087d, java.util.function.Supplier
    public T get() {
        k50.InterfaceC1087d<T> interfaceC1087dApply;
        if (this.a.l()) {
            return this.a.get();
        }
        P p = this.d.get();
        if (p == null || (interfaceC1087dApply = this.e.apply(p)) == null) {
            return null;
        }
        return interfaceC1087dApply.get();
    }

    @Lw.n
    public final void k(P parentValue) {
        k50.InterfaceC1087d<T> interfaceC1087d = this.f;
        if (interfaceC1087d != null) {
            interfaceC1087d.b(this.c);
        }
        k50.InterfaceC1087d<T> interfaceC1087dApply = parentValue == null ? null : this.e.apply(parentValue);
        this.f = interfaceC1087dApply;
        l(interfaceC1087dApply != null ? interfaceC1087dApply.c(this.c) : null);
    }

    @Lw.n
    public final void l(T targetValue) {
        this.a.n(targetValue);
    }
}
