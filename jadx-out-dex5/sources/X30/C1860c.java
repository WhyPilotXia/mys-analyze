package x30;

/* renamed from: x30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1860c implements x30.InterfaceC1859b {
    public final w30.AbstractC1770a a;

    public C1860c(w30.AbstractC1770a abstractC1770a) {
        this.a = abstractC1770a;
    }

    @Override // x30.InterfaceC1859b
    public void a(java.io.InputStream inputStream, java.awt.image.BufferedImage bufferedImage, v30.C1649d c1649d, b30.C0521c c0521c) throws Z20.h, java.io.IOException {
        v30.C1648c c1648c = c1649d.a;
        int i = c1648c.e;
        int i2 = c1648c.d;
        int iA = this.a.a();
        int i3 = c1648c.f;
        e30.C0745a c0745a = new e30.C0745a(new e30.C0746b(inputStream, java.nio.ByteOrder.BIG_ENDIAN), 8);
        try {
            int[][][] iArr = (int[][][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) java.lang.Integer.TYPE, iA, i2, i);
            for (int i4 = 0; i4 < iA; i4++) {
                for (int i5 = 0; i5 < i2; i5++) {
                    for (int i6 = 0; i6 < i; i6++) {
                        iArr[i4][i5][i6] = (byte) c0745a.a(i3);
                    }
                }
            }
            this.a.c(iArr, bufferedImage, c1649d);
            c0745a.close();
        } catch (java.lang.Throwable th) {
            try {
                c0745a.close();
            } catch (java.lang.Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
