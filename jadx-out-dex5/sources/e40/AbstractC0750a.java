package e40;

@Q30.b
/* renamed from: e40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0750a implements org.apache.http.conn.ssl.X509HostnameVerifier {
    public static final java.lang.String[] a;

    static {
        java.lang.String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        a = strArr;
        java.util.Arrays.sort(strArr);
    }

    public static java.lang.String[] a(java.security.cert.X509Certificate x509Certificate, java.lang.String str) throws java.security.cert.CertificateParsingException {
        java.util.Collection<java.util.List<?>> subjectAlternativeNames;
        int i = b(str) ? 7 : 2;
        java.util.LinkedList linkedList = new java.util.LinkedList();
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (java.security.cert.CertificateParsingException unused) {
            subjectAlternativeNames = null;
        }
        if (subjectAlternativeNames != null) {
            for (java.util.List<?> list : subjectAlternativeNames) {
                if (((java.lang.Integer) list.get(0)).intValue() == i) {
                    linkedList.add((java.lang.String) list.get(1));
                }
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        java.lang.String[] strArr = new java.lang.String[linkedList.size()];
        linkedList.toArray(strArr);
        return strArr;
    }

    public static boolean acceptableCountryWildcard(java.lang.String str) {
        java.lang.String[] strArrSplit = str.split("\\.");
        return (strArrSplit.length == 3 && strArrSplit[2].length() == 2 && java.util.Arrays.binarySearch(a, strArrSplit[1]) >= 0) ? false : true;
    }

    public static boolean b(java.lang.String str) {
        return str != null && (f40.C0860a.a(str) || f40.C0860a.b(str));
    }

    public static int countDots(java.lang.String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '.') {
                i++;
            }
        }
        return i;
    }

    public static java.lang.String[] getCNs(java.security.cert.X509Certificate x509Certificate) {
        java.util.LinkedList linkedList = new java.util.LinkedList();
        java.util.StringTokenizer stringTokenizer = new java.util.StringTokenizer(x509Certificate.getSubjectX500Principal().toString(), ",+");
        while (stringTokenizer.hasMoreTokens()) {
            java.lang.String strTrim = stringTokenizer.nextToken().trim();
            if (strTrim.length() > 3 && strTrim.substring(0, 3).equalsIgnoreCase("CN=")) {
                linkedList.add(strTrim.substring(3));
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        java.lang.String[] strArr = new java.lang.String[linkedList.size()];
        linkedList.toArray(strArr);
        return strArr;
    }

    public static java.lang.String[] getDNSSubjectAlts(java.security.cert.X509Certificate x509Certificate) {
        return a(x509Certificate, null);
    }

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    public final void verify(java.lang.String str, javax.net.ssl.SSLSocket sSLSocket) throws java.io.IOException {
        if (str == null) {
            throw new java.lang.NullPointerException("host to verify is null");
        }
        javax.net.ssl.SSLSession session = sSLSocket.getSession();
        if (session == null) {
            sSLSocket.getInputStream().available();
            session = sSLSocket.getSession();
            if (session == null) {
                sSLSocket.startHandshake();
                session = sSLSocket.getSession();
            }
        }
        verify(str, (java.security.cert.X509Certificate) session.getPeerCertificates()[0]);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(java.lang.String str, javax.net.ssl.SSLSession sSLSession) {
        try {
            verify(str, (java.security.cert.X509Certificate) sSLSession.getPeerCertificates()[0]);
            return true;
        } catch (javax.net.ssl.SSLException unused) {
            return false;
        }
    }

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    public final void verify(java.lang.String str, java.security.cert.X509Certificate x509Certificate) throws javax.net.ssl.SSLException {
        verify(str, getCNs(x509Certificate), a(x509Certificate, str));
    }

    public final void verify(java.lang.String str, java.lang.String[] strArr, java.lang.String[] strArr2, boolean z) throws javax.net.ssl.SSLException {
        boolean zEndsWith;
        java.lang.String str2;
        java.util.LinkedList linkedList = new java.util.LinkedList();
        if (strArr != null && strArr.length > 0 && (str2 = strArr[0]) != null) {
            linkedList.add(str2);
        }
        if (strArr2 != null) {
            for (java.lang.String str3 : strArr2) {
                if (str3 != null) {
                    linkedList.add(str3);
                }
            }
        }
        if (!linkedList.isEmpty()) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            java.lang.String lowerCase = str.trim().toLowerCase(java.util.Locale.US);
            java.util.Iterator it = linkedList.iterator();
            boolean zEquals = false;
            while (it.hasNext()) {
                java.lang.String lowerCase2 = ((java.lang.String) it.next()).toLowerCase(java.util.Locale.US);
                sb.append(" <");
                sb.append(lowerCase2);
                sb.append('>');
                if (it.hasNext()) {
                    sb.append(" OR");
                }
                java.lang.String[] strArrSplit = lowerCase2.split("\\.");
                if (strArrSplit.length >= 3 && strArrSplit[0].endsWith(R60.h.X1) && acceptableCountryWildcard(lowerCase2) && !b(str)) {
                    java.lang.String str4 = strArrSplit[0];
                    if (str4.length() > 1) {
                        java.lang.String strSubstring = str4.substring(0, str4.length() - 1);
                        zEndsWith = lowerCase.startsWith(strSubstring) && lowerCase.substring(strSubstring.length()).endsWith(lowerCase2.substring(str4.length()));
                    } else {
                        zEndsWith = lowerCase.endsWith(lowerCase2.substring(1));
                    }
                    if (zEndsWith && z) {
                        zEndsWith = countDots(lowerCase) == countDots(lowerCase2);
                    }
                    zEquals = zEndsWith;
                } else {
                    zEquals = lowerCase.equals(lowerCase2);
                }
                if (zEquals) {
                    break;
                }
            }
            if (zEquals) {
                return;
            }
            throw new javax.net.ssl.SSLException("hostname in certificate didn't match: <" + str + "> !=" + ((java.lang.Object) sb));
        }
        throw new javax.net.ssl.SSLException("Certificate for <" + str + "> doesn't contain CN or DNS subjectAlt");
    }
}
