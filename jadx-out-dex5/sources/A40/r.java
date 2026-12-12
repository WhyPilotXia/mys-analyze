package a40;

@Q30.b
@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class r implements d40.m {
    public static final a40.r a = new a40.r();

    public static a40.r a() {
        return a;
    }

    @Override // d40.m
    public java.net.Socket connectSocket(java.net.Socket socket, java.lang.String str, int i, java.net.InetAddress inetAddress, int i2, w40.i iVar) throws java.io.IOException {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Target host may not be null.");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("Parameters may not be null.");
        }
        if (socket == null) {
            socket = createSocket();
        }
        if (inetAddress != null || i2 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            socket.bind(new java.net.InetSocketAddress(inetAddress, i2));
        }
        int iA = w40.h.a(iVar);
        java.net.InetAddress[] allByName = java.net.InetAddress.getAllByName(str);
        java.util.ArrayList<java.net.InetAddress> arrayList = new java.util.ArrayList(allByName.length);
        arrayList.addAll(java.util.Arrays.asList(allByName));
        java.util.Collections.shuffle(arrayList);
        java.io.IOException iOException = null;
        for (java.net.InetAddress inetAddress2 : arrayList) {
            try {
                socket.connect(new java.net.InetSocketAddress(inetAddress2, i), iA);
                break;
            } catch (java.net.SocketTimeoutException unused) {
                throw new a40.C0499g("Connect to " + inetAddress2 + " timed out");
            } catch (java.io.IOException e) {
                iOException = e;
                socket = new java.net.Socket();
            }
        }
        if (iOException == null) {
            return socket;
        }
        throw iOException;
    }

    @Override // d40.m
    public java.net.Socket createSocket() {
        return new java.net.Socket();
    }

    @Override // d40.m
    public final boolean isSecure(java.net.Socket socket) throws java.lang.IllegalArgumentException {
        if (socket == null) {
            throw new java.lang.IllegalArgumentException("Socket may not be null.");
        }
        if (socket.getClass() != java.net.Socket.class) {
            throw new java.lang.IllegalArgumentException("Socket not created by this factory.");
        }
        if (socket.isClosed()) {
            throw new java.lang.IllegalArgumentException("Socket is closed.");
        }
        return false;
    }
}
