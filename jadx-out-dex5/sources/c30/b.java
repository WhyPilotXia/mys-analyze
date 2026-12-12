package C30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b extends C30.a {
    public b(int i, java.lang.String str) {
        super(i, str, 1);
    }

    @Override // C30.a
    public java.lang.Object e(z30.f fVar) {
        byte[] bArrD = fVar.d();
        int i = 1;
        for (int i2 = 0; i2 < bArrD.length - 1; i2++) {
            if (bArrD[i2] == 0) {
                i++;
            }
        }
        java.lang.String[] strArr = new java.lang.String[i];
        strArr[0] = "";
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < bArrD.length; i5++) {
            if (bArrD[i5] == 0) {
                strArr[i4] = new java.lang.String(bArrD, i3, i5 - i3, java.nio.charset.StandardCharsets.UTF_8);
                i4++;
                i3 = i5 + 1;
            }
        }
        if (i3 < bArrD.length) {
            strArr[i4] = new java.lang.String(bArrD, i3, bArrD.length - i3, java.nio.charset.StandardCharsets.UTF_8);
        }
        return i == 1 ? strArr[0] : strArr;
    }

    @Override // C30.a
    public byte[] f(java.lang.Object obj, java.nio.ByteOrder byteOrder) throws Z20.i {
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length + 1];
            java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            bArr2[length] = 0;
            return bArr2;
        }
        if (obj instanceof java.lang.String) {
            byte[] bytes = ((java.lang.String) obj).getBytes(java.nio.charset.StandardCharsets.UTF_8);
            int length2 = bytes.length;
            byte[] bArr3 = new byte[length2 + 1];
            java.lang.System.arraycopy(bytes, 0, bArr3, 0, bytes.length);
            bArr3[length2] = 0;
            return bArr3;
        }
        if (!(obj instanceof java.lang.String[])) {
            throw new Z20.i("Unknown data type: " + obj);
        }
        java.lang.String[] strArr = (java.lang.String[]) obj;
        int length3 = 0;
        for (java.lang.String str : strArr) {
            length3 += str.getBytes(java.nio.charset.StandardCharsets.UTF_8).length + 1;
        }
        byte[] bArr4 = new byte[length3];
        int length4 = 0;
        for (java.lang.String str2 : strArr) {
            byte[] bytes2 = str2.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            java.lang.System.arraycopy(bytes2, 0, bArr4, length4, bytes2.length);
            length4 += bytes2.length + 1;
        }
        return bArr4;
    }
}
