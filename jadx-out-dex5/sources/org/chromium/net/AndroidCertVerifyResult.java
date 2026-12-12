package org.chromium.net;

@Lw.m
@Mw.d("net::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class AndroidCertVerifyResult {
    public final int a;
    public final boolean b;
    public final java.util.List<java.security.cert.X509Certificate> c;

    public AndroidCertVerifyResult(int status, boolean isIssuedByKnownRoot, java.util.List<java.security.cert.X509Certificate> certificateChain) {
        this.a = status;
        this.b = isIssuedByKnownRoot;
        this.c = new java.util.ArrayList(certificateChain);
    }

    @internal.org.jni_zero.CalledByNative
    public byte[][] getCertificateChainEncoded() {
        byte[][] bArr = new byte[this.c.size()][];
        for (int i = 0; i < this.c.size(); i++) {
            try {
                bArr[i] = this.c.get(i).getEncoded();
            } catch (java.security.cert.CertificateEncodingException unused) {
                return new byte[0][];
            }
        }
        return bArr;
    }

    @internal.org.jni_zero.CalledByNative
    public int getStatus() {
        return this.a;
    }

    @internal.org.jni_zero.CalledByNative
    public boolean isIssuedByKnownRoot() {
        return this.b;
    }

    public AndroidCertVerifyResult(int status) {
        this.a = status;
        this.b = false;
        this.c = java.util.Collections.emptyList();
    }
}
