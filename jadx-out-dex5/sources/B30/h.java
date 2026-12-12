package b30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h extends java.io.OutputStream {
    public final byte[] a;
    public int b;

    public h(int i) {
        this.a = new byte[i];
    }

    public int a() {
        return this.b;
    }

    public byte[] b() {
        int i = this.b;
        byte[] bArr = this.a;
        if (i >= bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        int i2 = this.b;
        byte[] bArr = this.a;
        if (i2 < bArr.length) {
            bArr[i2] = (byte) i;
            this.b = i2 + 1;
            return;
        }
        throw new java.io.IOException("Write exceeded expected length (" + this.b + org.slf4j.helpers.c.f + this.a.length + ")");
    }
}
