package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class B implements java.lang.AutoCloseable {
    public final e60.n0 a;
    public final boolean b;

    public B(e60.n0 n0Var) {
        this(n0Var, false);
    }

    public static B50.B F0(java.io.File file) throws java.io.IOException {
        return I0(file, v60.AbstractC1745f.f);
    }

    public static B50.B I0(java.io.File file, v60.AbstractC1745f abstractC1745f) throws java.io.IOException {
        return new B50.B(new e60.o0().C(abstractC1745f).D(e60.r0.a.g(file, abstractC1745f).d()).F(true).g(), true);
    }

    public static B50.D V() {
        return new B50.D();
    }

    public static B50.K k0() {
        return new B50.K(null);
    }

    public static void shutdown() {
        f60.C0938a.b().shutdownNow();
        i60.C1036b.a();
    }

    public static B50.C0207m w() {
        return new B50.C0207m();
    }

    public static B50.B w2(e60.n0 n0Var) {
        return new B50.B(n0Var);
    }

    public B50.C0217x B() {
        return new B50.C0217x(this.a);
    }

    public B50.g0 B1() {
        return new B50.g0(this.a);
    }

    public B50.h0 E1() {
        return new B50.h0(this.a);
    }

    public B50.i0 F1() {
        return new B50.i0(this.a);
    }

    public B50.k0 H1() {
        return new B50.k0(this.a);
    }

    public B50.O M0() {
        return new B50.O(this.a);
    }

    public B50.l0 O1() {
        return new B50.l0(this.a);
    }

    public B50.C0219z P() {
        return new B50.C0219z(this.a);
    }

    public B50.A Q() {
        return new B50.A(this.a);
    }

    public B50.m0 Q1() {
        return new B50.m0(this.a);
    }

    public e60.n0 R() {
        return this.a;
    }

    public B50.Q R0() {
        return new B50.Q(this.a);
    }

    public B50.S U0() {
        return new B50.S(this.a);
    }

    public B50.U W0() {
        return new B50.U(this.a);
    }

    public B50.J X() {
        return new B50.J(this.a);
    }

    public B50.o0 Y1() {
        return new B50.o0(this.a);
    }

    public B50.C0195a a() {
        return new B50.C0195a(this.a);
    }

    public B50.K a0() {
        return new B50.K(this.a);
    }

    public B50.V a1() {
        return new B50.V(this.a);
    }

    public B50.C0197c b() {
        return new B50.C0197c(this.a);
    }

    public B50.p0 b2() {
        return new B50.p0(this.a);
    }

    public B50.C0199e c() {
        return new B50.C0199e(this.a);
    }

    public B50.W c1() {
        return new B50.W(this.a);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.b) {
            this.a.close();
        }
    }

    public B50.C0200f d() {
        return new B50.C0200f(this.a);
    }

    public B50.C0209o e() {
        return new B50.C0209o(this.a);
    }

    public B50.X e1() {
        return new B50.X(this.a);
    }

    public B50.C0210p f() {
        return new B50.C0210p(this.a);
    }

    public B50.q0 f2() {
        return new B50.q0(this.a);
    }

    public B50.F g() {
        return new B50.F(this.a);
    }

    public B50.Y g1() {
        return new B50.Y(this.a);
    }

    public B50.r0 i2() {
        return new B50.r0(this.a);
    }

    public B50.a0 j() {
        return new B50.a0(this.a);
    }

    public B50.b0 k1() {
        return new B50.b0(this.a);
    }

    public B50.s0 k2() {
        return new B50.s0(this.a);
    }

    public B50.L l0() {
        return new B50.L(this.a);
    }

    public B50.N m0() {
        return new B50.N(this.a);
    }

    public B50.c0 m1() {
        return new B50.c0(this.a);
    }

    public B50.C0201g o() {
        return new B50.C0201g(this.a);
    }

    public B50.C0196b o0() {
        return new B50.C0196b(this.a);
    }

    public B50.G p0() {
        return new B50.G(this.a);
    }

    public B50.C0203i r() {
        return new B50.C0203i(this.a);
    }

    public B50.C0205k s() {
        return new B50.C0205k(this.a);
    }

    public java.lang.String toString() {
        return "Git[" + this.a + "]";
    }

    public B50.d0 u1() {
        return new B50.d0(this.a);
    }

    public B50.C0211q u2() {
        return new B50.C0211q(this.a);
    }

    public B50.Z v0() {
        return new B50.Z(this.a);
    }

    public B50.I v2() {
        return new B50.I(this.a);
    }

    public B50.e0 w0() {
        return new B50.e0(this.a);
    }

    public B50.f0 w1() {
        return new B50.f0(this.a);
    }

    public B50.C0208n x() {
        return new B50.C0208n(this.a);
    }

    public B50.C0216w z() {
        return new B50.C0216w(this.a);
    }

    public B(e60.n0 n0Var, boolean z) {
        java.util.Objects.requireNonNull(n0Var);
        this.a = n0Var;
        this.b = z;
    }
}
