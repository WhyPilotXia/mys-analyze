package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e0 extends e60.U {
    public final int a;
    public final long b;
    public final long c;
    public final int d;
    public final T50.G e;
    public final T50.AbstractC0348p f;

    public e0(int i, long j, long j2, int i2, T50.G g, T50.AbstractC0348p abstractC0348p) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = i2;
        this.e = g;
        this.f = abstractC0348p;
    }

    @Override // e60.U
    public byte[] e() throws H50.C0257s {
        throw new H50.C0257s();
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
        T50.M mG = this.f.g();
        try {
            try {
                T50.f0 f0Var = new T50.f0(this.e, this.c + this.d, mG);
                return new e60.W.a(this.a, this.b, new java.io.BufferedInputStream(new java.util.zip.InflaterInputStream(f0Var, f0Var.a.k1(), 8192), 8192));
            } catch (java.io.IOException unused) {
                e60.W wJ = mG.X(this.e.E(mG).c(this.c), this.a).j();
                mG.close();
                return wJ;
            }
        } catch (java.lang.Throwable th) {
            if (mG != null) {
                mG.close();
            }
            throw th;
        }
    }
}
