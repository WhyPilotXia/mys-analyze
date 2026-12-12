package n20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l {
    public static byte[] a(java.lang.String str) {
        return b(str, "ISO-8859-1");
    }

    public static byte[] b(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (java.io.UnsupportedEncodingException e) {
            throw h(str2, e);
        }
    }

    public static byte[] c(java.lang.String str) {
        return b(str, "US-ASCII");
    }

    public static byte[] d(java.lang.String str) {
        return b(str, "UTF-16");
    }

    public static byte[] e(java.lang.String str) {
        return b(str, "UTF-16BE");
    }

    public static byte[] f(java.lang.String str) {
        return b(str, "UTF-16LE");
    }

    public static byte[] g(java.lang.String str) {
        return b(str, "UTF-8");
    }

    public static java.lang.IllegalStateException h(java.lang.String str, java.io.UnsupportedEncodingException unsupportedEncodingException) {
        return new java.lang.IllegalStateException(str + ": " + unsupportedEncodingException);
    }

    public static java.lang.String i(byte[] bArr, java.lang.String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return new java.lang.String(bArr, str);
        } catch (java.io.UnsupportedEncodingException e) {
            throw h(str, e);
        }
    }

    public static java.lang.String j(byte[] bArr) {
        return i(bArr, "ISO-8859-1");
    }

    public static java.lang.String k(byte[] bArr) {
        return i(bArr, "US-ASCII");
    }

    public static java.lang.String l(byte[] bArr) {
        return i(bArr, "UTF-16");
    }

    public static java.lang.String m(byte[] bArr) {
        return i(bArr, "UTF-16BE");
    }

    public static java.lang.String n(byte[] bArr) {
        return i(bArr, "UTF-16LE");
    }

    public static java.lang.String o(byte[] bArr) {
        return i(bArr, "UTF-8");
    }
}
