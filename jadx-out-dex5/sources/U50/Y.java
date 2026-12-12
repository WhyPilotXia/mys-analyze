package U50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Y extends e60.U {
    public final int a;
    public final long b;
    public final long c;
    public final int d;
    public final U50.C0408p0 e;
    public final U50.AbstractC0395j f;

    public Y(int i, long j, long j2, int i2, U50.C0408p0 c0408p0, U50.AbstractC0395j abstractC0395j) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = i2;
        this.e = c0408p0;
        this.f = abstractC0395j;
    }

    @Override // e60.U
    public byte[] e() throws H50.C0257s {
        try {
            throw new H50.C0257s(k());
        } catch (java.io.IOException e) {
            throw new H50.C0257s(e);
        }
    }

    @Override // e60.U
    public long g() {
        return this.b;
    }

    @Override // e60.U
    public int h() {
        return this.a;
    }

    @Override // e60.U
    public boolean i() {
        return true;
    }

    @Override // e60.U
    public e60.W j() throws java.io.IOException {
        U50.X0 x0 = new U50.X0(this.f);
        try {
            return new e60.W.a(this.a, this.b, new java.io.BufferedInputStream(new java.util.zip.InflaterInputStream(new U50.C0423x0(this.e, this.c + this.d, x0), x0.w0(), 8192), 8192));
        } catch (java.io.IOException unused) {
            return x0.X(k(), this.a).j();
        }
    }

    public final e60.M k() throws java.io.IOException {
        return this.e.v(this.c);
    }
}
