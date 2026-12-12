package org.apache.commons.compress.archivers.zip;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class Z {
    public static final java.lang.String a = "UTF8";
    public static final org.apache.commons.compress.archivers.zip.Y b = a("UTF8");

    public static org.apache.commons.compress.archivers.zip.Y a(java.lang.String str) {
        java.nio.charset.Charset charsetDefaultCharset = java.nio.charset.Charset.defaultCharset();
        if (str != null) {
            try {
                charsetDefaultCharset = java.nio.charset.Charset.forName(str);
            } catch (java.nio.charset.UnsupportedCharsetException unused) {
            }
        }
        return new org.apache.commons.compress.archivers.zip.C1266m(charsetDefaultCharset, c(charsetDefaultCharset.name()));
    }

    public static java.nio.ByteBuffer b(java.nio.ByteBuffer byteBuffer, int i) {
        byteBuffer.limit(byteBuffer.position());
        byteBuffer.rewind();
        java.nio.ByteBuffer byteBufferAllocate = java.nio.ByteBuffer.allocate(byteBuffer.capacity() + i);
        byteBufferAllocate.put(byteBuffer);
        return byteBufferAllocate;
    }

    public static boolean c(java.lang.String str) {
        if (str == null) {
            str = java.nio.charset.Charset.defaultCharset().name();
        }
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        if (charset.name().equalsIgnoreCase(str)) {
            return true;
        }
        java.util.Iterator<java.lang.String> it = charset.aliases().iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
