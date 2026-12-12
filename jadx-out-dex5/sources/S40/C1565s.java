package s40;

@Q30.c
/* renamed from: s40.s, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1565s extends s40.AbstractC1550d {
    public C1565s(java.net.Socket socket, int i, w40.i iVar) throws java.io.IOException {
        if (socket == null) {
            throw new java.lang.IllegalArgumentException("Socket may not be null");
        }
        i = i < 0 ? socket.getSendBufferSize() : i;
        g(socket.getOutputStream(), i < 1024 ? 1024 : i, iVar);
    }
}
