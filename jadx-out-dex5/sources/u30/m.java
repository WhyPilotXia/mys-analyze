package u30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m implements u30.k {
    public final boolean a;

    public m(boolean z) {
        this.a = z;
    }

    @Override // u30.k
    public void a(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, u30.j jVar) throws Z20.i, java.io.IOException {
        outputStream.write(80);
        outputStream.write(this.a ? 54 : 51);
        outputStream.write(32);
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        java.lang.String string = java.lang.Integer.toString(width);
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        outputStream.write(string.getBytes(charset));
        outputStream.write(32);
        outputStream.write(java.lang.Integer.toString(height).getBytes(charset));
        outputStream.write(32);
        outputStream.write(java.lang.Integer.toString(255).getBytes(charset));
        outputStream.write(10);
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                int rgb = bufferedImage.getRGB(i2, i);
                int i3 = (rgb >> 16) & 255;
                int i4 = (rgb >> 8) & 255;
                int i5 = rgb & 255;
                if (this.a) {
                    outputStream.write((byte) i3);
                    outputStream.write((byte) i4);
                    outputStream.write((byte) i5);
                } else {
                    java.lang.String string2 = java.lang.Integer.toString(i3);
                    java.nio.charset.Charset charset2 = java.nio.charset.StandardCharsets.US_ASCII;
                    outputStream.write(string2.getBytes(charset2));
                    outputStream.write(32);
                    outputStream.write(java.lang.Integer.toString(i4).getBytes(charset2));
                    outputStream.write(32);
                    outputStream.write(java.lang.Integer.toString(i5).getBytes(charset2));
                    outputStream.write(32);
                }
            }
        }
    }
}
