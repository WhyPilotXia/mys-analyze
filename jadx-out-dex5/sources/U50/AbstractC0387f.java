package U50;

/* renamed from: U50.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC0387f {
    public final U50.C0408p0 a;
    public final long b;
    public final long c;

    public AbstractC0387f(U50.C0408p0 c0408p0, long j, int i) {
        this.a = c0408p0;
        this.b = j;
        this.c = j + i;
    }

    public final boolean a(U50.C0408p0 c0408p0, long j) {
        return this.a == c0408p0 && this.b <= j && j < this.c;
    }

    public abstract int b(int i, byte[] bArr, int i2, int i3);

    public final int c(long j, byte[] bArr, int i, int i2) {
        return b((int) (j - this.b), bArr, i, i2);
    }

    public abstract int d(int i, java.util.zip.Inflater inflater) throws java.util.zip.DataFormatException;

    public final int e(long j, java.util.zip.Inflater inflater) throws java.util.zip.DataFormatException {
        return d((int) (j - this.b), inflater);
    }

    public final int f() {
        return (int) (this.c - this.b);
    }

    public abstract void g(W50.r rVar, long j, int i) throws java.io.IOException;
}
