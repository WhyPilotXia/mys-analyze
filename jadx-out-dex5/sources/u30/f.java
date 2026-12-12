package u30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends u30.AbstractC1612a {
    public final int d;
    public final float e;
    public final int f;

    public f(int i, int i2, boolean z, int i3) throws Z20.h {
        super(i, i2, z);
        if (i3 <= 0) {
            throw new Z20.h("PGM maxVal " + i3 + " is out of range [1;65535]");
        }
        if (i3 <= 255) {
            this.e = 255.0f;
            this.f = 1;
        } else {
            if (i3 > 65535) {
                throw new Z20.h("PGM maxVal " + i3 + " is out of range [1;65535]");
            }
            this.e = 65535.0f;
            this.f = 2;
        }
        this.d = i3;
    }

    @Override // u30.AbstractC1612a
    public int a() {
        return this.d;
    }

    @Override // u30.AbstractC1612a
    public Z20.f.a b() {
        return Z20.f.a.GRAYSCALE;
    }

    @Override // u30.AbstractC1612a
    public Z20.d c() {
        return Z20.e.PGM;
    }

    @Override // u30.AbstractC1612a
    public java.lang.String d() {
        return "PGM: portable graymap file format";
    }

    @Override // u30.AbstractC1612a
    public java.lang.String e() {
        return "image/x-portable-graymap";
    }

    @Override // u30.AbstractC1612a
    public int f() {
        return 1;
    }

    @Override // u30.AbstractC1612a
    public int g(java.io.InputStream inputStream) throws java.io.IOException {
        int iM = u30.AbstractC1612a.m(u30.AbstractC1612a.l(inputStream, this.f), this.e, this.d) & 255;
        return iM | (iM << 16) | (-16777216) | (iM << 8);
    }

    @Override // u30.AbstractC1612a
    public int h(u30.n nVar) throws java.io.IOException {
        int iM = u30.AbstractC1612a.m(java.lang.Integer.parseInt(nVar.d()), this.e, this.d) & 255;
        return iM | (iM << 16) | (-16777216) | (iM << 8);
    }

    @Override // u30.AbstractC1612a
    public boolean i() {
        return false;
    }
}
