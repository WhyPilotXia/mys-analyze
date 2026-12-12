package u30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l extends u30.AbstractC1612a {
    public final int d;
    public final float e;
    public final int f;

    public l(int i, int i2, boolean z, int i3) throws Z20.h {
        super(i, i2, z);
        if (i3 <= 0) {
            throw new Z20.h("PPM maxVal " + i3 + " is out of range [1;65535]");
        }
        if (i3 <= 255) {
            this.e = 255.0f;
            this.f = 1;
        } else {
            if (i3 > 65535) {
                throw new Z20.h("PPM maxVal " + i3 + " is out of range [1;65535]");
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
        return Z20.f.a.RGB;
    }

    @Override // u30.AbstractC1612a
    public Z20.d c() {
        return Z20.e.PPM;
    }

    @Override // u30.AbstractC1612a
    public java.lang.String d() {
        return "PPM: portable pixmap file format";
    }

    @Override // u30.AbstractC1612a
    public java.lang.String e() {
        return "image/x-portable-pixmap";
    }

    @Override // u30.AbstractC1612a
    public int f() {
        return 3;
    }

    @Override // u30.AbstractC1612a
    public int g(java.io.InputStream inputStream) throws java.io.IOException {
        int iL = u30.AbstractC1612a.l(inputStream, this.f);
        int iL2 = u30.AbstractC1612a.l(inputStream, this.f);
        int iL3 = u30.AbstractC1612a.l(inputStream, this.f);
        int iM = u30.AbstractC1612a.m(iL, this.e, this.d);
        int iM2 = u30.AbstractC1612a.m(iL2, this.e, this.d);
        return (u30.AbstractC1612a.m(iL3, this.e, this.d) & 255) | ((iM & 255) << 16) | (-16777216) | ((iM2 & 255) << 8);
    }

    @Override // u30.AbstractC1612a
    public int h(u30.n nVar) throws java.lang.NumberFormatException, java.io.IOException {
        int i = java.lang.Integer.parseInt(nVar.d());
        int i2 = java.lang.Integer.parseInt(nVar.d());
        int i3 = java.lang.Integer.parseInt(nVar.d());
        int iM = u30.AbstractC1612a.m(i, this.e, this.d);
        int iM2 = u30.AbstractC1612a.m(i2, this.e, this.d);
        return (u30.AbstractC1612a.m(i3, this.e, this.d) & 255) | ((iM & 255) << 16) | (-16777216) | ((iM2 & 255) << 8);
    }

    @Override // u30.AbstractC1612a
    public boolean i() {
        return false;
    }
}
