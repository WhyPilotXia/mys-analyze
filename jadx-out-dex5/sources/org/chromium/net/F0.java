package org.chromium.net;

@Mw.d("net")
@Lw.n
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class F0 {
    public static final java.lang.String a = "X509Util";
    public static java.security.cert.CertificateFactory b = null;
    public static final java.lang.String c = "1.3.6.1.5.5.7.3.1";
    public static final java.lang.String d = "2.5.29.37.0";
    public static final java.lang.String e = "2.16.840.1.113730.4.1";
    public static final java.lang.String f = "1.3.6.1.4.1.311.10.3.3";
    public static android.net.http.X509TrustManagerExtensions g;
    public static org.chromium.net.F0.b h;
    public static android.net.http.X509TrustManagerExtensions i;
    public static java.security.KeyStore j;
    public static java.security.KeyStore k;
    public static java.io.File l;
    public static java.util.Set<android.util.Pair<javax.security.auth.x500.X500Principal, java.security.PublicKey>> m;
    public static boolean n;
    public static java.security.cert.X509Certificate o;
    public static final java.lang.Object p = new java.lang.Object();
    public static final char[] q = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final /* synthetic */ boolean r = false;

    public interface a {
        void a();

        void b();
    }

    public static final class b extends android.content.BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(android.content.Context context, android.content.Intent intent) {
            if (!"android.security.action.TRUST_STORE_CHANGED".equals(intent.getAction())) {
                if ("android.security.action.KEYCHAIN_CHANGED".equals(intent.getAction())) {
                    org.chromium.net.H0.c().a();
                    return;
                } else {
                    if (!"android.security.action.KEY_ACCESS_CHANGED".equals(intent.getAction()) || intent.getBooleanExtra("android.security.extra.KEY_ACCESSIBLE", false)) {
                        return;
                    }
                    org.chromium.net.H0.c().a();
                    return;
                }
            }
            try {
                org.chromium.net.F0.m();
            } catch (java.security.KeyStoreException e) {
                f50.C0909l0.o(org.chromium.net.F0.a, "Unable to reload the default TrustManager", e);
            } catch (java.security.NoSuchAlgorithmException e2) {
                f50.C0909l0.o(org.chromium.net.F0.a, "Unable to reload the default TrustManager", e2);
            } catch (java.security.cert.CertificateException e3) {
                f50.C0909l0.o(org.chromium.net.F0.a, "Unable to reload the default TrustManager", e3);
            }
        }

        public b() {
        }
    }

    public static void b(byte[] rootCertBytes) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException {
        java.security.cert.X509Certificate x509CertificateE = e(rootCertBytes);
        synchronized (p) {
            i();
            java.security.KeyStore keyStore = j;
            keyStore.setCertificateEntry("root_cert_" + java.lang.Integer.toString(keyStore.size()), x509CertificateE);
            n();
        }
    }

    public static java.util.List<java.security.cert.X509Certificate> c(android.net.http.X509TrustManagerExtensions tm, java.security.cert.X509Certificate[] chain, java.lang.String authType, java.lang.String host, byte[] ocspResponse, byte[] sctList) throws java.security.cert.CertificateException {
        try {
            return (android.os.Build.VERSION.SDK_INT < 36 || (ocspResponse == null && sctList == null)) ? tm.checkServerTrusted(chain, authType, host) : tm.checkServerTrusted(chain, ocspResponse, sctList, authType, host);
        } catch (java.lang.RuntimeException e2) {
            f50.C0909l0.o(a, "checkServerTrusted() unexpectedly threw: %s", e2);
            throw new java.security.cert.CertificateException(e2);
        }
    }

    public static void d() throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException {
        synchronized (p) {
            i();
            try {
                j.load(null);
                n();
            } catch (java.io.IOException unused) {
            }
        }
    }

    public static java.security.cert.X509Certificate e(byte[] derBytes) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException {
        g();
        return (java.security.cert.X509Certificate) b.generateCertificate(new java.io.ByteArrayInputStream(derBytes));
    }

    public static android.net.http.X509TrustManagerExtensions f(java.security.KeyStore keyStore) throws java.security.NoSuchAlgorithmException, java.security.KeyStoreException {
        javax.net.ssl.TrustManagerFactory trustManagerFactory = javax.net.ssl.TrustManagerFactory.getInstance(javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        try {
            for (javax.net.ssl.TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof javax.net.ssl.X509TrustManager) {
                    try {
                        return new android.net.http.X509TrustManagerExtensions((javax.net.ssl.X509TrustManager) trustManager);
                    } catch (java.lang.IllegalArgumentException e2) {
                        f50.C0909l0.b(a, "Error creating trust manager (" + trustManager.getClass().getName() + "): " + java.lang.String.valueOf(e2));
                    }
                }
            }
            f50.C0909l0.b(a, "Could not find suitable trust manager");
            return null;
        } catch (java.lang.RuntimeException e3) {
            f50.C0909l0.o(a, "TrustManagerFactory.getTrustManagers() unexpectedly threw: %s", e3);
            throw new java.security.KeyStoreException(e3);
        }
    }

    public static void g() throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException {
        synchronized (p) {
            h();
        }
    }

    public static void h() throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.KeyStoreException, java.security.cert.CertificateException {
        if (b == null) {
            b = java.security.cert.CertificateFactory.getInstance("X.509");
        }
        if (g == null) {
            g = f(null);
        }
        if (!n) {
            try {
                java.security.KeyStore keyStore = java.security.KeyStore.getInstance("AndroidCAStore");
                k = keyStore;
                try {
                    keyStore.load(null);
                } catch (java.io.IOException unused) {
                }
                l = new java.io.File(java.lang.System.getenv("ANDROID_ROOT") + "/etc/security/cacerts");
            } catch (java.security.KeyStoreException unused2) {
            }
            n = true;
        }
        if (m == null) {
            m = new java.util.HashSet();
        }
        if (h == null) {
            h = new org.chromium.net.F0.b();
            android.content.IntentFilter intentFilter = new android.content.IntentFilter();
            intentFilter.addAction("android.security.action.KEYCHAIN_CHANGED");
            intentFilter.addAction("android.security.action.KEY_ACCESS_CHANGED");
            intentFilter.addAction("android.security.action.TRUST_STORE_CHANGED");
            f50.C0869I.s(f50.C0869I.f(), h, intentFilter);
        }
    }

    public static void i() throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.KeyStoreException, java.security.cert.CertificateException {
        if (j == null) {
            java.security.KeyStore keyStore = java.security.KeyStore.getInstance(java.security.KeyStore.getDefaultType());
            j = keyStore;
            try {
                keyStore.load(null);
            } catch (java.io.IOException unused) {
            }
        }
        if (i == null) {
            i = f(j);
        }
    }

    public static byte[][] j() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        synchronized (p) {
            try {
                g();
                java.security.KeyStore keyStore = k;
                if (keyStore == null) {
                    return new byte[0][];
                }
                try {
                    java.util.Enumeration<java.lang.String> enumerationAliases = keyStore.aliases();
                    while (enumerationAliases.hasMoreElements()) {
                        java.lang.String strNextElement = enumerationAliases.nextElement();
                        if (strNextElement.startsWith("user:")) {
                            try {
                                java.security.cert.Certificate certificate = k.getCertificate(strNextElement);
                                if (certificate instanceof java.security.cert.X509Certificate) {
                                    arrayList.add(((java.security.cert.X509Certificate) certificate).getEncoded());
                                } else {
                                    f50.C0909l0.L(a, "alias: " + strNextElement + " is not a X509 Cert, skipping");
                                }
                            } catch (java.security.KeyStoreException e2) {
                                f50.C0909l0.n(a, "Error reading cert with alias %s, error: %s", strNextElement, e2);
                            } catch (java.security.cert.CertificateEncodingException e3) {
                                f50.C0909l0.n(a, "Error encoding cert with alias %s, error: %s", strNextElement, e3);
                            }
                        }
                    }
                    java.security.cert.X509Certificate x509Certificate = o;
                    if (x509Certificate != null) {
                        try {
                            arrayList.add(x509Certificate.getEncoded());
                        } catch (java.security.cert.CertificateEncodingException e4) {
                            f50.C0909l0.o(a, "Error encoding test root cert, error %s", e4);
                        }
                    }
                    return (byte[][]) arrayList.toArray(new byte[0][]);
                } catch (java.security.KeyStoreException e5) {
                    f50.C0909l0.o(a, "Error reading cert aliases: %s", e5);
                    return new byte[0][];
                }
            } catch (java.security.KeyStoreException | java.security.NoSuchAlgorithmException | java.security.cert.CertificateException unused) {
                return new byte[0][];
            }
        }
    }

    public static java.lang.String k(javax.security.auth.x500.X500Principal principal) throws java.security.NoSuchAlgorithmException {
        byte[] bArrDigest = java.security.MessageDigest.getInstance("MD5").digest(principal.getEncoded());
        char[] cArr = new char[8];
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i2 * 2;
            char[] cArr2 = q;
            byte b2 = bArrDigest[3 - i2];
            cArr[i3] = cArr2[(b2 >> 4) & 15];
            cArr[i3 + 1] = cArr2[b2 & 15];
        }
        return new java.lang.String(cArr);
    }

    public static boolean l(java.security.cert.X509Certificate root) throws java.security.NoSuchAlgorithmException, java.security.KeyStoreException {
        if (k == null) {
            return false;
        }
        android.util.Pair<javax.security.auth.x500.X500Principal, java.security.PublicKey> pair = new android.util.Pair<>(root.getSubjectX500Principal(), root.getPublicKey());
        if (m.contains(pair)) {
            return true;
        }
        java.lang.String strK = k(root.getSubjectX500Principal());
        int i2 = 0;
        while (true) {
            java.lang.String str = strK + "." + i2;
            if (!new java.io.File(l, str).exists()) {
                return false;
            }
            java.security.cert.Certificate certificate = k.getCertificate("system:" + str);
            if (certificate != null) {
                if (certificate instanceof java.security.cert.X509Certificate) {
                    java.security.cert.X509Certificate x509Certificate = (java.security.cert.X509Certificate) certificate;
                    if (root.getSubjectX500Principal().equals(x509Certificate.getSubjectX500Principal()) && root.getPublicKey().equals(x509Certificate.getPublicKey())) {
                        m.add(pair);
                        return true;
                    }
                } else {
                    f50.C0909l0.b(a, "Anchor " + str + " not an X509Certificate: " + certificate.getClass().getName());
                }
            }
            i2++;
        }
    }

    public static void m() throws java.security.NoSuchAlgorithmException, java.security.KeyStoreException, java.security.cert.CertificateException {
        synchronized (p) {
            g = null;
            m = null;
            h();
        }
        org.chromium.net.H0.c().b();
    }

    public static void n() throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.KeyStoreException, java.security.cert.CertificateException {
        i();
        i = f(j);
    }

    public static void o(byte[] rootCertBytes) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException {
        java.security.cert.X509Certificate x509CertificateE = e(rootCertBytes);
        synchronized (p) {
            o = x509CertificateE;
        }
    }

    public static boolean p(java.security.cert.X509Certificate certificate) throws java.security.cert.CertificateException {
        java.util.List<java.lang.String> extendedKeyUsage;
        try {
            extendedKeyUsage = certificate.getExtendedKeyUsage();
        } catch (java.lang.NullPointerException unused) {
        }
        if (extendedKeyUsage == null) {
            return true;
        }
        for (java.lang.String str : extendedKeyUsage) {
            if (str.equals(c) || str.equals(d) || str.equals(e) || str.equals(f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b9 A[Catch: all -> 0x0077, TryCatch #5 {, blocks: (B:25:0x006c, B:27:0x0070, B:28:0x0075, B:33:0x007f, B:49:0x00d7, B:51:0x00dd, B:53:0x00ee, B:54:0x00f3, B:36:0x0085, B:40:0x0093, B:46:0x00b9, B:47:0x00d5, B:43:0x0099), top: B:76:0x006c, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd A[Catch: all -> 0x0077, TryCatch #5 {, blocks: (B:25:0x006c, B:27:0x0070, B:28:0x0075, B:33:0x007f, B:49:0x00d7, B:51:0x00dd, B:53:0x00ee, B:54:0x00f3, B:36:0x0085, B:40:0x0093, B:46:0x00b9, B:47:0x00d5, B:43:0x0099), top: B:76:0x006c, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static org.chromium.net.AndroidCertVerifyResult q(byte[][] certChain, java.lang.String authType, java.lang.String host, byte[] ocspResponse, byte[] sctList) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateNotYetValidException, java.security.KeyStoreException, java.security.cert.CertificateExpiredException {
        java.util.List<java.security.cert.X509Certificate> listC;
        if (certChain == null || certChain.length == 0 || certChain[0] == null) {
            throw new java.lang.IllegalArgumentException("Expected non-null and non-empty certificate chain passed as |certChain|. |certChain|=" + java.util.Arrays.deepToString(certChain));
        }
        try {
            g();
            java.util.ArrayList arrayList = new java.util.ArrayList();
            try {
                arrayList.add(e(certChain[0]));
                for (int i2 = 1; i2 < certChain.length; i2++) {
                    try {
                        arrayList.add(e(certChain[i2]));
                    } catch (java.security.cert.CertificateException unused) {
                        f50.C0909l0.L(a, "intermediate " + i2 + " failed parsing");
                    }
                }
                java.security.cert.X509Certificate[] x509CertificateArr = (java.security.cert.X509Certificate[]) arrayList.toArray(new java.security.cert.X509Certificate[arrayList.size()]);
                try {
                    x509CertificateArr[0].checkValidity();
                    if (!p(x509CertificateArr[0])) {
                        return new org.chromium.net.AndroidCertVerifyResult(-6);
                    }
                    synchronized (p) {
                        android.net.http.X509TrustManagerExtensions x509TrustManagerExtensions = g;
                        if (x509TrustManagerExtensions == null) {
                            return new org.chromium.net.AndroidCertVerifyResult(-1);
                        }
                        try {
                            listC = c(x509TrustManagerExtensions, x509CertificateArr, authType, host, ocspResponse, sctList);
                        } catch (java.security.cert.CertificateException e2) {
                            java.lang.String message = e2.getMessage();
                            android.net.http.X509TrustManagerExtensions x509TrustManagerExtensions2 = i;
                            if (x509TrustManagerExtensions2 != null) {
                                try {
                                    listC = c(x509TrustManagerExtensions2, x509CertificateArr, authType, host, ocspResponse, sctList);
                                } catch (java.security.cert.CertificateException e3) {
                                    message = "[default trust manager] " + message + "; [test trust manager] " + e3.getMessage();
                                    listC = null;
                                    if (listC == null) {
                                        f50.C0909l0.t(a, "Failed to validate the certificate chain, error: " + message);
                                        return new org.chromium.net.AndroidCertVerifyResult(-2);
                                    }
                                    return new org.chromium.net.AndroidCertVerifyResult(0, listC.size() <= 0 ? l(listC.get(listC.size() - 1)) : false, listC);
                                }
                                if (listC == null) {
                                }
                            } else {
                                listC = null;
                                if (listC == null) {
                                }
                            }
                        }
                        return new org.chromium.net.AndroidCertVerifyResult(0, listC.size() <= 0 ? l(listC.get(listC.size() - 1)) : false, listC);
                    }
                } catch (java.security.cert.CertificateExpiredException unused2) {
                    return new org.chromium.net.AndroidCertVerifyResult(-3);
                } catch (java.security.cert.CertificateNotYetValidException unused3) {
                    return new org.chromium.net.AndroidCertVerifyResult(-4);
                } catch (java.security.cert.CertificateException unused4) {
                    return new org.chromium.net.AndroidCertVerifyResult(-1);
                }
            } catch (java.security.cert.CertificateException unused5) {
                return new org.chromium.net.AndroidCertVerifyResult(-5);
            }
        } catch (java.security.cert.CertificateException unused6) {
            return new org.chromium.net.AndroidCertVerifyResult(-1);
        }
    }
}
