package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r {
    public static byte[] a(byte[] bArr) throws Z20.i, java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(bArr.length / 2);
        try {
            java.util.zip.DeflaterOutputStream deflaterOutputStream = new java.util.zip.DeflaterOutputStream(byteArrayOutputStream);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (java.io.IOException e) {
            throw new Z20.i("Unable to compress image", (java.lang.Throwable) e);
        }
    }

    public static byte[] b(byte[] bArr, int i) throws java.util.zip.DataFormatException, Z20.h {
        try {
            java.util.zip.Inflater inflater = new java.util.zip.Inflater();
            inflater.setInput(bArr);
            byte[] bArr2 = new byte[i];
            inflater.inflate(bArr2);
            return bArr2;
        } catch (java.util.zip.DataFormatException e) {
            throw new Z20.h("Unable to decompress image", e);
        }
    }
}
