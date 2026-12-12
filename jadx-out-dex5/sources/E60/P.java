package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class P {
    public static final byte a = 0;
    public static final byte b = 1;

    @A50.b
    public static e60.M a(java.io.InputStream inputStream) throws java.io.IOException {
        byte b2 = (byte) inputStream.read();
        if (b2 == 0) {
            return null;
        }
        if (b2 == 1) {
            return b(inputStream);
        }
        throw new java.io.IOException("Invalid flag before ObjectId: " + ((int) b2));
    }

    @A50.a
    public static e60.M b(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArr = new byte[20];
        v60.A.c(inputStream, bArr, 0, 20);
        return e60.M.v0(bArr);
    }

    public static void c(java.io.OutputStream outputStream, @A50.b e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        if (abstractC0782b == null) {
            outputStream.write(0);
        } else {
            outputStream.write(1);
            d(outputStream, abstractC0782b);
        }
    }

    public static void d(java.io.OutputStream outputStream, @A50.a e60.AbstractC0782b abstractC0782b) throws java.io.IOException {
        abstractC0782b.f(outputStream);
    }
}
