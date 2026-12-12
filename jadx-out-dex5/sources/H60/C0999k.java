package h60;

/* renamed from: h60.k, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0999k extends h60.C1000l {
    public final int J;

    public C0999k(e60.n0 n0Var, boolean z) {
        super(n0Var, z);
        this.J = 200;
    }

    public static e60.X Z(java.util.List<m60.F> list) {
        java.lang.String simpleName = h60.C0999k.class.getSimpleName();
        java.util.Iterator<m60.F> it = list.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = java.lang.Math.max(iMax, it.next().l1());
        }
        return new e60.X(simpleName, simpleName + "@JGit", new java.util.Date((iMax + 1) * 1000), java.util.TimeZone.getTimeZone("GMT+0000"));
    }

    public final m60.F X(e60.M m, java.util.List<m60.F> list) throws java.io.IOException {
        e60.C0801q c0801q = new e60.C0801q();
        c0801q.t(m);
        c0801q.r(list);
        c0801q.j(Z(list));
        c0801q.k(c0801q.c());
        return m60.F.C1(this.c, c0801q.b());
    }

    public m60.F Y(m60.F f, m60.F f2, int i) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.c.J2();
        this.c.R2(n60.k.e);
        this.c.v2(f);
        this.c.v2(f2);
        while (true) {
            m60.F fY2 = this.c.y2();
            if (fY2 == null) {
                break;
            }
            arrayList.add(fY2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() == 1) {
            return (m60.F) arrayList.get(0);
        }
        if (arrayList.size() >= 200) {
            throw new H50.C0262x(H50.C0262x.a.TOO_MANY_MERGE_BASES, java.text.MessageFormat.format(P50.a.d().i7, 200, f.Q(), f2.Q(), java.lang.Integer.valueOf(arrayList.size())));
        }
        m60.F fX = (m60.F) arrayList.get(0);
        G50.d dVar = this.x;
        boolean z = this.v;
        t60.AbstractC1603i abstractC1603i = this.y;
        this.y = null;
        try {
            this.x = G50.d.E(this.b, fX.z1());
            this.v = true;
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            arrayList2.add(fX);
            for (int i2 = 1; i2 < arrayList.size(); i2++) {
                m60.F f3 = (m60.F) arrayList.get(i2);
                if (i2 >= 200) {
                    throw new H50.C0262x(H50.C0262x.a.TOO_MANY_MERGE_BASES, java.text.MessageFormat.format(P50.a.d().i7, 200, f.Q(), f2.Q(), java.lang.Integer.valueOf(arrayList.size())));
                }
                arrayList2.add(f3);
                m60.F fY = Y(fX, f3, i + 1);
                if (!P(fY == null ? new t60.C1597c() : j(fY.z1()), fX.z1(), f3.z1(), true)) {
                    throw new H50.C0262x(H50.C0262x.a.CONFLICTS_DURING_MERGE_BASE_CALCULATION, java.text.MessageFormat.format(P50.a.d().h7, fX.getName(), f3.getName()));
                }
                fX = X(this.n, arrayList2);
            }
            this.v = z;
            this.x = dVar;
            this.y = abstractC1603i;
            this.q.clear();
            this.r.clear();
            this.p.clear();
            this.o.clear();
            this.s.clear();
            this.t.clear();
            return fX;
        } catch (java.lang.Throwable th) {
            this.v = z;
            this.x = dVar;
            this.y = abstractC1603i;
            this.q.clear();
            this.r.clear();
            this.p.clear();
            this.o.clear();
            this.s.clear();
            this.t.clear();
            throw th;
        }
    }

    @Override // h60.AbstractC0998j
    public m60.F a(m60.F f, m60.F f2) throws java.io.IOException {
        return Y(f, f2, 0);
    }

    public C0999k(e60.n0 n0Var) {
        this(n0Var, false);
    }

    public C0999k(e60.T t, e60.r rVar) {
        super(t, rVar);
        this.J = 200;
    }
}
