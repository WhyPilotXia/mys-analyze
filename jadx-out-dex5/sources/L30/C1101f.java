package l30;

/* renamed from: l30.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1101f {
    public static final int[] a = {0, 1, 5, 6, 14, 15, 27, 28, 2, 4, 7, 13, 16, 26, 29, 42, 3, 8, 12, 17, 25, 30, 41, 43, 9, 11, 18, 24, 31, 40, 44, 53, 10, 19, 23, 32, 39, 45, 52, 54, 20, 22, 33, 38, 46, 51, 55, 60, 21, 34, 37, 47, 50, 56, 59, 61, 35, 36, 48, 49, 57, 58, 62, 63};

    public static void a(int[] iArr, int[] iArr2) {
        int i = 0;
        while (true) {
            int[] iArr3 = a;
            if (i >= iArr3.length) {
                return;
            }
            iArr2[iArr3[i]] = iArr[i];
            i++;
        }
    }

    public static void b(int[] iArr, int[] iArr2) {
        int i = 0;
        while (true) {
            int[] iArr3 = a;
            if (i >= iArr3.length) {
                return;
            }
            iArr2[i] = iArr[iArr3[i]];
            i++;
        }
    }
}
