package X50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class y {
    public X50.q a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public long h;
    public long i;
    public java.io.OutputStream j;
    public X50.t k;
    public e60.S<X50.y.b> l;
    public X50.c.b m;
    public X50.c.b n;
    public X50.c o;
    public X50.y.c p;
    public X50.y.c q;
    public X50.y.c r;
    public int s;
    public X50.y.d t;

    public class a {
        public final byte a;
        public java.util.List<X50.c.C0079c> b = new java.util.ArrayList();
        public long c;
        public int d;
        public int e;

        public a(byte b) {
            this.a = b;
        }

        public int a(long j) {
            X50.c cVar = new X50.c(X50.r.i, this.a, X50.r.q, java.lang.Math.max(X50.y.this.d, this.b.size() / 65535));
            try {
                java.util.Iterator<X50.c.C0079c> it = this.b.iterator();
                while (it.hasNext()) {
                    cVar.k(it.next());
                }
                if (X50.y.this.o != null) {
                    cVar.k(new X50.c.C0079c(X50.y.this.o.j(), j));
                }
                return cVar.g();
            } catch (X50.b unused) {
                return cVar.g();
            }
        }

        public void b() throws java.io.IOException {
            if (X50.c.n(this.a)) {
                X50.y.this.k.r();
            }
            long size = X50.y.this.k.size();
            c(this.b);
            this.d = (int) (X50.y.this.k.size() - size);
            this.b = null;
        }

        public final void c(java.util.List<X50.c.C0079c> list) throws java.io.IOException {
            this.e = 1;
            while (true) {
                if (X50.y.this.e != 0 && this.e >= X50.y.this.e) {
                    X50.c cVar = new X50.c(X50.r.i, this.a, X50.r.q, java.lang.Math.max(X50.y.this.d, list.size() / 65535));
                    java.util.Iterator<X50.c.C0079c> it = list.iterator();
                    while (it.hasNext()) {
                        cVar.k(it.next());
                    }
                    this.c = X50.y.this.k.size();
                    cVar.q(X50.y.this.k);
                    return;
                }
                list = d(list);
                if (list == null) {
                    return;
                } else {
                    this.e++;
                }
            }
        }

        public final java.util.List<X50.c.C0079c> d(java.util.List<X50.c.C0079c> list) throws java.io.IOException {
            X50.y.c cVar = X50.y.this.new c(this.a);
            java.util.Iterator<X50.c.C0079c> it = list.iterator();
            while (it.hasNext()) {
                cVar.d(it.next());
            }
            if (cVar.a.b.isEmpty()) {
                this.c = X50.y.this.k.size();
                X50.y.this.o.q(X50.y.this.k);
                X50.y.this.o = null;
                return null;
            }
            cVar.c();
            if (X50.y.this.o.m()) {
                X50.y.this.k.r();
            }
            X50.y.this.o = null;
            return cVar.a.b;
        }
    }

    public static class b extends e60.N.b {
        public final v60.E l;

        public b(e60.AbstractC0782b abstractC0782b) {
            super(abstractC0782b);
            this.l = new v60.E(2);
        }

        public void Q0(long j) {
            if (this.l.c(j)) {
                return;
            }
            this.l.a(j);
        }
    }

    public class c {
        public final X50.y.a a;
        public final long b;
        public long c;
        public long d;

        public c(byte b) {
            this.a = X50.y.this.new a(b);
            this.b = X50.y.this.k.size();
        }

        public final void a(X50.c.b bVar) throws X50.b {
            byte bA = bVar.a();
            int iB = X50.y.this.k.b();
            X50.y yVar = X50.y.this;
            yVar.o = new X50.c(bA, this.a.a, iB, yVar.d);
            X50.y.this.o.k(bVar);
        }

        public void b() throws java.io.IOException {
            c();
            X50.y.this.o = null;
            if (X50.y.this.H(this.a)) {
                this.a.b();
            }
            this.d = X50.y.this.k.size() - this.b;
        }

        public void c() throws java.io.IOException {
            this.a.b.add(new X50.c.C0079c(X50.y.this.o.j(), X50.y.this.k.size()));
            X50.y.this.o.q(X50.y.this.k);
        }

        public long d(X50.c.b bVar) throws java.io.IOException {
            if (X50.y.this.o == null) {
                a(bVar);
            } else if (!X50.y.this.o.o(bVar)) {
                c();
                if (X50.y.this.o.m()) {
                    X50.y.this.k.r();
                }
                a(bVar);
            }
            this.c++;
            return X50.y.this.k.size();
        }
    }

    public static class d {
        public final int a;
        public final int b;
        public final int c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;
        public final int h;
        public final long i;
        public final long j;
        public final long k;
        public final long l;
        public final long m;
        public final long n;
        public final int o;
        public final int p;
        public final int q;
        public final int r;

        public d(X50.y yVar, X50.t tVar) {
            this.a = yVar.b;
            this.b = yVar.c;
            this.c = yVar.d;
            this.d = yVar.h;
            this.e = yVar.i;
            this.m = tVar.s();
            this.n = tVar.size();
            this.f = yVar.p.c;
            this.j = yVar.p.d;
            this.g = yVar.q != null ? yVar.q.c : 0L;
            this.k = yVar.q != null ? yVar.q.d : 0L;
            this.h = yVar.s;
            this.i = yVar.r != null ? yVar.r.c : 0L;
            this.l = yVar.r != null ? yVar.r.d : 0L;
            X50.y.a aVar = yVar.p.a;
            this.o = aVar.d;
            this.p = aVar.e;
            X50.y.a aVar2 = yVar.q != null ? yVar.q.a : null;
            this.q = aVar2 != null ? aVar2.d : 0;
            this.r = aVar2 != null ? aVar2.e : 0;
        }

        public int a() {
            return this.b;
        }

        public long b() {
            return this.l;
        }

        public long c() {
            return this.i;
        }

        public long d() {
            return this.e;
        }

        public long e() {
            return this.d;
        }

        public long f() {
            return this.k;
        }

        public long g() {
            return this.g;
        }

        public int h() {
            return this.h;
        }

        public int i() {
            return this.r;
        }

        public int j() {
            return this.q;
        }

        public long k() {
            return this.m;
        }

        public int l() {
            return this.a;
        }

        public long m() {
            return this.j;
        }

        public long n() {
            return this.f;
        }

        public int o() {
            return this.p;
        }

        public int p() {
            return this.o;
        }

        public int q() {
            return this.c;
        }

        public long r() {
            return this.n;
        }
    }

    public y(java.io.OutputStream outputStream) {
        this(new X50.q(), outputStream);
        this.m = null;
        this.n = null;
    }

    public static long A(@A50.b X50.y.c cVar) {
        X50.y.a aVar;
        if (cVar == null || (aVar = cVar.a) == null) {
            return 0L;
        }
        return aVar.c;
    }

    public static int G(java.util.List<X50.y.b> list) {
        int iMax = java.lang.Math.max(2, (int) (java.lang.Math.log(list.size()) / java.lang.Math.log(8.0d)));
        java.util.HashSet hashSet = new java.util.HashSet((int) (list.size() * 0.75f));
        while (true) {
            int i = iMax * 2;
            java.util.Iterator<X50.y.b> it = list.iterator();
            while (it.hasNext()) {
                if (!hashSet.add(it.next().a(i))) {
                    iMax++;
                    if (iMax >= 20) {
                        return 20;
                    }
                    hashSet.clear();
                }
            }
            return iMax;
        }
    }

    public static java.util.List<X50.y.b> J(e60.S<X50.y.b> s) {
        java.util.ArrayList arrayList = new java.util.ArrayList(s.size());
        java.util.Iterator<V> it = s.iterator();
        while (it.hasNext()) {
            arrayList.add((X50.y.b) it.next());
        }
        java.util.Collections.sort(arrayList);
        return arrayList;
    }

    public static long x(@A50.b X50.y.c cVar) {
        if (cVar != null) {
            return cVar.b;
        }
        return 0L;
    }

    public final void B(e60.InterfaceC0783b0 interfaceC0783b0, long j) {
        if (!this.g || interfaceC0783b0.i()) {
            return;
        }
        z(interfaceC0783b0.a(), j);
        z(interfaceC0783b0.d(), j);
    }

    public final /* synthetic */ X50.c.f C(e60.InterfaceC0783b0 interfaceC0783b0) {
        return new X50.c.f(interfaceC0783b0, this.i - this.h);
    }

    public X50.y D(X50.q qVar) {
        if (qVar == null) {
            qVar = new X50.q();
        }
        this.a = qVar;
        return this;
    }

    public X50.y E(long j) {
        this.i = j;
        return this;
    }

    public X50.y F(long j) {
        this.h = j;
        return this;
    }

    public final boolean H(X50.y.a aVar) {
        return aVar.b.size() + (this.o != null ? 1 : 0) > ((aVar != this.p.a || !this.f) ? 1 : 4);
    }

    public X50.y I(java.util.Collection<e60.InterfaceC0783b0> collection) throws java.io.IOException {
        X50.c.b bVar = null;
        for (X50.c.f fVar : collection.stream().map(new java.util.function.Function() { // from class: X50.w
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return this.a.C((e60.InterfaceC0783b0) obj);
            }
        }).sorted(new java.util.Comparator() { // from class: X50.x
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return X50.c.b.b((X50.c.f) obj, (X50.c.f) obj2);
            }
        })) {
            if (bVar != null && X50.c.b.b(bVar, fVar) == 0) {
                K(bVar, fVar);
            }
            B(fVar.d, this.p.d(fVar));
            bVar = fVar;
        }
        return this;
    }

    public final void K(X50.c.b bVar, X50.c.b bVar2) {
        java.lang.String str = P50.a.d().Q9;
        byte[] bArr = bVar.a;
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(str, new java.lang.String(bArr, charset), new java.lang.String(bVar2.a, charset)));
    }

    public final void L() {
        byte[] bArr = new byte[68];
        s(bArr);
        v60.I.l(bArr, 24, A(this.p));
        v60.I.l(bArr, 32, (x(this.q) << 5) | this.s);
        v60.I.l(bArr, 40, A(this.q));
        v60.I.l(bArr, 48, x(this.r));
        v60.I.l(bArr, 56, A(this.r));
        java.util.zip.CRC32 crc32 = new java.util.zip.CRC32();
        crc32.update(bArr, 0, 64);
        v60.I.k(bArr, 64, (int) crc32.getValue());
        this.k.write(bArr, 0, 68);
    }

    public final void M() {
        byte[] bArr = new byte[24];
        s(bArr);
        this.k.write(bArr, 0, 24);
    }

    public void N(java.lang.String str, long j, e60.X x, e60.M m, e60.M m2, @A50.b java.lang.String str2) throws java.io.IOException {
        if (str2 == null) {
            str2 = "";
        }
        java.lang.String str3 = str2;
        q();
        X50.c.d dVar = new X50.c.d(str, j, x, m, m2, str3);
        X50.c.b bVar = this.n;
        if (bVar != null && X50.c.b.b(bVar, dVar) >= 0) {
            K(this.n, dVar);
        }
        this.n = dVar;
        this.r.d(dVar);
    }

    public final void O() throws java.io.IOException {
        java.util.List<X50.y.b> listJ = J(this.l);
        this.l = null;
        this.s = G(listJ);
        this.k.r();
        X50.y.c cVar = new X50.y.c(X50.r.g);
        this.q = cVar;
        cVar.c = listJ.size();
        for (X50.y.b bVar : listJ) {
            this.q.d(new X50.c.e(this.s, bVar, bVar.l));
        }
        this.q.b();
    }

    public void P(e60.InterfaceC0783b0 interfaceC0783b0) throws java.io.IOException {
        Q(interfaceC0783b0, this.i);
    }

    public void Q(e60.InterfaceC0783b0 interfaceC0783b0, long j) throws java.io.IOException {
        long j2 = this.h;
        if (j < j2) {
            throw new java.lang.IllegalArgumentException();
        }
        X50.c.f fVar = new X50.c.f(interfaceC0783b0, j - j2);
        X50.c.b bVar = this.m;
        if (bVar != null && X50.c.b.b(bVar, fVar) >= 0) {
            K(this.m, fVar);
        }
        this.m = fVar;
        B(interfaceC0783b0, this.p.d(fVar));
    }

    public X50.y p() {
        if (this.k != null) {
            throw new java.lang.IllegalStateException("begin() called twice.");
        }
        this.b = this.a.d();
        this.c = this.a.b();
        this.d = this.a.e();
        this.e = this.a.c();
        this.f = this.a.f();
        this.g = this.a.g();
        int i = this.b;
        if (i <= 0) {
            this.b = 4096;
        } else if (i > 16777215) {
            throw new java.lang.IllegalArgumentException();
        }
        if (this.c <= 0) {
            this.c = this.b * 2;
        }
        if (this.d <= 0) {
            this.d = this.b < 61440 ? 16 : 64;
        }
        this.k = new X50.t(this.j, this.b, this.f);
        this.p = new X50.y.c(X50.r.f);
        if (this.g) {
            this.l = new e60.S<>();
        }
        M();
        return this;
    }

    public final void q() throws java.io.IOException {
        if (this.r == null) {
            w();
            this.k.o();
            this.k.w(this.c);
            this.r = new X50.y.c((byte) 103);
        }
    }

    public void r(java.lang.String str, long j) throws java.io.IOException {
        q();
        this.r.d(new X50.c.a(str, j));
    }

    public final void s(byte[] bArr) {
        java.lang.System.arraycopy(X50.r.a, 0, bArr, 0, 4);
        v60.I.k(bArr, 4, 16777216 | (this.f ? this.b : 0));
        v60.I.l(bArr, 8, this.h);
        v60.I.l(bArr, 16, this.i);
    }

    public long t() {
        long size = this.k.size();
        if (size == 0) {
            size += 24;
        }
        if (this.o != null) {
            long size2 = this.k.size();
            size += this.o.g();
            X50.y.a aVar = this.o.b() == 114 ? this.p.a : this.o.b() == 103 ? this.r.a : null;
            if (aVar != null && H(aVar)) {
                if (aVar == this.p.a) {
                    size += this.k.f(r4);
                }
                size += aVar.a(size2);
            }
        }
        return size + 68;
    }

    public X50.y u() throws java.io.IOException {
        w();
        v();
        L();
        this.k.g();
        this.t = new X50.y.d(this, this.k);
        this.k = null;
        this.l = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        return this;
    }

    public final void v() throws java.io.IOException {
        X50.c cVar = this.o;
        if (cVar == null || cVar.b() != 103) {
            return;
        }
        this.r.b();
    }

    public final void w() throws java.io.IOException {
        X50.c cVar = this.o;
        if (cVar == null || cVar.b() != 114) {
            return;
        }
        this.p.b();
        if (this.g && !this.l.isEmpty() && this.p.a.d > 0) {
            O();
        }
        this.l = null;
    }

    public X50.y.d y() {
        return this.t;
    }

    public final void z(e60.M m, long j) {
        if (m != null) {
            X50.y.b bVar = (X50.y.b) this.l.h(m);
            if (bVar == null) {
                bVar = new X50.y.b(m);
                this.l.c(bVar);
            }
            bVar.Q0(j);
        }
    }

    public y(X50.q qVar, java.io.OutputStream outputStream) {
        this.a = qVar;
        this.j = outputStream;
    }
}
