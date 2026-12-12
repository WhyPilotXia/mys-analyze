package s30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f implements s30.InterfaceC1544a {
    @Override // s30.InterfaceC1544a
    public void a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Z20.h, java.io.IOException {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr3 != null) {
                bArr2[i] = (byte) ((bArr[i] + bArr3[i]) % 256);
            } else {
                bArr2[i] = bArr[i];
            }
        }
    }
}
