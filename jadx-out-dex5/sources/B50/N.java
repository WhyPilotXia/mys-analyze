package B50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class N extends B50.C<java.util.Map<e60.M, java.lang.String>> {
    public static final int h = 86400;
    public static final int i = 65535;
    public final m60.O c;
    public final java.util.List<java.lang.String> d;
    public final java.util.List<e60.M> e;
    public java.util.List<e60.InterfaceC0783b0> f;
    public int g;

    public class a extends m60.O {
        public a(e60.n0 n0Var) {
            super(n0Var);
        }

        @Override // m60.O
        /* renamed from: X2, reason: merged with bridge method [inline-methods] */
        public B50.N.b p0(e60.AbstractC0782b abstractC0782b) {
            return new B50.N.b(abstractC0782b, null);
        }
    }

    public static class b extends m60.F {
        public java.lang.String u;
        public int v;
        public long w;

        public /* synthetic */ b(e60.AbstractC0782b abstractC0782b, B50.N.b bVar) {
            this(abstractC0782b);
        }

        public final java.lang.StringBuilder P1() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(this.u);
            if (this.v > 0) {
                sb.append('~');
                sb.append(this.v);
            }
            return sb;
        }

        @Override // m60.F, m60.J, e60.AbstractC0782b
        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(getClass().getSimpleName());
            sb.append('[');
            if (this.u != null) {
                sb.append((java.lang.CharSequence) P1());
            } else {
                sb.append((java.lang.Object) null);
            }
            sb.append(v40.C1658g.c);
            sb.append(this.w);
            sb.append(']');
            sb.append(' ');
            sb.append(super.toString());
            return sb.toString();
        }

        public b(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
        }
    }

    public N(e60.n0 n0Var) {
        super(n0Var);
        this.g = 65535;
        this.d = new java.util.ArrayList(2);
        this.e = new java.util.ArrayList(2);
        this.c = new B50.N.a(n0Var);
    }

    public static java.lang.String q(java.lang.String str) {
        return str.startsWith(e60.C0805v.B) ? str.substring(11) : str.startsWith(e60.C0805v.D) ? str.substring(10) : str.startsWith(e60.C0805v.G) ? str.substring(5) : str;
    }

    public B50.N e(e60.M m) throws H50.C0260v, C50.p {
        a();
        try {
            this.c.B2(m);
            this.e.add(m.e());
            return this;
        } catch (H50.C0260v e) {
            throw e;
        } catch (java.io.IOException e2) {
            throw new C50.p(e2.getMessage(), e2);
        }
    }

    public B50.N f(java.lang.Iterable<e60.M> iterable) throws H50.C0260v, C50.p {
        java.util.Iterator<e60.M> it = iterable.iterator();
        while (it.hasNext()) {
            e(it.next());
        }
        return this;
    }

    public B50.N g() {
        a();
        if (this.f == null) {
            this.f = new java.util.ArrayList();
        }
        try {
            for (e60.InterfaceC0783b0 interfaceC0783b0 : this.a.m0().p(e60.C0805v.D)) {
                e60.M mA = interfaceC0783b0.a();
                if (mA != null && (this.c.B2(mA) instanceof m60.M)) {
                    k(interfaceC0783b0);
                }
            }
            return this;
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public B50.N h(java.lang.String str) {
        a();
        this.d.add(str);
        return this;
    }

    public final void i(java.lang.String str, java.util.Map<e60.M, java.lang.String> map, m60.C1157p c1157p) throws java.io.IOException {
        java.util.Iterator<e60.InterfaceC0783b0> it = this.a.m0().p(str).iterator();
        while (it.hasNext()) {
            l(it.next(), map, c1157p);
        }
    }

    public final void j(java.util.Map<e60.M, java.lang.String> map, m60.C1157p c1157p) throws java.io.IOException {
        if (this.d.isEmpty()) {
            if (this.f == null) {
                i(e60.C0805v.G, map, c1157p);
            }
        } else {
            java.util.Iterator<java.lang.String> it = this.d.iterator();
            while (it.hasNext()) {
                i(it.next(), map, c1157p);
            }
        }
    }

    public B50.N k(e60.InterfaceC0783b0 interfaceC0783b0) {
        a();
        if (this.f == null) {
            this.f = new java.util.ArrayList();
        }
        this.f.add(interfaceC0783b0);
        return this;
    }

    public final void l(e60.InterfaceC0783b0 interfaceC0783b0, java.util.Map<e60.M, java.lang.String> map, m60.C1157p c1157p) throws java.io.IOException {
        if (interfaceC0783b0.a() == null) {
            return;
        }
        m60.J jB2 = this.c.B2(interfaceC0783b0.a());
        while (jB2 instanceof m60.M) {
            map.put(jB2, interfaceC0783b0.getName());
            jB2 = ((m60.M) jB2).f1();
            this.c.E2(jB2);
        }
        if (!(jB2 instanceof B50.N.b)) {
            if (map.containsKey(jB2)) {
                return;
            }
            map.put(jB2, interfaceC0783b0.getName());
        } else {
            B50.N.b bVar = (B50.N.b) jB2;
            if (bVar.u == null) {
                bVar.u = interfaceC0783b0.getName();
            }
            c1157p.d(bVar);
        }
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public java.util.Map<e60.M, java.lang.String> call() throws C50.AbstractC0228i {
        long j;
        try {
            try {
                java.util.Map<e60.M, java.lang.String> map = new java.util.HashMap<>();
                m60.C1157p c1157p = new m60.C1157p();
                java.util.List<e60.InterfaceC0783b0> list = this.f;
                if (list != null) {
                    java.util.Iterator<e60.InterfaceC0783b0> it = list.iterator();
                    while (it.hasNext()) {
                        l(it.next(), map, c1157p);
                    }
                }
                j(map, c1157p);
                int iO = o() - 86400;
                while (true) {
                    B50.N.b bVar = (B50.N.b) c1157p.a();
                    if (bVar == null) {
                        break;
                    }
                    if (bVar.l1() >= iO) {
                        int i2 = 0;
                        while (i2 < bVar.u1()) {
                            B50.N.b bVar2 = (B50.N.b) this.c.D2(bVar.t1(i2));
                            long j2 = bVar.w + (i2 > 0 ? this.g : 1);
                            if (bVar2.u != null) {
                                j = j2;
                                if (n(bVar.u, j2, bVar2.u, bVar2.w) >= 0) {
                                    i2++;
                                }
                            } else {
                                j = j2;
                            }
                            if (i2 > 0) {
                                java.lang.StringBuilder sbP1 = bVar.P1();
                                sbP1.append('^');
                                sbP1.append(i2 + 1);
                                bVar2.u = sbP1.toString();
                                bVar2.v = 0;
                            } else {
                                bVar2.u = bVar.u;
                                bVar2.v = bVar.v + 1;
                            }
                            bVar2.w = j;
                            c1157p.d(bVar2);
                            i2++;
                        }
                    }
                }
                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(this.e.size());
                for (e60.M m : this.e) {
                    m60.J jB2 = this.c.B2(m);
                    if (jB2 instanceof B50.N.b) {
                        B50.N.b bVar3 = (B50.N.b) jB2;
                        if (bVar3.u != null) {
                            linkedHashMap.put(m, q(bVar3.P1().toString()));
                        }
                    } else {
                        java.lang.String str = map.get(m);
                        if (str != null) {
                            linkedHashMap.put(m, q(str));
                        }
                    }
                }
                c(false);
                this.c.close();
                return linkedHashMap;
            } catch (java.io.IOException e) {
                throw new C50.p(e.getMessage(), e);
            }
        } catch (java.lang.Throwable th) {
            this.c.close();
            throw th;
        }
    }

    public final long n(java.lang.String str, long j, java.lang.String str2, long j2) {
        long j3 = j - j2;
        if (j3 != 0 || this.d.isEmpty()) {
            return j3;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < this.d.size(); i4++) {
            java.lang.String str3 = this.d.get(i4);
            if (i2 < 0 && str.startsWith(str3)) {
                i2 = i4;
            }
            if (i3 < 0 && str2.startsWith(str3)) {
                i3 = i4;
            }
        }
        return i2 - i3;
    }

    public final int o() throws java.io.IOException {
        java.util.Iterator<e60.M> it = this.e.iterator();
        int iL1 = Integer.MAX_VALUE;
        while (it.hasNext()) {
            m60.J jB2 = this.c.B2(it.next());
            while (jB2 instanceof m60.M) {
                jB2 = ((m60.M) jB2).f1();
                this.c.E2(jB2);
            }
            if (jB2 instanceof m60.F) {
                m60.F f = (m60.F) jB2;
                if (f.l1() < iL1) {
                    iL1 = f.l1();
                }
            }
        }
        return iL1;
    }

    public B50.N p(int i2) {
        this.g = i2;
        return this;
    }
}
