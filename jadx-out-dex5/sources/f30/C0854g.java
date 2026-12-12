package f30;

/* renamed from: f30.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0854g implements f30.InterfaceC0852e {
    @Override // f30.InterfaceC0852e
    public byte[] a(java.awt.image.BufferedImage bufferedImage) {
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        int i = 0;
        for (int i2 = height - 1; i2 >= 0; i2--) {
            for (int i3 = 0; i3 < width; i3++) {
                int rgb = bufferedImage.getRGB(i3, i2);
                int i4 = 16777215 & rgb;
                byteArrayOutputStream.write(rgb & 255);
                byteArrayOutputStream.write((i4 >> 8) & 255);
                byteArrayOutputStream.write((i4 >> 16) & 255);
                i += 3;
            }
            while (i % 4 != 0) {
                byteArrayOutputStream.write(0);
                i++;
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // f30.InterfaceC0852e
    public int b() {
        return 0;
    }

    @Override // f30.InterfaceC0852e
    public void c(b30.e eVar) throws java.io.IOException {
    }

    @Override // f30.InterfaceC0852e
    public int d() {
        return 24;
    }
}
