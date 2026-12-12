package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class L0<T> {
    public static final /* synthetic */ boolean i = false;
    public T b;
    public java.lang.Exception d;
    public boolean h;
    public int a = 0;
    public final java.util.List<org.chromium.base.Callback<T>> c = new java.util.ArrayList();
    public final java.util.List<org.chromium.base.Callback<java.lang.Exception>> e = new java.util.ArrayList();
    public final java.lang.Thread f = java.lang.Thread.currentThread();
    public final android.os.Handler g = new android.os.Handler();

    public interface a<A, RT> extends java.util.function.Function<A, f50.L0<RT>> {
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface b {
        public static final int n0 = 0;
        public static final int o0 = 1;
        public static final int p0 = 2;
    }

    public static class c extends java.lang.RuntimeException {
        public c(java.lang.String message, java.lang.Throwable cause) {
            super(message, cause);
        }
    }

    public static <T> f50.L0<T> j(T result) {
        f50.L0<T> l0 = new f50.L0<>();
        l0.i(result);
        return l0;
    }

    public static /* synthetic */ void p(java.lang.Exception exc) {
        throw new f50.L0.c("Promise was rejected without a rejection handler.", exc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void q(f50.L0 l0, java.util.function.Function function, java.lang.Object obj) {
        try {
            l0.i(function.apply(obj));
        } catch (java.lang.Exception e) {
            l0.u(e);
        }
    }

    public static /* synthetic */ void r(f50.L0.a aVar, final f50.L0 l0, java.lang.Object obj) {
        try {
            f50.L0 l0Apply = aVar.apply(obj);
            java.util.Objects.requireNonNull(l0);
            l0Apply.z(new org.chromium.base.Callback() { // from class: f50.F0
                @Override // org.chromium.base.Callback
                /* renamed from: onResult */
                public final void d(java.lang.Object obj2) {
                    this.a.i(obj2);
                }
            }, new f50.G0(l0));
        } catch (java.lang.Exception e) {
            l0.u(e);
        }
    }

    public static <T> f50.L0<T> v() {
        f50.L0<T> l0 = new f50.L0<>();
        l0.t();
        return l0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A(org.chromium.base.Callback<T> onFulfill) {
        int i2 = this.a;
        if (i2 == 1) {
            s(onFulfill, this.b);
        } else if (i2 == 0) {
            this.c.add(onFulfill);
        }
    }

    public f50.L0<T> e(final java.lang.Runnable runnable) {
        org.chromium.base.Callback<T> callback = new org.chromium.base.Callback() { // from class: f50.K0
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void d(java.lang.Object obj) {
                runnable.run();
            }
        };
        A(callback);
        h(callback);
        return this;
    }

    public final void f() {
    }

    public void g(org.chromium.base.Callback<java.lang.Exception> onReject) {
        f();
        h(onReject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(org.chromium.base.Callback<java.lang.Exception> onReject) {
        int i2 = this.a;
        if (i2 == 2) {
            s(onReject, this.d);
        } else if (i2 == 0) {
            this.e.add(onReject);
        }
    }

    public void i(T t) {
        f();
        this.a = 1;
        this.b = t;
        java.util.Iterator<org.chromium.base.Callback<T>> it = this.c.iterator();
        while (it.hasNext()) {
            s(it.next(), t);
        }
        this.c.clear();
    }

    public T k() {
        return this.b;
    }

    public boolean l() {
        f();
        return this.a == 1;
    }

    public boolean m() {
        f();
        return this.a == 0;
    }

    public boolean n() {
        f();
        return this.a == 2;
    }

    @Lw.n
    public final <S> void s(final org.chromium.base.Callback<S> callback, S result) {
        this.g.post(callback.a(result));
    }

    public void t() {
        u(null);
    }

    public void u(final java.lang.Exception reason) {
        f();
        this.a = 2;
        this.d = reason;
        java.util.Iterator<org.chromium.base.Callback<java.lang.Exception>> it = this.e.iterator();
        while (it.hasNext()) {
            s((org.chromium.base.Callback) it.next(), reason);
        }
        this.e.clear();
    }

    public <RT> f50.L0<RT> w(final f50.L0.a<T, RT> function) {
        f();
        final f50.L0<RT> l0 = new f50.L0<>();
        A(new org.chromium.base.Callback() { // from class: f50.I0
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void d(java.lang.Object obj) {
                f50.L0.r(function, l0, obj);
            }
        });
        h(new f50.G0(l0));
        return l0;
    }

    public <RT> f50.L0<RT> x(final java.util.function.Function<T, RT> function) {
        f();
        final f50.L0<RT> l0 = new f50.L0<>();
        A(new org.chromium.base.Callback() { // from class: f50.H0
            @Override // org.chromium.base.Callback
            /* renamed from: onResult */
            public final void d(java.lang.Object obj) {
                f50.L0.q(this.a, function, obj);
            }
        });
        h(new f50.G0(l0));
        return l0;
    }

    public void y(org.chromium.base.Callback<T> onFulfill) {
        f();
        if (this.h) {
            A(onFulfill);
        } else {
            z(onFulfill, new org.chromium.base.Callback() { // from class: f50.J0
                @Override // org.chromium.base.Callback
                /* renamed from: onResult */
                public final void d(java.lang.Object obj) {
                    f50.L0.p((java.lang.Exception) obj);
                }
            });
            this.h = true;
        }
    }

    public void z(org.chromium.base.Callback<T> onFulfill, org.chromium.base.Callback<java.lang.Exception> onReject) {
        f();
        A(onFulfill);
        h(onReject);
    }
}
