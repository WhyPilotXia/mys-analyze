package P30;

/* renamed from: P30.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC0311k extends java.io.Closeable {
    int D0();

    void E(int i);

    boolean b0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws java.io.IOException;

    P30.InterfaceC0312l getMetrics();

    boolean isOpen();

    void shutdown() throws java.io.IOException;
}
