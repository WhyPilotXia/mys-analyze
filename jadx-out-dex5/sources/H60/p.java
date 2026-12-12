package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class p implements java.lang.Cloneable {
    public static final java.util.List<H60.p> c = java.util.Collections.emptyList();
    public static final java.lang.String d = "";

    @javax.annotation.Nullable
    public H60.p a;
    public int b;

    public static class a implements J60.g {
        public final java.lang.Appendable a;
        public final H60.f.a b;

        public a(java.lang.Appendable appendable, H60.f.a aVar) {
            this.a = appendable;
            this.b = aVar;
            aVar.n();
        }

        @Override // J60.g
        public void a(H60.p pVar, int i) {
            try {
                pVar.Q(this.a, i, this.b);
            } catch (java.io.IOException e) {
                throw new E60.d(e);
            }
        }

        @Override // J60.g
        public void b(H60.p pVar, int i) {
            if (pVar.M().equals("#text")) {
                return;
            }
            try {
                pVar.R(this.a, i, this.b);
            } catch (java.io.IOException e) {
                throw new E60.d(e);
            }
        }
    }

    @javax.annotation.Nullable
    public H60.p A() {
        if (p() == 0) {
            return null;
        }
        return y().get(0);
    }

    public H60.p B(final F60.b<? super H60.p> bVar) {
        F60.f.m(bVar);
        J60.f.c(new J60.g() { // from class: H60.o
            @Override // J60.g
            public final void a(H60.p pVar, int i) {
                bVar.accept(pVar);
            }
        }, this);
        return this;
    }

    public final H60.j C(H60.j jVar) {
        J60.c cVarM0 = jVar.M0();
        return cVarM0.size() > 0 ? C(cVarM0.get(0)) : jVar;
    }

    public boolean D(java.lang.String str) {
        F60.f.m(str);
        if (!E()) {
            return false;
        }
        if (str.startsWith("abs:")) {
            java.lang.String strSubstring = str.substring(4);
            if (j().C(strSubstring) && !b(strSubstring).isEmpty()) {
                return true;
            }
        }
        return j().C(str);
    }

    public abstract boolean E();

    public boolean F() {
        return this.a != null;
    }

    public boolean G(@javax.annotation.Nullable java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return O().equals(((H60.p) obj).O());
    }

    public <T extends java.lang.Appendable> T H(T t) {
        P(t);
        return t;
    }

    public void I(java.lang.Appendable appendable, int i, H60.f.a aVar) throws java.io.IOException {
        appendable.append('\n').append(G60.f.p(i * aVar.h(), aVar.j()));
    }

    @javax.annotation.Nullable
    public H60.p K() {
        int iP = p();
        if (iP == 0) {
            return null;
        }
        return y().get(iP - 1);
    }

    @javax.annotation.Nullable
    public H60.p L() {
        H60.p pVar = this.a;
        if (pVar == null) {
            return null;
        }
        java.util.List<H60.p> listY = pVar.y();
        int i = this.b + 1;
        if (listY.size() > i) {
            return listY.get(i);
        }
        return null;
    }

    public abstract java.lang.String M();

    public void N() {
    }

    public java.lang.String O() {
        java.lang.StringBuilder sbB = G60.f.b();
        P(sbB);
        return G60.f.q(sbB);
    }

    public void P(java.lang.Appendable appendable) {
        J60.f.c(new H60.p.a(appendable, H60.q.a(this)), this);
    }

    public abstract void Q(java.lang.Appendable appendable, int i, H60.f.a aVar) throws java.io.IOException;

    public abstract void R(java.lang.Appendable appendable, int i, H60.f.a aVar) throws java.io.IOException;

    @javax.annotation.Nullable
    public H60.f S() {
        H60.p pVarD0 = d0();
        if (pVarD0 instanceof H60.f) {
            return (H60.f) pVarD0;
        }
        return null;
    }

    @javax.annotation.Nullable
    public H60.p T() {
        return this.a;
    }

    @javax.annotation.Nullable
    public final H60.p U() {
        return this.a;
    }

    @javax.annotation.Nullable
    public H60.p V() {
        H60.p pVar = this.a;
        if (pVar != null && this.b > 0) {
            return pVar.y().get(this.b - 1);
        }
        return null;
    }

    public final void W(int i) {
        int iP = p();
        if (iP == 0) {
            return;
        }
        java.util.List<H60.p> listY = y();
        while (i < iP) {
            listY.get(i).g0(i);
            i++;
        }
    }

    public void X() {
        F60.f.m(this.a);
        this.a.Z(this);
    }

    public H60.p Y(java.lang.String str) {
        F60.f.m(str);
        if (E()) {
            j().S(str);
        }
        return this;
    }

    public void Z(H60.p pVar) {
        F60.f.f(pVar.a == this);
        int i = pVar.b;
        y().remove(i);
        W(i);
        pVar.a = null;
    }

    public void a0(H60.p pVar) {
        pVar.f0(this);
    }

    public java.lang.String b(java.lang.String str) {
        F60.f.j(str);
        return (E() && j().C(str)) ? G60.f.r(l(), j().w(str)) : "";
    }

    public void b0(H60.p pVar, H60.p pVar2) {
        F60.f.f(pVar.a == this);
        F60.f.m(pVar2);
        H60.p pVar3 = pVar2.a;
        if (pVar3 != null) {
            pVar3.Z(pVar2);
        }
        int i = pVar.b;
        y().set(i, pVar2);
        pVar2.a = this;
        pVar2.g0(i);
        pVar.a = null;
    }

    public void c(int i, H60.p... pVarArr) {
        F60.f.m(pVarArr);
        if (pVarArr.length == 0) {
            return;
        }
        java.util.List<H60.p> listY = y();
        H60.p pVarT = pVarArr[0].T();
        if (pVarT != null && pVarT.p() == pVarArr.length) {
            java.util.List<H60.p> listY2 = pVarT.y();
            int length = pVarArr.length;
            while (true) {
                int i2 = length - 1;
                if (length <= 0) {
                    boolean z = p() == 0;
                    pVarT.x();
                    listY.addAll(i, java.util.Arrays.asList(pVarArr));
                    int length2 = pVarArr.length;
                    while (true) {
                        int i3 = length2 - 1;
                        if (length2 <= 0) {
                            break;
                        }
                        pVarArr[i3].a = this;
                        length2 = i3;
                    }
                    if (z && pVarArr[0].b == 0) {
                        return;
                    }
                    W(i);
                    return;
                }
                if (pVarArr[i2] != listY2.get(i2)) {
                    break;
                } else {
                    length = i2;
                }
            }
        }
        F60.f.h(pVarArr);
        for (H60.p pVar : pVarArr) {
            a0(pVar);
        }
        listY.addAll(i, java.util.Arrays.asList(pVarArr));
        W(i);
    }

    public void c0(H60.p pVar) {
        F60.f.m(pVar);
        F60.f.m(this.a);
        this.a.b0(this, pVar);
    }

    public void d(H60.p... pVarArr) {
        java.util.List<H60.p> listY = y();
        for (H60.p pVar : pVarArr) {
            a0(pVar);
            listY.add(pVar);
            pVar.g0(listY.size() - 1);
        }
    }

    public H60.p d0() {
        H60.p pVar = this;
        while (true) {
            H60.p pVar2 = pVar.a;
            if (pVar2 == null) {
                return pVar;
            }
            pVar = pVar2;
        }
    }

    public final void e(int i, java.lang.String str) {
        F60.f.m(str);
        F60.f.m(this.a);
        this.a.c(i, (H60.p[]) H60.q.b(this).l(str, T() instanceof H60.j ? (H60.j) T() : null, l()).toArray(new H60.p[0]));
    }

    public void e0(java.lang.String str) {
        F60.f.m(str);
        w(str);
    }

    public boolean equals(@javax.annotation.Nullable java.lang.Object obj) {
        return this == obj;
    }

    public H60.p f(H60.p pVar) {
        F60.f.m(pVar);
        F60.f.m(this.a);
        this.a.c(this.b + 1, pVar);
        return this;
    }

    public void f0(H60.p pVar) {
        F60.f.m(pVar);
        H60.p pVar2 = this.a;
        if (pVar2 != null) {
            pVar2.Z(this);
        }
        this.a = pVar;
    }

    public H60.p g(java.lang.String str) {
        e(this.b + 1, str);
        return this;
    }

    public void g0(int i) {
        this.b = i;
    }

    public H60.p h(java.lang.String str, java.lang.String str2) {
        j().N(H60.q.b(this).s().b(str), str2);
        return this;
    }

    public H60.p h0() {
        return v(null);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public java.lang.String i(java.lang.String str) {
        F60.f.m(str);
        if (!E()) {
            return "";
        }
        java.lang.String strW = j().w(str);
        return strW.length() > 0 ? strW : str.startsWith("abs:") ? b(str.substring(4)) : "";
    }

    public int i0() {
        return this.b;
    }

    public abstract H60.b j();

    public java.util.List<H60.p> j0() {
        H60.p pVar = this.a;
        if (pVar == null) {
            return java.util.Collections.emptyList();
        }
        java.util.List<H60.p> listY = pVar.y();
        java.util.ArrayList arrayList = new java.util.ArrayList(listY.size() - 1);
        for (H60.p pVar2 : listY) {
            if (pVar2 != this) {
                arrayList.add(pVar2);
            }
        }
        return arrayList;
    }

    public int k() {
        if (E()) {
            return j().size();
        }
        return 0;
    }

    public H60.s k0() {
        return H60.s.d(this, true);
    }

    public abstract java.lang.String l();

    public H60.p l0(J60.g gVar) {
        F60.f.m(gVar);
        J60.f.c(gVar, this);
        return this;
    }

    public H60.p m(H60.p pVar) {
        F60.f.m(pVar);
        F60.f.m(this.a);
        this.a.c(this.b, pVar);
        return this;
    }

    @javax.annotation.Nullable
    public H60.p m0() {
        F60.f.m(this.a);
        H60.p pVarA = A();
        this.a.c(this.b, r());
        X();
        return pVarA;
    }

    public H60.p n(java.lang.String str) {
        e(this.b, str);
        return this;
    }

    public H60.p n0(java.lang.String str) {
        F60.f.j(str);
        H60.p pVar = this.a;
        java.util.List<H60.p> listL = H60.q.b(this).l(str, (pVar == null || !(pVar instanceof H60.j)) ? this instanceof H60.j ? (H60.j) this : null : (H60.j) pVar, l());
        H60.p pVar2 = listL.get(0);
        if (!(pVar2 instanceof H60.j)) {
            return this;
        }
        H60.j jVar = (H60.j) pVar2;
        H60.j jVarC = C(jVar);
        H60.p pVar3 = this.a;
        if (pVar3 != null) {
            pVar3.b0(this, jVar);
        }
        jVarC.d(this);
        if (listL.size() > 0) {
            for (int i = 0; i < listL.size(); i++) {
                H60.p pVar4 = listL.get(i);
                if (jVar != pVar4) {
                    H60.p pVar5 = pVar4.a;
                    if (pVar5 != null) {
                        pVar5.Z(pVar4);
                    }
                    jVar.f(pVar4);
                }
            }
        }
        return this;
    }

    public H60.p o(int i) {
        return y().get(i);
    }

    public abstract int p();

    public java.util.List<H60.p> q() {
        if (p() == 0) {
            return c;
        }
        java.util.List<H60.p> listY = y();
        java.util.ArrayList arrayList = new java.util.ArrayList(listY.size());
        arrayList.addAll(listY);
        return java.util.Collections.unmodifiableList(arrayList);
    }

    public H60.p[] r() {
        return (H60.p[]) y().toArray(new H60.p[0]);
    }

    public java.util.List<H60.p> s() {
        java.util.List<H60.p> listY = y();
        java.util.ArrayList arrayList = new java.util.ArrayList(listY.size());
        java.util.Iterator<H60.p> it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().u());
        }
        return arrayList;
    }

    public H60.p t() {
        if (E()) {
            java.util.Iterator<H60.a> it = j().iterator();
            while (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
        return this;
    }

    public java.lang.String toString() {
        return O();
    }

    @Override // 
    public H60.p u() {
        H60.p pVarV = v(null);
        java.util.LinkedList linkedList = new java.util.LinkedList();
        linkedList.add(pVarV);
        while (!linkedList.isEmpty()) {
            H60.p pVar = (H60.p) linkedList.remove();
            int iP = pVar.p();
            for (int i = 0; i < iP; i++) {
                java.util.List<H60.p> listY = pVar.y();
                H60.p pVarV2 = listY.get(i).v(pVar);
                listY.set(i, pVarV2);
                linkedList.add(pVarV2);
            }
        }
        return pVarV;
    }

    public H60.p v(@javax.annotation.Nullable H60.p pVar) {
        H60.f fVarS;
        try {
            H60.p pVar2 = (H60.p) super.clone();
            pVar2.a = pVar;
            pVar2.b = pVar == null ? 0 : this.b;
            if (pVar == null && !(this instanceof H60.f) && (fVarS = S()) != null) {
                H60.f fVarA2 = fVarS.A2();
                pVar2.a = fVarA2;
                fVarA2.y().add(pVar2);
            }
            return pVar2;
        } catch (java.lang.CloneNotSupportedException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public abstract void w(java.lang.String str);

    public abstract H60.p x();

    public abstract java.util.List<H60.p> y();

    public H60.p z(J60.e eVar) {
        F60.f.m(eVar);
        J60.f.a(eVar, this);
        return this;
    }
}
