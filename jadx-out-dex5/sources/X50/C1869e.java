package x50;

/* renamed from: x50.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1869e {
    public static final java.lang.String a = x50.C1865a.class.getSimpleName();
    public static final java.security.MessageDigest b = a();

    public static java.security.MessageDigest a() {
        try {
            return java.security.MessageDigest.getInstance("MD5");
        } catch (java.security.NoSuchAlgorithmException e) {
            java.lang.String str = a;
            if (!android.util.Log.isLoggable(str, 3)) {
                return null;
            }
            android.util.Log.d(str, "Error while instantiating messageDigest", e);
            return null;
        }
    }

    public static long b(java.lang.String string) {
        if (b == null || string == null || string.isEmpty()) {
            return 0L;
        }
        return c(string.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    public static long c(byte[] bytes) {
        java.security.MessageDigest messageDigest = b;
        if (messageDigest == null || bytes == null || bytes.length == 0) {
            return 0L;
        }
        return java.nio.ByteBuffer.wrap(messageDigest.digest(bytes)).getLong();
    }
}
