package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o<T> implements k50.n<T> {
    public static final /* synthetic */ boolean d = false;
    public final org.chromium.base.ThreadUtils.a a = new org.chromium.base.ThreadUtils.a();
    public java.util.ArrayList<org.chromium.base.Callback<T>> b;
    public T c;

    @Override // k50.n
    public T a(org.chromium.base.Callback<T> callback) {
        this.a.b();
        T t = get();
        if (t != null) {
            callback.d(t);
        } else {
            if (this.b == null) {
                this.b = new java.util.ArrayList<>();
            }
            this.b.add(callback);
        }
        return t;
    }

    public void d(T object) {
        this.a.b();
        this.c = object;
        java.util.ArrayList<org.chromium.base.Callback<T>> arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        java.util.Iterator<org.chromium.base.Callback<T>> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d(object);
        }
        this.b = null;
    }

    @Override // java.util.function.Supplier
    public T get() {
        this.a.b();
        return this.c;
    }
}
