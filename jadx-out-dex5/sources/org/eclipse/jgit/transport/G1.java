package org.eclipse.jgit.transport;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class G1 implements java.io.Serializable {
    public static final java.lang.String h = "([a-z][a-z0-9+-]+)://";
    public static final java.lang.String i = "(?:([^/:]+)(?::([^\\\\/]+))?@)?";
    public static final java.lang.String j = "((?:[^\\\\/:]+)|(?:\\[[0-9a-f:]+\\]))";
    public static final java.lang.String k = "(?::(\\d*))?";
    public static final java.lang.String l = "(?:/~(?:[^\\\\/]+))";
    public static final java.lang.String m = "(?:[A-Za-z]:)?";
    public static final java.lang.String n = "(?:(?:[^\\\\/]+[\\\\/]+)*[^\\\\/]+[\\\\/]*)";
    public static final java.lang.String o = "((?:[A-Za-z]:)?[\\\\/]?(?:(?:[^\\\\/]+[\\\\/]+)*[^\\\\/]+[\\\\/]*))";
    public static final long p = 1;
    public static final java.util.regex.Pattern q = java.util.regex.Pattern.compile("^([a-z][a-z0-9+-]+)://(?:(?:([^/:]+)(?::([^\\\\/]+))?@)?((?:[^\\\\/:]+)|(?:\\[[0-9a-f:]+\\]))(?::(\\d*))?((?:/~(?:[^\\\\/]+))?(?:[\\\\/])|$))?(.+)?$");
    public static final java.util.regex.Pattern r = java.util.regex.Pattern.compile("^([\\\\/]?((?:[A-Za-z]:)?[\\\\/]?(?:(?:[^\\\\/]+[\\\\/]+)*[^\\\\/]+[\\\\/]*)))$");
    public static final java.util.regex.Pattern s = java.util.regex.Pattern.compile("^(file):([\\\\/](?![\\\\/])((?:[A-Za-z]:)?[\\\\/]?(?:(?:[^\\\\/]+[\\\\/]+)*[^\\\\/]+[\\\\/]*)))$");
    public static final java.util.regex.Pattern t = java.util.regex.Pattern.compile("^(?:([^/:]+)(?::([^\\\\/]+))?@)?((?:[^\\\\/:]+)|(?:\\[[0-9a-f:]+\\])):((?:(?:/~(?:[^\\\\/]+))[\\\\/])?(?:(?:[^\\\\/]+[\\\\/]+)*[^\\\\/]+[\\\\/]*))$");
    public static final java.util.regex.Pattern u = java.util.regex.Pattern.compile("^(?:([^/:]+)(?::([^\\\\/]+))?@)?([^\\\\/:]{2,}):([\\\\/](?:(?:[^\\\\/]+[\\\\/]+)*[^\\\\/]+[\\\\/]*))$");
    public static final java.util.BitSet v = new java.util.BitSet(127);
    public java.lang.String a;
    public java.lang.String b;
    public java.lang.String c;
    public java.lang.String d;
    public java.lang.String e;
    public int f;
    public java.lang.String g;

    static {
        for (byte b : e60.C0805v.d("!*'();:@&=+$,/?#[]")) {
            v.set(b);
        }
    }

    public G1(java.lang.String str) throws java.net.URISyntaxException {
        this.f = -1;
        if (v60.e0.e(str)) {
            throw new java.net.URISyntaxException("The uri was empty or null", P50.a.d().K0);
        }
        java.util.regex.Matcher matcher = s.matcher(str);
        if (matcher.matches()) {
            this.a = matcher.group(1);
            java.lang.String strA = a(matcher.group(2), this.a);
            this.c = strA;
            this.b = z(strA);
            return;
        }
        java.util.regex.Matcher matcher2 = q.matcher(str);
        if (matcher2.matches()) {
            this.a = matcher2.group(1);
            this.d = z(matcher2.group(2));
            this.e = z(matcher2.group(3));
            java.lang.String strGroup = matcher2.group(5);
            if ("file".equals(this.a) && "".equals(strGroup)) {
                this.c = a(java.lang.String.valueOf(n(matcher2.group(4))) + ":" + strGroup + n(matcher2.group(6)) + n(matcher2.group(7)), this.a);
            } else {
                this.g = z(matcher2.group(4));
                if (strGroup != null && strGroup.length() > 0) {
                    this.f = java.lang.Integer.parseInt(strGroup);
                }
                this.c = a(java.lang.String.valueOf(n(matcher2.group(6))) + n(matcher2.group(7)), this.a);
            }
            this.b = z(this.c);
            return;
        }
        java.util.regex.Matcher matcher3 = t.matcher(str);
        if (matcher3.matches()) {
            this.d = matcher3.group(1);
            this.e = matcher3.group(2);
            this.g = matcher3.group(3);
            java.lang.String strGroup2 = matcher3.group(4);
            this.c = strGroup2;
            this.b = strGroup2;
            return;
        }
        java.util.regex.Matcher matcher4 = u.matcher(str);
        if (matcher4.matches()) {
            this.d = matcher4.group(1);
            this.e = matcher4.group(2);
            this.g = matcher4.group(3);
            java.lang.String strGroup3 = matcher4.group(4);
            this.c = strGroup3;
            this.b = strGroup3;
            return;
        }
        java.util.regex.Matcher matcher5 = r.matcher(str);
        if (!matcher5.matches()) {
            throw new java.net.URISyntaxException(str, P50.a.d().K0);
        }
        java.lang.String strGroup4 = matcher5.group(1);
        this.c = strGroup4;
        this.b = strGroup4;
    }

    public static boolean b(java.lang.String str, java.lang.String str2) {
        if (v60.Y.a(str, str2)) {
            return true;
        }
        if (v60.e0.e(str) && v60.e0.e(str2)) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public static java.lang.String c(java.lang.String str, boolean z, boolean z2) {
        if (str == null) {
            return null;
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(str.length());
        for (byte b : str.getBytes(java.nio.charset.StandardCharsets.UTF_8)) {
            int i2 = b & v60.C1740a.b;
            if (i2 <= 32 || ((z2 && i2 > 127) || i2 == 37 || (z && v.get(i2)))) {
                byteArrayOutputStream.write(37);
                byte[] bArrD = e60.C0805v.d(java.lang.String.format("%02x", java.lang.Integer.valueOf(i2)));
                byteArrayOutputStream.write(bArrD[0]);
                byteArrayOutputStream.write(bArrD[1]);
            } else {
                byteArrayOutputStream.write(i2);
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return v60.O.i(byteArray, 0, byteArray.length);
    }

    public static int o(byte b, byte b2) {
        return (v60.O.E(b) << 4) | v60.O.E(b2);
    }

    public static java.lang.String z(java.lang.String str) throws java.net.URISyntaxException {
        int i2;
        if (str == null) {
            return null;
        }
        if (str.indexOf(37) < 0) {
            return str;
        }
        byte[] bytes = str.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        byte[] bArr = new byte[bytes.length];
        int i3 = 0;
        int i4 = 0;
        while (i3 < bytes.length) {
            byte b = bytes[i3];
            if (b == 37) {
                int i5 = i3 + 2;
                if (i5 >= bytes.length) {
                    throw new java.net.URISyntaxException(str, P50.a.d().K0);
                }
                try {
                    i2 = i4 + 1;
                    bArr[i4] = (byte) o(bytes[i3 + 1], bytes[i5]);
                    i3 = i5;
                } catch (java.lang.ArrayIndexOutOfBoundsException e) {
                    java.net.URISyntaxException uRISyntaxException = new java.net.URISyntaxException(str, P50.a.d().K0);
                    uRISyntaxException.initCause(e);
                    throw uRISyntaxException;
                }
            } else {
                i2 = i4 + 1;
                bArr[i4] = b;
            }
            i4 = i2;
            i3++;
        }
        return v60.O.i(bArr, 0, i4);
    }

    public final java.lang.String a(java.lang.String str, java.lang.String str2) {
        return (str.length() < 3 || str.charAt(0) != '/' || str.charAt(2) != ':' || ((str.charAt(1) < 'A' || str.charAt(1) > 'Z') && (str.charAt(1) < 'a' || str.charAt(1) > 'z'))) ? (str2 == null || str.length() < 2 || str.charAt(0) != '/' || str.charAt(1) != '~') ? str : str.substring(1) : str.substring(1);
    }

    public final java.lang.String d(boolean z, boolean z2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (k() != null) {
            sb.append(k());
            sb.append("://");
        }
        if (l() != null) {
            sb.append(c(l(), true, z2));
            if (z && g() != null) {
                sb.append(f40.C0860a.d);
                sb.append(c(g(), true, z2));
            }
        }
        if (e() != null) {
            if (l() != null && l().length() > 0) {
                sb.append('@');
            }
            sb.append(c(e(), false, z2));
            if (k() != null && i() > 0) {
                sb.append(f40.C0860a.d);
                sb.append(i());
            }
        }
        if (h() != null) {
            if (k() != null) {
                if (!h().startsWith(K50.c.r) && !h().isEmpty()) {
                    sb.append('/');
                }
            } else if (e() != null) {
                sb.append(f40.C0860a.d);
            }
            if (k() == null) {
                sb.append(h());
            } else if (z2) {
                sb.append(c(h(), false, z2));
            } else {
                sb.append(j());
            }
        }
        return sb.toString();
    }

    public java.lang.String e() {
        return this.g;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof org.eclipse.jgit.transport.G1)) {
            return false;
        }
        org.eclipse.jgit.transport.G1 g1 = (org.eclipse.jgit.transport.G1) obj;
        return b(k(), g1.k()) && b(l(), g1.l()) && b(g(), g1.g()) && b(e(), g1.e()) && i() == g1.i() && b(h(), g1.h());
    }

    public java.lang.String f() throws java.lang.IllegalArgumentException {
        java.lang.String[] strArrSplit;
        java.lang.String strH = h();
        if (K50.c.r.equals(strH) || "".equals(strH)) {
            strH = e();
        }
        if (strH == null) {
            throw new java.lang.IllegalArgumentException();
        }
        if ("file".equals(this.a) || r.matcher(strH).matches()) {
            strArrSplit = strH.split("[\\" + java.io.File.separatorChar + "/]");
        } else {
            strArrSplit = strH.split("/+");
        }
        if (strArrSplit.length == 0) {
            throw new java.lang.IllegalArgumentException();
        }
        java.lang.String strSubstring = strArrSplit[strArrSplit.length - 1];
        if (".git".equals(strSubstring)) {
            strSubstring = strArrSplit[strArrSplit.length - 2];
        } else if (strSubstring.endsWith(".git")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
        }
        return (("file".equals(this.a) || r.matcher(strH).matches()) && strSubstring.endsWith(e60.C0805v.n0)) ? strSubstring.substring(0, strSubstring.length() - 7) : strSubstring;
    }

    public java.lang.String g() {
        return this.e;
    }

    public java.lang.String h() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = k() != null ? k().hashCode() : 0;
        if (l() != null) {
            iHashCode = (iHashCode * 31) + l().hashCode();
        }
        if (g() != null) {
            iHashCode = (iHashCode * 31) + g().hashCode();
        }
        if (e() != null) {
            iHashCode = (iHashCode * 31) + e().hashCode();
        }
        if (i() > 0) {
            iHashCode = (iHashCode * 31) + i();
        }
        return h() != null ? (iHashCode * 31) + h().hashCode() : iHashCode;
    }

    public int i() {
        return this.f;
    }

    public java.lang.String j() {
        return this.c;
    }

    public java.lang.String k() {
        return this.a;
    }

    public java.lang.String l() {
        return this.d;
    }

    public boolean m() {
        return e() != null;
    }

    public final java.lang.String n(java.lang.String str) {
        return str == null ? "" : str;
    }

    public org.eclipse.jgit.transport.G1 p(java.lang.String str) {
        org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(this);
        g1.g = str;
        return g1;
    }

    public org.eclipse.jgit.transport.G1 q(java.lang.String str) {
        org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(this);
        g1.e = str;
        return g1;
    }

    public org.eclipse.jgit.transport.G1 r(java.lang.String str) {
        org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(this);
        g1.b = str;
        g1.c = str;
        return g1;
    }

    public org.eclipse.jgit.transport.G1 s(int i2) {
        org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(this);
        if (i2 <= 0) {
            i2 = -1;
        }
        g1.f = i2;
        return g1;
    }

    public org.eclipse.jgit.transport.G1 t(java.lang.String str) throws java.net.URISyntaxException {
        org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(this);
        g1.b = z(str);
        g1.c = str;
        return g1;
    }

    public java.lang.String toString() {
        return d(false, false);
    }

    public org.eclipse.jgit.transport.G1 u(java.lang.String str) {
        org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(this);
        g1.a = str;
        return g1;
    }

    public org.eclipse.jgit.transport.G1 v(java.lang.String str) {
        org.eclipse.jgit.transport.G1 g1 = new org.eclipse.jgit.transport.G1(this);
        g1.d = str;
        return g1;
    }

    public java.lang.String w() {
        return d(false, true);
    }

    public java.lang.String x() {
        return d(true, true);
    }

    public java.lang.String y() {
        return d(true, false);
    }

    public G1(java.net.URL url) {
        this.f = -1;
        this.a = url.getProtocol();
        java.lang.String path = url.getPath();
        this.b = path;
        this.b = a(path, this.a);
        try {
            java.lang.String rawPath = url.toURI().getRawPath();
            this.c = rawPath;
            this.c = a(rawPath, this.a);
            java.lang.String userInfo = url.getUserInfo();
            if (userInfo != null) {
                int iIndexOf = userInfo.indexOf(58);
                this.d = iIndexOf < 0 ? userInfo : userInfo.substring(0, iIndexOf);
                this.e = iIndexOf < 0 ? null : userInfo.substring(iIndexOf + 1);
            }
            this.f = url.getPort();
            this.g = url.getHost();
        } catch (java.net.URISyntaxException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public G1() {
        this.f = -1;
    }

    public G1(org.eclipse.jgit.transport.G1 g1) {
        this.f = -1;
        this.a = g1.a;
        this.c = g1.c;
        this.b = g1.b;
        this.d = g1.d;
        this.e = g1.e;
        this.f = g1.f;
        this.g = g1.g;
    }
}
