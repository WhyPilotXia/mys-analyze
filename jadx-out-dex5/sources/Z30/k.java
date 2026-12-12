package z30;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class k extends b30.q {
    public int h;
    public int i;
    public int j;
    public int k;
    public boolean f = true;
    public G30.l g = null;
    public D30.a l = null;
    public java.lang.Integer m = null;
    public java.lang.Integer n = null;
    public java.lang.Integer o = null;
    public java.lang.Integer p = null;

    public void A(G30.l lVar) {
        this.g = lVar;
    }

    public void B(boolean z) {
        this.f = z;
    }

    public void C(int i, int i2, int i3, int i4) {
        if (i < 0 || i2 < 0) {
            throw new java.lang.IllegalArgumentException("Invalid sub-image specification: negative x and y values not allowed");
        }
        if (i3 <= 0 || i4 <= 0) {
            throw new java.lang.IllegalArgumentException("Invalid sub-image specification width and height must be greater than zero");
        }
        this.h = i;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    public void D(java.lang.Integer num) {
        this.o = num;
    }

    public void E(java.lang.Integer num) {
        this.p = num;
    }

    public void k() {
        this.j = 0;
        this.k = 0;
    }

    public java.lang.Integer l() {
        return this.m;
    }

    public D30.a m() {
        return this.l;
    }

    public java.lang.Integer n() {
        return this.n;
    }

    public G30.l o() {
        return this.g;
    }

    public int p() {
        return this.k;
    }

    public int q() {
        return this.j;
    }

    public int r() {
        return this.h;
    }

    public int s() {
        return this.i;
    }

    public java.lang.Integer t() {
        return this.o;
    }

    public java.lang.Integer u() {
        return this.p;
    }

    public boolean v() {
        return this.f;
    }

    public boolean w() {
        return this.j > 0 && this.k > 0;
    }

    public void x(java.lang.Integer num) {
        this.m = num;
    }

    public void y(D30.a aVar) {
        this.l = aVar;
    }

    public void z(java.lang.Integer num) {
        this.n = num;
    }
}
