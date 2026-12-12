package d40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h implements d40.g {
    public final d40.InterfaceC0686b a;

    public h(d40.InterfaceC0686b interfaceC0686b) {
        this.a = interfaceC0686b;
    }

    @Override // d40.k
    public java.net.Socket connectSocket(java.net.Socket socket, java.net.InetSocketAddress inetSocketAddress, java.net.InetSocketAddress inetSocketAddress2, w40.i iVar) throws java.io.IOException {
        return this.a.connectSocket(socket, inetSocketAddress, inetSocketAddress2, iVar);
    }

    @Override // d40.g
    public java.net.Socket createLayeredSocket(java.net.Socket socket, java.lang.String str, int i, w40.i iVar) throws java.io.IOException {
        return this.a.createLayeredSocket(socket, str, i, true);
    }

    @Override // d40.k
    public java.net.Socket createSocket(w40.i iVar) throws java.io.IOException {
        return this.a.createSocket(iVar);
    }

    @Override // d40.k
    public boolean isSecure(java.net.Socket socket) throws java.lang.IllegalArgumentException {
        return this.a.isSecure(socket);
    }
}
