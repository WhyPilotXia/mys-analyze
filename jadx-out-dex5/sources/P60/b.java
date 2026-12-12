package p60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class b {
    public p60.b.a a;

    public static class a {
        public long A;
        public long B;
        public long C;
        public p60.b.C0164b.a[] D;
        public long a;
        public long b;
        public long c;
        public long d;
        public long e;
        public java.util.Set<e60.M> f;
        public java.util.Set<e60.M> g;
        public java.util.Set<e60.M> h;
        public java.util.List<W50.d> i;
        public java.util.Set<e60.M> j;
        public int k;
        public int l;
        public int m;
        public long n;
        public long o;
        public long p;
        public long q;
        public long r;
        public long s;
        public long t;
        public long u;
        public long v;
        public long w;
        public long x;
        public long y;
        public long z;

        public a() {
            p60.b.C0164b.a[] aVarArr = new p60.b.C0164b.a[5];
            this.D = aVarArr;
            aVarArr[1] = new p60.b.C0164b.a();
            this.D[2] = new p60.b.C0164b.a();
            this.D[3] = new p60.b.C0164b.a();
            this.D[4] = new p60.b.C0164b.a();
        }
    }

    /* renamed from: p60.b$b, reason: collision with other inner class name */
    public static class C0164b {
        public p60.b.C0164b.a a;

        /* renamed from: p60.b$b$a */
        public static class a {
            public long a;
            public long b;
            public long c;
            public long d;
            public long e;
            public long f;
        }

        public C0164b(p60.b.C0164b.a aVar) {
            this.a = aVar;
        }

        public long a() {
            return this.a.e;
        }

        public long b() {
            return this.a.f;
        }

        public long c() {
            return this.a.b;
        }

        public long d() {
            return this.a.a;
        }

        public long e() {
            return this.a.d;
        }

        public long f() {
            return this.a.c;
        }
    }

    public b(p60.b.a aVar) {
        this.a = aVar;
    }

    public long A() {
        return this.a.y;
    }

    public long B() {
        return this.a.s;
    }

    public long C() {
        return this.a.p;
    }

    public long D() {
        return this.a.n;
    }

    public double E() {
        return B() / (A() / 1000.0d);
    }

    public long F() {
        return this.a.A;
    }

    public java.util.Set<e60.M> G() {
        return this.a.g;
    }

    public long H() {
        return this.a.b;
    }

    public boolean I() {
        return this.a.k > 0;
    }

    public p60.b.C0164b a(int i) {
        return new p60.b.C0164b(this.a.D[i]);
    }

    public long b() {
        return this.a.a;
    }

    public long c() {
        return this.a.o;
    }

    public java.util.Set<e60.M> d() {
        return this.a.h;
    }

    public int e() {
        return this.a.l;
    }

    public int f() {
        return this.a.m;
    }

    public int g() {
        return this.a.k;
    }

    public long h() {
        return this.a.c;
    }

    public java.util.Set<e60.M> i() {
        return this.a.f;
    }

    public java.lang.String j() {
        return java.text.MessageFormat.format(P50.a.d().T8, java.lang.Long.valueOf(this.a.n), java.lang.Long.valueOf(this.a.p), java.lang.Long.valueOf(this.a.q), java.lang.Long.valueOf(this.a.r));
    }

    public long k() {
        return this.a.d;
    }

    public java.util.Map<java.lang.Integer, p60.b.C0164b> l() {
        java.util.HashMap map = new java.util.HashMap();
        map.put(3, new p60.b.C0164b(this.a.D[3]));
        map.put(1, new p60.b.C0164b(this.a.D[1]));
        map.put(4, new p60.b.C0164b(this.a.D[4]));
        map.put(2, new p60.b.C0164b(this.a.D[2]));
        return map;
    }

    public long m() {
        return this.a.B;
    }

    public long n() {
        return this.a.C;
    }

    public long o() {
        return this.a.z;
    }

    public long p() {
        return this.a.r;
    }

    public long q() {
        return this.a.q;
    }

    public java.util.List<W50.d> r() {
        return this.a.i;
    }

    public java.util.Set<e60.M> s() {
        return this.a.j;
    }

    public long t() {
        return this.a.t;
    }

    public long u() {
        return this.a.x;
    }

    public long v() {
        return this.a.u;
    }

    public long w() {
        return this.a.e;
    }

    public long x() {
        return this.a.v;
    }

    public long y() {
        return this.a.w;
    }

    public long z() {
        p60.b.a aVar = this.a;
        return aVar.u + aVar.v + aVar.w + aVar.x + aVar.y;
    }
}
