package org.eclipse.jgit.transport;

/* renamed from: org.eclipse.jgit.transport.c1, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1321c1 extends java.io.OutputStream {
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 1000;
    public static final int h = 65520;
    public static final int i = 5;
    public final java.io.OutputStream a;
    public final byte[] b;
    public int c;

    public C1321c1(int i2, int i3, java.io.OutputStream outputStream) {
        if (i2 <= 0 || i2 > 255) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().h1, java.lang.Integer.valueOf(i2)));
        }
        if (i3 <= 5) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().D8, java.lang.Integer.valueOf(i3), 5));
        }
        if (65520 < i3) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().E8, java.lang.Integer.valueOf(i3), java.lang.Integer.valueOf(h)));
        }
        this.a = outputStream;
        byte[] bArr = new byte[i3];
        this.b = bArr;
        bArr[4] = (byte) i2;
        this.c = 5;
    }

    public void a() throws java.io.IOException {
        if (5 < this.c) {
            b();
        }
    }

    public final void b() throws java.io.IOException {
        org.eclipse.jgit.transport.C1326e0.d(this.b, this.c);
        this.a.write(this.b, 0, this.c);
        this.c = 5;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws java.io.IOException {
        a();
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws java.io.IOException {
        while (i3 > 0) {
            byte[] bArr2 = this.b;
            int length = bArr2.length;
            int i4 = this.c;
            int i5 = length - i4;
            if (i4 != 5 || i5 >= i3) {
                if (i5 == 0) {
                    b();
                }
                int iMin = java.lang.Math.min(i3, i5);
                java.lang.System.arraycopy(bArr, i2, this.b, this.c, iMin);
                this.c += iMin;
                i2 += iMin;
                i3 -= iMin;
            } else {
                org.eclipse.jgit.transport.C1326e0.d(bArr2, bArr2.length);
                this.a.write(this.b, 0, 5);
                this.a.write(bArr, i2, i5);
                i2 += i5;
                i3 -= i5;
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws java.io.IOException {
        if (this.c == this.b.length) {
            b();
        }
        byte[] bArr = this.b;
        int i3 = this.c;
        this.c = i3 + 1;
        bArr[i3] = (byte) i2;
    }
}
