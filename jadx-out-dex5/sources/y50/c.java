package Y50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class c {
    public static final java.lang.String c = " ^";
    public static final java.lang.String d = "..";
    public G50.d a;
    public java.util.Map<e60.M, java.lang.String> b;

    public class a extends G50.i.c {
        public final /* synthetic */ Y50.b d;
        public final /* synthetic */ java.lang.String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(java.lang.String str, Y50.b bVar, java.lang.String str2) {
            super(str);
            this.d = bVar;
            this.e = str2;
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            Y50.c.f(jVar, this.d);
            e60.M mL = Y50.b.l(this.e);
            jVar.I(e60.AbstractC0773A.k);
            jVar.N(mL);
            if (Y50.c.this.b == null) {
                Y50.c.this.b = new java.util.HashMap(4);
            }
            Y50.c.this.b.put(mL, this.e);
        }
    }

    public class b extends G50.i.c {
        public final /* synthetic */ Y50.b d;
        public final /* synthetic */ e60.InterfaceC0783b0 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(java.lang.String str, Y50.b bVar, e60.InterfaceC0783b0 interfaceC0783b0) {
            super(str);
            this.d = bVar;
            this.e = interfaceC0783b0;
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            Y50.c.f(jVar, this.d);
            jVar.I(e60.AbstractC0773A.n);
            jVar.N(this.e.a());
        }
    }

    /* renamed from: Y50.c$c, reason: collision with other inner class name */
    public class C0080c extends G50.i.c {
        public final /* synthetic */ e60.InterfaceC0783b0 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0080c(java.lang.String str, e60.InterfaceC0783b0 interfaceC0783b0) {
            super(str);
            this.d = interfaceC0783b0;
        }

        @Override // G50.i.c
        public void a(G50.j jVar) {
            jVar.I(e60.AbstractC0773A.n);
            jVar.N(this.d.d());
        }
    }

    public static class d extends java.lang.RuntimeException {
        public static final long a = 1;

        public d() {
        }

        public /* synthetic */ d(Y50.c.d dVar) {
            this();
        }
    }

    public c(G50.d dVar) {
        this.a = dVar;
    }

    public static void f(@A50.b G50.j jVar, Y50.b bVar) {
        if (bVar.d(jVar)) {
            return;
        }
        bVar.j(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE);
        throw new Y50.c.d(null);
    }

    public static void g(G50.i iVar, e60.InterfaceC0783b0 interfaceC0783b0) {
        if (interfaceC0783b0 == null || interfaceC0783b0.i()) {
            return;
        }
        if (interfaceC0783b0.e() && interfaceC0783b0.d() == null) {
            return;
        }
        iVar.l(new G50.i.a(l(interfaceC0783b0.getName())));
    }

    public static boolean j(Y50.b bVar) {
        java.lang.String strH = bVar.h();
        return "HEAD".equals(strH) || e60.n0.c1(strH);
    }

    public static Y50.c k() {
        return new Y50.c(G50.d.B());
    }

    public static java.lang.String l(java.lang.String str) {
        return java.lang.String.valueOf(p(str)) + c;
    }

    public static Y50.c m(e60.V v, m60.N n) throws java.io.IOException {
        return new Y50.c(G50.d.E(v, n));
    }

    public static java.lang.String o(java.lang.String str) {
        if (str.startsWith(d)) {
            return str.substring(2);
        }
        return e60.C0805v.G + str;
    }

    public static java.lang.String p(java.lang.String str) {
        if (str.startsWith(e60.C0805v.G)) {
            return str.substring(5);
        }
        return d + str;
    }

    public final void d(G50.i iVar, Y50.b bVar) {
        java.lang.String strP = p(bVar.h());
        e60.InterfaceC0783b0 interfaceC0783b0G = bVar.g();
        e60.InterfaceC0783b0 interfaceC0783b0F = bVar.f();
        if (interfaceC0783b0F == null) {
            f(this.a.q(strP), bVar);
            iVar.l(new G50.i.a(strP));
            g(iVar, interfaceC0783b0G);
        } else {
            if (interfaceC0783b0F.i()) {
                iVar.l(new Y50.c.a(strP, bVar, interfaceC0783b0F.getTarget().getName()).b(false));
                g(iVar, interfaceC0783b0G);
                return;
            }
            iVar.l(new Y50.c.b(strP, bVar, interfaceC0783b0F).b(false));
            if (interfaceC0783b0F.d() != null) {
                iVar.l(new Y50.c.C0080c(l(interfaceC0783b0F.getName()), interfaceC0783b0F).b(false));
            } else {
                g(iVar, interfaceC0783b0G);
            }
        }
    }

    public boolean e(java.util.Collection<Y50.b> collection) {
        try {
            G50.i iVarI = this.a.i();
            for (Y50.b bVar : collection) {
                if (!j(bVar)) {
                    bVar.k(org.eclipse.jgit.transport.M0.a.REJECTED_OTHER_REASON, P50.a.d().S4);
                    Y50.b.a(collection, null);
                    return false;
                }
                d(iVarI, bVar);
            }
            iVarI.e();
            return true;
        } catch (H50.C0250k e) {
            java.lang.String strO = o(e.a());
            java.lang.String strO2 = o(e.b());
            for (Y50.b bVar2 : collection) {
                if (strO.equals(bVar2.h()) || strO2.equals(bVar2.h())) {
                    bVar2.j(org.eclipse.jgit.transport.M0.a.LOCK_FAILURE);
                    break;
                }
            }
            Y50.b.a(collection, null);
            return false;
        } catch (Y50.c.d unused) {
            Y50.b.a(collection, null);
            return false;
        }
    }

    public Y50.c h() {
        Y50.c cVar = new Y50.c(G50.d.B());
        G50.f fVarC = cVar.a.c();
        for (int i = 0; i < this.a.r(); i++) {
            fVarC.k(new G50.j(this.a.p(i)));
        }
        fVarC.e();
        if (this.b != null) {
            cVar.b = new java.util.HashMap(this.b);
        }
        return cVar;
    }

    @A50.b
    public e60.InterfaceC0783b0 i(e60.V v, java.lang.String str) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0N = n(v, str);
        if (interfaceC0783b0N == null) {
            return null;
        }
        if (interfaceC0783b0N.i()) {
            return q(v, interfaceC0783b0N, 0);
        }
        G50.j jVarQ = this.a.q(l(str));
        return (jVarQ == null || jVarQ.q() != 57344) ? interfaceC0783b0N : new e60.O.b(e60.InterfaceC0783b0.a.PACKED, interfaceC0783b0N.getName(), interfaceC0783b0N.a(), jVarQ.o());
    }

    public final e60.InterfaceC0783b0 n(e60.V v, java.lang.String str) throws java.io.IOException {
        G50.j jVarQ = this.a.q(p(str));
        if (jVarQ != null) {
            return r(v, jVarQ, str);
        }
        return null;
    }

    public final e60.InterfaceC0783b0 q(e60.V v, e60.InterfaceC0783b0 interfaceC0783b0, int i) throws java.io.IOException {
        e60.InterfaceC0783b0 interfaceC0783b0N;
        return (!interfaceC0783b0.i() || i >= 5 || (interfaceC0783b0N = n(v, interfaceC0783b0.getTarget().getName())) == null) ? interfaceC0783b0 : new e60.w0(interfaceC0783b0.getName(), q(v, interfaceC0783b0N, i + 1));
    }

    public final e60.InterfaceC0783b0 r(e60.V v, G50.j jVar, java.lang.String str) throws java.io.IOException {
        int iQ = jVar.q();
        if (iQ == 57344) {
            return new e60.O.a(e60.InterfaceC0783b0.a.PACKED, str, jVar.o());
        }
        if (iQ != 40960) {
            return null;
        }
        e60.M mO = jVar.o();
        java.util.Map<e60.M, java.lang.String> map = this.b;
        java.lang.String strH = map != null ? map.get(mO) : null;
        if (strH == null) {
            strH = v60.O.h(v.X(mO, 3).e());
        }
        return new e60.w0(str, new e60.O.c(e60.InterfaceC0783b0.a.NEW, strH, null));
    }

    public e60.M s(e60.T t) throws java.io.IOException {
        java.util.Map<e60.M, java.lang.String> map = this.b;
        if (map != null) {
            java.util.Iterator<java.lang.String> it = map.values().iterator();
            while (it.hasNext()) {
                t.j(3, e60.C0805v.b(it.next()));
            }
            this.b = null;
        }
        return this.a.S(t);
    }
}
