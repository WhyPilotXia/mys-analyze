package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e1<T> implements org.chromium.base.Callback<T> {
    public final f50.e1.a<T> a;
    public T b;

    @java.lang.FunctionalInterface
    public interface a<T> {
        void a(T newValue, T oldValue);
    }

    public e1(f50.e1.a<T> onValueChangedObserver) {
        this.a = onValueChangedObserver;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public void d(T newValue) {
        if (java.util.Objects.equals(newValue, this.b)) {
            return;
        }
        T t = this.b;
        this.b = newValue;
        this.a.a(newValue, t);
    }
}
