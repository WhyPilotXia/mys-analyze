package r30;

/* renamed from: r30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1514a extends b30.C0521c {
    public final int c;
    public final int d;
    public final int e;
    public final byte[] f;
    public final boolean[] g = new boolean[4];
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public C1514a(int i, int i2, int i3, byte[] bArr) {
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = (byte[]) bArr.clone();
        int i4 = 24;
        int i5 = 0;
        while (true) {
            boolean z = true;
            if (i5 >= 4) {
                boolean[] zArr = this.g;
                this.h = zArr[0];
                this.i = zArr[1];
                this.j = zArr[2];
                this.k = zArr[3];
                return;
            }
            int i6 = i2 >> i4;
            i4 -= 8;
            boolean[] zArr2 = this.g;
            if ((i6 & 32) <= 0) {
                z = false;
            }
            zArr2[i5] = z;
            i5++;
        }
    }

    public byte[] o() {
        return (byte[]) this.f.clone();
    }

    public java.io.ByteArrayInputStream p() {
        return new java.io.ByteArrayInputStream(o());
    }

    public boolean[] q() {
        return (boolean[]) this.g.clone();
    }
}
