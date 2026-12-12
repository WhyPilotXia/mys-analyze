package z40;

/* renamed from: z40.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1929c {
    public static byte[] a(java.lang.String str) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("Parameter may not be null");
        }
        try {
            return str.getBytes(P30.C0303c.f.name());
        } catch (java.io.UnsupportedEncodingException unused) {
            throw new java.lang.Error("HttpClient requires ASCII support");
        }
    }

    public static java.lang.String b(byte[] bArr) {
        if (bArr != null) {
            return c(bArr, 0, bArr.length);
        }
        throw new java.lang.IllegalArgumentException("Parameter may not be null");
    }

    public static java.lang.String c(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new java.lang.IllegalArgumentException("Parameter may not be null");
        }
        try {
            return new java.lang.String(bArr, i, i2, P30.C0303c.f.name());
        } catch (java.io.UnsupportedEncodingException unused) {
            throw new java.lang.Error("HttpClient requires ASCII support");
        }
    }

    public static byte[] d(java.lang.String str, java.lang.String str2) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("data may not be null");
        }
        if (str2 == null || str2.length() == 0) {
            throw new java.lang.IllegalArgumentException("charset may not be null or empty");
        }
        try {
            return str.getBytes(str2);
        } catch (java.io.UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    public static java.lang.String e(byte[] bArr, int i, int i2, java.lang.String str) {
        if (bArr == null) {
            throw new java.lang.IllegalArgumentException("Parameter may not be null");
        }
        if (str == null || str.length() == 0) {
            throw new java.lang.IllegalArgumentException("charset may not be null or empty");
        }
        try {
            return new java.lang.String(bArr, i, i2, str);
        } catch (java.io.UnsupportedEncodingException unused) {
            return new java.lang.String(bArr, i, i2);
        }
    }

    public static java.lang.String f(byte[] bArr, java.lang.String str) {
        if (bArr != null) {
            return e(bArr, 0, bArr.length, str);
        }
        throw new java.lang.IllegalArgumentException("Parameter may not be null");
    }
}
