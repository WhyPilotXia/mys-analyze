package Y30;

@Q30.b
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h {
    @java.lang.Deprecated
    public static java.net.URI a(java.lang.String str, java.lang.String str2, int i, java.lang.String str3, java.lang.String str4, java.lang.String str5) throws java.net.URISyntaxException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (str2 != null) {
            if (str != null) {
                sb.append(str);
                sb.append("://");
            }
            sb.append(str2);
            if (i > 0) {
                sb.append(f40.C0860a.d);
                sb.append(i);
            }
        }
        if (str3 == null || !str3.startsWith(K50.c.r)) {
            sb.append('/');
        }
        if (str3 != null) {
            sb.append(str3);
        }
        if (str4 != null) {
            sb.append('?');
            sb.append(str4);
        }
        if (str5 != null) {
            sb.append('#');
            sb.append(str5);
        }
        return new java.net.URI(sb.toString());
    }

    public static P30.q b(java.net.URI uri) throws java.lang.NumberFormatException {
        int iIndexOf;
        if (uri == null || !uri.isAbsolute()) {
            return null;
        }
        int port = uri.getPort();
        java.lang.String host = uri.getHost();
        if (host == null && (host = uri.getAuthority()) != null) {
            int iIndexOf2 = host.indexOf(64);
            if (iIndexOf2 >= 0) {
                int i = iIndexOf2 + 1;
                host = host.length() > i ? host.substring(i) : null;
            }
            if (host != null && (iIndexOf = host.indexOf(58)) >= 0) {
                int i2 = iIndexOf + 1;
                int i3 = 0;
                for (int i4 = i2; i4 < host.length() && java.lang.Character.isDigit(host.charAt(i4)); i4++) {
                    i3++;
                }
                if (i3 > 0) {
                    try {
                        port = java.lang.Integer.parseInt(host.substring(i2, i3 + i2));
                    } catch (java.lang.NumberFormatException unused) {
                    }
                }
                host = host.substring(0, iIndexOf);
            }
        }
        java.lang.String scheme = uri.getScheme();
        if (host != null) {
            return new P30.q(host, port, scheme);
        }
        return null;
    }

    public static java.net.URI c(java.net.URI uri) {
        if (uri.isOpaque()) {
            return uri;
        }
        java.lang.String path = uri.getPath() == null ? "" : uri.getPath();
        java.lang.String[] strArrSplit = path.split(K50.c.r);
        java.util.Stack stack = new java.util.Stack();
        for (java.lang.String str : strArrSplit) {
            if (str.length() != 0 && !".".equals(str)) {
                if (!Y50.c.d.equals(str)) {
                    stack.push(str);
                } else if (!stack.isEmpty()) {
                    stack.pop();
                }
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator it = stack.iterator();
        while (it.hasNext()) {
            java.lang.String str2 = (java.lang.String) it.next();
            sb.append('/');
            sb.append(str2);
        }
        if (path.lastIndexOf(47) == path.length() - 1) {
            sb.append('/');
        }
        try {
            java.net.URI uri2 = new java.net.URI(uri.getScheme().toLowerCase(), uri.getAuthority().toLowerCase(), sb.toString(), null, null);
            if (uri.getQuery() == null && uri.getFragment() == null) {
                return uri2;
            }
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(uri2.toASCIIString());
            if (uri.getQuery() != null) {
                sb2.append('?');
                sb2.append(uri.getRawQuery());
            }
            if (uri.getFragment() != null) {
                sb2.append('#');
                sb2.append(uri.getRawFragment());
            }
            return java.net.URI.create(sb2.toString());
        } catch (java.net.URISyntaxException e) {
            throw new java.lang.IllegalArgumentException(e);
        }
    }

    public static java.net.URI d(java.net.URI uri, java.lang.String str) {
        return e(uri, java.net.URI.create(str));
    }

    public static java.net.URI e(java.net.URI uri, java.net.URI uri2) {
        if (uri == null) {
            throw new java.lang.IllegalArgumentException("Base URI may nor be null");
        }
        if (uri2 == null) {
            throw new java.lang.IllegalArgumentException("Reference URI may nor be null");
        }
        java.lang.String string = uri2.toString();
        if (string.startsWith("?")) {
            return f(uri, uri2);
        }
        boolean z = string.length() == 0;
        if (z) {
            uri2 = java.net.URI.create("#");
        }
        java.net.URI uriResolve = uri.resolve(uri2);
        if (z) {
            java.lang.String string2 = uriResolve.toString();
            uriResolve = java.net.URI.create(string2.substring(0, string2.indexOf(35)));
        }
        return c(uriResolve);
    }

    public static java.net.URI f(java.net.URI uri, java.net.URI uri2) {
        java.lang.String string = uri.toString();
        if (string.indexOf(63) > -1) {
            string = string.substring(0, string.indexOf(63));
        }
        return java.net.URI.create(string + uri2.toString());
    }

    public static java.net.URI g(java.net.URI uri) throws java.net.URISyntaxException {
        if (uri == null) {
            throw new java.lang.IllegalArgumentException("URI may not be null");
        }
        if (uri.getFragment() == null && uri.getUserInfo() == null && uri.getPath() != null && uri.getPath().length() != 0) {
            return uri;
        }
        Y30.g gVar = new Y30.g(uri);
        gVar.s(null).z(null);
        if (gVar.k() == null || gVar.k().length() == 0) {
            gVar.v(K50.c.r);
        }
        return gVar.b();
    }

    public static java.net.URI h(java.net.URI uri, P30.q qVar) throws java.net.URISyntaxException {
        return i(uri, qVar, false);
    }

    public static java.net.URI i(java.net.URI uri, P30.q qVar, boolean z) throws java.net.URISyntaxException {
        if (uri == null) {
            throw new java.lang.IllegalArgumentException("URI may not be null");
        }
        Y30.g gVar = new Y30.g(uri);
        if (qVar != null) {
            gVar.y(qVar.c());
            gVar.t(qVar.a());
            gVar.w(qVar.b());
        } else {
            gVar.y(null);
            gVar.t(null);
            gVar.w(-1);
        }
        if (z) {
            gVar.s(null);
        }
        if (gVar.k() == null || gVar.k().length() == 0) {
            gVar.v(K50.c.r);
        }
        return gVar.b();
    }
}
