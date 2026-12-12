package m60;

/* renamed from: m60.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1148g implements m60.InterfaceC1141C {
    public final m60.O a;

    /* renamed from: m60.g$a */
    public static class a extends n60.k {
        public final e60.InterfaceC0794j f;
        public final e60.InterfaceC0794j.b g;

        public a(e60.InterfaceC0794j interfaceC0794j) {
            this.f = interfaceC0794j;
            this.g = interfaceC0794j.a();
        }

        public static final void e(m60.F f) {
            for (m60.F f2 : f.v1()) {
                f2.Q0(m60.H.e);
            }
        }

        @Override // n60.k
        /* renamed from: a */
        public final n60.k clone() {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // n60.k
        public final boolean b(m60.O o, m60.F f) {
            if (this.g.o(f)) {
                e(f);
                return false;
            }
            e60.InterfaceC0794j.a aVarB = this.f.b(f);
            if (aVarB == null) {
                this.g.X(f, 1);
                return true;
            }
            this.g.a(aVarB);
            e(f);
            return true;
        }

        @Override // n60.k
        public final boolean d() {
            return false;
        }

        public boolean f(m60.F f) {
            return this.g.o(f);
        }
    }

    public C1148g(m60.O o) throws java.io.IOException {
        this.a = o;
        if (o.c1().o() == null) {
            throw new java.lang.AssertionError("Trying to use bitmapped reachability check on a repository without bitmaps");
        }
    }

    @Override // m60.InterfaceC1141C
    public java.util.Optional<m60.F> a(java.util.Collection<m60.F> collection, java.util.stream.Stream<m60.F> stream) throws java.io.IOException {
        java.util.ArrayList arrayList = new java.util.ArrayList(collection);
        this.a.J2();
        this.a.U2(m60.L.TOPO);
        final m60.C1148g.a aVar = new m60.C1148g.a(this.a.c1().o());
        this.a.R2(aVar);
        java.util.Iterator<m60.F> it = stream.iterator();
        while (it.hasNext()) {
            this.a.v2(it.next());
            while (this.a.y2() != null) {
                arrayList.removeIf(new java.util.function.Predicate() { // from class: m60.f
                    @Override // java.util.function.Predicate
                    public final boolean test(java.lang.Object obj) {
                        return aVar.f((m60.F) obj);
                    }
                });
                if (arrayList.isEmpty()) {
                    return java.util.Optional.empty();
                }
            }
            this.a.J2();
        }
        return java.util.Optional.of((m60.F) arrayList.get(0));
    }
}
