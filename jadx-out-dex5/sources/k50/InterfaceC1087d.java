package k50;

@Lw.m
/* renamed from: k50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1087d<E> extends java.util.function.Supplier<E> {

    /* renamed from: k50.d$a */
    public @interface a {
        public static final int x1 = 1;
        public static final int y1 = 2;
        public static final int z1 = 0;
    }

    void b(org.chromium.base.Callback<E> obs);

    default E c(org.chromium.base.Callback<E> obs) {
        return f(obs, 0);
    }

    E f(org.chromium.base.Callback<E> obs, @k50.InterfaceC1087d.a int behavior);

    default E g(org.chromium.base.Callback<E> obs) {
        return f(obs, 1);
    }

    @Override // java.util.function.Supplier
    @Lw.n
    E get();

    default E h(org.chromium.base.Callback<E> obs) {
        return f(obs, 3);
    }

    default E j(org.chromium.base.Callback<E> obs) {
        return h(obs);
    }
}
