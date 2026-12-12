package m60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class S extends m60.AbstractC1161u {
    public final m60.O g;

    public S(m60.O o) {
        super(o.E1());
        this.g = o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012e  */
    @Override // m60.AbstractC1161u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m60.F a() throws java.io.IOException {
        int i;
        m60.AbstractC1161u c1153l;
        m60.AbstractC1161u t;
        m60.AbstractC1161u c1158q;
        int i2;
        m60.O o = this.g;
        n60.k kVarG1 = o.g1();
        u60.l lVarU1 = o.u1();
        m60.AbstractC1142a abstractC1142a = this.g.j;
        if (kVarG1 == n60.k.e) {
            if (lVarU1 != u60.l.a) {
                throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().e0, lVarU1, kVarG1));
            }
            if (o.E1()) {
                throw new java.lang.IllegalStateException(P50.a.d().w0);
            }
            m60.C1163w c1163w = new m60.C1163w(o);
            m60.O o2 = this.g;
            o2.k = c1163w;
            o2.j = m60.AbstractC1142a.h;
            c1163w.i(abstractC1142a);
            return c1163w.a();
        }
        boolean zG = abstractC1142a.g(4);
        m60.O o3 = this.g;
        m60.L l = m60.L.BOUNDARY;
        boolean zW1 = o3.w1(l);
        if (!zW1 && (this.g instanceof m60.y)) {
            zW1 = true;
        }
        if (zW1 && !zG) {
            zW1 = false;
        }
        m60.C1152k c1152k = abstractC1142a instanceof m60.C1152k ? (m60.C1152k) abstractC1142a : new m60.C1152k(abstractC1142a);
        if (lVarU1 != u60.l.a) {
            if (o.m1()) {
                i = 6;
                i2 = 8;
            } else {
                i = 0;
                i2 = 0;
            }
            kVarG1 = n60.AbstractC1209a.f(new m60.V(o, lVarU1, i2), kVarG1);
        } else {
            i = 0;
        }
        m60.O o4 = this.g;
        o4.j = abstractC1142a;
        if (o4 instanceof m60.InterfaceC1155n) {
            c1153l = new m60.C1154m((m60.InterfaceC1155n) o4, c1152k);
        } else {
            m60.C1140B c1140b = new m60.C1140B(o, c1152k, kVarG1, i);
            if (this.g.w1(l)) {
                c1140b.m = false;
            }
            c1153l = c1140b;
        }
        if ((c1153l.b() & 4) != 0) {
            c1153l = new m60.Q(new m60.C1157p(c1153l));
        }
        m60.O o5 = this.g;
        m60.L l2 = m60.L.TOPO;
        if (o5.w1(l2) && this.g.w1(m60.L.TOPO_KEEP_BRANCH_TOGETHER)) {
            throw new java.lang.IllegalStateException(P50.a.d().d0);
        }
        if (!this.g.w1(l2) || (c1153l.b() & 8) != 0) {
            if (this.g.w1(m60.L.TOPO_KEEP_BRANCH_TOGETHER) && (c1153l.b() & 8) == 0) {
                t = new m60.T(c1153l);
            }
            if (this.g.w1(m60.L.REVERSE)) {
                c1153l = new m60.C1162v(c1153l);
            }
            if (zW1) {
                if (zG) {
                    if (c1152k.n() != null) {
                        c1153l = new m60.C1153l(c1153l);
                    }
                    c1158q = new m60.C1158q(c1153l);
                }
                o.k = c1153l;
                return c1153l.a();
            }
            c1158q = new m60.C1151j(o, c1153l);
            c1153l = c1158q;
            o.k = c1153l;
            return c1153l.a();
        }
        t = new m60.U(c1153l);
        c1153l = t;
        if (this.g.w1(m60.L.REVERSE)) {
        }
        if (zW1) {
        }
        c1153l = c1158q;
        o.k = c1153l;
        return c1153l.a();
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return 0;
    }
}
