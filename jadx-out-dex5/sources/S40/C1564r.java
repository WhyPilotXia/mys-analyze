package s40;

@Q30.c
/* renamed from: s40.r, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1564r extends s40.AbstractC1549c implements u40.InterfaceC1617b {
    public final java.net.Socket p;
    public boolean q;

    public C1564r(java.net.Socket socket, int i, w40.i iVar) throws java.io.IOException {
        if (socket == null) {
            throw new java.lang.IllegalArgumentException("Socket may not be null");
        }
        this.p = socket;
        this.q = false;
        i = i < 0 ? socket.getReceiveBufferSize() : i;
        j(socket.getInputStream(), i < 1024 ? 1024 : i, iVar);
    }

    @Override // u40.f
    public boolean b(int i) throws java.io.IOException {
        boolean zI = i();
        if (zI) {
            return zI;
        }
        int soTimeout = this.p.getSoTimeout();
        try {
            try {
                this.p.setSoTimeout(i);
                g();
                return i();
            } catch (java.net.SocketTimeoutException e) {
                throw e;
            }
        } finally {
            this.p.setSoTimeout(soTimeout);
        }
    }

    @Override // u40.InterfaceC1617b
    public boolean d() {
        return this.q;
    }

    @Override // s40.AbstractC1549c
    public int g() throws java.io.IOException {
        int iG = super.g();
        this.q = iG == -1;
        return iG;
    }
}
