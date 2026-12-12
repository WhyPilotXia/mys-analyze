package s30;

/* renamed from: s30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1545b implements s30.InterfaceC1544a {
    public final int a;

    public C1545b(int i) {
        this.a = i;
    }

    @Override // s30.InterfaceC1544a
    public void a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i - this.a;
            bArr2[i] = (byte) ((bArr[i] + ((((i2 >= 0 ? bArr2[i2] : (byte) 0) & v60.C1740a.b) + ((bArr3 != null ? bArr3[i] : (byte) 0) & v60.C1740a.b)) / 2)) % 256);
        }
    }
}
