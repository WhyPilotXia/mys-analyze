package n20;

/* renamed from: n20.h, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1173h extends java.io.FilterInputStream {
    public final boolean a;
    public final n20.AbstractC1172g b;
    public final byte[] c;

    public C1173h(java.io.InputStream inputStream, n20.AbstractC1172g abstractC1172g, boolean z) {
        super(inputStream);
        this.c = new byte[1];
        this.a = z;
        this.b = abstractC1172g;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws java.io.IOException {
        int i = read(this.c, 0, 1);
        while (i == 0) {
            i = read(this.c, 0, 1);
        }
        if (i <= 0) {
            return -1;
        }
        byte b = this.c[0];
        return b < 0 ? b + 256 : b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        bArr.getClass();
        if (i >= 0 && i2 >= 0) {
            if (i > bArr.length || i + i2 > bArr.length) {
                throw new java.lang.IndexOutOfBoundsException();
            }
            if (i2 == 0) {
                return 0;
            }
            int iQ = 0;
            while (iQ == 0) {
                if (!this.b.l()) {
                    byte[] bArr2 = new byte[this.a ? 4096 : 8192];
                    int i3 = ((java.io.FilterInputStream) this).in.read(bArr2);
                    if (this.a) {
                        this.b.f(bArr2, 0, i3);
                    } else {
                        this.b.c(bArr2, 0, i3);
                    }
                }
                iQ = this.b.q(bArr, i, i2);
            }
            return iQ;
        }
        throw new java.lang.IndexOutOfBoundsException();
    }
}
