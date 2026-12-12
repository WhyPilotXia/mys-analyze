package d40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n implements d40.m {
    public final d40.k a;

    public n(d40.k kVar) {
        this.a = kVar;
    }

    public d40.k a() {
        return this.a;
    }

    @Override // d40.m
    public java.net.Socket connectSocket(java.net.Socket socket, java.lang.String str, int i, java.net.InetAddress inetAddress, int i2, w40.i iVar) throws java.io.IOException {
        java.net.InetSocketAddress inetSocketAddress;
        if (inetAddress != null || i2 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            inetSocketAddress = new java.net.InetSocketAddress(inetAddress, i2);
        } else {
            inetSocketAddress = null;
        }
        return this.a.connectSocket(socket, new java.net.InetSocketAddress(java.net.InetAddress.getByName(str), i), inetSocketAddress, iVar);
    }

    @Override // d40.m
    public java.net.Socket createSocket() throws java.io.IOException {
        return this.a.createSocket(new w40.C1777b());
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return obj instanceof d40.n ? this.a.equals(((d40.n) obj).a) : this.a.equals(obj);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // d40.m
    public boolean isSecure(java.net.Socket socket) throws java.lang.IllegalArgumentException {
        return this.a.isSecure(socket);
    }
}
