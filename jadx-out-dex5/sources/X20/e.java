package x20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e implements java.io.Closeable {
    public final x20.InterfaceC1857d a;
    public java.io.Closeable b;

    public e(x20.InterfaceC1857d interfaceC1857d) {
        java.util.Objects.requireNonNull(interfaceC1857d, "consumer");
        this.a = interfaceC1857d;
    }

    public <C extends java.io.Closeable> C a(C c) {
        this.b = c;
        return c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        java.io.Closeable closeable = this.b;
        if (closeable != null) {
            this.a.b(closeable);
        }
    }
}
