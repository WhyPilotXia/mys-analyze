package Et;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {

    @D60.l
    public static final Et.d a = new Et.d();
    public static final int b = -862048943;
    public static final int c = 461845907;
    public static final int d = 15;
    public static final int e = 13;
    public static final int f = 5;
    public static final int g = -430675100;

    public static /* synthetic */ int c(Et.d dVar, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return dVar.b(bArr, i);
    }

    public final int a(int i) {
        int i2 = (i ^ (i >>> 16)) * (-2048144789);
        int i3 = (i2 ^ (i2 >>> 13)) * (-1028477387);
        return i3 ^ (i3 >>> 16);
    }

    public final int b(@D60.l byte[] bArr, int i) {
        int iD;
        kotlin.jvm.internal.K.p(bArr, "data");
        int length = bArr.length;
        int i2 = length / 4;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * 4;
            i = (d(i ^ (d((((bArr[i4 + 3] & v60.C1740a.b) << 24) | (((bArr[i4] & v60.C1740a.b) | ((bArr[i4 + 1] & v60.C1740a.b) << 8)) | ((bArr[i4 + 2] & v60.C1740a.b) << 16))) * b, 15) * c), 13) * 5) + g;
        }
        int i5 = i2 * 4;
        int i6 = length - i5;
        if (i6 == 1) {
            iD = d((bArr[i5] & v60.C1740a.b) * b, 15);
        } else {
            if (i6 != 2) {
                if (i6 == 3) {
                    iD = d(((bArr[i5] & v60.C1740a.b) ^ (((bArr[i5 + 2] & v60.C1740a.b) << 16) ^ ((bArr[i5 + 1] & v60.C1740a.b) << 8))) * b, 15);
                }
                return a(i ^ length);
            }
            iD = d(((bArr[i5] & v60.C1740a.b) ^ ((bArr[i5 + 1] & v60.C1740a.b) << 8)) * b, 15);
        }
        i ^= iD * c;
        return a(i ^ length);
    }

    public final int d(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }
}
