package l40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l extends l40.AbstractC1103b implements P30.r {
    public volatile boolean i;
    public volatile java.net.Socket j = null;

    private static void B(java.lang.StringBuilder sb, java.net.SocketAddress socketAddress) {
        if (!(socketAddress instanceof java.net.InetSocketAddress)) {
            sb.append(socketAddress);
            return;
        }
        java.net.InetSocketAddress inetSocketAddress = (java.net.InetSocketAddress) socketAddress;
        sb.append(inetSocketAddress.getAddress() != null ? inetSocketAddress.getAddress().getHostAddress() : inetSocketAddress.getAddress());
        sb.append(f40.C0860a.d);
        sb.append(inetSocketAddress.getPort());
    }

    @Override // P30.InterfaceC0311k
    public int D0() {
        if (this.j != null) {
            try {
                return this.j.getSoTimeout();
            } catch (java.net.SocketException unused) {
            }
        }
        return -1;
    }

    @Override // P30.InterfaceC0311k
    public void E(int i) throws java.net.SocketException {
        a();
        if (this.j != null) {
            try {
                this.j.setSoTimeout(i);
            } catch (java.net.SocketException unused) {
            }
        }
    }

    public java.net.Socket H0() {
        return this.j;
    }

    @Override // l40.AbstractC1103b
    public void a() {
        if (!this.i) {
            throw new java.lang.IllegalStateException("Connection is not open");
        }
    }

    @Override // P30.InterfaceC0311k, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.i) {
            this.i = false;
            this.i = false;
            java.net.Socket socket = this.j;
            try {
                j();
                try {
                    try {
                        socket.shutdownOutput();
                    } catch (java.io.IOException unused) {
                    }
                    socket.shutdownInput();
                } catch (java.io.IOException | java.lang.UnsupportedOperationException unused2) {
                }
            } finally {
                socket.close();
            }
        }
    }

    @Override // P30.r
    public java.net.InetAddress getLocalAddress() {
        if (this.j != null) {
            return this.j.getLocalAddress();
        }
        return null;
    }

    @Override // P30.r
    public int getLocalPort() {
        if (this.j != null) {
            return this.j.getLocalPort();
        }
        return -1;
    }

    @Override // P30.InterfaceC0311k
    public boolean isOpen() {
        return this.i;
    }

    @Override // P30.r
    public java.net.InetAddress k() {
        if (this.j != null) {
            return this.j.getInetAddress();
        }
        return null;
    }

    @Override // P30.r
    public int p() {
        if (this.j != null) {
            return this.j.getPort();
        }
        return -1;
    }

    public void s() {
        if (this.i) {
            throw new java.lang.IllegalStateException("Connection is already open");
        }
    }

    @Override // P30.InterfaceC0311k
    public void shutdown() throws java.io.IOException {
        this.i = false;
        java.net.Socket socket = this.j;
        if (socket != null) {
            socket.close();
        }
    }

    public java.lang.String toString() {
        if (this.j == null) {
            return super.toString();
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.net.SocketAddress remoteSocketAddress = this.j.getRemoteSocketAddress();
        java.net.SocketAddress localSocketAddress = this.j.getLocalSocketAddress();
        if (remoteSocketAddress != null && localSocketAddress != null) {
            B(sb, localSocketAddress);
            sb.append("<->");
            B(sb, remoteSocketAddress);
        }
        return sb.toString();
    }

    public void w(java.net.Socket socket, w40.i iVar) throws java.io.IOException {
        if (socket == null) {
            throw new java.lang.IllegalArgumentException("Socket may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.j = socket;
        int iF = w40.h.f(iVar);
        o(x(socket, iF, iVar), z(socket, iF, iVar), iVar);
        this.i = true;
    }

    public u40.f x(java.net.Socket socket, int i, w40.i iVar) throws java.io.IOException {
        return new s40.C1564r(socket, i, iVar);
    }

    public u40.g z(java.net.Socket socket, int i, w40.i iVar) throws java.io.IOException {
        return new s40.C1565s(socket, i, iVar);
    }
}
