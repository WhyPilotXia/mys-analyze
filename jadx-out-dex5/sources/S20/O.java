package S20;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class O extends S20.AbstractC0322e {
    public static final int[] L = {P30.A.f, 254, 208, 13};
    public static final int M = 7;
    public static final int N = 150;
    public boolean A;
    public final boolean B;
    public final boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final S20.O.b K;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public final S20.A t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public class b {
        public final int[] a;
        public final int[] b;
        public int c;

        public b() {
            this.a = new int[8];
            this.b = new int[8];
        }

        public void a(int i) {
            int i2;
            int i3 = 0;
            boolean z = false;
            while (true) {
                i2 = this.c;
                if (i3 >= i2) {
                    break;
                }
                if (this.a[i3] == i) {
                    int[] iArr = this.b;
                    iArr[i3] = iArr[i3] + 1;
                    z = true;
                }
                i3++;
            }
            if (z) {
                return;
            }
            int[] iArr2 = this.a;
            iArr2[i2] = i;
            this.b[i2] = 1;
            int i4 = i2 + 1;
            this.c = i4;
            if (i4 > iArr2.length - 1) {
                java.lang.System.arraycopy(iArr2, 0, new java.lang.Object[iArr2.length + 8], 0, i4);
            }
        }

        public int b() {
            int i = 0;
            for (int i2 = 0; i2 < this.c; i2++) {
                int[] iArr = this.b;
                if (iArr[i2] > iArr[i]) {
                    i = i2;
                }
            }
            return this.a[i];
        }
    }

    public O() {
        super(1, null);
        this.t = new S20.A();
        this.u = true;
        this.B = true;
        this.C = true;
        this.K = new S20.O.b();
    }

    public boolean A() {
        return true;
    }

    public boolean B() {
        return true;
    }

    public boolean C() {
        return this.D;
    }

    public boolean D() {
        return this.G;
    }

    public void E(int i) {
        this.s = i;
    }

    public void F(int i) {
        this.J = i;
    }

    public void G(int i) {
        this.m = i;
    }

    public void H(int i) {
        this.o = i;
    }

    public void I(int i) {
        this.k = i;
    }

    public void J(int i) {
        this.p = i;
    }

    public void K(int i) {
        this.i = i;
    }

    public void L(int i) {
        this.r = i;
    }

    public void M(int i) {
        this.h = i;
    }

    public void N(int i) {
        this.j = i;
    }

    public void O(int i) {
        this.q = i;
    }

    public void P(int i) {
        this.n = i;
    }

    public void Q(int i) {
        this.l = i;
    }

    public void R(int i) {
        this.g = i;
    }

    public void S(boolean z) {
        this.A = z;
    }

    public void T(int i) {
        this.z = i;
    }

    public void U(boolean z) {
        this.u = z;
    }

    public void V(boolean z) {
        this.E = z;
    }

    public void W(boolean z) {
        this.H = z;
    }

    public void X(boolean z) {
        this.F = z;
    }

    public void Y(boolean z) {
        this.G = z;
    }

    public void Z(int i) {
        this.I = i;
    }

    public final void a0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        if ((this.f & 16) > 0) {
            int i = this.v;
            S20.C0320c c0320c = S20.u.j;
            outputStream.write(h(i, c0320c));
            outputStream.write(h(this.w, c0320c));
            outputStream.write(h(this.x, c0320c));
            outputStream.write(h(this.y, c0320c));
            outputStream.write(h(this.z, c0320c));
        }
    }

    public final void b0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        if ((this.f & 1) > 0) {
            int iL = this.t.l();
            S20.C0320c c0320c = S20.u.j;
            outputStream.write(h(iL, c0320c));
            outputStream.write(h(this.s, c0320c));
        }
    }

    public final void c0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        int iB = this.K.b();
        int i = this.I;
        S20.C0320c c0320c = S20.u.j;
        outputStream.write(h(i, c0320c));
        outputStream.write(h(0, c0320c));
        outputStream.write(h(iB, c0320c));
        outputStream.write(h(this.J, c0320c));
    }

    public final void d0(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        int i = this.g;
        S20.C0320c c0320c = S20.u.j;
        outputStream.write(h(i, c0320c));
        if ((this.f & 2) != 0) {
            outputStream.write(h(this.h, c0320c));
            outputStream.write(h(this.i, c0320c));
            outputStream.write(h(this.j, c0320c));
            outputStream.write(h(this.k, c0320c));
        }
        outputStream.write(h(this.l, c0320c));
        outputStream.write(h(this.m, c0320c));
        outputStream.write(h(this.n, c0320c));
        outputStream.write(h(this.o, c0320c));
        outputStream.write(h(this.p, c0320c));
        outputStream.write(h(this.q, c0320c));
        outputStream.write(h(this.r, c0320c));
    }

    @Override // S20.AbstractC0322e
    public void o(java.io.OutputStream outputStream) throws S20.G, java.io.IOException {
        int[] iArr = L;
        S20.C0320c c0320c = S20.u.d;
        outputStream.write(i(iArr, c0320c));
        S20.C0320c c0320c2 = S20.u.j;
        outputStream.write(h(7, c0320c2));
        outputStream.write(h(N, c0320c2));
        t();
        outputStream.write(h(this.f, c0320c2));
        a0(outputStream);
        b0(outputStream);
        d0(outputStream);
        c0(outputStream);
        if (this.t.l() > 0) {
            outputStream.write(i(this.t.m(), c0320c));
        }
    }

    public void r(int i) {
        this.K.a(i);
    }

    public void s(int i) {
        this.t.b(i);
    }

    public final void t() {
        if (this.s > 0 || this.t.l() > 0) {
            this.f |= 1;
        }
        if (this.h > 0 || this.i > 0 || this.j > 0 || this.k > 0) {
            this.f |= 2;
        }
        if (this.u) {
            this.f |= 4;
        }
        if (this.z > 0) {
            this.f |= 16;
        }
        if (this.A) {
            this.f |= 32;
        }
        int i = this.f;
        this.f = i | 192;
        if (this.D) {
            this.f = i | 448;
        }
        if (this.E) {
            this.f |= 512;
        }
        if (this.F) {
            this.f |= 1024;
        }
        if (this.G) {
            this.f |= 2048;
        }
        if (this.H) {
            this.f |= 4096;
        }
    }

    public int u() {
        return this.y;
    }

    public int v() {
        return this.K.b();
    }

    public boolean w() {
        return this.u;
    }

    public boolean x() {
        return this.E;
    }

    public boolean y() {
        return this.H;
    }

    public boolean z() {
        return this.F;
    }
}
