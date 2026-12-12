package e40;

/* renamed from: e40.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0753d implements javax.net.ssl.X509TrustManager {
    public final javax.net.ssl.X509TrustManager a;
    public final e40.InterfaceC0755f b;

    public C0753d(javax.net.ssl.X509TrustManager x509TrustManager, e40.InterfaceC0755f interfaceC0755f) {
        this.a = x509TrustManager;
        this.b = interfaceC0755f;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(java.security.cert.X509Certificate[] x509CertificateArr, java.lang.String str) throws java.security.cert.CertificateException {
        this.a.checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(java.security.cert.X509Certificate[] x509CertificateArr, java.lang.String str) throws java.security.cert.CertificateException {
        if (this.b.a(x509CertificateArr, str)) {
            return;
        }
        this.a.checkServerTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
        return this.a.getAcceptedIssuers();
    }
}
