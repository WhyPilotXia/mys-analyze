package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f<E> implements k50.InterfaceC1087d<E> {
    public static final /* synthetic */ boolean d = false;
    public E b;
    public final org.chromium.base.ThreadUtils.a a = new org.chromium.base.ThreadUtils.a();
    public final org.chromium.base.j<org.chromium.base.Callback<E>> c = new org.chromium.base.j<>();

    public f() {
    }

    public static boolean o(@k50.InterfaceC1087d.a int behavior) {
        return (behavior & 1) != 0;
    }

    public static boolean p(int behavior) {
        return (behavior & 2) != 0;
    }

    @Override // k50.InterfaceC1087d
    public void b(org.chromium.base.Callback<E> obs) {
        this.c.v(obs);
    }

    @Override // k50.InterfaceC1087d
    public E f(final org.chromium.base.Callback<E> obs, @k50.InterfaceC1087d.a int behavior) {
        final E e;
        this.c.k(obs);
        if (o(behavior) && (e = this.b) != null) {
            if (p(behavior)) {
                org.chromium.base.ThreadUtils.f();
                org.chromium.base.ThreadUtils.n(new java.lang.Runnable() { // from class: k50.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.m(e, obs);
                    }
                });
            } else {
                obs.d(e);
            }
        }
        return this.b;
    }

    @Override // k50.InterfaceC1087d, java.util.function.Supplier
    @Lw.n
    public E get() {
        this.a.a();
        return this.b;
    }

    public boolean l() {
        return !this.c.isEmpty();
    }

    public final /* synthetic */ void m(java.lang.Object obj, org.chromium.base.Callback callback) {
        if (this.b == obj && this.c.t(callback)) {
            callback.d(obj);
        }
    }

    public void n(E object) {
        this.a.b();
        if (java.util.Objects.equals(object, this.b)) {
            return;
        }
        this.b = object;
        java.util.Iterator<org.chromium.base.Callback<E>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().d(object);
        }
    }

    public f(E initialValue) {
        this.b = initialValue;
    }
}
