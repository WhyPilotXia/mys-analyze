package w30;

/* renamed from: w30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1770a {
    public abstract int a();

    public abstract int b(int[][][] iArr, int i, int i2, v30.C1649d c1649d);

    public final void c(int[][][] iArr, java.awt.image.BufferedImage bufferedImage, v30.C1649d c1649d) {
        java.awt.image.DataBuffer dataBuffer = bufferedImage.getRaster().getDataBuffer();
        v30.C1648c c1648c = c1649d.a;
        int i = c1648c.e;
        int i2 = c1648c.d;
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                dataBuffer.setElem((i3 * i) + i4, b(iArr, i4, i3, c1649d));
            }
        }
    }
}
