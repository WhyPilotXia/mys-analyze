package d40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface k {
    java.net.Socket connectSocket(java.net.Socket socket, java.net.InetSocketAddress inetSocketAddress, java.net.InetSocketAddress inetSocketAddress2, w40.i iVar) throws java.io.IOException;

    java.net.Socket createSocket(w40.i iVar) throws java.io.IOException;

    boolean isSecure(java.net.Socket socket) throws java.lang.IllegalArgumentException;
}
