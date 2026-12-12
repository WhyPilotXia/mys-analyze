package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class k {
    public static final n60.k a = new n60.k.a(null);
    public static final n60.k b = new n60.k.d(0 == true ? 1 : 0);
    public static final n60.k c = new n60.k.e(0 == true ? 1 : 0);
    public static final n60.k d = new n60.k.c(0 == true ? 1 : 0);
    public static final n60.k e = new n60.k.b(0 == true ? 1 : 0);

    public static final class a extends n60.k {
        public a() {
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return this;
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) {
            return true;
        }

        @Override // n60.k
        public boolean d() {
            return false;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return q20.g.f;
        }

        public /* synthetic */ a(n60.k.a aVar) {
            this();
        }
    }

    public static final class b extends n60.k {
        public b() {
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return this;
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) {
            throw new java.lang.UnsupportedOperationException(P50.a.d().X);
        }

        @Override // n60.k
        public boolean d() {
            return false;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return "MERGE_BASE";
        }

        public /* synthetic */ b(n60.k.b bVar) {
            this();
        }
    }

    public static final class c extends n60.k {
        public c() {
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return this;
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) {
            return f.u1() < 2;
        }

        @Override // n60.k
        public boolean d() {
            return false;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return "NO_MERGES";
        }

        public /* synthetic */ c(n60.k.c cVar) {
            this();
        }
    }

    public static final class d extends n60.k {
        public d() {
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return this;
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) {
            return false;
        }

        @Override // n60.k
        public boolean d() {
            return false;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return "NONE";
        }

        public /* synthetic */ d(n60.k.d dVar) {
            this();
        }
    }

    public static final class e extends n60.k {
        public e() {
        }

        @Override // n60.k
        /* renamed from: a */
        public n60.k clone() {
            return this;
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) {
            return f.u1() >= 2;
        }

        @Override // n60.k
        public boolean d() {
            return false;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return "ONLY_MERGES";
        }

        public /* synthetic */ e(n60.k.e eVar) {
            this();
        }
    }

    @Override // 
    /* renamed from: a */
    public abstract n60.k clone();

    public abstract boolean b(m60.O o, m60.F f) throws java.io.IOException, H50.K;

    public n60.k c() {
        return n60.g.e(this);
    }

    public boolean d() {
        return true;
    }

    public java.lang.String toString() {
        java.lang.String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        return name.replace('$', '.');
    }
}
