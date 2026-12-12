package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n implements b30.f {
    @Override // b30.f
    public java.awt.image.BufferedImage a(int i, int i2, boolean z) {
        return b(i, i2, z);
    }

    @Override // b30.f
    public java.awt.image.BufferedImage b(int i, int i2, boolean z) {
        return z ? new java.awt.image.BufferedImage(i, i2, 2) : new java.awt.image.BufferedImage(i, i2, 1);
    }
}
