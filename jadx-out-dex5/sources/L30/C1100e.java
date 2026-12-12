package l30;

/* renamed from: l30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1100e {
    public static final int[] a = new int[65536];
    public static final int[] b = new int[65536];
    public static final int[] c = new int[65536];
    public static final int[] d = new int[131072];

    static {
        for (int i = 0; i < 256; i++) {
            for (int i2 = 0; i2 < 256; i2++) {
                int iB = b((i2 + m60.O.B) * 1.402f) + i;
                if (iB < 0) {
                    iB = 0;
                }
                if (iB > 255) {
                    iB = 255;
                }
                a[(i2 << 8) | i] = iB << 16;
            }
        }
        for (int i3 = 0; i3 < 256; i3++) {
            for (int i4 = 0; i4 < 256; i4++) {
                int iB2 = b((i4 + m60.O.B) * 1.772f) + i3;
                if (iB2 < 0) {
                    iB2 = 0;
                }
                if (iB2 > 255) {
                    iB2 = 255;
                }
                b[(i4 << 8) | i3] = iB2;
            }
        }
        for (int i5 = 0; i5 < 256; i5++) {
            for (int i6 = 0; i6 < 256; i6++) {
                c[(i5 << 8) | i6] = b(((i5 + m60.O.B) * 0.34414f) + ((i6 + m60.O.B) * 0.71414f)) + 135;
            }
        }
        for (int i7 = 0; i7 < 256; i7++) {
            for (int i8 = 0; i8 < 270; i8++) {
                int i9 = i7 - (i8 + org.chromium.net.M.L4);
                if (i9 < 0) {
                    i9 = 0;
                } else if (i9 > 255) {
                    i9 = 255;
                }
                d[(i8 << 8) | i7] = i9 << 8;
            }
        }
    }

    public static int a(int i, int i2, int i3) {
        int i4 = i2 << 8;
        return b[i | i4] | a[(i3 << 8) | i] | d[(c[i3 | i4] << 8) | i];
    }

    public static int b(float f) {
        return (int) (f + 0.5f);
    }
}
