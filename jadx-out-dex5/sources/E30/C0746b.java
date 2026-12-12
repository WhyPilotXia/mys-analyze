package e30;

/* renamed from: e30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0746b extends java.io.InputStream {
    public final java.io.InputStream a;
    public final java.nio.ByteOrder b;
    public boolean c;
    public long d;
    public int e;
    public int f;

    public C0746b(java.io.InputStream inputStream, java.nio.ByteOrder byteOrder) {
        this.b = byteOrder;
        this.a = inputStream;
    }

    public void a() {
        this.e = 0;
        this.f = 0;
    }

    public long b() {
        return this.d;
    }

    public int c(int i) throws java.io.IOException {
        int i2;
        while (true) {
            int i3 = this.e;
            if (i3 >= i) {
                int i4 = (1 << i) - 1;
                if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
                    i2 = i4 & (this.f >> (i3 - i));
                } else {
                    int i5 = this.f;
                    i2 = i4 & i5;
                    this.f = i5 >> i;
                }
                int i6 = i3 - i;
                this.e = i6;
                this.f = ((1 << i6) - 1) & this.f;
                return i2;
            }
            int i7 = this.a.read();
            if (i7 < 0) {
                if (this.c) {
                    return A20.i.p0;
                }
                return -1;
            }
            int i8 = i7 & 255;
            if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
                this.f = i8 | (this.f << 8);
            } else {
                this.f = (i8 << this.e) | this.f;
            }
            this.d++;
            this.e += 8;
        }
    }

    public void d() {
        this.c = true;
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        return c(8);
    }
}
