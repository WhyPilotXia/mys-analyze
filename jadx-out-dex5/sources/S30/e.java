package s30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements s30.InterfaceC1544a {
    public final int a;

    public e(int i) {
        this.a = i;
    }

    @Override // s30.InterfaceC1544a
    public void a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException {
        for (int i = 0; i < bArr.length; i++) {
            int i2 = i - this.a;
            if (i2 >= 0) {
                bArr2[i] = (byte) ((bArr[i] + bArr2[i2]) % 256);
            } else {
                bArr2[i] = bArr[i];
            }
        }
    }
}
