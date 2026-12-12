package l40;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends l40.AbstractC1102a implements P30.r {
    public volatile boolean i;
    public volatile java.net.Socket j = null;

    public static void R(java.lang.StringBuilder sb, java.net.SocketAddress socketAddress) {
        if (!(socketAddress instanceof java.net.InetSocketAddress)) {
            sb.append(socketAddress);
            return;
        }
        java.net.InetSocketAddress inetSocketAddress = (java.net.InetSocketAddress) socketAddress;
        sb.append(inetSocketAddress.getAddress() != null ? inetSocketAddress.getAddress().getHostAddress() : inetSocketAddress.getAddress());
        sb.append(f40.C0860a.d);
        sb.append(inetSocketAddress.getPort());
    }

    public void B(java.net.Socket socket, w40.i iVar) throws java.io.IOException {
        if (socket == null) {
            throw new java.lang.IllegalArgumentException("Socket may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        this.j = socket;
        int iF = w40.h.f(iVar);
        w(P(socket, iF, iVar), Q(socket, iF, iVar), iVar);
        this.i = true;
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
        d();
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

    public u40.f P(java.net.Socket socket, int i, w40.i iVar) throws java.io.IOException {
        return new s40.C1564r(socket, i, iVar);
    }

    public u40.g Q(java.net.Socket socket, int i, w40.i iVar) throws java.io.IOException {
        return new s40.C1565s(socket, i, iVar);
    }

    @Override // P30.InterfaceC0311k, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        if (this.i) {
            this.i = false;
            java.net.Socket socket = this.j;
            try {
                s();
                try {
                    try {
                        socket.shutdownOutput();
                    } catch (java.io.IOException | java.lang.UnsupportedOperationException unused) {
                    }
                } catch (java.io.IOException unused2) {
                }
                socket.shutdownInput();
            } finally {
                socket.close();
            }
        }
    }

    @Override // l40.AbstractC1102a
    public void d() {
        if (!this.i) {
            throw new java.lang.IllegalStateException("Connection is not open");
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
            R(sb, localSocketAddress);
            sb.append("<->");
            R(sb, remoteSocketAddress);
        }
        return sb.toString();
    }

    public void z() {
        if (this.i) {
            throw new java.lang.IllegalStateException("Connection is already open");
        }
    }
}
