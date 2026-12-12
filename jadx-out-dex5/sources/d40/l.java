package d40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l implements d40.k {
    public final d40.m a;

    public l(d40.m mVar) {
        this.a = mVar;
    }

    public d40.m a() {
        return this.a;
    }

    @Override // d40.k
    public java.net.Socket connectSocket(java.net.Socket socket, java.net.InetSocketAddress inetSocketAddress, java.net.InetSocketAddress inetSocketAddress2, w40.i iVar) throws java.io.IOException {
        java.net.InetAddress address;
        int port;
        java.lang.String hostName = inetSocketAddress.getHostName();
        int port2 = inetSocketAddress.getPort();
        if (inetSocketAddress2 != null) {
            address = inetSocketAddress2.getAddress();
            port = inetSocketAddress2.getPort();
        } else {
            address = null;
            port = 0;
        }
        return this.a.connectSocket(socket, hostName, port2, address, port, iVar);
    }

    @Override // d40.k
    public java.net.Socket createSocket(w40.i iVar) throws java.io.IOException {
        return this.a.createSocket();
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return obj instanceof d40.l ? this.a.equals(((d40.l) obj).a) : this.a.equals(obj);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // d40.k
    public boolean isSecure(java.net.Socket socket) throws java.lang.IllegalArgumentException {
        return this.a.isSecure(socket);
    }
}
