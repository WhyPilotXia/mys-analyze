package org.apache.http.conn.ssl;

@Q30.d
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class SSLSocketFactory implements d40.g, d40.InterfaceC0686b, d40.InterfaceC0687c {
    public static final java.lang.String SSL = "SSL";
    public static final java.lang.String SSLV2 = "SSLv2";
    public static final java.lang.String TLS = "TLS";
    private volatile org.apache.http.conn.ssl.X509HostnameVerifier hostnameVerifier;
    private final d40.InterfaceC0685a nameResolver;
    private final javax.net.ssl.SSLSocketFactory socketfactory;
    public static final org.apache.http.conn.ssl.X509HostnameVerifier ALLOW_ALL_HOSTNAME_VERIFIER = new e40.C0751b();
    public static final org.apache.http.conn.ssl.X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new org.apache.http.conn.ssl.BrowserCompatHostnameVerifier();
    public static final org.apache.http.conn.ssl.X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = new org.apache.http.conn.ssl.StrictHostnameVerifier();

    @java.lang.Deprecated
    public SSLSocketFactory(java.lang.String str, java.security.KeyStore keyStore, java.lang.String str2, java.security.KeyStore keyStore2, java.security.SecureRandom secureRandom, d40.InterfaceC0685a interfaceC0685a) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyManagementException, java.security.KeyStoreException {
        this(a(str, keyStore, str2, keyStore2, secureRandom, null), interfaceC0685a);
    }

    public static javax.net.ssl.SSLContext a(java.lang.String str, java.security.KeyStore keyStore, java.lang.String str2, java.security.KeyStore keyStore2, java.security.SecureRandom secureRandom, e40.InterfaceC0755f interfaceC0755f) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyStoreException, java.security.KeyManagementException {
        if (str == null) {
            str = TLS;
        }
        javax.net.ssl.KeyManagerFactory keyManagerFactory = javax.net.ssl.KeyManagerFactory.getInstance(javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, str2 != null ? str2.toCharArray() : null);
        javax.net.ssl.KeyManager[] keyManagers = keyManagerFactory.getKeyManagers();
        javax.net.ssl.TrustManagerFactory trustManagerFactory = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore2);
        javax.net.ssl.TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers != null && interfaceC0755f != null) {
            for (int i = 0; i < trustManagers.length; i++) {
                javax.net.ssl.TrustManager trustManager = trustManagers[i];
                if (trustManager instanceof javax.net.ssl.X509TrustManager) {
                    trustManagers[i] = new e40.C0753d((javax.net.ssl.X509TrustManager) trustManager, interfaceC0755f);
                }
            }
        }
        javax.net.ssl.SSLContext sSLContext = javax.net.ssl.SSLContext.getInstance(str);
        sSLContext.init(keyManagers, trustManagers, secureRandom);
        return sSLContext;
    }

    public static org.apache.http.conn.ssl.SSLSocketFactory getSocketFactory() throws e40.C0752c, java.security.NoSuchAlgorithmException, java.security.KeyManagementException {
        try {
            javax.net.ssl.SSLContext sSLContext = javax.net.ssl.SSLContext.getInstance(TLS);
            sSLContext.init(null, null, null);
            return new org.apache.http.conn.ssl.SSLSocketFactory(sSLContext, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
        } catch (java.security.KeyManagementException e) {
            throw new e40.C0752c(e.getMessage(), e);
        } catch (java.security.NoSuchAlgorithmException e2) {
            throw new e40.C0752c(e2.getMessage(), e2);
        }
    }

    public static org.apache.http.conn.ssl.SSLSocketFactory getSystemSocketFactory() throws e40.C0752c {
        return new org.apache.http.conn.ssl.SSLSocketFactory((javax.net.ssl.SSLSocketFactory) javax.net.ssl.SSLSocketFactory.getDefault(), BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    @Override // d40.k
    public java.net.Socket connectSocket(java.net.Socket socket, java.net.InetSocketAddress inetSocketAddress, java.net.InetSocketAddress inetSocketAddress2, w40.i iVar) throws java.io.IOException {
        javax.net.ssl.SSLSocket sSLSocket;
        if (inetSocketAddress == null) {
            throw new java.lang.IllegalArgumentException("Remote address may not be null");
        }
        if (iVar == null) {
            throw new java.lang.IllegalArgumentException("HTTP parameters may not be null");
        }
        if (socket == null) {
            socket = this.socketfactory.createSocket();
        }
        if (inetSocketAddress2 != null) {
            socket.setReuseAddress(w40.h.d(iVar));
            socket.bind(inetSocketAddress2);
        }
        int iA = w40.h.a(iVar);
        try {
            socket.setSoTimeout(w40.h.e(iVar));
            socket.connect(inetSocketAddress, iA);
            java.lang.String strA = inetSocketAddress instanceof a40.C0507o ? ((a40.C0507o) inetSocketAddress).a().a() : inetSocketAddress.getHostName();
            if (socket instanceof javax.net.ssl.SSLSocket) {
                sSLSocket = (javax.net.ssl.SSLSocket) socket;
            } else {
                sSLSocket = (javax.net.ssl.SSLSocket) this.socketfactory.createSocket(socket, strA, inetSocketAddress.getPort(), true);
                prepareSocket(sSLSocket);
            }
            sSLSocket.startHandshake();
            if (this.hostnameVerifier != null) {
                try {
                    this.hostnameVerifier.verify(strA, sSLSocket);
                } catch (java.io.IOException e) {
                    try {
                        sSLSocket.close();
                    } catch (java.lang.Exception unused) {
                    }
                    throw e;
                }
            }
            return sSLSocket;
        } catch (java.net.SocketTimeoutException e2) {
            throw new a40.C0499g("Connect to " + inetSocketAddress + " timed out", e2);
        }
    }

    @Override // d40.g
    public java.net.Socket createLayeredSocket(java.net.Socket socket, java.lang.String str, int i, w40.i iVar) throws java.io.IOException {
        javax.net.ssl.SSLSocket sSLSocket = (javax.net.ssl.SSLSocket) this.socketfactory.createSocket(socket, str, i, true);
        prepareSocket(sSLSocket);
        sSLSocket.startHandshake();
        if (this.hostnameVerifier != null) {
            this.hostnameVerifier.verify(str, sSLSocket);
        }
        return sSLSocket;
    }

    @Override // d40.k
    public java.net.Socket createSocket(w40.i iVar) throws java.io.IOException {
        javax.net.ssl.SSLSocket sSLSocket = (javax.net.ssl.SSLSocket) this.socketfactory.createSocket();
        prepareSocket(sSLSocket);
        return sSLSocket;
    }

    public org.apache.http.conn.ssl.X509HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    @Override // d40.k
    public boolean isSecure(java.net.Socket socket) throws java.lang.IllegalArgumentException {
        if (socket == null) {
            throw new java.lang.IllegalArgumentException("Socket may not be null");
        }
        if (!(socket instanceof javax.net.ssl.SSLSocket)) {
            throw new java.lang.IllegalArgumentException("Socket not created by this factory");
        }
        if (socket.isClosed()) {
            throw new java.lang.IllegalArgumentException("Socket is closed");
        }
        return true;
    }

    public void prepareSocket(javax.net.ssl.SSLSocket sSLSocket) throws java.io.IOException {
    }

    @java.lang.Deprecated
    public void setHostnameVerifier(org.apache.http.conn.ssl.X509HostnameVerifier x509HostnameVerifier) {
        if (x509HostnameVerifier == null) {
            throw new java.lang.IllegalArgumentException("Hostname verifier may not be null");
        }
        this.hostnameVerifier = x509HostnameVerifier;
    }

    public SSLSocketFactory(java.lang.String str, java.security.KeyStore keyStore, java.lang.String str2, java.security.KeyStore keyStore2, java.security.SecureRandom secureRandom, org.apache.http.conn.ssl.X509HostnameVerifier x509HostnameVerifier) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyManagementException, java.security.KeyStoreException {
        this(a(str, keyStore, str2, keyStore2, secureRandom, null), x509HostnameVerifier);
    }

    public SSLSocketFactory(java.lang.String str, java.security.KeyStore keyStore, java.lang.String str2, java.security.KeyStore keyStore2, java.security.SecureRandom secureRandom, e40.InterfaceC0755f interfaceC0755f, org.apache.http.conn.ssl.X509HostnameVerifier x509HostnameVerifier) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyManagementException, java.security.KeyStoreException {
        this(a(str, keyStore, str2, keyStore2, secureRandom, interfaceC0755f), x509HostnameVerifier);
    }

    @Override // d40.m
    @java.lang.Deprecated
    public java.net.Socket createSocket() throws java.io.IOException {
        javax.net.ssl.SSLSocket sSLSocket = (javax.net.ssl.SSLSocket) this.socketfactory.createSocket();
        prepareSocket(sSLSocket);
        return sSLSocket;
    }

    public SSLSocketFactory(java.security.KeyStore keyStore, java.lang.String str, java.security.KeyStore keyStore2) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyManagementException, java.security.KeyStoreException {
        this(TLS, keyStore, str, keyStore2, null, null, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    public SSLSocketFactory(java.security.KeyStore keyStore, java.lang.String str) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyManagementException, java.security.KeyStoreException {
        this(TLS, keyStore, str, null, null, null, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    @Override // d40.InterfaceC0687c
    @java.lang.Deprecated
    public java.net.Socket createSocket(java.net.Socket socket, java.lang.String str, int i, boolean z) throws java.io.IOException {
        return createLayeredSocket(socket, str, i, z);
    }

    public SSLSocketFactory(java.security.KeyStore keyStore) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyManagementException, java.security.KeyStoreException {
        this(TLS, null, null, keyStore, null, null, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    @Override // d40.InterfaceC0686b
    public java.net.Socket createLayeredSocket(java.net.Socket socket, java.lang.String str, int i, boolean z) throws java.io.IOException {
        javax.net.ssl.SSLSocket sSLSocket = (javax.net.ssl.SSLSocket) this.socketfactory.createSocket(socket, str, i, z);
        prepareSocket(sSLSocket);
        sSLSocket.startHandshake();
        if (this.hostnameVerifier != null) {
            this.hostnameVerifier.verify(str, sSLSocket);
        }
        return sSLSocket;
    }

    public SSLSocketFactory(e40.InterfaceC0755f interfaceC0755f, org.apache.http.conn.ssl.X509HostnameVerifier x509HostnameVerifier) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyManagementException, java.security.KeyStoreException {
        this(TLS, null, null, null, null, interfaceC0755f, x509HostnameVerifier);
    }

    public SSLSocketFactory(e40.InterfaceC0755f interfaceC0755f) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.KeyManagementException, java.security.KeyStoreException {
        this(TLS, null, null, null, null, interfaceC0755f, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    public SSLSocketFactory(javax.net.ssl.SSLContext sSLContext) {
        this(sSLContext, BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    @java.lang.Deprecated
    public SSLSocketFactory(javax.net.ssl.SSLContext sSLContext, d40.InterfaceC0685a interfaceC0685a) {
        this.socketfactory = sSLContext.getSocketFactory();
        this.hostnameVerifier = BROWSER_COMPATIBLE_HOSTNAME_VERIFIER;
        this.nameResolver = interfaceC0685a;
    }

    public SSLSocketFactory(javax.net.ssl.SSLContext sSLContext, org.apache.http.conn.ssl.X509HostnameVerifier x509HostnameVerifier) {
        if (sSLContext != null) {
            this.socketfactory = sSLContext.getSocketFactory();
            this.hostnameVerifier = x509HostnameVerifier;
            this.nameResolver = null;
            return;
        }
        throw new java.lang.IllegalArgumentException("SSL context may not be null");
    }

    public SSLSocketFactory(javax.net.ssl.SSLSocketFactory sSLSocketFactory, org.apache.http.conn.ssl.X509HostnameVerifier x509HostnameVerifier) {
        if (sSLSocketFactory != null) {
            this.socketfactory = sSLSocketFactory;
            this.hostnameVerifier = x509HostnameVerifier;
            this.nameResolver = null;
            return;
        }
        throw new java.lang.IllegalArgumentException("SSL socket factory may not be null");
    }

    @Override // d40.m
    @java.lang.Deprecated
    public java.net.Socket connectSocket(java.net.Socket socket, java.lang.String str, int i, java.net.InetAddress inetAddress, int i2, w40.i iVar) throws java.io.IOException {
        java.net.InetSocketAddress inetSocketAddress;
        java.net.InetAddress byName;
        if (inetAddress != null || i2 > 0) {
            if (i2 < 0) {
                i2 = 0;
            }
            inetSocketAddress = new java.net.InetSocketAddress(inetAddress, i2);
        } else {
            inetSocketAddress = null;
        }
        d40.InterfaceC0685a interfaceC0685a = this.nameResolver;
        if (interfaceC0685a != null) {
            byName = interfaceC0685a.resolve(str);
        } else {
            byName = java.net.InetAddress.getByName(str);
        }
        return connectSocket(socket, new a40.C0507o(new P30.q(str, i), byName, i), inetSocketAddress, iVar);
    }
}
