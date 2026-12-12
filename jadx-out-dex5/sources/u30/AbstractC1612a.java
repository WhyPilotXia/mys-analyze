package u30;

/* renamed from: u30.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1612a {
    public final int a;
    public final int b;
    public final boolean c;

    public AbstractC1612a(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public static int l(java.io.InputStream inputStream, int i) throws java.io.IOException {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = inputStream.read();
            if (i4 < 0) {
                throw new java.io.IOException("PNM: Unexpected EOF");
            }
            i2 = (i2 << 8) | i4;
        }
        return i2;
    }

    public static int m(int i, float f, int i2) throws java.io.IOException {
        if (i < 0) {
            throw new java.io.IOException("Negative pixel values are invalid in PNM files");
        }
        if (i > i2) {
            i = 0;
        }
        return (int) (((i * f) / i2) + 0.5f);
    }

    public abstract int a();

    public abstract Z20.f.a b();

    public abstract Z20.d c();

    public abstract java.lang.String d();

    public abstract java.lang.String e();

    public abstract int f();

    public abstract int g(java.io.InputStream inputStream) throws java.io.IOException;

    public abstract int h(u30.n nVar) throws java.io.IOException;

    public abstract boolean i();

    public void j() {
    }

    public void k(b30.j jVar, java.io.InputStream inputStream) throws java.io.IOException {
        if (this.c) {
            for (int i = 0; i < this.b; i++) {
                for (int i2 = 0; i2 < this.a; i2++) {
                    jVar.j(i2, i, g(inputStream));
                }
                j();
            }
            return;
        }
        u30.n nVar = new u30.n(inputStream);
        for (int i3 = 0; i3 < this.b; i3++) {
            for (int i4 = 0; i4 < this.a; i4++) {
                jVar.j(i4, i3, h(nVar));
            }
            j();
        }
    }
}
