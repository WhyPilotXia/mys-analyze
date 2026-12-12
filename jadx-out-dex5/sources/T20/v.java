package T20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class v {
    public static int a(java.lang.String str) {
        return b(str, 1);
    }

    public static int b(java.lang.String str, int i) {
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(41);
        if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf2 < iIndexOf) {
            throw new java.lang.IllegalArgumentException("No arguments");
        }
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i3 = iIndexOf + 1; i3 < iIndexOf2; i3++) {
            char cCharAt = str.charAt(i3);
            if (z && cCharAt == ';') {
                z = false;
                z2 = false;
            } else if (!z && cCharAt == 'L') {
                i2++;
                z = true;
            } else if (cCharAt == '[') {
                z2 = true;
            } else if (!z) {
                if (z2) {
                    i2++;
                    z2 = false;
                } else {
                    i2 = (cCharAt == 'D' || cCharAt == 'J') ? i2 + i : i2 + 1;
                }
            }
        }
        return i2;
    }

    public static int c(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            if ((i2 & 65536) != 0) {
                i++;
            }
        }
        return i;
    }

    public static int d(long[] jArr) {
        int i = 0;
        for (long j : jArr) {
            if ((j & 65536) != 0) {
                i++;
            }
        }
        return i;
    }

    public static int e(long[][] jArr) {
        int i = 0;
        for (long[] jArr2 : jArr) {
            int i2 = 0;
            while (true) {
                if (i2 < jArr2.length) {
                    if ((jArr2[i2] & 65536) != 0) {
                        i++;
                    }
                    i2++;
                }
            }
        }
        return i;
    }

    public static int f(java.lang.String str) {
        return b(str, 2);
    }

    public static int g(long[] jArr, T20.j jVar) {
        int i = 0;
        for (long j : jArr) {
            if (jVar.a(j)) {
                i++;
            }
        }
        return i;
    }

    public static int h(long[][] jArr, T20.j jVar) {
        int iG = 0;
        for (long[] jArr2 : jArr) {
            iG += g(jArr2, jVar);
        }
        return iG;
    }
}
