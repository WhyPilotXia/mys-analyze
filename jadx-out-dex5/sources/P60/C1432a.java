package p60;

/* renamed from: p60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1432a {
    public static final boolean B = true;
    public static final boolean C = true;
    public static final boolean D = false;
    public static final boolean E = false;
    public static final boolean F = true;
    public static final boolean G = false;
    public static final int H = 50;
    public static final int I = 10;
    public static final int J = 1048576;
    public static final int K = 52428800;
    public static final boolean L = false;
    public static final long M = 104857600;
    public static final long N = 52428800;
    public static final int O = 100;
    public static final int P = 2;
    public static final boolean Q = true;
    public static final int R = 100;
    public static final int S = 20000;
    public static final int T = 100;
    public static final int U = 5000;
    public static final int V = 100;
    public static final int W = 90;
    public boolean A;
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public long j;
    public long k;
    public int l;
    public int m;
    public boolean n;
    public long o;
    public int p;
    public java.util.concurrent.Executor q;
    public int r;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public boolean z;

    public C1432a() {
        this.a = -1;
        this.b = true;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = true;
        this.h = 50;
        this.i = 10;
        this.k = N;
        this.l = 100;
        this.m = 52428800;
        this.n = false;
        this.o = M;
        this.r = 2;
        this.s = true;
        this.t = 100;
        this.u = S;
        this.v = 100;
        this.w = 5000;
        this.x = 100;
        this.y = 90;
    }

    public boolean A() {
        return this.b;
    }

    public boolean B() {
        return this.c;
    }

    public boolean C() {
        return this.n;
    }

    public void D(int i) {
        this.m = i;
    }

    public void E(int i) {
        this.t = i;
    }

    public void F(int i) {
        this.w = i;
    }

    public void G(int i) {
        this.x = i;
    }

    public void H(int i) {
        this.y = i;
    }

    public void I(int i) {
        this.u = i;
    }

    public void J(int i) {
        this.v = i;
    }

    public void K(boolean z) {
        this.s = z;
    }

    public void L(int i) {
        this.a = i;
    }

    public void M(boolean z) {
        this.z = z;
    }

    public void N(boolean z) {
        this.f = z;
    }

    public void O(int i) {
        this.l = i;
    }

    public void P(long j) {
        this.k = j;
    }

    public void Q(boolean z) {
        this.g = z;
    }

    public void R(long j) {
        this.j = j;
    }

    public void S(int i) {
        if (i <= 2) {
            Q(false);
        } else {
            this.i = i;
        }
    }

    public void T(java.util.concurrent.Executor executor) {
        this.q = executor;
    }

    public void U(int i) {
        this.r = i;
    }

    public void V(int i) {
        this.h = i;
    }

    public void W(long j) {
        this.o = j;
    }

    public void X(boolean z) {
        this.d = z;
    }

    public void Y(boolean z) {
        this.e = z;
    }

    public void Z(boolean z) {
        this.b = z;
    }

    public boolean a(long j) {
        return C() && j > s();
    }

    public void a0(boolean z) {
        this.c = z;
    }

    public void b(e60.r rVar) {
        V(rVar.s(e60.C0802s.m, e60.C0802s.q1, r()));
        S(rVar.s(e60.C0802s.m, e60.C0802s.x1, o()));
        R(rVar.u(e60.C0802s.m, e60.C0802s.y1, n()));
        P(rVar.u(e60.C0802s.m, e60.C0802s.o1, m()));
        O(rVar.s(e60.C0802s.m, e60.C0802s.n1, l()));
        L(rVar.s(e60.C0802s.m, e60.C0802s.q0, rVar.s(e60.C0802s.a, e60.C0802s.q0, j())));
        U(rVar.s(e60.C0802s.m, e60.C0802s.r0, q()));
        D(rVar.s(e60.C0802s.a, e60.C0802s.f1, c()));
        c0(rVar.s(e60.C0802s.m, e60.C0802s.v1, u()));
        Z(rVar.p(e60.C0802s.m, e60.C0802s.s1, A()));
        a0(rVar.p(e60.C0802s.m, e60.C0802s.t1, B()));
        Q(rVar.p(e60.C0802s.m, e60.C0802s.p1, x()));
        M(rVar.p(e60.C0802s.m, e60.C0802s.m1, k()));
        b0(rVar.p(e60.C0802s.m, e60.C0802s.u1, t()));
        K(rVar.p(e60.C0802s.m, e60.C0802s.l1, v()));
        E(rVar.s(e60.C0802s.m, e60.C0802s.g1, d()));
        I(rVar.s(e60.C0802s.m, e60.C0802s.k1, h()));
        J(rVar.s(e60.C0802s.m, e60.C0802s.k1, i()));
        F(rVar.s(e60.C0802s.m, e60.C0802s.h1, e()));
        G(rVar.s(e60.C0802s.m, e60.C0802s.i1, f()));
        H(rVar.s(e60.C0802s.m, e60.C0802s.j1, g()));
        d0(rVar.p(e60.C0802s.m, e60.C0802s.w1, C()));
        W(rVar.u(e60.C0802s.m, e60.C0802s.r1, s()));
    }

    public void b0(boolean z) {
        this.A = z;
    }

    public int c() {
        return this.m;
    }

    public void c0(int i) {
        this.p = i;
    }

    public int d() {
        return this.t;
    }

    public void d0(boolean z) {
        this.n = z;
    }

    public int e() {
        return this.w;
    }

    public int f() {
        return this.x;
    }

    public int g() {
        return this.y;
    }

    public int h() {
        return this.u;
    }

    public int i() {
        return this.v;
    }

    public int j() {
        return this.a;
    }

    public boolean k() {
        return this.z;
    }

    public int l() {
        return this.l;
    }

    public long m() {
        return this.k;
    }

    public long n() {
        return this.j;
    }

    public int o() {
        return this.i;
    }

    public java.util.concurrent.Executor p() {
        return this.q;
    }

    public int q() {
        return this.r;
    }

    public int r() {
        return this.h;
    }

    public long s() {
        return this.o;
    }

    public boolean t() {
        return this.A;
    }

    public java.lang.String toString() {
        return "maxDeltaDepth=" + r() + ", deltaSearchWindowSize=" + o() + ", deltaSearchMemoryLimit=" + n() + ", deltaCacheSize=" + m() + ", deltaCacheLimit=" + l() + ", compressionLevel=" + j() + ", indexVersion=" + q() + ", bigFileThreshold=" + c() + ", threads=" + u() + ", reuseDeltas=" + A() + ", reuseObjects=" + B() + ", deltaCompress=" + x() + ", buildBitmaps=" + v() + ", bitmapContiguousCommitCount=" + d() + ", bitmapRecentCommitCount=" + h() + ", bitmapRecentCommitSpan=" + i() + ", bitmapDistantCommitSpan=" + e() + ", bitmapExcessiveBranchCount=" + f() + ", bitmapInactiveBranchAge=" + g() + ", singlePack=" + t();
    }

    public int u() {
        return this.p;
    }

    public boolean v() {
        return this.s;
    }

    public boolean w() {
        return this.f;
    }

    public boolean x() {
        return this.g;
    }

    public boolean y() {
        return this.d;
    }

    public boolean z() {
        return this.e;
    }

    public C1432a(e60.n0 n0Var) {
        this.a = -1;
        this.b = true;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = true;
        this.h = 50;
        this.i = 10;
        this.k = N;
        this.l = 100;
        this.m = 52428800;
        this.n = false;
        this.o = M;
        this.r = 2;
        this.s = true;
        this.t = 100;
        this.u = S;
        this.v = 100;
        this.w = 5000;
        this.x = 100;
        this.y = 90;
        b(n0Var.z());
    }

    public C1432a(e60.r rVar) {
        this.a = -1;
        this.b = true;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = true;
        this.h = 50;
        this.i = 10;
        this.k = N;
        this.l = 100;
        this.m = 52428800;
        this.n = false;
        this.o = M;
        this.r = 2;
        this.s = true;
        this.t = 100;
        this.u = S;
        this.v = 100;
        this.w = 5000;
        this.x = 100;
        this.y = 90;
        b(rVar);
    }

    public C1432a(p60.C1432a c1432a) {
        this.a = -1;
        this.b = true;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = true;
        this.h = 50;
        this.i = 10;
        this.k = N;
        this.l = 100;
        this.m = 52428800;
        this.n = false;
        this.o = M;
        this.r = 2;
        this.s = true;
        this.t = 100;
        this.u = S;
        this.v = 100;
        this.w = 5000;
        this.x = 100;
        this.y = 90;
        this.a = c1432a.a;
        this.b = c1432a.b;
        this.c = c1432a.c;
        this.d = c1432a.d;
        this.e = c1432a.e;
        this.f = c1432a.f;
        this.g = c1432a.g;
        this.h = c1432a.h;
        this.i = c1432a.i;
        this.j = c1432a.j;
        this.k = c1432a.k;
        this.l = c1432a.l;
        this.m = c1432a.m;
        this.n = c1432a.n;
        this.o = c1432a.o;
        this.p = c1432a.p;
        this.q = c1432a.q;
        this.r = c1432a.r;
        this.s = c1432a.s;
        this.t = c1432a.t;
        this.u = c1432a.u;
        this.v = c1432a.v;
        this.w = c1432a.w;
        this.x = c1432a.x;
        this.y = c1432a.y;
        this.z = c1432a.z;
        this.A = c1432a.A;
    }
}
