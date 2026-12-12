package d40;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements d40.m, d40.k {
    public final d40.InterfaceC0685a a;

    @java.lang.Deprecated
    public e(d40.InterfaceC0685a interfaceC0685a) {
        this.a = interfaceC0685a;
    }

    public static d40.e a() {
        return new d40.e();
    }

    @Override // d40.k
    public java.net.Socket connectSocket(java.net.Socket socket, java.net.InetSocketAddress inetSocketAddress, java.net.InetSocketAddress inetSocketAddress2, w40.i iVar) throws java.io.IOException {
        if (inetSocketAddress == null) {
            throw new java.lang.IllegalArgumentException("Remote address may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        if (socket == null) {
            socket = createSocket();
        }
        if (inetSocketAddress2 != null) {
            socket.setReuseAddress(w40.h.d(iVar));
            socket.bind(inetSocketAddress2);
        }
        int iA = w40.h.a(iVar);
        try {
            socket.setSoTimeout(w40.h.e(iVar));
            socket.connect(inetSocketAddress, iA);
            return socket;
        } catch (java.net.SocketTimeoutException e) {
            throw new a40.C0499g("Connect to " + inetSocketAddress + " timed out", e);
        }
    }

    @Override // d40.k
    public java.net.Socket createSocket(w40.i iVar) {
        return new java.net.Socket();
    }

    @Override // d40.m
    public final boolean isSecure(java.net.Socket socket) throws java.lang.IllegalArgumentException {
        if (socket == null) {
            throw new java.lang.IllegalArgumentException("Socket may not be null.");
        }
        if (socket.isClosed()) {
            throw new java.lang.IllegalArgumentException("Socket is closed.");
        }
        return false;
    }

    @Override // d40.m
    public java.net.Socket createSocket() {
        return new java.net.Socket();
    }

    public e() {
        this.a = null;
    }

    @Override // d40.m
    @java.lang.Deprecated
    public java.net.Socket connectSocket(java.net.Socket socket, java.lang.String str, int i, java.net.InetAddress inetAddress, int i2, w40.i iVar) throws java.io.IOException {
        java.net.InetSocketAddress inetSocketAddress;
        java.net.InetAddress byName;
        if (inetAddress != null || i2 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            inetSocketAddress = new java.net.InetSocketAddress(inetAddress, i2);
        } else {
            inetSocketAddress = null;
        }
        d40.InterfaceC0685a interfaceC0685a = this.a;
        if (interfaceC0685a != null) {
            byName = interfaceC0685a.resolve(str);
        } else {
            byName = java.net.InetAddress.getByName(str);
        }
        return connectSocket(socket, new java.net.InetSocketAddress(byName, i), inetSocketAddress, iVar);
    }
}
