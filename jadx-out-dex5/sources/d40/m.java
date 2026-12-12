package d40;

@java.lang.Deprecated
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface m {
    java.net.Socket connectSocket(java.net.Socket socket, java.lang.String str, int i, java.net.InetAddress inetAddress, int i2, w40.i iVar) throws java.io.IOException;

    java.net.Socket createSocket() throws java.io.IOException;

    boolean isSecure(java.net.Socket socket) throws java.lang.IllegalArgumentException;
}
