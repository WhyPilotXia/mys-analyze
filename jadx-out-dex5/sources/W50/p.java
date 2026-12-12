package W50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p extends org.eclipse.jgit.transport.C1320c0 {
    public static final int A = 15;
    public static final int B = 12;
    public static final int C = -3841;
    public static final int D = 4095;
    public static final int t = 1;
    public static final int u = 2;
    public static final int v = 4;
    public static final int w = 8;
    public static final int x = 3;
    public static final int y = 5;
    public static final int z = 8;
    public e60.M p;
    public int q;
    public int r;
    public W50.f.a s;

    public p(e60.AbstractC0782b abstractC0782b, int i) {
        super(abstractC0782b);
        this.q = i << 5;
    }

    public final void A1(e60.M m) {
        this.p = m;
    }

    public final void B1(int i) {
        this.q = (i << 12) | (this.q & 4095);
    }

    public final void C1() {
        this.q |= 4;
    }

    public final void D1() {
        this.q |= 8;
    }

    public final void E1(int i) {
        this.q = ((i & 15) << 8) | this.q;
    }

    public final void F1(int i) {
        this.q = ((i & 15) << 8) | (this.q & C);
    }

    public final void G1(int i) {
        this.r = i;
    }

    public final void H1() {
        this.q |= 1;
    }

    public final void I1(int i) {
        V0(i);
    }

    public final boolean J1() {
        return S0() == 1;
    }

    @Override // org.eclipse.jgit.transport.C1320c0
    public final int U0() {
        return (this.q >> 5) & 7;
    }

    public final void Z0() {
        this.q &= 4095;
    }

    public final void a1() {
        this.p = null;
        W50.f.a aVar = this.s;
        if (aVar != null) {
            aVar.clear();
            this.s.enqueue();
            this.s = null;
        }
    }

    public final void b1(int i) {
        this.q = (~((i & 15) << 8)) & this.q;
    }

    public void c1() {
        this.q &= -2;
    }

    public final boolean d1() {
        return (this.q & 3) == 3;
    }

    public final int e1() {
        return this.r;
    }

    public final int f1() {
        return i1();
    }

    public final W50.p g1() {
        e60.M m = this.p;
        if (m instanceof W50.p) {
            return (W50.p) m;
        }
        return null;
    }

    public final e60.M h1() {
        return this.p;
    }

    public final int i1() {
        return this.q >>> 12;
    }

    public final int j1() {
        return (this.q >>> 8) & 15;
    }

    public final int k1() {
        if (r1()) {
            return n1() ? 0 : 1;
        }
        return 2;
    }

    public final int l1() {
        return this.r;
    }

    public final int m1() {
        return Q0();
    }

    public final boolean n1() {
        return this.p != null;
    }

    public final boolean o1() {
        return (this.q & 4) != 0;
    }

    public final boolean p1() {
        return (this.q & 8) != 0;
    }

    public final boolean q1(int i) {
        return ((i << 8) & this.q) != 0;
    }

    public final boolean r1() {
        return (this.q & 1) != 0;
    }

    public final boolean s1() {
        return 1 < S0();
    }

    public final void t1() {
        W0(1L);
    }

    @Override // e60.AbstractC0782b
    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("ObjectToPack[");
        sb.append(e60.C0805v.g(U0()));
        sb.append(org.eclipse.jgit.transport.M.c);
        sb.append(Q());
        if (J1()) {
            sb.append(" wantWrite");
        }
        if (r1()) {
            sb.append(" reuseAsIs");
        }
        if (o1()) {
            sb.append(" doNotDelta");
        }
        if (p1()) {
            sb.append(" edge");
        }
        if (i1() > 0) {
            sb.append(" depth=");
            sb.append(i1());
        }
        if (n1()) {
            if (g1() != null) {
                sb.append(" base=inpack:");
                sb.append(g1().Q());
            } else {
                sb.append(" base=edge:");
                sb.append(h1().Q());
            }
        }
        if (s1()) {
            sb.append(" offset=");
            sb.append(S0());
        }
        sb.append("]");
        return sb.toString();
    }

    public final W50.f.a u1() {
        W50.f.a aVar = this.s;
        if (aVar != null) {
            this.s = null;
        }
        return aVar;
    }

    public void v1(W50.y yVar) {
    }

    public final void w1(W50.f.a aVar) {
        this.s = aVar;
    }

    public final void x1(int i) {
        this.r = i;
    }

    public final void y1(int i) {
        B1(i);
    }

    public final void z1(boolean z2) {
        if (z2) {
            this.q |= 2;
        } else {
            this.q &= -3;
        }
    }
}
