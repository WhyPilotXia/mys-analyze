package l40;

@Q30.c
/* renamed from: l40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1105d extends l40.k {
    @Override // l40.k
    public void B(java.net.Socket socket, w40.i iVar) throws java.io.IOException {
        if (socket == null) {
            throw new java.lang.IllegalArgumentException("Socket may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        z();
        socket.setTcpNoDelay(w40.h.g(iVar));
        socket.setSoTimeout(w40.h.e(iVar));
        socket.setKeepAlive(w40.h.c(iVar));
        int iB = w40.h.b(iVar);
        if (iB >= 0) {
            socket.setSoLinger(iB > 0, iB);
        }
        super.B(socket, iVar);
    }
}
