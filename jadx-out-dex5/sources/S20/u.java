package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class u {
    public static final S20.C0320c b = new S20.C0320c(5, 4);
    public static final S20.C0320c c = new S20.C0320c(5, 4, 2);
    public static final S20.C0320c d = new S20.C0320c(1, 256);
    public static final S20.C0320c e = new S20.C0320c(3, 128);
    public static final S20.C0320c f = new S20.C0320c(5, 64, 1, 1);
    public static final S20.C0320c g = new S20.C0320c(5, 64, 2, 1);
    public static final S20.C0320c h = new S20.C0320c(5, 64, 1);
    public static final S20.C0320c i = new S20.C0320c(5, 64, 0, 1);
    public static final S20.C0320c j = new S20.C0320c(5, 64);
    public int a;

    public abstract int a(java.io.InputStream inputStream) throws S20.G, java.io.IOException;

    public abstract int b(java.io.InputStream inputStream, long j2) throws S20.G, java.io.IOException;

    public int[] c(int i2, java.io.InputStream inputStream) throws S20.G, java.io.IOException {
        this.a = 0;
        int[] iArr = new int[i2];
        int iB = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iB = b(inputStream, iB);
            iArr[i3] = iB;
        }
        return iArr;
    }

    public int[] d(int i2, java.io.InputStream inputStream, int i3) throws S20.G, java.io.IOException {
        int i4 = i2 + 1;
        int[] iArr = new int[i4];
        iArr[0] = i3;
        for (int i5 = 1; i5 < i4; i5++) {
            i3 = b(inputStream, i3);
            iArr[i5] = i3;
        }
        return iArr;
    }

    public abstract byte[] e(int i2) throws S20.G;

    public abstract byte[] f(int i2, int i3) throws S20.G;

    public byte[] g(int[] iArr) throws S20.G {
        int length = iArr.length;
        byte[][] bArr = new byte[length][];
        int i2 = 0;
        int length2 = 0;
        while (i2 < iArr.length) {
            byte[] bArrF = f(iArr[i2], i2 > 0 ? iArr[i2 - 1] : 0);
            bArr[i2] = bArrF;
            length2 += bArrF.length;
            i2++;
        }
        byte[] bArr2 = new byte[length2];
        int length3 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            byte[] bArr3 = bArr[i3];
            java.lang.System.arraycopy(bArr3, 0, bArr2, length3, bArr3.length);
            length3 += bArr[i3].length;
        }
        return bArr2;
    }
}
