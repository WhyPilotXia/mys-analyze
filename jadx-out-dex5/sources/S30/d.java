package s30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class d implements s30.InterfaceC1544a {
    public final int a;

    public d(int i) {
        this.a = i;
    }

    @Override // s30.InterfaceC1544a
    public void a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i - this.a;
            bArr2[i] = (byte) ((bArr[i] + b((i2 >= 0 ? bArr2[i2] : (byte) 0) & v60.C1740a.b, (bArr3 != null ? bArr3[i] : (byte) 0) & v60.C1740a.b, ((i2 < 0 || bArr3 == null) ? (byte) 0 : bArr3[i2]) & v60.C1740a.b)) % 256);
        }
    }

    public final int b(int i, int i2, int i3) {
        int i4 = (i + i2) - i3;
        int iAbs = java.lang.Math.abs(i4 - i);
        int iAbs2 = java.lang.Math.abs(i4 - i2);
        int iAbs3 = java.lang.Math.abs(i4 - i3);
        return (iAbs > iAbs2 || iAbs > iAbs3) ? iAbs2 <= iAbs3 ? i2 : i3 : i;
    }
}
