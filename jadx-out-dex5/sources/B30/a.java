package B30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a extends java.io.InputStream {
    public final java.io.InputStream a;
    public final java.nio.ByteOrder b;
    public int c;
    public int d;
    public long e;

    public a(java.io.InputStream inputStream, java.nio.ByteOrder byteOrder) {
        this.a = inputStream;
        this.b = byteOrder;
    }

    public void a() {
        this.d = 0;
    }

    public long b() {
        return this.e;
    }

    public final int c(int i) throws java.io.IOException {
        if (i < 8) {
            if (this.d == 0) {
                this.c = this.a.read();
                this.d = 8;
                this.e++;
            }
            int i2 = this.d;
            if (i > i2) {
                throw new java.io.IOException("BitInputStream: can't read bit fields across bytes");
            }
            int i3 = i2 - i;
            this.d = i3;
            int i4 = this.c >> i3;
            switch (i) {
                case 1:
                    return i4 & 1;
                case 2:
                    return i4 & 3;
                case 3:
                    return i4 & 7;
                case 4:
                    return i4 & 15;
                case 5:
                    return i4 & 31;
                case 6:
                    return i4 & 63;
                case 7:
                    return i4 & 127;
            }
        }
        if (this.d > 0) {
            throw new java.io.IOException("BitInputStream: incomplete bit read");
        }
        if (i == 8) {
            this.e++;
            return this.a.read();
        }
        if (this.b == java.nio.ByteOrder.BIG_ENDIAN) {
            if (i == 16) {
                this.e += 2;
                return (this.a.read() << 8) | this.a.read();
            }
            if (i == 24) {
                this.e += 3;
                return (this.a.read() << 16) | (this.a.read() << 8) | this.a.read();
            }
            if (i == 32) {
                this.e += 4;
                return (this.a.read() << 24) | (this.a.read() << 16) | (this.a.read() << 8) | this.a.read();
            }
        } else {
            if (i == 16) {
                this.e += 2;
                return this.a.read() | (this.a.read() << 8);
            }
            if (i == 24) {
                this.e += 3;
                return this.a.read() | (this.a.read() << 8) | (this.a.read() << 16);
            }
            if (i == 32) {
                this.e += 4;
                return this.a.read() | (this.a.read() << 8) | (this.a.read() << 16) | (this.a.read() << 24);
            }
        }
        throw new java.io.IOException("BitInputStream: unknown error");
    }

    @Override // java.io.InputStream
    public int read() throws java.io.IOException {
        if (this.d <= 0) {
            return this.a.read();
        }
        throw new java.io.IOException("BitInputStream: incomplete bit read");
    }
}
