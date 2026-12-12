package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j<T> implements k50.i<T> {
    public static final /* synthetic */ boolean c = false;
    public final f50.L0<T> a = new f50.L0<>();
    public final org.chromium.base.ThreadUtils.a b = new org.chromium.base.ThreadUtils.a();

    @Override // k50.i
    public T a(org.chromium.base.Callback<T> callback) {
        this.b.b();
        this.a.y(callback);
        return get();
    }

    public void d(T object) {
        this.b.b();
        this.a.i(object);
    }

    @Override // java.util.function.Supplier
    public T get() {
        this.b.b();
        if (this.a.l()) {
            return this.a.k();
        }
        return null;
    }
}
