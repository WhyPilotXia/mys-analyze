package k50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface i<T> extends java.util.function.Supplier<T> {
    T a(org.chromium.base.Callback<T> callback);

    default void i(org.chromium.base.Callback<T> callback) {
        T t = get();
        if (t != null) {
            callback.d(t);
        } else {
            a(callback);
        }
    }
}
