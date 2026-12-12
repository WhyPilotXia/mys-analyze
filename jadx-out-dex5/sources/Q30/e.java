package q30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e {
    public final boolean a;
    public int b;
    public byte c;

    public e(boolean z) {
        this.a = z;
    }

    public void a(java.io.InputStream inputStream, byte[] bArr) throws Z20.h, java.io.IOException {
        int i = 0;
        if (!this.a) {
            while (i < bArr.length) {
                int i2 = inputStream.read(bArr, i, bArr.length - i);
                if (i2 < 0) {
                    throw new Z20.h("Premature end of file reading image data");
                }
                i += i2;
            }
            return;
        }
        int iMin = java.lang.Math.min(this.b, bArr.length);
        java.util.Arrays.fill(bArr, 0, iMin, this.c);
        this.b -= iMin;
        while (iMin < bArr.length) {
            byte bR = b30.C0522d.r("RleByte", inputStream, "Error reading image data");
            if ((bR & 192) == 192) {
                this.b = bR & 63;
                this.c = b30.C0522d.r("RleValue", inputStream, "Error reading image data");
            } else {
                this.b = 1;
                this.c = bR;
            }
            int iMin2 = java.lang.Math.min(this.b, bArr.length - iMin);
            int i3 = iMin + iMin2;
            java.util.Arrays.fill(bArr, iMin, i3, this.c);
            this.b -= iMin2;
            iMin = i3;
        }
    }
}
