package r20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class d {
    public static final char a = '?';
    public static final java.lang.String b = "?=";
    public static final java.lang.String c = "=?";

    public java.lang.String a(java.lang.String str) throws m20.C1121e, java.io.UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        if (!str.startsWith(c) || !str.endsWith(b)) {
            throw new m20.C1121e("RFC 1522 violation: malformed encoded content");
        }
        int length = str.length() - 2;
        int iIndexOf = str.indexOf(63, 2);
        if (iIndexOf == length) {
            throw new m20.C1121e("RFC 1522 violation: charset token not found");
        }
        java.lang.String strSubstring = str.substring(2, iIndexOf);
        if (strSubstring.equals("")) {
            throw new m20.C1121e("RFC 1522 violation: charset not specified");
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(63, i);
        if (iIndexOf2 == length) {
            throw new m20.C1121e("RFC 1522 violation: encoding token not found");
        }
        java.lang.String strSubstring2 = str.substring(i, iIndexOf2);
        if (f().equalsIgnoreCase(strSubstring2)) {
            int i2 = iIndexOf2 + 1;
            return new java.lang.String(b(n20.l.c(str.substring(i2, str.indexOf(63, i2)))), strSubstring);
        }
        throw new m20.C1121e("This codec cannot decode " + strSubstring2 + " encoded content");
    }

    public abstract byte[] b(byte[] bArr) throws m20.C1121e;

    public abstract byte[] c(byte[] bArr) throws m20.C1123g;

    public java.lang.String d(java.lang.String str, java.lang.String str2) throws m20.C1123g, java.io.UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        java.lang.StringBuffer stringBuffer = new java.lang.StringBuffer();
        stringBuffer.append(c);
        stringBuffer.append(str2);
        stringBuffer.append('?');
        stringBuffer.append(f());
        stringBuffer.append('?');
        stringBuffer.append(n20.l.k(c(str.getBytes(str2))));
        stringBuffer.append(b);
        return stringBuffer.toString();
    }

    public abstract java.lang.String f();
}
