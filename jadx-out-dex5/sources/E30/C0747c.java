package e30;

/* renamed from: e30.c, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0747c extends java.io.OutputStream {
    public final java.io.OutputStream a;
    public final java.nio.ByteOrder b;
    public int c;
    public int d;
    public int e;

    public C0747c(java.io.OutputStream outputStream, java.nio.ByteOrder byteOrder) {
        this.b = byteOrder;
        this.a = outputStream;
    }

    public final void a(int i) throws java.io.IOException {
        this.a.write(i);
        this.e++;
    }

    public void b() throws java.io.IOException {
        int i = this.c;
        if (i > 0) {
            int i2 = this.d & ((1 << i) - 1);
            if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
                this.a.write(i2 << (8 - i));
            } else {
                this.a.write(i2);
            }
        }
        this.c = 0;
        this.d = 0;
    }

    public int c() {
        return this.e + (this.c > 0 ? 1 : 0);
    }

    public void d(int i, int i2) throws java.io.IOException {
        int i3 = i & ((1 << i2) - 1);
        if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
            this.d = i3 | (this.d << i2);
        } else {
            this.d = (i3 << this.c) | this.d;
        }
        this.c += i2;
        while (true) {
            int i4 = this.c;
            if (i4 < 8) {
                return;
            }
            if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
                a((this.d >> (i4 - 8)) & 255);
                this.c -= 8;
            } else {
                a(this.d & 255);
                this.d >>= 8;
                this.c -= 8;
            }
            this.d = ((1 << this.c) - 1) & this.d;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws java.io.IOException {
        d(i, 8);
    }
}
