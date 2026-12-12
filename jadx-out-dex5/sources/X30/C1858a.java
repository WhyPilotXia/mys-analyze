package x30;

/* renamed from: x30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1858a implements x30.InterfaceC1859b {
    public final w30.AbstractC1770a a;

    public C1858a(w30.AbstractC1770a abstractC1770a) {
        this.a = abstractC1770a;
    }

    @Override // x30.InterfaceC1859b
    public void a(java.io.InputStream inputStream, java.awt.image.BufferedImage bufferedImage, v30.C1649d c1649d, b30.C0521c c0521c) throws Z20.h, java.io.IOException {
        v30.C1648c c1648c = c1649d.a;
        int i = c1648c.e;
        int i2 = c1648c.d;
        int i3 = c1648c.c * i2;
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i4] = b30.C0522d.m("scanline_bytecount[" + i4 + "]", inputStream, "PSD: bad Image Data", c0521c.j());
        }
        int i5 = c1648c.f;
        int iA = this.a.a();
        int[][][] iArr2 = (int[][][]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) int[].class, iA, i2);
        for (int i6 = 0; i6 < iA; i6++) {
            for (int i7 = 0; i7 < i2; i7++) {
                e30.C0745a c0745a = new e30.C0745a(new e30.C0746b(new java.io.ByteArrayInputStream(new b30.l().b(b30.C0522d.u("scanline", inputStream, iArr[(i6 * i2) + i7], "PSD: Missing Image Data"), i)), java.nio.ByteOrder.BIG_ENDIAN), 8);
                try {
                    iArr2[i6][i7] = c0745a.b(i5, i);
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
        this.a.c(iArr2, bufferedImage, c1649d);
    }
}
