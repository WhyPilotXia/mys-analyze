package d30;

/* renamed from: d30.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0680b extends java.io.InputStream {
    public final java.io.InputStream a;
    public int b;
    public int c;
    public long d;

    public C0680b(java.io.InputStream inputStream) {
        this.a = inputStream;
    }

    public void a() {
        this.c = 0;
    }

    public long b() {
        return this.d;
    }

    public final int c(int i) throws java.io.IOException {
        if (i > 32) {
            throw new java.io.IOException("BitInputStream: unknown error");
        }
        int i2 = this.c;
        int i3 = 0;
        if (i2 > 0) {
            if (i >= i2) {
                int i4 = ((1 << i2) - 1) & this.b;
                i -= i2;
                this.c = 0;
                i3 = i4;
            } else {
                int i5 = i2 - i;
                this.c = i5;
                i3 = ((1 << i) - 1) & (this.b >> i5);
                i = 0;
            }
        }
        while (i >= 8) {
            int i6 = this.a.read();
            this.b = i6;
            if (i6 < 0) {
                throw new java.io.IOException("couldn't read bits");
            }
            this.d++;
            i3 = (i6 & 255) | (i3 << 8);
            i -= 8;
        }
        if (i <= 0) {
            return i3;
        }
        int i7 = this.a.read();
        this.b = i7;
        if (i7 < 0) {
            throw new java.io.IOException("couldn't read bits");
        }
        this.d++;
        int i8 = 8 - i;
        this.c = i8;
        return (i3 << i) | (((1 << i) - 1) & (i7 >> i8));
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.c <= 0) {
            return this.a.read();
        }
        throw new java.io.IOException("BitInputStream: incomplete bit read");
    }
}
