package t40;

@Q30.b
/* renamed from: t40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1591a implements x40.InterfaceC1862b<P30.q, P30.InterfaceC0310j> {
    public final javax.net.ssl.SSLSocketFactory a;
    public final w40.i b;

    public C1591a(javax.net.ssl.SSLSocketFactory sSLSocketFactory, w40.i iVar) {
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP params may not be null");
        }
        this.a = sSLSocketFactory;
        this.b = iVar;
    }

    @Override // x40.InterfaceC1862b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public P30.InterfaceC0310j a(P30.q qVar) throws java.io.IOException {
        javax.net.ssl.SSLSocketFactory sSLSocketFactory;
        java.lang.String strC = qVar.c();
        java.net.Socket socket = "http".equalsIgnoreCase(strC) ? new java.net.Socket() : null;
        if ("https".equalsIgnoreCase(strC) && (sSLSocketFactory = this.a) != null) {
            socket = sSLSocketFactory.createSocket();
        }
        if (socket != null) {
            int iA = w40.h.a(this.b);
            socket.setSoTimeout(w40.h.e(this.b));
            socket.connect(new java.net.InetSocketAddress(qVar.a(), qVar.b()), iA);
            return c(socket, this.b);
        }
        throw new java.io.IOException(strC + " scheme is not supported");
    }

    public P30.InterfaceC0310j c(java.net.Socket socket, w40.i iVar) throws java.io.IOException {
        l40.C1105d c1105d = new l40.C1105d();
        c1105d.B(socket, iVar);
        return c1105d;
    }

    public C1591a(w40.i iVar) {
        this(null, iVar);
    }
}
