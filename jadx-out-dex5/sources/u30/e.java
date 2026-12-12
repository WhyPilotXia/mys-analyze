package u30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements u30.k {
    public final boolean a;

    public e(boolean z) {
        this.a = z;
    }

    @Override // u30.k
    public void a(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, u30.j jVar) throws Z20.i, java.io.IOException {
        outputStream.write(80);
        outputStream.write(this.a ? 52 : 49);
        outputStream.write(32);
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        java.lang.String string = java.lang.Integer.toString(width);
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        outputStream.write(string.getBytes(charset));
        outputStream.write(32);
        outputStream.write(java.lang.Integer.toString(height).getBytes(charset));
        outputStream.write(10);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < height; i3++) {
            for (int i4 = 0; i4 < width; i4++) {
                int rgb = bufferedImage.getRGB(i4, i3);
                int i5 = ((((rgb >> 16) & 255) + ((rgb >> 8) & 255)) + (rgb & 255)) / 3 > 127 ? 0 : 1;
                if (this.a) {
                    i = (i << 1) | i5;
                    i2++;
                    if (i2 >= 8) {
                        outputStream.write((byte) i);
                        i = 0;
                        i2 = 0;
                    }
                } else {
                    outputStream.write(java.lang.Integer.toString(i5).getBytes(java.nio.charset.StandardCharsets.US_ASCII));
                    outputStream.write(32);
                }
            }
            if (this.a && i2 > 0) {
                outputStream.write((byte) (i << (8 - i2)));
                i = 0;
                i2 = 0;
            }
        }
    }
}
