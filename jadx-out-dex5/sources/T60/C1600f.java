package t60;

/* renamed from: t60.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1600f extends t60.C1601g {
    public static final int v = e60.AbstractC0773A.j.f();
    public boolean t;
    public t60.AbstractC1595a u;

    public C1600f(e60.n0 n0Var) {
        super(n0Var);
    }

    public static boolean y2(t60.AbstractC1595a abstractC1595a) {
        return e60.AbstractC0773A.j.d(abstractC1595a.e);
    }

    public static boolean z2(t60.AbstractC1595a abstractC1595a, t60.AbstractC1595a abstractC1595a2) {
        return abstractC1595a.E(abstractC1595a2, v) == 0;
    }

    public final boolean A2() {
        for (t60.AbstractC1595a abstractC1595a : this.g) {
            if (abstractC1595a.B()) {
                return true;
            }
        }
        return false;
    }

    @Override // t60.C1601g
    public void B1() throws H50.C0247h {
        t60.AbstractC1595a abstractC1595a = this.n;
        for (t60.AbstractC1595a abstractC1595a2 : this.g) {
            if (abstractC1595a2.b == abstractC1595a) {
                int i = abstractC1595a2.d;
                if (i == 0) {
                    abstractC1595a2.C(1);
                } else {
                    abstractC1595a2.b(i);
                    abstractC1595a2.d = 0;
                }
                abstractC1595a2.b = null;
            }
        }
        if (abstractC1595a == this.u) {
            this.u = null;
        }
    }

    public final boolean B2(t60.AbstractC1595a abstractC1595a) throws H50.C0247h {
        for (t60.AbstractC1595a abstractC1595a2 : this.g) {
            if (abstractC1595a2.b != abstractC1595a && !abstractC1595a2.j()) {
                int i = 0;
                do {
                    i++;
                    abstractC1595a2.b(1);
                    int iE = abstractC1595a2.E(abstractC1595a, 0);
                    if (iE == 0) {
                        abstractC1595a2.C(i);
                        return true;
                    }
                    if (iE < 0) {
                        break;
                    }
                } while (!abstractC1595a2.j());
                abstractC1595a2.C(i);
            }
        }
        return false;
    }

    @Override // t60.C1601g
    public t60.AbstractC1595a g1() throws H50.C0247h {
        while (true) {
            t60.AbstractC1595a abstractC1595aV2 = v2();
            if (this.t) {
                return abstractC1595aV2;
            }
            if (!y2(abstractC1595aV2)) {
                return u2(abstractC1595aV2);
            }
            if (!B2(abstractC1595aV2)) {
                return abstractC1595aV2;
            }
            for (t60.AbstractC1595a abstractC1595a : this.g) {
                if (abstractC1595a.b == abstractC1595aV2) {
                    abstractC1595a.C(1);
                    abstractC1595a.b = null;
                }
            }
        }
    }

    @Override // t60.C1601g
    public void i2() throws H50.C0247h {
        t60.AbstractC1595a abstractC1595a = this.n;
        for (t60.AbstractC1595a abstractC1595a2 : this.g) {
            if (abstractC1595a2.b == abstractC1595a) {
                int i = abstractC1595a2.d;
                if (i == 0) {
                    abstractC1595a2.J();
                } else {
                    abstractC1595a2.b(i);
                    abstractC1595a2.d = 0;
                }
                abstractC1595a2.b = null;
            }
        }
        if (abstractC1595a == this.u) {
            this.u = null;
        }
    }

    @Override // t60.C1601g
    public void k2() throws java.io.IOException {
        if (!A2()) {
            return;
        }
        while (true) {
            t60.AbstractC1595a abstractC1595aG1 = g1();
            if (!abstractC1595aG1.g()) {
                this.n = abstractC1595aG1;
                i2();
            } else {
                if (this.j <= 0) {
                    return;
                }
                d();
                B1();
            }
        }
    }

    public final t60.AbstractC1595a u2(t60.AbstractC1595a abstractC1595a) throws H50.C0247h {
        t60.AbstractC1595a abstractC1595a2 = null;
        for (t60.AbstractC1595a abstractC1595a3 : this.g) {
            if (abstractC1595a3.b != abstractC1595a && !abstractC1595a3.g()) {
                while (true) {
                    int iE = abstractC1595a3.E(abstractC1595a, v);
                    if (iE < 0) {
                        abstractC1595a3.d++;
                        abstractC1595a3.C(1);
                        if (abstractC1595a3.g()) {
                            abstractC1595a3.b(abstractC1595a3.d);
                            abstractC1595a3.d = 0;
                            break;
                        }
                    } else if (iE == 0) {
                        abstractC1595a3.b = abstractC1595a;
                        abstractC1595a2 = abstractC1595a3;
                    } else {
                        int i = abstractC1595a3.d;
                        if (i != 0) {
                            abstractC1595a3.b(i);
                            abstractC1595a3.d = 0;
                        }
                    }
                }
            }
        }
        if (abstractC1595a2 == null) {
            return abstractC1595a;
        }
        for (t60.AbstractC1595a abstractC1595a4 : this.g) {
            if (abstractC1595a4.b == abstractC1595a) {
                abstractC1595a4.b = abstractC1595a2;
            }
        }
        if (this.u == null && !x2(abstractC1595a)) {
            this.u = abstractC1595a2;
        }
        return abstractC1595a2;
    }

    public final t60.AbstractC1595a v2() {
        this.t = true;
        t60.AbstractC1595a abstractC1595a = this.g[0];
        int i = 0;
        while (abstractC1595a.g()) {
            i++;
            t60.AbstractC1595a[] abstractC1595aArr = this.g;
            if (i >= abstractC1595aArr.length) {
                break;
            }
            abstractC1595a = abstractC1595aArr[i];
        }
        if (abstractC1595a.g()) {
            return abstractC1595a;
        }
        abstractC1595a.b = abstractC1595a;
        boolean z = false;
        while (true) {
            i++;
            t60.AbstractC1595a[] abstractC1595aArr2 = this.g;
            if (i >= abstractC1595aArr2.length) {
                break;
            }
            t60.AbstractC1595a abstractC1595a2 = abstractC1595aArr2[i];
            if (!abstractC1595a2.g()) {
                int iD = abstractC1595a2.D(abstractC1595a);
                if (iD < 0) {
                    if (this.t && y2(abstractC1595a) && !y2(abstractC1595a2) && z2(abstractC1595a, abstractC1595a2)) {
                        abstractC1595a2.b = abstractC1595a;
                        z = true;
                    } else {
                        this.t = false;
                        abstractC1595a2.b = abstractC1595a2;
                        abstractC1595a = abstractC1595a2;
                    }
                } else if (iD == 0) {
                    abstractC1595a2.b = abstractC1595a;
                } else if (this.t && y2(abstractC1595a2) && !y2(abstractC1595a) && !x2(abstractC1595a) && z2(abstractC1595a2, abstractC1595a)) {
                    for (int i2 = 0; i2 < i; i2++) {
                        t60.AbstractC1595a abstractC1595a3 = this.g[i2];
                        if (abstractC1595a3.b == abstractC1595a) {
                            abstractC1595a3.b = abstractC1595a2;
                        }
                    }
                    abstractC1595a2.b = abstractC1595a2;
                    z = true;
                    abstractC1595a = abstractC1595a2;
                } else {
                    this.t = false;
                }
            }
        }
        if (z && this.t && this.u == null) {
            this.u = abstractC1595a;
        }
        return abstractC1595a;
    }

    public boolean w2() {
        return this.u != null;
    }

    public final boolean x2(t60.AbstractC1595a abstractC1595a) {
        return e60.AbstractC0773A.n.d(abstractC1595a.e);
    }

    public C1600f(@A50.b e60.n0 n0Var, e60.V v2) {
        super(n0Var, v2);
    }

    public C1600f(e60.V v2) {
        super(v2);
    }
}
