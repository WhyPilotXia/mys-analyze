package H60;

@G60.c
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j extends H60.p {
    public static final java.util.List<H60.j> i = java.util.Collections.emptyList();
    public static final java.util.regex.Pattern j = java.util.regex.Pattern.compile(org.eclipse.jgit.transport.j2.g.p);
    public static final java.lang.String k = H60.b.H("baseUri");
    public org.jsoup.parser.h e;

    @javax.annotation.Nullable
    public java.lang.ref.WeakReference<java.util.List<H60.j>> f;
    public java.util.List<H60.p> g;

    @javax.annotation.Nullable
    public H60.b h;

    public class a implements J60.g {
        public final /* synthetic */ java.lang.StringBuilder a;

        public a(java.lang.StringBuilder sb) {
            this.a = sb;
        }

        @Override // J60.g
        public void a(H60.p pVar, int i) {
            if (pVar instanceof H60.t) {
                H60.j.B0(this.a, (H60.t) pVar);
            } else if (pVar instanceof H60.j) {
                H60.j jVar = (H60.j) pVar;
                if (this.a.length() > 0) {
                    if ((jVar.T1() || jVar.e.l().equals(C20.f.g)) && !H60.t.w0(this.a)) {
                        this.a.append(' ');
                    }
                }
            }
        }

        @Override // J60.g
        public void b(H60.p pVar, int i) {
            if ((pVar instanceof H60.j) && ((H60.j) pVar).T1() && (pVar.L() instanceof H60.t) && !H60.t.w0(this.a)) {
                this.a.append(' ');
            }
        }
    }

    public static final class b extends F60.a<H60.p> {
        public final H60.j a;

        public b(H60.j jVar, int i) {
            super(i);
            this.a = jVar;
        }

        @Override // F60.a
        public void c() {
            this.a.N();
        }
    }

    public j(java.lang.String str) {
        this(org.jsoup.parser.h.p(str), "", null);
    }

    public static void A0(H60.j jVar, java.lang.StringBuilder sb) {
        if (jVar.e.l().equals(C20.f.g)) {
            sb.append(b60.C0535b.h);
        }
    }

    public static void B0(java.lang.StringBuilder sb, H60.t tVar) {
        java.lang.String strU0 = tVar.u0();
        if (n2(tVar.a) || (tVar instanceof H60.c)) {
            sb.append(strU0);
        } else {
            G60.f.a(sb, strU0, H60.t.w0(sb));
        }
    }

    public static void E0(H60.j jVar, java.lang.StringBuilder sb) {
        if (!jVar.e.l().equals(C20.f.g) || H60.t.w0(sb)) {
            return;
        }
        sb.append(org.eclipse.jgit.transport.M.c);
    }

    public static void F0(H60.p pVar, java.lang.StringBuilder sb) {
        if (pVar instanceof H60.t) {
            sb.append(((H60.t) pVar).u0());
        } else if (pVar instanceof H60.j) {
            A0((H60.j) pVar, sb);
        }
    }

    public static <E extends H60.j> int O1(H60.j jVar, java.util.List<E> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (list.get(i2) == jVar) {
                return i2;
            }
        }
        return 0;
    }

    public static /* synthetic */ void W1(F60.b bVar, H60.p pVar, int i2) {
        if (pVar instanceof H60.j) {
            bVar.accept((H60.j) pVar);
        }
    }

    public static boolean n2(@javax.annotation.Nullable H60.p pVar) {
        if (pVar instanceof H60.j) {
            H60.j jVarT = (H60.j) pVar;
            int i2 = 0;
            while (!jVarT.e.m()) {
                jVarT = jVarT.T();
                i2++;
                if (i2 >= 6 || jVarT == null) {
                }
            }
            return true;
        }
        return false;
    }

    public static void s0(H60.j jVar, J60.c cVar) {
        H60.j jVarT = jVar.T();
        if (jVarT == null || jVarT.F2().equals("#root")) {
            return;
        }
        cVar.add(jVarT);
        s0(jVarT, cVar);
    }

    public static java.lang.String t2(H60.j jVar, java.lang.String str) {
        while (jVar != null) {
            H60.b bVar = jVar.h;
            if (bVar != null && bVar.B(str)) {
                return jVar.h.v(str);
            }
            jVar = jVar.T();
        }
        return "";
    }

    public J60.c A1(java.lang.String str) {
        F60.f.j(str);
        return J60.a.a(new J60.d.N(G60.d.b(str)), this);
    }

    @Override // H60.p
    /* renamed from: A2 */
    public H60.j h0() {
        org.jsoup.parser.h hVar = this.e;
        java.lang.String strL = l();
        H60.b bVar = this.h;
        return new H60.j(hVar, strL, bVar == null ? null : bVar.clone());
    }

    public J60.c B1(java.lang.String str) {
        return J60.a.a(new J60.d.C0286m(str), this);
    }

    public boolean B2(H60.f.a aVar) {
        return aVar.p() && U1(aVar) && !V1(aVar);
    }

    public H60.j C0(java.lang.String str) {
        F60.f.m(str);
        x0(new H60.t(str));
        return this;
    }

    public J60.c C1(java.lang.String str) {
        return J60.a.a(new J60.d.C0287n(str), this);
    }

    public J60.c C2() {
        if (this.a == null) {
            return new J60.c(0);
        }
        java.util.List<H60.j> listL0 = T().L0();
        J60.c cVar = new J60.c(listL0.size() - 1);
        for (H60.j jVar : listL0) {
            if (jVar != this) {
                cVar.add(jVar);
            }
        }
        return cVar;
    }

    public H60.j D0(H60.j jVar) {
        F60.f.m(jVar);
        jVar.x0(this);
        return this;
    }

    public J60.c D1(java.lang.String str) {
        try {
            return E1(java.util.regex.Pattern.compile(str));
        } catch (java.util.regex.PatternSyntaxException e) {
            throw new java.lang.IllegalArgumentException("Pattern syntax error: " + str, e);
        }
    }

    public org.jsoup.parser.h D2() {
        return this.e;
    }

    @Override // H60.p
    public boolean E() {
        return this.h != null;
    }

    public J60.c E1(java.util.regex.Pattern pattern) {
        return J60.a.a(new J60.d.K(pattern), this);
    }

    public H60.j E2(java.lang.String str) {
        F60.f.l(str, "tagName");
        this.e = org.jsoup.parser.h.q(str, H60.q.b(this).s());
        return this;
    }

    public J60.c F1(java.lang.String str) {
        try {
            return G1(java.util.regex.Pattern.compile(str));
        } catch (java.util.regex.PatternSyntaxException e) {
            throw new java.lang.IllegalArgumentException("Pattern syntax error: " + str, e);
        }
    }

    public java.lang.String F2() {
        return this.e.c();
    }

    @Override // H60.p
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public H60.j h(java.lang.String str, java.lang.String str2) {
        super.h(str, str2);
        return this;
    }

    public J60.c G1(java.util.regex.Pattern pattern) {
        return J60.a.a(new J60.d.J(pattern), this);
    }

    public H60.j G2(java.lang.String str) {
        F60.f.m(str);
        x();
        H60.f fVarS = S();
        if (fVarS == null || !fVarS.j3().d(d2())) {
            x0(new H60.t(str));
        } else {
            x0(new H60.e(str));
        }
        return this;
    }

    @Override // H60.p
    public <T extends java.lang.Appendable> T H(T t) {
        int size = this.g.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.g.get(i2).P(t);
        }
        return t;
    }

    public H60.j H0(java.lang.String str, boolean z) {
        j().M(str, z);
        return this;
    }

    public boolean H1() {
        return this.g != H60.p.c;
    }

    public java.lang.String H2() {
        java.lang.StringBuilder sbB = G60.f.b();
        J60.f.c(new H60.j.a(sbB), this);
        return G60.f.q(sbB).trim();
    }

    @Override // H60.p
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public H60.j m(H60.p pVar) {
        return (H60.j) super.m(pVar);
    }

    public boolean I1(java.lang.String str) {
        H60.b bVar = this.h;
        if (bVar == null) {
            return false;
        }
        java.lang.String strW = bVar.w("class");
        int length = strW.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(strW);
            }
            boolean z = false;
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (java.lang.Character.isWhitespace(strW.charAt(i3))) {
                    if (!z) {
                        continue;
                    } else {
                        if (i3 - i2 == length2 && strW.regionMatches(true, i2, str, 0, length2)) {
                            return true;
                        }
                        z = false;
                    }
                } else if (!z) {
                    i2 = i3;
                    z = true;
                }
            }
            if (z && length - i2 == length2) {
                return strW.regionMatches(true, i2, str, 0, length2);
            }
        }
        return false;
    }

    public java.util.List<H60.t> I2() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (H60.p pVar : this.g) {
            if (pVar instanceof H60.t) {
                arrayList.add((H60.t) pVar);
            }
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    @Override // H60.p
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public H60.j n(java.lang.String str) {
        return (H60.j) super.n(str);
    }

    public boolean J1() {
        for (H60.p pVar : this.g) {
            if (pVar instanceof H60.t) {
                if (!((H60.t) pVar).v0()) {
                    return true;
                }
            } else if ((pVar instanceof H60.j) && ((H60.j) pVar).J1()) {
                return true;
            }
        }
        return false;
    }

    public H60.j J2(java.lang.String str) {
        F60.f.m(str);
        java.util.Set<java.lang.String> setQ0 = Q0();
        if (setQ0.contains(str)) {
            setQ0.remove(str);
        } else {
            setQ0.add(str);
        }
        P0(setQ0);
        return this;
    }

    public H60.j K0(int i2) {
        return L0().get(i2);
    }

    public H60.j K1(java.lang.String str) {
        x();
        w0(str);
        return this;
    }

    @Override // H60.p
    /* renamed from: K2, reason: merged with bridge method [inline-methods] */
    public H60.j l0(J60.g gVar) {
        return (H60.j) super.l0(gVar);
    }

    public java.util.List<H60.j> L0() {
        java.util.List<H60.j> list;
        if (p() == 0) {
            return i;
        }
        java.lang.ref.WeakReference<java.util.List<H60.j>> weakReference = this.f;
        if (weakReference != null && (list = weakReference.get()) != null) {
            return list;
        }
        int size = this.g.size();
        java.util.ArrayList arrayList = new java.util.ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            H60.p pVar = this.g.get(i2);
            if (pVar instanceof H60.j) {
                arrayList.add((H60.j) pVar);
            }
        }
        this.f = new java.lang.ref.WeakReference<>(arrayList);
        return arrayList;
    }

    public java.lang.String L1() {
        java.lang.StringBuilder sbB = G60.f.b();
        H(sbB);
        java.lang.String strQ = G60.f.q(sbB);
        return H60.q.a(this).p() ? strQ.trim() : strQ;
    }

    public H60.j L2(java.lang.String str) {
        if (d2().equals("textarea")) {
            G2(str);
        } else {
            h("value", str);
        }
        return this;
    }

    @Override // H60.p
    public java.lang.String M() {
        return this.e.c();
    }

    public J60.c M0() {
        return new J60.c(L0());
    }

    public H60.j M1(java.lang.String str) {
        F60.f.m(str);
        h("id", str);
        return this;
    }

    public java.lang.String M2() {
        return d2().equals("textarea") ? H2() : i("value");
    }

    @Override // H60.p
    public void N() {
        super.N();
        this.f = null;
    }

    public int N0() {
        return L0().size();
    }

    public java.lang.String N1() {
        H60.b bVar = this.h;
        return bVar != null ? bVar.w("id") : "";
    }

    public java.lang.String N2() {
        java.lang.StringBuilder sbB = G60.f.b();
        int iP = p();
        for (int i2 = 0; i2 < iP; i2++) {
            F0(this.g.get(i2), sbB);
        }
        return G60.f.q(sbB);
    }

    public java.lang.String O0() {
        return i("class").trim();
    }

    public java.lang.String O2() {
        final java.lang.StringBuilder sbB = G60.f.b();
        J60.f.c(new J60.g() { // from class: H60.h
            @Override // J60.g
            public final void a(H60.p pVar, int i2) {
                H60.j.F0(pVar, sbB);
            }
        }, this);
        return G60.f.q(sbB);
    }

    public H60.j P0(java.util.Set<java.lang.String> set) {
        F60.f.m(set);
        if (set.isEmpty()) {
            j().R("class");
        } else {
            j().L("class", G60.f.k(set, org.eclipse.jgit.transport.M.c));
        }
        return this;
    }

    public H60.j P1(int i2, java.util.Collection<? extends H60.p> collection) {
        F60.f.n(collection, "Children collection to be inserted must not be null.");
        int iP = p();
        if (i2 < 0) {
            i2 += iP + 1;
        }
        F60.f.g(i2 >= 0 && i2 <= iP, "Insert position out of bounds.");
        c(i2, (H60.p[]) new java.util.ArrayList(collection).toArray(new H60.p[0]));
        return this;
    }

    @Override // H60.p
    /* renamed from: P2, reason: merged with bridge method [inline-methods] */
    public H60.j n0(java.lang.String str) {
        return (H60.j) super.n0(str);
    }

    @Override // H60.p
    public void Q(java.lang.Appendable appendable, int i2, H60.f.a aVar) throws java.io.IOException {
        if (B2(aVar) && (!(appendable instanceof java.lang.StringBuilder) || ((java.lang.StringBuilder) appendable).length() > 0)) {
            I(appendable, i2, aVar);
        }
        appendable.append('<').append(F2());
        H60.b bVar = this.h;
        if (bVar != null) {
            bVar.E(appendable, aVar);
        }
        if (!this.g.isEmpty() || !this.e.k()) {
            appendable.append('>');
        } else if (aVar.q() == H60.f.a.EnumC0028a.html && this.e.e()) {
            appendable.append('>');
        } else {
            appendable.append(" />");
        }
    }

    public java.util.Set<java.lang.String> Q0() {
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(java.util.Arrays.asList(j.split(O0())));
        linkedHashSet.remove("");
        return linkedHashSet;
    }

    public H60.j Q1(int i2, H60.p... pVarArr) {
        F60.f.n(pVarArr, "Children collection to be inserted must not be null.");
        int iP = p();
        if (i2 < 0) {
            i2 += iP + 1;
        }
        F60.f.g(i2 >= 0 && i2 <= iP, "Insert position out of bounds.");
        c(i2, pVarArr);
        return this;
    }

    @Override // H60.p
    public void R(java.lang.Appendable appendable, int i2, H60.f.a aVar) throws java.io.IOException {
        if (this.g.isEmpty() && this.e.k()) {
            return;
        }
        if (aVar.p() && !this.g.isEmpty() && (this.e.b() || (aVar.m() && (this.g.size() > 1 || (this.g.size() == 1 && (this.g.get(0) instanceof H60.j)))))) {
            I(appendable, i2, aVar);
        }
        appendable.append("</").append(F2()).append('>');
    }

    @Override // H60.p
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public H60.j t() {
        if (this.h != null) {
            super.t();
            this.h = null;
        }
        return this;
    }

    public boolean R1(J60.d dVar) {
        return dVar.a(d0(), this);
    }

    @Override // H60.p
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public H60.j u() {
        return (H60.j) super.u();
    }

    public boolean S1(java.lang.String str) {
        return R1(J60.h.v(str));
    }

    @javax.annotation.Nullable
    public H60.j T0(J60.d dVar) {
        F60.f.m(dVar);
        H60.j jVarD0 = d0();
        H60.j jVarT = this;
        while (!dVar.a(jVarD0, jVarT)) {
            jVarT = jVarT.T();
            if (jVarT == null) {
                return null;
            }
        }
        return jVarT;
    }

    public boolean T1() {
        return this.e.d();
    }

    @javax.annotation.Nullable
    public H60.j U0(java.lang.String str) {
        return T0(J60.h.v(str));
    }

    public final boolean U1(H60.f.a aVar) {
        return this.e.b() || (T() != null && T().D2().b()) || aVar.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0035, code lost:
    
        if (r3.get(0) == r5) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.lang.String V0() {
        if (N1().length() > 0) {
            java.lang.String str = "#" + N1();
            H60.f fVarS = S();
            if (fVarS != null) {
                J60.c cVarV2 = fVarS.v2(str);
                if (cVarV2.size() == 1) {
                }
            }
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(F2().replace(f40.C0860a.d, '|'));
        java.lang.String strK = G60.f.k(Q0(), ".");
        if (strK.length() > 0) {
            sb.append('.');
            sb.append(strK);
        }
        if (T() == null || (T() instanceof H60.f)) {
            return sb.toString();
        }
        sb.insert(0, " > ");
        if (T().v2(sb.toString()).size() > 1) {
            sb.append(java.lang.String.format(":nth-child(%d)", java.lang.Integer.valueOf(b1() + 1)));
        }
        return T().V0() + sb.toString();
    }

    public final boolean V1(H60.f.a aVar) {
        return D2().h() && !((T() != null && !T().T1()) || V() == null || aVar.m());
    }

    public java.lang.String X0() {
        java.lang.StringBuilder sbB = G60.f.b();
        for (H60.p pVar : this.g) {
            if (pVar instanceof H60.e) {
                sbB.append(((H60.e) pVar).t0());
            } else if (pVar instanceof H60.d) {
                sbB.append(((H60.d) pVar).u0());
            } else if (pVar instanceof H60.j) {
                sbB.append(((H60.j) pVar).X0());
            } else if (pVar instanceof H60.c) {
                sbB.append(((H60.c) pVar).u0());
            }
        }
        return G60.f.q(sbB);
    }

    public java.util.List<H60.e> Y0() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (H60.p pVar : this.g) {
            if (pVar instanceof H60.e) {
                arrayList.add((H60.e) pVar);
            }
        }
        return java.util.Collections.unmodifiableList(arrayList);
    }

    @javax.annotation.Nullable
    public H60.j Y1() {
        int iP = p();
        if (iP == 0) {
            return null;
        }
        java.util.List<H60.p> listY = y();
        for (int i2 = iP - 1; i2 >= 0; i2--) {
            H60.p pVar = listY.get(i2);
            if (pVar instanceof H60.j) {
                return (H60.j) pVar;
            }
        }
        return null;
    }

    public java.util.Map<java.lang.String, java.lang.String> Z0() {
        return j().t();
    }

    public H60.j Z1() {
        if (T() == null) {
            return this;
        }
        java.util.List<H60.j> listL0 = T().L0();
        return listL0.size() > 1 ? listL0.get(listL0.size() - 1) : this;
    }

    @Override // H60.p
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public H60.j v(@javax.annotation.Nullable H60.p pVar) {
        H60.j jVar = (H60.j) super.v(pVar);
        H60.b bVar = this.h;
        jVar.h = bVar != null ? bVar.clone() : null;
        H60.j.b bVar2 = new H60.j.b(jVar, this.g.size());
        jVar.g = bVar2;
        bVar2.addAll(this.g);
        return jVar;
    }

    @javax.annotation.Nullable
    public H60.j a2() {
        if (this.a == null) {
            return null;
        }
        java.util.List<H60.j> listL0 = T().L0();
        int iO1 = O1(this, listL0) + 1;
        if (listL0.size() > iO1) {
            return listL0.get(iO1);
        }
        return null;
    }

    public int b1() {
        if (T() == null) {
            return 0;
        }
        return O1(this, T().L0());
    }

    public J60.c b2() {
        return c2(true);
    }

    @Override // H60.p
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public H60.j x() {
        this.g.clear();
        return this;
    }

    public final J60.c c2(boolean z) {
        J60.c cVar = new J60.c();
        if (this.a == null) {
            return cVar;
        }
        cVar.add(this);
        return z ? cVar.I() : cVar.S();
    }

    public H60.s d1() {
        return H60.s.d(this, false);
    }

    public java.lang.String d2() {
        return this.e.l();
    }

    public H60.j e1(java.lang.String str) {
        return (H60.j) F60.f.b(J60.i.e(str, this), T() != null ? "No elements matched the query '%s' on element '%s'." : "No elements matched the query '%s' in the document.", str, F2());
    }

    public java.lang.String e2() {
        java.lang.StringBuilder sbB = G60.f.b();
        f2(sbB);
        return G60.f.q(sbB).trim();
    }

    @Override // H60.p
    /* renamed from: f1, reason: merged with bridge method [inline-methods] */
    public H60.j z(J60.e eVar) {
        return (H60.j) super.z(eVar);
    }

    public final void f2(java.lang.StringBuilder sb) {
        for (int i2 = 0; i2 < p(); i2++) {
            H60.p pVar = this.g.get(i2);
            if (pVar instanceof H60.t) {
                B0(sb, (H60.t) pVar);
            } else if (pVar instanceof H60.j) {
                E0((H60.j) pVar, sb);
            }
        }
    }

    @javax.annotation.Nullable
    public H60.j g1() {
        int iP = p();
        if (iP == 0) {
            return null;
        }
        java.util.List<H60.p> listY = y();
        for (int i2 = 0; i2 < iP; i2++) {
            H60.p pVar = listY.get(i2);
            if (pVar instanceof H60.j) {
                return (H60.j) pVar;
            }
        }
        return null;
    }

    @Override // H60.p
    @javax.annotation.Nullable
    /* renamed from: g2, reason: merged with bridge method [inline-methods] */
    public final H60.j T() {
        return (H60.j) this.a;
    }

    public H60.j h1() {
        if (T() == null) {
            return this;
        }
        java.util.List<H60.j> listL0 = T().L0();
        return listL0.size() > 1 ? listL0.get(0) : this;
    }

    public J60.c h2() {
        J60.c cVar = new J60.c();
        s0(this, cVar);
        return cVar;
    }

    public H60.j i1(final F60.b<? super H60.j> bVar) {
        F60.f.m(bVar);
        J60.f.c(new J60.g() { // from class: H60.i
            @Override // J60.g
            public final void a(H60.p pVar, int i2) {
                H60.j.W1(bVar, pVar, i2);
            }
        }, this);
        return this;
    }

    public H60.j i2(java.lang.String str) {
        F60.f.m(str);
        c(0, (H60.p[]) H60.q.b(this).l(str, this, l()).toArray(new H60.p[0]));
        return this;
    }

    @Override // H60.p
    public H60.b j() {
        if (this.h == null) {
            this.h = new H60.b();
        }
        return this.h;
    }

    @Override // H60.p
    /* renamed from: j1, reason: merged with bridge method [inline-methods] */
    public H60.j B(F60.b<? super H60.p> bVar) {
        return (H60.j) super.B(bVar);
    }

    public H60.j j2(H60.p pVar) {
        F60.f.m(pVar);
        c(0, pVar);
        return this;
    }

    public J60.c k1() {
        return J60.a.a(new J60.d.C0275a(), this);
    }

    public H60.j k2(java.util.Collection<? extends H60.p> collection) {
        P1(0, collection);
        return this;
    }

    @Override // H60.p
    public java.lang.String l() {
        return t2(this, k);
    }

    @javax.annotation.Nullable
    public H60.j l1(java.lang.String str) {
        F60.f.j(str);
        J60.c cVarA = J60.a.a(new J60.d.r(str), this);
        if (cVarA.size() > 0) {
            return cVarA.get(0);
        }
        return null;
    }

    public H60.j l2(java.lang.String str) {
        H60.j jVar = new H60.j(org.jsoup.parser.h.q(str, H60.q.b(this).s()), l());
        j2(jVar);
        return jVar;
    }

    public H60.j m2(java.lang.String str) {
        F60.f.m(str);
        j2(new H60.t(str));
        return this;
    }

    public J60.c n1(java.lang.String str) {
        F60.f.j(str);
        return J60.a.a(new J60.d.C0276b(str.trim()), this);
    }

    public J60.c o1(java.lang.String str) {
        F60.f.j(str);
        return J60.a.a(new J60.d.C0042d(str.trim()), this);
    }

    @javax.annotation.Nullable
    public H60.j o2() {
        java.util.List<H60.j> listL0;
        int iO1;
        if (this.a != null && (iO1 = O1(this, (listL0 = T().L0()))) > 0) {
            return listL0.get(iO1 - 1);
        }
        return null;
    }

    @Override // H60.p
    public int p() {
        return this.g.size();
    }

    public J60.c p1(java.lang.String str, java.lang.String str2) {
        return J60.a.a(new J60.d.C0278e(str, str2), this);
    }

    public J60.c p2() {
        return c2(false);
    }

    public J60.c q1(java.lang.String str, java.lang.String str2) {
        return J60.a.a(new J60.d.C0279f(str, str2), this);
    }

    @Override // H60.p
    /* renamed from: q2, reason: merged with bridge method [inline-methods] */
    public H60.j Y(java.lang.String str) {
        return (H60.j) super.Y(str);
    }

    public J60.c r1(java.lang.String str, java.lang.String str2) {
        return J60.a.a(new J60.d.C0280g(str, str2), this);
    }

    public H60.j r2(java.lang.String str) {
        F60.f.m(str);
        java.util.Set<java.lang.String> setQ0 = Q0();
        setQ0.remove(str);
        P0(setQ0);
        return this;
    }

    public J60.c s1(java.lang.String str, java.lang.String str2) {
        try {
            return t1(str, java.util.regex.Pattern.compile(str2));
        } catch (java.util.regex.PatternSyntaxException e) {
            throw new java.lang.IllegalArgumentException("Pattern syntax error: " + str2, e);
        }
    }

    @Override // H60.p
    /* renamed from: s2, reason: merged with bridge method [inline-methods] */
    public H60.j d0() {
        return (H60.j) super.d0();
    }

    public H60.j t0(java.lang.String str) {
        F60.f.m(str);
        java.util.Set<java.lang.String> setQ0 = Q0();
        setQ0.add(str);
        P0(setQ0);
        return this;
    }

    public J60.c t1(java.lang.String str, java.util.regex.Pattern pattern) {
        return J60.a.a(new J60.d.C0281h(str, pattern), this);
    }

    @Override // H60.p
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public H60.j f(H60.p pVar) {
        return (H60.j) super.f(pVar);
    }

    public J60.c u1(java.lang.String str, java.lang.String str2) {
        return J60.a.a(new J60.d.C0282i(str, str2), this);
    }

    public J60.c u2(J60.d dVar) {
        return J60.i.b(dVar, this);
    }

    @Override // H60.p
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public H60.j g(java.lang.String str) {
        return (H60.j) super.g(str);
    }

    public J60.c v1(java.lang.String str, java.lang.String str2) {
        return J60.a.a(new J60.d.C0283j(str, str2), this);
    }

    public J60.c v2(java.lang.String str) {
        return J60.i.c(str, this);
    }

    @Override // H60.p
    public void w(java.lang.String str) {
        j().L(k, str);
    }

    public H60.j w0(java.lang.String str) {
        F60.f.m(str);
        d((H60.p[]) H60.q.b(this).l(str, this, l()).toArray(new H60.p[0]));
        return this;
    }

    public J60.c w1(java.lang.String str) {
        F60.f.j(str);
        return J60.a.a(new J60.d.C0284k(str), this);
    }

    @javax.annotation.Nullable
    public H60.j w2(J60.d dVar) {
        return J60.a.b(dVar, this);
    }

    public H60.j x0(H60.p pVar) {
        F60.f.m(pVar);
        a0(pVar);
        y();
        this.g.add(pVar);
        pVar.g0(this.g.size() - 1);
        return this;
    }

    public J60.c x1(int i2) {
        return J60.a.a(new J60.d.s(i2), this);
    }

    @javax.annotation.Nullable
    public H60.j x2(java.lang.String str) {
        return J60.i.e(str, this);
    }

    @Override // H60.p
    public java.util.List<H60.p> y() {
        if (this.g == H60.p.c) {
            this.g = new H60.j.b(this, 4);
        }
        return this.g;
    }

    public H60.j y0(java.util.Collection<? extends H60.p> collection) {
        P1(-1, collection);
        return this;
    }

    public J60.c y1(int i2) {
        return J60.a.a(new J60.d.u(i2), this);
    }

    public J60.c y2(java.lang.String str) {
        return new J60.c((java.util.List<H60.j>) H60.q.c(str, this, H60.j.class));
    }

    public H60.j z0(java.lang.String str) {
        H60.j jVar = new H60.j(org.jsoup.parser.h.q(str, H60.q.b(this).s()), l());
        x0(jVar);
        return jVar;
    }

    public J60.c z1(int i2) {
        return J60.a.a(new J60.d.v(i2), this);
    }

    public <T extends H60.p> java.util.List<T> z2(java.lang.String str, java.lang.Class<T> cls) {
        return H60.q.c(str, this, cls);
    }

    public j(org.jsoup.parser.h hVar, @javax.annotation.Nullable java.lang.String str, @javax.annotation.Nullable H60.b bVar) {
        F60.f.m(hVar);
        this.g = H60.p.c;
        this.h = bVar;
        this.e = hVar;
        if (str != null) {
            e0(str);
        }
    }

    public j(org.jsoup.parser.h hVar, @javax.annotation.Nullable java.lang.String str) {
        this(hVar, str, null);
    }
}
