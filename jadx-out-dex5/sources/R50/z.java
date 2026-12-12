package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class z {
    public static final int c = 5;
    public static final int d = 128;
    public static final byte[] e = {32, 94};
    public final java.lang.String a;
    public final java.lang.String b;

    public z(java.lang.String str, e60.M m) {
        this.a = str;
        this.b = m.Q();
    }

    public static e60.X e(java.util.List<m60.F> list) {
        int iMax = 0;
        while (list.size() > 0) {
            iMax = java.lang.Math.max(iMax, list.get(0).l1());
        }
        return new e60.X("Ketch Stage", "tmp@tmp", iMax * 1000, 0);
    }

    public java.util.List<org.eclipse.jgit.transport.M0> a(e60.n0 n0Var, e60.M m, e60.M m2) throws java.io.IOException {
        java.lang.Throwable th = null;
        try {
            m60.O o = new m60.O(n0Var);
            try {
                t60.C1601g c1601g = new t60.C1601g(o.c1());
                try {
                    e60.T tK1 = n0Var.k1();
                    try {
                        if (e60.AbstractC0782b.C(m, e60.M.P0())) {
                            c1601g.b(new t60.C1597c());
                        } else {
                            c1601g.a(o.H2(m));
                        }
                        c1601g.a(o.H2(m2));
                        c1601g.Q1(u60.l.b);
                        c1601g.f2(true);
                        java.util.HashSet hashSet = new java.util.HashSet();
                        while (c1601g.k1()) {
                            if (c1601g.o0(1) == 57344 && !c1601g.U0(e, 2)) {
                                hashSet.add(c1601g.V(1));
                            }
                        }
                        java.util.List<org.eclipse.jgit.transport.M0> listB = b(hashSet, n0Var, tK1);
                        tK1.flush();
                        tK1.close();
                        c1601g.close();
                        o.close();
                        return listB;
                    } finally {
                    }
                } catch (java.lang.Throwable th2) {
                    if (0 == 0) {
                        th = th2;
                    } else if (null != th2) {
                        th.addSuppressed(th2);
                    }
                    c1601g.close();
                    throw th;
                }
            } catch (java.lang.Throwable th3) {
                if (0 == 0) {
                    th = th3;
                } else if (null != th3) {
                    th.addSuppressed(th3);
                }
                o.close();
                throw th;
            }
        } catch (java.lang.Throwable th4) {
            if (0 == 0) {
                throw th4;
            }
            if (null != th4) {
                th.addSuppressed(th4);
            }
            throw null;
        }
    }

    public java.util.List<org.eclipse.jgit.transport.M0> b(java.util.Set<e60.M> set, @A50.b e60.n0 n0Var, @A50.b e60.T t) throws java.io.IOException {
        if (n0Var == null || set.size() <= 5) {
            java.util.ArrayList arrayList = new java.util.ArrayList(set.size());
            java.util.Iterator<e60.M> it = set.iterator();
            while (it.hasNext()) {
                d(arrayList, it.next());
            }
            return arrayList;
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        c(arrayList2, arrayList3, n0Var, set);
        if (t == null || arrayList3.size() <= 1 || arrayList2.size() + arrayList3.size() <= 5) {
            java.util.Iterator<m60.F> it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                d(arrayList2, it2.next().e());
            }
            return arrayList2;
        }
        int size = arrayList3.size();
        e60.M mR = null;
        while (size > 0) {
            int iMax = java.lang.Math.max(0, size + m60.O.B);
            java.util.List<m60.F> listSubList = arrayList3.subList(iMax, size);
            java.util.ArrayList arrayList4 = new java.util.ArrayList(listSubList.size() + 1);
            if (mR != null) {
                arrayList4.add(mR);
            }
            arrayList4.addAll(listSubList);
            e60.C0801q c0801q = new e60.C0801q();
            c0801q.t(listSubList.get(0).z1());
            c0801q.r(arrayList4);
            c0801q.j(e(listSubList));
            c0801q.k(c0801q.c());
            mR = t.r(c0801q);
            size = iMax;
        }
        d(arrayList2, mR);
        return arrayList2;
    }

    public final void c(java.util.List<org.eclipse.jgit.transport.M0> list, java.util.List<m60.F> list2, e60.n0 n0Var, java.util.Set<e60.M> set) throws java.io.IOException {
        try {
            m60.O o = new m60.O(n0Var);
            try {
                o.Q2(false);
                for (e60.M m : set) {
                    m60.J jB2 = o.B2(m);
                    if (jB2 instanceof m60.F) {
                        o.v2((m60.F) jB2);
                    } else {
                        d(list, m);
                    }
                }
                while (true) {
                    m60.F fY2 = o.y2();
                    if (fY2 == null) {
                        o.close();
                        return;
                    } else {
                        list2.add(fY2);
                        o.w2(fY2);
                    }
                }
            } catch (java.lang.Throwable th) {
                o.close();
                throw th;
            }
        } finally {
        }
    }

    public final void d(java.util.List<org.eclipse.jgit.transport.M0> list, e60.M m) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(this.a.length() + this.b.length() + 5);
        sb.append(this.a);
        sb.append(this.b);
        sb.append('.');
        sb.append(java.lang.Integer.toHexString(list.size()));
        list.add(new org.eclipse.jgit.transport.M0(e60.M.P0(), m, sb.toString()));
    }
}
