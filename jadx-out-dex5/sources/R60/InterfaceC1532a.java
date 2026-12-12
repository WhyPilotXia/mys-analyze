package r60;

/* renamed from: r60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface InterfaceC1532a {
    public static final int a = 200;
    public static final int b = 203;
    public static final int c = 301;
    public static final int d = 302;
    public static final int e = 303;
    public static final int f = 307;
    public static final int g = 308;
    public static final int h = 404;
    public static final int i = 401;
    public static final int j = 403;

    java.lang.String a();

    int b();

    java.io.OutputStream c() throws java.io.IOException;

    void connect() throws java.io.IOException;

    java.lang.String d();

    java.util.Map<java.lang.String, java.util.List<java.lang.String>> e();

    java.util.List<java.lang.String> f(@A50.a java.lang.String str);

    java.net.URL g();

    java.io.InputStream getInputStream() throws java.io.IOException;

    int getResponseCode() throws java.io.IOException;

    void h(int i2);

    void i(boolean z);

    java.lang.String j(@A50.a java.lang.String str);

    boolean k();

    void l(boolean z);

    void m(java.lang.String str) throws java.net.ProtocolException;

    void n(boolean z);

    void o(int i2);

    void p(javax.net.ssl.HostnameVerifier hostnameVerifier) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException;

    void q(javax.net.ssl.KeyManager[] keyManagerArr, javax.net.ssl.TrustManager[] trustManagerArr, java.security.SecureRandom secureRandom) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException;

    void r(int i2);

    void s(int i2);

    void setRequestProperty(java.lang.String str, java.lang.String str2);

    java.lang.String t() throws java.io.IOException;
}
