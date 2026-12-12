package k50;

@Lw.m
/* renamed from: k50.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1086c<T> implements k50.InterfaceC1085b<T> {
    public static final /* synthetic */ boolean d = false;
    public final f50.L0<T> a = new f50.L0<>();
    public final org.chromium.base.ThreadUtils.a b = new org.chromium.base.ThreadUtils.a();
    public boolean c;

    @Override // k50.InterfaceC1085b
    public void a(org.chromium.base.Callback<T> callback) {
        this.b.b();
        this.a.y(callback);
    }

    public abstract void d();

    public void e(T object) {
        this.b.b();
        this.a.i(object);
    }

    public final void f() {
        if (this.c) {
            return;
        }
        d();
        this.c = true;
    }

    @Override // k50.InterfaceC1085b
    public T get() {
        this.b.b();
        if (!hasValue()) {
            f();
        }
        if (hasValue()) {
            return this.a.k();
        }
        return null;
    }

    @Override // k50.InterfaceC1085b
    public boolean hasValue() {
        return this.a.l();
    }
}
