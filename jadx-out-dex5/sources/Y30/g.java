package Y30;

@Q30.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g {
    public java.lang.String a;
    public java.lang.String b;
    public java.lang.String c;
    public java.lang.String d;
    public java.lang.String e;
    public java.lang.String f;
    public int g;
    public java.lang.String h;
    public java.lang.String i;
    public java.lang.String j;
    public java.util.List<P30.E> k;
    public java.lang.String l;
    public java.lang.String m;

    public g() {
        this.g = -1;
    }

    public static java.lang.String p(java.lang.String str) {
        if (str == null) {
            return null;
        }
        int i = 0;
        while (i < str.length() && str.charAt(i) == '/') {
            i++;
        }
        return i > 1 ? str.substring(i - 1) : str;
    }

    public Y30.g A(java.lang.String str, java.lang.String str2) {
        return z(str + f40.C0860a.d + str2);
    }

    public Y30.g a(java.lang.String str, java.lang.String str2) {
        if (this.k == null) {
            this.k = new java.util.ArrayList();
        }
        this.k.add(new v40.C1665n(str, str2));
        this.j = null;
        this.b = null;
        return this;
    }

    public java.net.URI b() throws java.net.URISyntaxException {
        return new java.net.URI(c());
    }

    public final java.lang.String c() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append(f40.C0860a.d);
        }
        java.lang.String str2 = this.b;
        if (str2 != null) {
            sb.append(str2);
        } else {
            if (this.c != null) {
                sb.append("//");
                sb.append(this.c);
            } else if (this.f != null) {
                sb.append("//");
                java.lang.String str3 = this.e;
                if (str3 != null) {
                    sb.append(str3);
                    sb.append("@");
                } else {
                    java.lang.String str4 = this.d;
                    if (str4 != null) {
                        sb.append(h(str4));
                        sb.append("@");
                    }
                }
                if (f40.C0860a.b(this.f)) {
                    sb.append("[");
                    sb.append(this.f);
                    sb.append("]");
                } else {
                    sb.append(this.f);
                }
                if (this.g >= 0) {
                    sb.append(":");
                    sb.append(this.g);
                }
            }
            java.lang.String str5 = this.i;
            if (str5 != null) {
                sb.append(p(str5));
            } else {
                java.lang.String str6 = this.h;
                if (str6 != null) {
                    sb.append(f(p(str6)));
                }
            }
            if (this.j != null) {
                sb.append("?");
                sb.append(this.j);
            } else if (this.k != null) {
                sb.append("?");
                sb.append(g(this.k));
            }
        }
        if (this.m != null) {
            sb.append("#");
            sb.append(this.m);
        } else if (this.l != null) {
            sb.append("#");
            sb.append(e(this.l));
        }
        return sb.toString();
    }

    public final void d(java.net.URI uri) {
        this.a = uri.getScheme();
        this.b = uri.getRawSchemeSpecificPart();
        this.c = uri.getRawAuthority();
        this.f = uri.getHost();
        this.g = uri.getPort();
        this.e = uri.getRawUserInfo();
        this.d = uri.getUserInfo();
        this.i = uri.getRawPath();
        this.h = uri.getPath();
        this.j = uri.getRawQuery();
        this.k = q(uri.getRawQuery(), P30.C0303c.e);
        this.m = uri.getRawFragment();
        this.l = uri.getFragment();
    }

    public final java.lang.String e(java.lang.String str) {
        return Y30.i.c(str, P30.C0303c.e);
    }

    public final java.lang.String f(java.lang.String str) {
        return Y30.i.d(str, P30.C0303c.e);
    }

    public final java.lang.String g(java.util.List<P30.E> list) {
        return Y30.i.h(list, P30.C0303c.e);
    }

    public final java.lang.String h(java.lang.String str) {
        return Y30.i.e(str, P30.C0303c.e);
    }

    public java.lang.String i() {
        return this.l;
    }

    public java.lang.String j() {
        return this.f;
    }

    public java.lang.String k() {
        return this.h;
    }

    public int l() {
        return this.g;
    }

    public java.util.List<P30.E> m() {
        return this.k != null ? new java.util.ArrayList(this.k) : new java.util.ArrayList();
    }

    public java.lang.String n() {
        return this.a;
    }

    public java.lang.String o() {
        return this.d;
    }

    public final java.util.List<P30.E> q(java.lang.String str, java.nio.charset.Charset charset) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return Y30.i.l(str, charset);
    }

    public Y30.g r() {
        this.k = null;
        this.j = null;
        this.b = null;
        return this;
    }

    public Y30.g s(java.lang.String str) {
        this.l = str;
        this.m = null;
        return this;
    }

    public Y30.g t(java.lang.String str) {
        this.f = str;
        this.b = null;
        this.c = null;
        return this;
    }

    public java.lang.String toString() {
        return c();
    }

    public Y30.g u(java.lang.String str, java.lang.String str2) {
        if (this.k == null) {
            this.k = new java.util.ArrayList();
        }
        if (!this.k.isEmpty()) {
            java.util.Iterator<P30.E> it = this.k.iterator();
            while (it.hasNext()) {
                if (it.next().getName().equals(str)) {
                    it.remove();
                }
            }
        }
        this.k.add(new v40.C1665n(str, str2));
        this.j = null;
        this.b = null;
        return this;
    }

    public Y30.g v(java.lang.String str) {
        this.h = str;
        this.b = null;
        this.i = null;
        return this;
    }

    public Y30.g w(int i) {
        if (i < 0) {
            i = -1;
        }
        this.g = i;
        this.b = null;
        this.c = null;
        return this;
    }

    public Y30.g x(java.lang.String str) {
        this.k = q(str, P30.C0303c.e);
        this.j = null;
        this.b = null;
        return this;
    }

    public Y30.g y(java.lang.String str) {
        this.a = str;
        return this;
    }

    public Y30.g z(java.lang.String str) {
        this.d = str;
        this.b = null;
        this.c = null;
        this.e = null;
        return this;
    }

    public g(java.lang.String str) throws java.net.URISyntaxException {
        d(new java.net.URI(str));
    }

    public g(java.net.URI uri) {
        d(uri);
    }
}
