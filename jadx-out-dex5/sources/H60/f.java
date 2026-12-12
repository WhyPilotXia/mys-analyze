package H60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class f extends H60.j {
    public static final J60.d r = new J60.d.N("title");

    @javax.annotation.Nullable
    public E60.a l;
    public H60.f.a m;
    public org.jsoup.parser.g n;
    public H60.f.b o;
    public final java.lang.String p;
    public boolean q;

    public static class a implements java.lang.Cloneable {

        @javax.annotation.Nullable
        public H60.k.b d;
        public H60.k.c a = H60.k.c.base;
        public java.nio.charset.Charset b = F60.d.b;
        public final java.lang.ThreadLocal<java.nio.charset.CharsetEncoder> c = new java.lang.ThreadLocal<>();
        public boolean e = true;
        public boolean f = false;
        public int g = 1;
        public int h = 30;
        public H60.f.a.EnumC0028a i = H60.f.a.EnumC0028a.html;

        /* renamed from: H60.f$a$a, reason: collision with other inner class name */
        public enum EnumC0028a {
            html,
            xml
        }

        public H60.f.a a(java.lang.String str) {
            b(java.nio.charset.Charset.forName(str));
            return this;
        }

        public H60.f.a b(java.nio.charset.Charset charset) {
            this.b = charset;
            return this;
        }

        public java.nio.charset.Charset c() {
            return this.b;
        }

        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public H60.f.a clone() {
            try {
                H60.f.a aVar = (H60.f.a) super.clone();
                aVar.a(this.b.name());
                aVar.a = H60.k.c.valueOf(this.a.name());
                return aVar;
            } catch (java.lang.CloneNotSupportedException e) {
                throw new java.lang.RuntimeException(e);
            }
        }

        public java.nio.charset.CharsetEncoder e() {
            java.nio.charset.CharsetEncoder charsetEncoder = this.c.get();
            return charsetEncoder != null ? charsetEncoder : n();
        }

        public H60.f.a f(H60.k.c cVar) {
            this.a = cVar;
            return this;
        }

        public H60.k.c g() {
            return this.a;
        }

        public int h() {
            return this.g;
        }

        public H60.f.a i(int i) {
            F60.f.f(i >= 0);
            this.g = i;
            return this;
        }

        public int j() {
            return this.h;
        }

        public H60.f.a k(int i) {
            F60.f.f(i >= -1);
            this.h = i;
            return this;
        }

        public H60.f.a l(boolean z) {
            this.f = z;
            return this;
        }

        public boolean m() {
            return this.f;
        }

        public java.nio.charset.CharsetEncoder n() {
            java.nio.charset.CharsetEncoder charsetEncoderNewEncoder = this.b.newEncoder();
            this.c.set(charsetEncoderNewEncoder);
            this.d = H60.k.b.byName(charsetEncoderNewEncoder.charset().name());
            return charsetEncoderNewEncoder;
        }

        public H60.f.a o(boolean z) {
            this.e = z;
            return this;
        }

        public boolean p() {
            return this.e;
        }

        public H60.f.a.EnumC0028a q() {
            return this.i;
        }

        public H60.f.a r(H60.f.a.EnumC0028a enumC0028a) {
            this.i = enumC0028a;
            return this;
        }
    }

    public enum b {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public f(java.lang.String str) {
        super(org.jsoup.parser.h.q("#root", org.jsoup.parser.f.c), str);
        this.m = new H60.f.a();
        this.o = H60.f.b.noQuirks;
        this.q = false;
        this.p = str;
        this.n = org.jsoup.parser.g.c();
    }

    public static H60.f X2(java.lang.String str) {
        F60.f.m(str);
        H60.f fVar = new H60.f(str);
        fVar.n = fVar.j3();
        H60.j jVarZ0 = fVar.z0("html");
        jVarZ0.z0(B50.S.F);
        jVarZ0.z0("body");
        return fVar;
    }

    @Override // H60.j
    public H60.j G2(java.lang.String str) {
        Q2().G2(str);
        return this;
    }

    @Override // H60.j, H60.p
    public java.lang.String M() {
        return "#document";
    }

    @Override // H60.p
    public java.lang.String O() {
        return super.L1();
    }

    public H60.j Q2() {
        H60.j jVarB3 = b3();
        for (H60.j jVar : jVarB3.L0()) {
            if ("body".equals(jVar.d2()) || "frameset".equals(jVar.d2())) {
                return jVar;
            }
        }
        return jVarB3.z0("body");
    }

    public java.nio.charset.Charset R2() {
        return this.m.c();
    }

    public void S2(java.nio.charset.Charset charset) {
        p3(true);
        this.m.b(charset);
        Z2();
    }

    @Override // H60.j, H60.p
    /* renamed from: T2, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public H60.f u() {
        H60.f fVar = (H60.f) super.u();
        fVar.m = this.m.clone();
        return fVar;
    }

    public E60.a U2() {
        E60.a aVar = this.l;
        return aVar == null ? E60.c.f() : aVar;
    }

    public H60.f V2(E60.a aVar) {
        F60.f.m(aVar);
        this.l = aVar;
        return this;
    }

    public H60.j W2(java.lang.String str) {
        return new H60.j(org.jsoup.parser.h.q(str, org.jsoup.parser.f.d), l());
    }

    @javax.annotation.Nullable
    public H60.g Y2() {
        for (H60.p pVar : this.g) {
            if (pVar instanceof H60.g) {
                return (H60.g) pVar;
            }
            if (!(pVar instanceof H60.n)) {
                return null;
            }
        }
        return null;
    }

    public final void Z2() {
        if (this.q) {
            H60.f.a.EnumC0028a enumC0028aQ = g3().q();
            if (enumC0028aQ == H60.f.a.EnumC0028a.html) {
                H60.j jVarX2 = x2("meta[charset]");
                if (jVarX2 != null) {
                    jVarX2.h("charset", R2().displayName());
                } else {
                    a3().z0("meta").h("charset", R2().displayName());
                }
                v2("meta[name=charset]").U();
                return;
            }
            if (enumC0028aQ == H60.f.a.EnumC0028a.xml) {
                H60.p pVar = y().get(0);
                if (!(pVar instanceof H60.u)) {
                    H60.u uVar = new H60.u("xml", false);
                    uVar.h("version", "1.0");
                    uVar.h("encoding", R2().displayName());
                    j2(uVar);
                    return;
                }
                H60.u uVar2 = (H60.u) pVar;
                if (uVar2.v0().equals("xml")) {
                    uVar2.h("encoding", R2().displayName());
                    if (uVar2.D("version")) {
                        uVar2.h("version", "1.0");
                        return;
                    }
                    return;
                }
                H60.u uVar3 = new H60.u("xml", false);
                uVar3.h("version", "1.0");
                uVar3.h("encoding", R2().displayName());
                j2(uVar3);
            }
        }
    }

    public H60.j a3() {
        H60.j jVarB3 = b3();
        for (H60.j jVar : jVarB3.L0()) {
            if (jVar.d2().equals(B50.S.F)) {
                return jVar;
            }
        }
        return jVarB3.l2(B50.S.F);
    }

    public final H60.j b3() {
        for (H60.j jVar : L0()) {
            if (jVar.d2().equals("html")) {
                return jVar;
            }
        }
        return z0("html");
    }

    public java.lang.String c3() {
        return this.p;
    }

    public H60.f d3() {
        H60.j jVarB3 = b3();
        H60.j jVarA3 = a3();
        Q2();
        f3(jVarA3);
        f3(jVarB3);
        f3(this);
        e3(B50.S.F, jVarB3);
        e3("body", jVarB3);
        Z2();
        return this;
    }

    public final void e3(java.lang.String str, H60.j jVar) {
        J60.c cVarA1 = A1(str);
        H60.j jVarW = cVarA1.w();
        if (cVarA1.size() > 1) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i = 1; i < cVarA1.size(); i++) {
                H60.j jVar2 = cVarA1.get(i);
                arrayList.addAll(jVar2.y());
                jVar2.X();
            }
            java.util.Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jVarW.x0((H60.p) it.next());
            }
        }
        if (jVarW.T() == null || jVarW.T().equals(jVar)) {
            return;
        }
        jVar.x0(jVarW);
    }

    public final void f3(H60.j jVar) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (H60.p pVar : jVar.g) {
            if (pVar instanceof H60.t) {
                H60.t tVar = (H60.t) pVar;
                if (!tVar.v0()) {
                    arrayList.add(tVar);
                }
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            H60.p pVar2 = (H60.p) arrayList.get(size);
            jVar.Z(pVar2);
            Q2().j2(new H60.t(org.eclipse.jgit.transport.M.c));
            Q2().j2(pVar2);
        }
    }

    public H60.f.a g3() {
        return this.m;
    }

    public H60.f h3(H60.f.a aVar) {
        F60.f.m(aVar);
        this.m = aVar;
        return this;
    }

    public H60.f i3(org.jsoup.parser.g gVar) {
        this.n = gVar;
        return this;
    }

    public org.jsoup.parser.g j3() {
        return this.n;
    }

    public H60.f.b k3() {
        return this.o;
    }

    public H60.f l3(H60.f.b bVar) {
        this.o = bVar;
        return this;
    }

    @Override // H60.j, H60.p
    /* renamed from: m3, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public H60.f h0() {
        H60.f fVar = new H60.f(l());
        H60.b bVar = this.h;
        if (bVar != null) {
            fVar.h = bVar.clone();
        }
        fVar.m = this.m.clone();
        return fVar;
    }

    public java.lang.String n3() {
        H60.j jVarW2 = a3().w2(r);
        return jVarW2 != null ? G60.f.n(jVarW2.H2()).trim() : "";
    }

    public void o3(java.lang.String str) {
        F60.f.m(str);
        H60.j jVarW2 = a3().w2(r);
        if (jVarW2 == null) {
            jVarW2 = a3().z0("title");
        }
        jVarW2.G2(str);
    }

    public void p3(boolean z) {
        this.q = z;
    }

    public boolean q3() {
        return this.q;
    }
}
