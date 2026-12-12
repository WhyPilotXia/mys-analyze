package J60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c extends java.util.ArrayList<H60.j> {
    public c() {
    }

    public boolean A(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            if (it.next().I1(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean B() {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            if (it.next().J1()) {
                return true;
            }
        }
        return false;
    }

    public J60.c C(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().K1(str);
        }
        return this;
    }

    public java.lang.String D() {
        java.lang.StringBuilder sbB = G60.f.b();
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            if (sbB.length() != 0) {
                sbB.append(b60.C0535b.h);
            }
            sbB.append(next.L1());
        }
        return G60.f.q(sbB);
    }

    public boolean E(java.lang.String str) {
        J60.d dVarV = J60.h.v(str);
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            if (it.next().R1(dVarV)) {
                return true;
            }
        }
        return false;
    }

    @javax.annotation.Nullable
    public H60.j F() {
        if (isEmpty()) {
            return null;
        }
        return get(size() - 1);
    }

    public J60.c G() {
        return Z(null, true, false);
    }

    public J60.c H(java.lang.String str) {
        return Z(str, true, false);
    }

    public J60.c I() {
        return Z(null, true, true);
    }

    public J60.c J(java.lang.String str) {
        return Z(str, true, true);
    }

    public J60.c K(java.lang.String str) {
        return J60.i.a(this, J60.i.d(str, this));
    }

    public java.lang.String L() {
        java.lang.StringBuilder sbB = G60.f.b();
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            if (sbB.length() != 0) {
                sbB.append(b60.C0535b.h);
            }
            sbB.append(next.O());
        }
        return G60.f.q(sbB);
    }

    public J60.c M() {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(it.next().h2());
        }
        return new J60.c(linkedHashSet);
    }

    public J60.c N(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().i2(str);
        }
        return this;
    }

    public J60.c O() {
        return Z(null, false, false);
    }

    public J60.c R(java.lang.String str) {
        return Z(str, false, false);
    }

    public J60.c S() {
        return Z(null, false, true);
    }

    public J60.c T(java.lang.String str) {
        return Z(str, false, true);
    }

    public J60.c U() {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().X();
        }
        return this;
    }

    public J60.c V(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().Y(str);
        }
        return this;
    }

    public J60.c W(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().r2(str);
        }
        return this;
    }

    public J60.c Y(java.lang.String str) {
        return J60.i.d(str, this);
    }

    public final J60.c Z(@javax.annotation.Nullable java.lang.String str, boolean z, boolean z2) {
        J60.c cVar = new J60.c();
        J60.d dVarV = str != null ? J60.h.v(str) : null;
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            do {
                next = z ? next.a2() : next.o2();
                if (next != null) {
                    if (dVarV == null) {
                        cVar.add(next);
                    } else if (next.R1(dVarV)) {
                        cVar.add(next);
                    }
                }
            } while (z2);
        }
        return cVar;
    }

    public J60.c a0(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().E2(str);
        }
        return this;
    }

    public java.lang.String b0() {
        java.lang.StringBuilder sbB = G60.f.b();
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            if (sbB.length() != 0) {
                sbB.append(org.eclipse.jgit.transport.M.c);
            }
            sbB.append(next.H2());
        }
        return G60.f.q(sbB);
    }

    public J60.c c(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().t0(str);
        }
        return this;
    }

    public java.util.List<H60.t> c0() {
        return l(H60.t.class);
    }

    public J60.c d(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().g(str);
        }
        return this;
    }

    public J60.c d0(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().J2(str);
        }
        return this;
    }

    public J60.c e0(J60.g gVar) {
        J60.f.d(gVar, this);
        return this;
    }

    public J60.c f0() {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().m0();
        }
        return this;
    }

    public J60.c g(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().w0(str);
        }
        return this;
    }

    public J60.c g0(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().L2(str);
        }
        return this;
    }

    public J60.c h(java.lang.String str, java.lang.String str2) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().h(str, str2);
        }
        return this;
    }

    public java.lang.String h0() {
        return size() > 0 ? w().M2() : "";
    }

    public java.lang.String i(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            if (next.D(str)) {
                return next.i(str);
            }
        }
        return "";
    }

    public J60.c i0(java.lang.String str) {
        F60.f.j(str);
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().n0(str);
        }
        return this;
    }

    public J60.c k(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().n(str);
        }
        return this;
    }

    public final <T extends H60.p> java.util.List<T> l(java.lang.Class<T> cls) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            for (int i = 0; i < next.p(); i++) {
                H60.p pVarO = next.o(i);
                if (cls.isInstance(pVarO)) {
                    arrayList.add(cls.cast(pVarO));
                }
            }
        }
        return arrayList;
    }

    @Override // java.util.ArrayList
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public J60.c clone() {
        J60.c cVar = new J60.c(size());
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            cVar.add(it.next().u());
        }
        return cVar;
    }

    public java.util.List<H60.d> n() {
        return l(H60.d.class);
    }

    public java.util.List<H60.e> p() {
        return l(H60.e.class);
    }

    public java.util.List<java.lang.String> q(java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList(size());
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            if (next.D(str)) {
                arrayList.add(next.i(str));
            }
        }
        return arrayList;
    }

    public java.util.List<java.lang.String> r() {
        java.util.ArrayList arrayList = new java.util.ArrayList(size());
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            if (next.J1()) {
                arrayList.add(next.H2());
            }
        }
        return arrayList;
    }

    public J60.c t() {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            it.next().x();
        }
        return this;
    }

    @Override // java.util.AbstractCollection
    public java.lang.String toString() {
        return L();
    }

    public J60.c u(int i) {
        return size() > i ? new J60.c(get(i)) : new J60.c();
    }

    public J60.c v(J60.e eVar) {
        J60.f.b(eVar, this);
        return this;
    }

    @javax.annotation.Nullable
    public H60.j w() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    public java.util.List<H60.m> y() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            H60.j next = it.next();
            if (next instanceof H60.m) {
                arrayList.add((H60.m) next);
            }
        }
        return arrayList;
    }

    public boolean z(java.lang.String str) {
        java.util.Iterator<H60.j> it = iterator();
        while (it.hasNext()) {
            if (it.next().D(str)) {
                return true;
            }
        }
        return false;
    }

    public c(int i) {
        super(i);
    }

    public c(java.util.Collection<H60.j> collection) {
        super(collection);
    }

    public c(java.util.List<H60.j> list) {
        super(list);
    }

    public c(H60.j... jVarArr) {
        super(java.util.Arrays.asList(jVarArr));
    }
}
