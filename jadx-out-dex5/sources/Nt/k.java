package nt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k<T> implements javax.inject.Provider<T> {

    @D60.l
    public final kotlin.Lazy a;

    public static final class a extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<T> {
        public final /* synthetic */ javax.inject.Provider<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(javax.inject.Provider<T> provider) {
            super(0);
            this.d = provider;
        }

        public final T invoke() {
            return (T) this.d.get();
        }
    }

    public k(@D60.l javax.inject.Provider<T> provider) {
        kotlin.jvm.internal.K.p(provider, "originProvider");
        this.a = Ky.G.c(new nt.k.a(provider));
    }

    public final T a() {
        return (T) this.a.getValue();
    }

    public T get() {
        return a();
    }
}
