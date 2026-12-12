package o20;

/* renamed from: o20.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1217a {
    public static final int a = 1024;

    public static java.lang.String A(java.io.InputStream inputStream) throws java.io.IOException {
        return n20.k.f(x(inputStream));
    }

    public static java.lang.String B(java.lang.String str) {
        return n20.k.f(y(str));
    }

    public static java.lang.String C(byte[] bArr) {
        return n20.k.f(z(bArr));
    }

    public static byte[] D(java.io.InputStream inputStream) throws java.io.IOException {
        return a(g(), inputStream);
    }

    public static byte[] E(java.lang.String str) {
        return F(b(str));
    }

    public static byte[] F(byte[] bArr) {
        return g().digest(bArr);
    }

    public static java.lang.String G(java.io.InputStream inputStream) throws java.io.IOException {
        return n20.k.f(D(inputStream));
    }

    public static java.lang.String H(java.lang.String str) {
        return n20.k.f(E(str));
    }

    public static java.lang.String I(byte[] bArr) {
        return n20.k.f(F(bArr));
    }

    public static java.lang.String J(java.io.InputStream inputStream) throws java.io.IOException {
        return n20.k.f(o(inputStream));
    }

    public static java.lang.String K(java.lang.String str) {
        return n20.k.f(p(str));
    }

    public static java.lang.String L(byte[] bArr) {
        return n20.k.f(q(bArr));
    }

    public static byte[] a(java.security.MessageDigest messageDigest, java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArr = new byte[1024];
        int i = inputStream.read(bArr, 0, 1024);
        while (i > -1) {
            messageDigest.update(bArr, 0, i);
            i = inputStream.read(bArr, 0, 1024);
        }
        return messageDigest.digest();
    }

    public static byte[] b(java.lang.String str) {
        return n20.l.g(str);
    }

    public static java.security.MessageDigest c(java.lang.String str) {
        try {
            return java.security.MessageDigest.getInstance(str);
        } catch (java.security.NoSuchAlgorithmException e) {
            throw new java.lang.RuntimeException(e.getMessage());
        }
    }

    public static java.security.MessageDigest d() {
        return c("MD5");
    }

    public static java.security.MessageDigest e() {
        return c("SHA-256");
    }

    public static java.security.MessageDigest f() {
        return c("SHA-384");
    }

    public static java.security.MessageDigest g() {
        return c("SHA-512");
    }

    public static java.security.MessageDigest h() {
        return c("SHA");
    }

    public static byte[] i(java.io.InputStream inputStream) throws java.io.IOException {
        return a(d(), inputStream);
    }

    public static byte[] j(java.lang.String str) {
        return k(b(str));
    }

    public static byte[] k(byte[] bArr) {
        return d().digest(bArr);
    }

    public static java.lang.String l(java.io.InputStream inputStream) throws java.io.IOException {
        return n20.k.f(i(inputStream));
    }

    public static java.lang.String m(java.lang.String str) {
        return n20.k.f(j(str));
    }

    public static java.lang.String n(byte[] bArr) {
        return n20.k.f(k(bArr));
    }

    public static byte[] o(java.io.InputStream inputStream) throws java.io.IOException {
        return a(h(), inputStream);
    }

    public static byte[] p(java.lang.String str) {
        return q(b(str));
    }

    public static byte[] q(byte[] bArr) {
        return h().digest(bArr);
    }

    public static byte[] r(java.io.InputStream inputStream) throws java.io.IOException {
        return a(e(), inputStream);
    }

    public static byte[] s(java.lang.String str) {
        return t(b(str));
    }

    public static byte[] t(byte[] bArr) {
        return e().digest(bArr);
    }

    public static java.lang.String u(java.io.InputStream inputStream) throws java.io.IOException {
        return n20.k.f(r(inputStream));
    }

    public static java.lang.String v(java.lang.String str) {
        return n20.k.f(s(str));
    }

    public static java.lang.String w(byte[] bArr) {
        return n20.k.f(t(bArr));
    }

    public static byte[] x(java.io.InputStream inputStream) throws java.io.IOException {
        return a(f(), inputStream);
    }

    public static byte[] y(java.lang.String str) {
        return z(b(str));
    }

    public static byte[] z(byte[] bArr) {
        return f().digest(bArr);
    }
}
