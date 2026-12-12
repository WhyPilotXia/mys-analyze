package k50;

@Lw.m
/* renamed from: k50.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1085b<T> {

    /* renamed from: k50.b$a */
    public class a extends k50.AbstractC1086c<T> {
        public final /* synthetic */ java.lang.Object e;

        public a(final java.lang.Object val$value) {
            this.e = val$value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // k50.AbstractC1086c
        public void d() {
            e(this.e);
        }
    }

    /* renamed from: k50.b$b, reason: collision with other inner class name */
    public class C0140b extends k50.AbstractC1086c<T> {
        public final /* synthetic */ java.util.function.Supplier e;

        public C0140b(final java.util.function.Supplier val$supplier) {
            this.e = val$supplier;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // k50.AbstractC1086c
        public void d() {
            e(this.e.get());
        }
    }

    static <T> k50.InterfaceC1085b<T> b(T value) {
        return new k50.InterfaceC1085b.a(value);
    }

    static <T> k50.InterfaceC1085b<T> c(java.util.function.Supplier<T> supplier) {
        return new k50.InterfaceC1085b.C0140b(supplier);
    }

    void a(org.chromium.base.Callback<T> callback);

    T get();

    boolean hasValue();
}
