package E60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface a {

    /* renamed from: E60.a$a, reason: collision with other inner class name */
    public interface InterfaceC0018a<T extends E60.a.InterfaceC0018a<T>> {
        boolean D(java.lang.String str, java.lang.String str2);

        java.util.Map<java.lang.String, java.lang.String> G();

        boolean H(java.lang.String str);

        T I(java.lang.String str);

        boolean K(java.lang.String str);

        T N(java.lang.String str);

        java.util.Map<java.lang.String, java.util.List<java.lang.String>> O();

        java.util.Map<java.lang.String, java.lang.String> Q();

        T addHeader(java.lang.String str, java.lang.String str2);

        T c(java.lang.String str, java.lang.String str2);

        T h(E60.a.c cVar);

        T j(java.net.URL url);

        E60.a.c method();

        T o(java.lang.String str, java.lang.String str2);

        java.net.URL s();

        @javax.annotation.Nullable
        java.lang.String t(java.lang.String str);

        @javax.annotation.Nullable
        java.lang.String v(java.lang.String str);

        java.util.List<java.lang.String> x(java.lang.String str);
    }

    public interface b {
        E60.a.b a(java.lang.String str);

        E60.a.b b(java.lang.String str);

        E60.a.b c(java.lang.String str);

        @javax.annotation.Nullable
        java.lang.String contentType();

        E60.a.b d(java.io.InputStream inputStream);

        boolean e();

        @javax.annotation.Nullable
        java.io.InputStream inputStream();

        java.lang.String key();

        java.lang.String value();
    }

    public enum c {
        GET(false),
        POST(true),
        PUT(true),
        DELETE(false),
        PATCH(true),
        HEAD(false),
        OPTIONS(false),
        TRACE(false);

        private final boolean hasBody;

        c(boolean z) {
            this.hasBody = z;
        }

        public final boolean hasBody() {
            return this.hasBody;
        }
    }

    public interface d extends E60.a.InterfaceC0018a<E60.a.d> {
        int A();

        boolean B();

        java.lang.String C();

        @javax.annotation.Nullable
        javax.net.ssl.SSLSocketFactory E();

        @javax.annotation.Nullable
        java.net.Proxy F();

        E60.a.d J(E60.a.b bVar);

        boolean M();

        org.jsoup.parser.g T();

        E60.a.d a(boolean z);

        E60.a.d b(@javax.annotation.Nullable java.lang.String str);

        E60.a.d d(int i);

        java.util.Collection<E60.a.b> e();

        void f(javax.net.ssl.SSLSocketFactory sSLSocketFactory);

        E60.a.d g(@javax.annotation.Nullable java.net.Proxy proxy);

        E60.a.d i(org.jsoup.parser.g gVar);

        E60.a.d k(int i);

        E60.a.d l(boolean z);

        E60.a.d n(java.lang.String str);

        E60.a.d p(java.lang.String str, int i);

        E60.a.d q(boolean z);

        int timeout();

        boolean u();

        @javax.annotation.Nullable
        java.lang.String z();
    }

    public interface e extends E60.a.InterfaceC0018a<E60.a.e> {
        @javax.annotation.Nullable
        java.lang.String L();

        E60.a.e P();

        java.lang.String R();

        byte[] S();

        java.lang.String body();

        @javax.annotation.Nullable
        java.lang.String contentType();

        H60.f m() throws java.io.IOException;

        java.io.BufferedInputStream r();

        E60.a.e w(java.lang.String str);

        int y();
    }

    E60.a A(java.util.Map<java.lang.String, java.lang.String> map);

    E60.a B(java.util.Collection<E60.a.b> collection);

    E60.a C();

    H60.f D() throws java.io.IOException;

    E60.a E(java.lang.String str);

    E60.a F(E60.a.e eVar);

    E60.a G(E60.a.d dVar);

    @javax.annotation.Nullable
    E60.a.b H(java.lang.String str);

    E60.a a(boolean z);

    E60.a b(java.lang.String str);

    E60.a c(java.lang.String str, java.lang.String str2);

    E60.a d(int i);

    E60.a e(java.util.Map<java.lang.String, java.lang.String> map);

    E60.a.e execute() throws java.io.IOException;

    E60.a f(javax.net.ssl.SSLSocketFactory sSLSocketFactory);

    E60.a g(@javax.annotation.Nullable java.net.Proxy proxy);

    H60.f get() throws java.io.IOException;

    E60.a h(E60.a.c cVar);

    E60.a i(org.jsoup.parser.g gVar);

    E60.a j(java.net.URL url);

    E60.a k(int i);

    E60.a l(boolean z);

    E60.a m(java.lang.String str, java.lang.String str2, java.io.InputStream inputStream, java.lang.String str3);

    E60.a n(java.lang.String str);

    E60.a o(java.lang.String str, java.lang.String str2);

    E60.a p(java.lang.String str, int i);

    E60.a q(boolean z);

    E60.a r(java.lang.String str, java.lang.String str2);

    E60.a.d request();

    E60.a s(java.lang.String str);

    E60.a.e t();

    E60.a u(java.net.CookieStore cookieStore);

    java.net.CookieStore v();

    E60.a w(java.lang.String str);

    E60.a x(java.util.Map<java.lang.String, java.lang.String> map);

    E60.a y(java.lang.String str, java.lang.String str2, java.io.InputStream inputStream);

    E60.a z(java.lang.String... strArr);
}
