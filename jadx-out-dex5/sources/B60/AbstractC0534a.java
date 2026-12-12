package b60;

/* renamed from: b60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0534a extends javax.net.ssl.SSLSocketFactory {
    public final javax.net.ssl.SSLSocketFactory a;

    public AbstractC0534a(javax.net.ssl.SSLSocketFactory sSLSocketFactory) {
        this.a = sSLSocketFactory;
    }

    public abstract void a(javax.net.ssl.SSLSocket sSLSocket) throws java.io.IOException;

    @Override // javax.net.SocketFactory
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public javax.net.ssl.SSLSocket createSocket() throws java.io.IOException {
        return h(this.a.createSocket());
    }

    @Override // javax.net.SocketFactory
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public javax.net.ssl.SSLSocket createSocket(java.lang.String str, int i) throws java.io.IOException {
        return h(this.a.createSocket(str, i));
    }

    @Override // javax.net.SocketFactory
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public javax.net.ssl.SSLSocket createSocket(java.lang.String str, int i, java.net.InetAddress inetAddress, int i2) throws java.io.IOException {
        return h(this.a.createSocket(str, i, inetAddress, i2));
    }

    @Override // javax.net.SocketFactory
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public javax.net.ssl.SSLSocket createSocket(java.net.InetAddress inetAddress, int i) throws java.io.IOException {
        return h(this.a.createSocket(inetAddress, i));
    }

    @Override // javax.net.SocketFactory
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public javax.net.ssl.SSLSocket createSocket(java.net.InetAddress inetAddress, int i, java.net.InetAddress inetAddress2, int i2) throws java.io.IOException {
        return h(this.a.createSocket(inetAddress, i, inetAddress2, i2));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public javax.net.ssl.SSLSocket createSocket(java.net.Socket socket, java.lang.String str, int i, boolean z) throws java.io.IOException {
        return h(this.a.createSocket(socket, str, i, z));
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public java.lang.String[] getDefaultCipherSuites() {
        return this.a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public java.lang.String[] getSupportedCipherSuites() {
        return this.a.getSupportedCipherSuites();
    }

    public final javax.net.ssl.SSLSocket h(java.net.Socket socket) throws java.io.IOException {
        javax.net.ssl.SSLSocket sSLSocket = (javax.net.ssl.SSLSocket) socket;
        a(sSLSocket);
        return sSLSocket;
    }
}
