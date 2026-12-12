package d40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d extends d40.n implements d40.InterfaceC0687c {
    public final d40.InterfaceC0686b b;

    public d(d40.InterfaceC0686b interfaceC0686b) {
        super(interfaceC0686b);
        this.b = interfaceC0686b;
    }

    @Override // d40.InterfaceC0687c
    public java.net.Socket createSocket(java.net.Socket socket, java.lang.String str, int i, boolean z) throws java.io.IOException {
        return this.b.createLayeredSocket(socket, str, i, z);
    }
}
