package v50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class E1 {
    public static void a(java.nio.ByteBuffer buffer) {
        if (!buffer.isDirect()) {
            throw new java.lang.IllegalArgumentException("byteBuffer must be a direct ByteBuffer.");
        }
    }

    public static void b(java.nio.ByteBuffer buffer) {
        if (!buffer.hasRemaining()) {
            throw new java.lang.IllegalArgumentException("ByteBuffer is already full.");
        }
    }
}
