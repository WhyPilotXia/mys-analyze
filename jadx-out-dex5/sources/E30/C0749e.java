package e30;

/* renamed from: e30.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0749e {
    public static final int k = 4096;
    public final byte[][] a;
    public int b;
    public final int c;
    public int d;
    public final java.nio.ByteOrder e;
    public final e30.C0749e.a f;
    public final int g;
    public final int h;
    public int i;
    public boolean j;

    /* renamed from: e30.e$a */
    public interface a {
        void a(int i);

        void b(int i, int i2);
    }

    public C0749e(int i, java.nio.ByteOrder byteOrder) throws Z20.h {
        this(i, byteOrder, null);
    }

    public final void a(byte[] bArr) {
        int i = this.d;
        if (i < (1 << this.b)) {
            this.a[i] = bArr;
            this.d = i + 1;
        }
        c();
    }

    public final byte[] b(byte[] bArr, byte b) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        java.lang.System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        bArr2[length] = b;
        return bArr2;
    }

    public final void c() {
        int i = 1 << this.b;
        if (this.j) {
            i--;
        }
        if (this.d == i) {
            h();
        }
    }

    public final void d() {
        int i = this.c;
        this.d = (1 << i) + 2;
        this.b = i;
        h();
    }

    public byte[] e(java.io.InputStream inputStream, int i) throws java.io.IOException {
        e30.C0746b c0746b = new e30.C0746b(inputStream, this.e);
        if (this.j) {
            c0746b.d();
        }
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(i);
        d();
        int iG = -1;
        do {
            int iG2 = g(c0746b);
            if (iG2 == this.h) {
                break;
            }
            if (iG2 == this.g) {
                d();
                if (this.i >= i || (iG = g(c0746b)) == this.h) {
                    break;
                }
                m(byteArrayOutputStream, l(iG));
            } else {
                if (j(iG2)) {
                    m(byteArrayOutputStream, l(iG2));
                    a(b(l(iG), f(l(iG2))));
                } else {
                    byte[] bArrB = b(l(iG), f(l(iG)));
                    m(byteArrayOutputStream, bArrB);
                    a(bArrB);
                }
                iG = iG2;
            }
        } while (this.i < i);
        return byteArrayOutputStream.toByteArray();
    }

    public final byte f(byte[] bArr) {
        return bArr[0];
    }

    public final int g(e30.C0746b c0746b) throws java.io.IOException {
        int iC = c0746b.c(this.b);
        e30.C0749e.a aVar = this.f;
        if (aVar != null) {
            aVar.a(iC);
        }
        return iC;
    }

    public final void h() {
        int i = this.b;
        if (i != 12) {
            this.b = i + 1;
        }
    }

    public final void i() throws Z20.h {
        int i = this.c;
        this.b = i;
        int i2 = 1 << (i + 2);
        if (i2 > this.a.length) {
            throw new Z20.h(java.lang.String.format("Invalid Lzw table length [%d]; entries count is [%d]", java.lang.Integer.valueOf(this.a.length), java.lang.Integer.valueOf(i2)));
        }
        for (int i3 = 0; i3 < i2; i3++) {
            this.a[i3] = new byte[]{(byte) i3};
        }
    }

    public final boolean j(int i) {
        return i < this.d;
    }

    public void k() {
        this.j = true;
    }

    public final byte[] l(int i) throws java.io.IOException {
        if (i < this.d && i >= 0) {
            return this.a[i];
        }
        throw new java.io.IOException("Bad Code: " + i + " codes: " + this.d + " code_size: " + this.b + ", table: " + this.a.length);
    }

    public final void m(java.io.OutputStream outputStream, byte[] bArr) throws java.io.IOException {
        outputStream.write(bArr);
        this.i += bArr.length;
    }

    public C0749e(int i, java.nio.ByteOrder byteOrder, e30.C0749e.a aVar) throws Z20.h {
        this.d = -1;
        this.f = aVar;
        this.e = byteOrder;
        this.c = i;
        this.a = new byte[4096][];
        int i2 = 1 << i;
        this.g = i2;
        int i3 = i2 + 1;
        this.h = i3;
        if (aVar != null) {
            aVar.b(i2, i3);
        }
        i();
    }
}
