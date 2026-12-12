package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class i implements java.lang.AutoCloseable {
    public abstract e60.InterfaceC0783b0 a();

    public abstract boolean b() throws java.io.IOException;

    public boolean c() {
        e60.InterfaceC0783b0 interfaceC0783b0A = a();
        return interfaceC0783b0A.c() == e60.InterfaceC0783b0.a.NEW && interfaceC0783b0A.a() == null;
    }

    @Override // java.lang.AutoCloseable
    public abstract void close();
}
