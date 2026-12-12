package u30;

/* renamed from: u30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1614c implements u30.k {
    @Override // u30.k
    public void a(java.awt.image.BufferedImage bufferedImage, java.io.OutputStream outputStream, u30.j jVar) throws Z20.i, java.io.IOException {
        outputStream.write(80);
        outputStream.write(55);
        outputStream.write(10);
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        outputStream.write(("WIDTH " + width).getBytes(charset));
        outputStream.write(10);
        outputStream.write(("HEIGHT " + height).getBytes(charset));
        outputStream.write(10);
        outputStream.write("DEPTH 4".getBytes(charset));
        outputStream.write(10);
        outputStream.write("MAXVAL 255".getBytes(charset));
        outputStream.write(10);
        outputStream.write("TUPLTYPE RGB_ALPHA".getBytes(charset));
        outputStream.write(10);
        outputStream.write("ENDHDR".getBytes(charset));
        outputStream.write(10);
        for (int i = 0; i < height; i++) {
            for (int i2 = 0; i2 < width; i2++) {
                int rgb = bufferedImage.getRGB(i2, i);
                outputStream.write((byte) ((rgb >> 16) & 255));
                outputStream.write((byte) ((rgb >> 8) & 255));
                outputStream.write((byte) (rgb & 255));
                outputStream.write((byte) ((rgb >> 24) & 255));
            }
        }
    }
}
