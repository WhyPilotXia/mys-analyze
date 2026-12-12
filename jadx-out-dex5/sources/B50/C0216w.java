package B50;

/* renamed from: B50.w, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0216w extends B50.C<java.lang.String> {
    public final m60.O c;
    public m60.F d;
    public int e;
    public boolean f;
    public java.util.List<J50.c> g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final java.util.Comparator<e60.InterfaceC0783b0> k;

    /* renamed from: B50.w$a */
    public class a implements java.util.Comparator<e60.InterfaceC0783b0> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e60.InterfaceC0783b0 interfaceC0783b0, e60.InterfaceC0783b0 interfaceC0783b02) {
            try {
                return b(interfaceC0783b02).compareTo(b(interfaceC0783b0));
            } catch (java.io.IOException unused) {
                return 0;
            }
        }

        public final java.util.Date b(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
            m60.M mG2 = B50.C0216w.this.c.G2(interfaceC0783b0.a());
            B50.C0216w.this.c.C2(mG2);
            return mG2.i1().g();
        }
    }

    /* renamed from: B50.w$b */
    public class b {
        public final e60.InterfaceC0783b0 a;
        public final m60.H b;
        public int c;

        public b(m60.F f, e60.InterfaceC0783b0 interfaceC0783b0, m60.I i) {
            this.a = interfaceC0783b0;
            m60.H hX2 = B50.C0216w.this.c.x2(interfaceC0783b0.getName());
            this.b = hX2;
            i.add(hX2);
            B50.C0216w.this.c.m0(hX2);
            f.Q0(hX2);
            f.d1(hX2);
        }

        public java.lang.String a(e60.M m) throws java.io.IOException {
            return B50.C0216w.this.t(this.a, this.c, m);
        }

        public boolean b(m60.F f) {
            return f.W0(this.b);
        }
    }

    public C0216w(e60.n0 n0Var) {
        super(n0Var);
        this.e = 10;
        this.g = new java.util.ArrayList();
        this.k = new B50.C0216w.a();
        m60.O o = new m60.O(n0Var);
        this.c = o;
        o.Q2(false);
    }

    public static /* synthetic */ java.util.stream.Stream r(java.util.stream.Stream stream) {
        return stream;
    }

    public static /* synthetic */ int s(B50.C0216w.b bVar, B50.C0216w.b bVar2) {
        return bVar.c - bVar2.c;
    }

    public B50.C0216w A(java.lang.String str) throws H50.J, C50.z, java.io.IOException {
        e60.M mA2 = this.a.A2(str);
        if (mA2 != null) {
            return z(mA2);
        }
        throw new C50.z(java.text.MessageFormat.format(P50.a.d().O9, str));
    }

    @Override // B50.C, java.util.concurrent.Callable
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public java.lang.String call() throws C50.AbstractC0228i {
        java.lang.String strL;
        try {
            try {
                a();
                if (this.d == null) {
                    A("HEAD");
                }
                java.util.Map map = (java.util.Map) this.a.m0().p(this.h ? e60.C0805v.G : e60.C0805v.D).stream().filter(new java.util.function.Predicate() { // from class: B50.r
                    @Override // java.util.function.Predicate
                    public final boolean test(java.lang.Object obj) {
                        return this.a.m((e60.InterfaceC0783b0) obj);
                    }
                }).collect(java.util.stream.Collectors.groupingBy(new java.util.function.Function() { // from class: B50.s
                    @Override // java.util.function.Function
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return this.a.p((e60.InterfaceC0783b0) obj);
                    }
                }));
                m60.I i = new m60.I();
                java.util.ArrayList<B50.C0216w.b> arrayList = new java.util.ArrayList();
                java.util.Optional<e60.InterfaceC0783b0> optionalO = o((java.util.List) map.get(this.d));
                if (optionalO.isPresent()) {
                    strL = this.f ? t(optionalO.get(), 0, this.d) : n(optionalO.get().getName());
                } else {
                    this.c.v2(this.d);
                    int i2 = 0;
                    while (true) {
                        m60.F fY2 = this.c.y2();
                        if (fY2 == null) {
                            break;
                        }
                        if (!fY2.Y0(i)) {
                            java.util.Optional<e60.InterfaceC0783b0> optionalO2 = o((java.util.List) map.get(fY2));
                            if (optionalO2.isPresent()) {
                                B50.C0216w.b bVar = new B50.C0216w.b(fY2, optionalO2.get(), i);
                                arrayList.add(bVar);
                                bVar.c = i2;
                            }
                        }
                        for (B50.C0216w.b bVar2 : arrayList) {
                            if (!bVar2.b(fY2)) {
                                bVar2.c++;
                            }
                        }
                        if (arrayList.size() >= this.e) {
                            break;
                        }
                        i2++;
                    }
                    while (true) {
                        m60.F fY22 = this.c.y2();
                        if (fY22 == null) {
                            break;
                        }
                        if (fY22.X0(i)) {
                            for (m60.F f : fY22.v1()) {
                                f.Q0(m60.H.e);
                            }
                        } else {
                            for (B50.C0216w.b bVar3 : arrayList) {
                                if (!bVar3.b(fY22)) {
                                    bVar3.c++;
                                }
                            }
                        }
                    }
                    strL = arrayList.isEmpty() ? this.j ? this.c.c1().g(this.d).l() : null : ((B50.C0216w.b) java.util.Collections.min(arrayList, new java.util.Comparator() { // from class: B50.t
                        @Override // java.util.Comparator
                        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                            return B50.C0216w.s((B50.C0216w.b) obj, (B50.C0216w.b) obj2);
                        }
                    })).a(this.d);
                }
                return strL;
            } catch (java.io.IOException e) {
                throw new C50.p(e.getMessage(), e);
            }
        } finally {
            c(false);
            this.c.close();
        }
    }

    public final boolean m(e60.InterfaceC0783b0 interfaceC0783b0) {
        e60.M mA = interfaceC0783b0.a();
        try {
            if (this.h || this.i) {
                return true;
            }
            if (mA != null) {
                if (this.c.G2(mA) != null) {
                    return true;
                }
            }
            return false;
        } catch (java.io.IOException unused) {
            return false;
        }
    }

    public final java.lang.String n(java.lang.String str) {
        return str.startsWith(e60.C0805v.D) ? str.substring(10) : str.substring(5);
    }

    public final java.util.Optional<e60.InterfaceC0783b0> o(java.util.List<e60.InterfaceC0783b0> list) {
        if (list == null || list.isEmpty()) {
            return java.util.Optional.empty();
        }
        if (this.g.isEmpty()) {
            java.util.Collections.sort(list, this.k);
            return java.util.Optional.of(list.get(0));
        }
        java.util.stream.Stream streamEmpty = java.util.stream.Stream.empty();
        for (final J50.c cVar : this.g) {
            streamEmpty = java.util.stream.Stream.of((java.lang.Object[]) new java.util.stream.Stream[]{streamEmpty, list.stream().filter(new java.util.function.Predicate() { // from class: B50.u
                @Override // java.util.function.Predicate
                public final boolean test(java.lang.Object obj) {
                    return this.a.q(cVar, (e60.InterfaceC0783b0) obj);
                }
            })}).flatMap(new java.util.function.Function() { // from class: B50.v
                @Override // java.util.function.Function
                public final java.lang.Object apply(java.lang.Object obj) {
                    return B50.C0216w.r((java.util.stream.Stream) obj);
                }
            });
        }
        return streamEmpty.sorted(this.k).findFirst();
    }

    public final e60.M p(e60.InterfaceC0783b0 interfaceC0783b0) throws C50.p {
        try {
            e60.M mD = this.a.m0().C(interfaceC0783b0).d();
            return mD == null ? interfaceC0783b0.a() : mD;
        } catch (java.io.IOException e) {
            throw new C50.p(e.getMessage(), e);
        }
    }

    public final /* synthetic */ boolean q(J50.c cVar, e60.InterfaceC0783b0 interfaceC0783b0) {
        cVar.a(n(interfaceC0783b0.getName()));
        boolean zJ = cVar.j();
        cVar.l();
        return zJ;
    }

    public final java.lang.String t(e60.InterfaceC0783b0 interfaceC0783b0, int i, e60.M m) throws java.io.IOException {
        return java.lang.String.format("%s-%d-g%s", n(interfaceC0783b0.getName()), java.lang.Integer.valueOf(i), this.c.c1().g(m).l());
    }

    public B50.C0216w u(boolean z) {
        this.h = z;
        return this;
    }

    public B50.C0216w v(boolean z) {
        this.j = z;
        return this;
    }

    public B50.C0216w w(boolean z) {
        this.f = z;
        return this;
    }

    public B50.C0216w x(java.lang.String... strArr) throws H50.r {
        for (java.lang.String str : strArr) {
            this.g.add(new J50.c(str, (java.lang.Character) null));
        }
        return this;
    }

    public B50.C0216w y(boolean z) {
        this.i = z;
        return this;
    }

    public B50.C0216w z(e60.M m) throws java.io.IOException {
        this.d = this.c.D2(m);
        return this;
    }
}
