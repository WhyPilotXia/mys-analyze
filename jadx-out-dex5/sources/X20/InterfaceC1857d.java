package x20;

/* renamed from: x20.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1857d {
    public static final x20.InterfaceC1857d a = new x20.InterfaceC1857d() { // from class: x20.b
        @Override // x20.InterfaceC1857d
        public final void b(java.io.Closeable closeable) throws java.io.IOException {
            closeable.close();
        }
    };
    public static final x20.InterfaceC1857d b = new x20.InterfaceC1857d() { // from class: x20.c
        @Override // x20.InterfaceC1857d
        public final void b(java.io.Closeable closeable) throws java.io.IOException {
            x20.InterfaceC1857d.c(closeable);
        }
    };

    static /* synthetic */ void c(java.io.Closeable closeable) throws java.io.IOException {
    }

    void b(java.io.Closeable closeable) throws java.io.IOException;
}
