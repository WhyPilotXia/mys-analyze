package org.apache.http.conn.ssl;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class BrowserCompatHostnameVerifier extends e40.AbstractC0750a {
    public final java.lang.String toString() {
        return "BROWSER_COMPATIBLE";
    }

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    public final void verify(java.lang.String str, java.lang.String[] strArr, java.lang.String[] strArr2) throws javax.net.ssl.SSLException {
        verify(str, strArr, strArr2, false);
    }
}
