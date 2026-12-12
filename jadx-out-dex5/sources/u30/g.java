package u30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g implements u30.k {
    public final boolean a;

    public g(boolean z) {
        this.a = z;
    }

    @Override // u30.k
    public void a(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, u30.j jVar) throws Z20.i, java.io.IOException {
        outputStream.write(80);
        outputStream.write(this.a ? 53 : 50);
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
                int i3 = ((((rgb >> 16) & 255) + ((rgb >> 8) & 255)) + (rgb & 255)) / 3;
                if (this.a) {
                    outputStream.write((byte) i3);
                } else {
                    outputStream.write(java.lang.Integer.toString(i3).getBytes(java.nio.charset.StandardCharsets.US_ASCII));
                    outputStream.write(32);
                }
            }
        }
    }
}
