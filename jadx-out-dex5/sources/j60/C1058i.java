package j60;

/* renamed from: j60.i, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1058i {
    public static final j60.C1051b g = new j60.C1051b(0);
    public static final j60.C1053d h = new j60.C1053d(0);
    public final e60.n0 a;
    public final j60.InterfaceC1059j b;
    public final h60.AbstractC0997i c;
    public final e60.V d;
    public final e60.T e;
    public final e60.I f;

    public C1058i(e60.n0 n0Var, j60.InterfaceC1059j interfaceC1059j, h60.AbstractC0997i abstractC0997i) {
        this.a = n0Var;
        this.d = n0Var.m1();
        this.e = n0Var.k1();
        this.b = interfaceC1059j;
        this.c = abstractC0997i;
        this.f = new e60.I();
    }

    public static j60.AbstractC1052c a(j60.AbstractC1052c abstractC1052c, j60.C1055f c1055f) {
        return c1055f != null ? abstractC1052c.g(c1055f) : abstractC1052c;
    }

    public static boolean d(j60.AbstractC1056g abstractC1056g, j60.AbstractC1056g abstractC1056g2) {
        if (abstractC1056g == null && abstractC1056g2 == null) {
            return true;
        }
        return (abstractC1056g == null || abstractC1056g2 == null || !abstractC1056g.c().w(abstractC1056g2.c())) ? false : true;
    }

    public static j60.C1055f e(j60.C1053d c1053d, int i) {
        if (i < c1053d.p()) {
            return c1053d.k(i);
        }
        return null;
    }

    public static j60.C1055f k(j60.C1055f c1055f, j60.C1055f c1055f2, j60.C1055f c1055f3) {
        if (c1055f == null || (c1055f2 != null && c1055f2.compareTo(c1055f) < 0)) {
            c1055f = c1055f2;
        }
        return c1055f != null ? (c1055f3 == null || c1055f3.compareTo(c1055f) >= 0) ? c1055f : c1055f3 : c1055f3;
    }

    public static j60.C1054e l(j60.AbstractC1052c abstractC1052c) {
        if (abstractC1052c == null) {
            return null;
        }
        return abstractC1052c.b;
    }

    public static j60.C1053d m(j60.C1053d c1053d) {
        return c1053d != null ? c1053d : h;
    }

    public static boolean n(j60.C1055f c1055f, j60.C1055f c1055f2) {
        if (c1055f == null && c1055f2 == null) {
            return true;
        }
        return (c1055f == null || c1055f2 == null || !e60.AbstractC0782b.C(c1055f.Q0(), c1055f2.Q0())) ? false : true;
    }

    public static boolean o(j60.C1055f c1055f, j60.C1055f c1055f2) {
        if (c1055f == null && c1055f2 == null) {
            return true;
        }
        return (c1055f == null || c1055f2 == null || !e60.AbstractC0782b.C(c1055f, c1055f2)) ? false : true;
    }

    public static j60.C1055f p(j60.C1055f c1055f, j60.C1055f c1055f2) {
        if (o(c1055f, c1055f2)) {
            return c1055f2;
        }
        return null;
    }

    public final void b(j60.C1051b c1051b, int i, j60.AbstractC1056g abstractC1056g) throws java.io.IOException {
        if (abstractC1056g == null) {
            return;
        }
        if (abstractC1056g instanceof j60.AbstractC1052c) {
            c1051b.o(i, ((j60.AbstractC1052c) abstractC1056g).f(this.e));
        } else {
            c1051b.o(i, abstractC1056g.c());
        }
    }

    public final j60.C1051b c(j60.AbstractC1052c abstractC1052c) {
        return abstractC1052c == null ? g : abstractC1052c instanceof j60.C1051b ? (j60.C1051b) abstractC1052c : ((j60.C1053d) abstractC1052c).q();
    }

    public final j60.AbstractC1052c f(int i, j60.AbstractC1052c abstractC1052c, j60.AbstractC1052c abstractC1052c2, j60.AbstractC1052c abstractC1052c3) throws java.io.IOException {
        j60.AbstractC1052c abstractC1052cH = ((abstractC1052c instanceof j60.C1051b) || (abstractC1052c2 instanceof j60.C1051b) || (abstractC1052c3 instanceof j60.C1051b)) ? h(i, c(abstractC1052c), c(abstractC1052c2), c(abstractC1052c3)) : i(i, (j60.C1053d) abstractC1052c, (j60.C1053d) abstractC1052c2, (j60.C1053d) abstractC1052c3);
        abstractC1052cH.b = j(l(abstractC1052c), l(abstractC1052c2), l(abstractC1052c3));
        return abstractC1052cH;
    }

    public j60.C1057h g(j60.C1057h c1057h, j60.C1057h c1057h2, j60.C1057h c1057h3) throws java.io.IOException {
        try {
            j60.AbstractC1052c abstractC1052cF = f(0, c1057h.h(), c1057h2.h(), c1057h3.h());
            this.e.flush();
            return j60.C1057h.l(abstractC1052cF, this.d);
        } finally {
            this.d.close();
            this.e.close();
        }
    }

    public final j60.AbstractC1052c h(int i, j60.C1051b c1051b, j60.C1051b c1051b2, j60.C1051b c1051b3) throws java.io.IOException {
        j60.C1051b c1051b4 = new j60.C1051b(i * 2);
        for (int i2 = 0; i2 < 256; i2++) {
            j60.AbstractC1056g abstractC1056gM = c1051b.m(i2);
            j60.AbstractC1056g abstractC1056gM2 = c1051b2.m(i2);
            j60.AbstractC1056g abstractC1056gM3 = c1051b3.m(i2);
            if (d(abstractC1056gM2, abstractC1056gM3)) {
                b(c1051b4, i2, abstractC1056gM2);
            } else if (d(abstractC1056gM, abstractC1056gM2)) {
                b(c1051b4, i2, abstractC1056gM3);
            } else if (d(abstractC1056gM, abstractC1056gM3)) {
                b(c1051b4, i2, abstractC1056gM2);
            } else {
                this.f.O0(i, i2);
                c1051b4.p(i2, f(i + 1, j60.C1051b.n(abstractC1056gM, this.f, this.d), j60.C1051b.n(abstractC1056gM2, this.f, this.d), j60.C1051b.n(abstractC1056gM3, this.f, this.d)));
            }
        }
        return c1051b4.l(this.f, this.d);
    }

    public final j60.AbstractC1052c i(int i, j60.C1053d c1053d, j60.C1053d c1053d2, j60.C1053d c1053d3) throws java.io.IOException {
        j60.C1053d c1053dM = m(c1053d);
        j60.C1053d c1053dM2 = m(c1053d2);
        j60.C1053d c1053dM3 = m(c1053d3);
        j60.AbstractC1052c c1053d4 = new j60.C1053d(i * 2);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i2 >= c1053dM.p() && i3 >= c1053dM2.p() && i4 >= c1053dM3.p()) {
                return c1053d4;
            }
            j60.C1055f c1055fE = e(c1053dM, i2);
            j60.C1055f c1055fE2 = e(c1053dM2, i3);
            j60.C1055f c1055fE3 = e(c1053dM3, i4);
            j60.C1055f c1055fK = k(c1055fE, c1055fE2, c1055fE3);
            j60.C1055f c1055fP = p(c1055fK, c1055fE);
            j60.C1055f c1055fP2 = p(c1055fK, c1055fE2);
            j60.C1055f c1055fP3 = p(c1055fK, c1055fE3);
            c1053d4 = n(c1055fP2, c1055fP3) ? a(c1053d4, c1055fP2) : n(c1055fP, c1055fP2) ? a(c1053d4, c1055fP3) : n(c1055fP, c1055fP3) ? a(c1053d4, c1055fP2) : a(c1053d4, this.b.a(c1055fP, c1055fP2, c1055fP3, this.d, this.e));
            if (c1055fP != null) {
                i2++;
            }
            if (c1055fP2 != null) {
                i3++;
            }
            if (c1055fP3 != null) {
                i4++;
            }
        }
    }

    public final j60.C1054e j(j60.C1054e c1054e, j60.C1054e c1054e2, j60.C1054e c1054e3) throws java.io.IOException {
        if (c1054e == null && c1054e2 == null && c1054e3 == null) {
            return null;
        }
        e60.M mQ = q(c1054e);
        e60.M mQ2 = q(c1054e2);
        e60.M mQ3 = q(c1054e3);
        this.e.flush();
        h60.AbstractC0998j abstractC0998jF = this.c.f(this.a, true);
        if (abstractC0998jF instanceof h60.AbstractC1007s) {
            ((h60.AbstractC1007s) abstractC0998jF).n(mQ);
        }
        if (abstractC0998jF.g(mQ2, mQ3)) {
            return j60.C1060k.b0(e60.C0780a.c(""), abstractC0998jF.e(), this.d).b;
        }
        throw new j60.l(c1054e, c1054e2, c1054e3);
    }

    public final e60.M q(j60.C1054e c1054e) throws java.io.IOException {
        j60.C1053d c1053d = new j60.C1053d(0);
        c1053d.b = c1054e;
        return c1053d.f(this.e);
    }

    public C1058i(e60.n0 n0Var) {
        this(n0Var, new j60.C1050a(), h60.AbstractC0997i.d);
    }
}
