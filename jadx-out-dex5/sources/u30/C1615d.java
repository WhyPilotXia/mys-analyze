package u30;

/* renamed from: u30.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1615d extends u30.AbstractC1612a {
    public int d;
    public int e;

    public C1615d(int i, int i2, boolean z) {
        super(i, i2, z);
    }

    @Override // u30.AbstractC1612a
    public int a() {
        return 1;
    }

    @Override // u30.AbstractC1612a
    public Z20.f.a b() {
        return Z20.f.a.BW;
    }

    @Override // u30.AbstractC1612a
    public Z20.d c() {
        return Z20.e.PBM;
    }

    @Override // u30.AbstractC1612a
    public java.lang.String d() {
        return "PBM: portable bitmap fileformat";
    }

    @Override // u30.AbstractC1612a
    public java.lang.String e() {
        return "image/x-portable-bitmap";
    }

    @Override // u30.AbstractC1612a
    public int f() {
        return 1;
    }

    @Override // u30.AbstractC1612a
    public int g(java.io.InputStream inputStream) throws java.io.IOException {
        if (this.e < 1) {
            int i = inputStream.read();
            if (i < 0) {
                throw new java.io.IOException("PBM: Unexpected EOF");
            }
            this.d = i & 255;
            this.e += 8;
        }
        int i2 = this.d;
        int i3 = (i2 >> 7) & 1;
        this.d = i2 << 1;
        this.e--;
        if (i3 == 0) {
            return -1;
        }
        if (i3 == 1) {
            return -16777216;
        }
        throw new java.io.IOException("PBM: bad bit: " + i3);
    }

    @Override // u30.AbstractC1612a
    public int h(u30.n nVar) throws java.lang.NumberFormatException, java.io.IOException {
        int i = java.lang.Integer.parseInt(nVar.d());
        if (i == 0) {
            return -16777216;
        }
        if (i == 1) {
            return -1;
        }
        throw new java.io.IOException("PBM: bad bit: " + i);
    }

    @Override // u30.AbstractC1612a
    public boolean i() {
        return false;
    }

    @Override // u30.AbstractC1612a
    public void j() {
        this.d = 0;
        this.e = 0;
    }
}
