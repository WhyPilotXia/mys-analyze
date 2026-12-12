package F30;

/* renamed from: F30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0231c extends F30.C0229a {
    public C0231c(java.lang.String str, int i, int i2, A30.s sVar) {
        super(str, i, C30.a.e, i2, sVar);
    }

    public byte[] f(java.nio.ByteOrder byteOrder, java.lang.String... strArr) throws Z20.i {
        return C30.a.e.f(strArr, byteOrder);
    }

    public java.lang.String[] g(java.nio.ByteOrder byteOrder, byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < bArr.length - 1; i2++) {
            if (bArr[i2] == 0) {
                i++;
            }
        }
        java.lang.String[] strArr = new java.lang.String[i + 1];
        strArr[0] = "";
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < bArr.length; i5++) {
            if (bArr[i5] == 0) {
                strArr[i4] = new java.lang.String(bArr, i3, i5 - i3, java.nio.charset.StandardCharsets.UTF_8);
                i4++;
                i3 = i5 + 1;
            }
        }
        if (i3 < bArr.length) {
            strArr[i4] = new java.lang.String(bArr, i3, bArr.length - i3, java.nio.charset.StandardCharsets.UTF_8);
        }
        return strArr;
    }
}
