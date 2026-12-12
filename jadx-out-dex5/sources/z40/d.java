package z40;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    public static void a(P30.InterfaceC0313m interfaceC0313m) throws java.io.IOException {
        java.io.InputStream content;
        if (interfaceC0313m == null || !interfaceC0313m.e() || (content = interfaceC0313m.getContent()) == null) {
            return;
        }
        content.close();
    }

    public static void b(P30.InterfaceC0313m interfaceC0313m) {
        try {
            a(interfaceC0313m);
        } catch (java.io.IOException unused) {
        }
    }

    @java.lang.Deprecated
    public static java.lang.String c(P30.InterfaceC0313m interfaceC0313m) throws P30.G {
        P30.E eB;
        if (interfaceC0313m == null) {
            throw new java.lang.IllegalArgumentException("HTTP entity may not be null");
        }
        if (interfaceC0313m.a() != null) {
            P30.InterfaceC0307g[] interfaceC0307gArrA = interfaceC0313m.a().a();
            if (interfaceC0307gArrA.length > 0 && (eB = interfaceC0307gArrA[0].b("charset")) != null) {
                return eB.getValue();
            }
        }
        return null;
    }

    @java.lang.Deprecated
    public static java.lang.String d(P30.InterfaceC0313m interfaceC0313m) throws P30.G {
        if (interfaceC0313m == null) {
            throw new java.lang.IllegalArgumentException("HTTP entity may not be null");
        }
        if (interfaceC0313m.a() != null) {
            P30.InterfaceC0307g[] interfaceC0307gArrA = interfaceC0313m.a().a();
            if (interfaceC0307gArrA.length > 0) {
                return interfaceC0307gArrA[0].getName();
            }
        }
        return null;
    }

    public static byte[] e(P30.InterfaceC0313m interfaceC0313m) throws java.lang.IllegalStateException, java.io.IOException {
        if (interfaceC0313m == null) {
            throw new java.lang.IllegalArgumentException("HTTP entity may not be null");
        }
        java.io.InputStream content = interfaceC0313m.getContent();
        if (content == null) {
            return null;
        }
        try {
            if (interfaceC0313m.b() > 2147483647L) {
                throw new java.lang.IllegalArgumentException("HTTP entity too large to be buffered in memory");
            }
            int iB = (int) interfaceC0313m.b();
            if (iB < 0) {
                iB = 4096;
            }
            z40.C1927a c1927a = new z40.C1927a(iB);
            byte[] bArr = new byte[4096];
            while (true) {
                int i = content.read(bArr);
                if (i == -1) {
                    byte[] bArrQ = c1927a.q();
                    content.close();
                    return bArrQ;
                }
                c1927a.c(bArr, 0, i);
            }
        } catch (java.lang.Throwable th) {
            content.close();
            throw th;
        }
    }

    public static java.lang.String f(P30.InterfaceC0313m interfaceC0313m) throws P30.G, java.io.IOException {
        return h(interfaceC0313m, null);
    }

    public static java.lang.String g(P30.InterfaceC0313m interfaceC0313m, java.lang.String str) throws P30.G, java.io.IOException {
        return h(interfaceC0313m, str != null ? java.nio.charset.Charset.forName(str) : null);
    }

    public static java.lang.String h(P30.InterfaceC0313m interfaceC0313m, java.nio.charset.Charset charset) throws java.lang.IllegalStateException, P30.G, java.io.IOException {
        if (interfaceC0313m == null) {
            throw new java.lang.IllegalArgumentException("HTTP entity may not be null");
        }
        java.io.InputStream content = interfaceC0313m.getContent();
        if (content == null) {
            return null;
        }
        try {
            if (interfaceC0313m.b() > 2147483647L) {
                throw new java.lang.IllegalArgumentException("HTTP entity too large to be buffered in memory");
            }
            int iB = (int) interfaceC0313m.b();
            if (iB < 0) {
                iB = 4096;
            }
            try {
                i40.C1019g c1019gE = i40.C1019g.e(interfaceC0313m);
                java.nio.charset.Charset charsetF = c1019gE != null ? c1019gE.f() : null;
                if (charsetF != null) {
                    charset = charsetF;
                }
                if (charset == null) {
                    charset = y40.C1889e.t;
                }
                java.io.InputStreamReader inputStreamReader = new java.io.InputStreamReader(content, charset);
                z40.C1928b c1928b = new z40.C1928b(iB);
                char[] cArr = new char[1024];
                while (true) {
                    int i = inputStreamReader.read(cArr);
                    if (i == -1) {
                        return c1928b.toString();
                    }
                    c1928b.h(cArr, 0, i);
                }
            } catch (java.nio.charset.UnsupportedCharsetException e) {
                throw new java.io.UnsupportedEncodingException(e.getMessage());
            }
        } finally {
            content.close();
        }
    }
}
