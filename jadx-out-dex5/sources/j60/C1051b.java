package j60;

/* renamed from: j60.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1051b extends j60.AbstractC1052c {
    public static final byte[] e = {A20.i.Q0, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public final j60.AbstractC1056g[] c;
    public int d;

    /* renamed from: j60.b$a */
    public class a implements java.util.Iterator<j60.C1055f> {
        public int a;
        public java.util.Iterator<j60.C1055f> b;
        public final /* synthetic */ e60.I d;
        public final /* synthetic */ e60.V e;

        public a(e60.I i, e60.V v) {
            this.d = i;
            this.e = v;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public j60.C1055f next() {
            if (hasNext()) {
                return this.b.next();
            }
            throw new java.util.NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            java.util.Iterator<j60.C1055f> it = this.b;
            if (it != null && it.hasNext()) {
                return true;
            }
            while (this.a < j60.C1051b.this.c.length) {
                j60.AbstractC1056g[] abstractC1056gArr = j60.C1051b.this.c;
                int i = this.a;
                j60.AbstractC1056g abstractC1056g = abstractC1056gArr[i];
                if (abstractC1056g != null) {
                    try {
                        this.d.O0(j60.C1051b.this.a >> 1, i);
                        java.util.Iterator<j60.C1055f> itD = abstractC1056g.d(this.d, this.e);
                        this.b = itD;
                        if (itD.hasNext()) {
                            this.a++;
                            return true;
                        }
                    } catch (java.io.IOException e) {
                        throw new java.lang.RuntimeException(e);
                    }
                }
                this.a++;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    /* renamed from: j60.b$b, reason: collision with other inner class name */
    public class C0138b extends j60.AbstractC1056g {
        public final e60.M a;

        public C0138b(e60.M m) {
            this.a = m;
        }

        @Override // j60.AbstractC1056g
        public int a(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
            return h(abstractC0782b, v).a(abstractC0782b, v);
        }

        @Override // j60.AbstractC1056g
        public j60.C1055f b(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
            return h(abstractC0782b, v).b(abstractC0782b, v);
        }

        @Override // j60.AbstractC1056g
        public e60.M c() {
            return this.a;
        }

        @Override // j60.AbstractC1056g
        public java.util.Iterator<j60.C1055f> d(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
            return h(abstractC0782b, v).d(abstractC0782b, v);
        }

        @Override // j60.AbstractC1056g
        public j60.AbstractC1052c e(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2, e60.V v) throws java.io.IOException {
            return h(abstractC0782b, v).e(abstractC0782b, abstractC0782b2, v);
        }

        @Override // j60.AbstractC1056g
        public e60.M f(e60.T t) {
            return this.a;
        }

        public final j60.AbstractC1052c h(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
            j60.AbstractC1052c abstractC1052cB0 = j60.C1060k.b0(abstractC0782b.a(j60.C1051b.this.a + 2), this.a, v);
            j60.C1051b.this.c[j60.C1051b.this.k(abstractC0782b)] = abstractC1052cB0;
            return abstractC1052cB0;
        }
    }

    public C1051b(int i) {
        super(i);
        this.c = new j60.AbstractC1056g[256];
    }

    public static j60.AbstractC1052c n(j60.AbstractC1056g abstractC1056g, e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
        if (abstractC1056g == null) {
            return null;
        }
        return abstractC1056g instanceof j60.AbstractC1052c ? (j60.AbstractC1052c) abstractC1056g : ((j60.C1051b.C0138b) abstractC1056g).h(abstractC0782b, v);
    }

    @Override // j60.AbstractC1056g
    public int a(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
        if (192 <= this.d) {
            return A20.i.p0;
        }
        e60.I i = new e60.I();
        i.v0(abstractC0782b);
        int iA = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            j60.AbstractC1056g abstractC1056g = this.c[i2];
            if (abstractC1056g != null) {
                i.O0(this.a >> 1, i2);
                iA += abstractC1056g.a(i, v);
                if (256 < iA) {
                    break;
                }
            }
        }
        return iA;
    }

    @Override // j60.AbstractC1056g
    public j60.C1055f b(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
        j60.AbstractC1056g abstractC1056g = this.c[k(abstractC0782b)];
        if (abstractC1056g != null) {
            return abstractC1056g.b(abstractC0782b, v);
        }
        return null;
    }

    @Override // j60.AbstractC1056g
    public e60.M c() {
        java.lang.Throwable th = null;
        try {
            e60.T.b bVar = new e60.T.b();
            try {
                return bVar.f(j(false, null));
            } finally {
                bVar.close();
            }
        } catch (java.lang.Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null == th2) {
                throw null;
            }
            try {
                th.addSuppressed(th2);
                throw null;
            } catch (java.io.IOException e2) {
                throw new java.lang.RuntimeException(e2);
            }
            throw new java.lang.RuntimeException(e2);
        }
    }

    @Override // j60.AbstractC1056g
    public java.util.Iterator<j60.C1055f> d(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
        e60.I i = new e60.I();
        i.v0(abstractC0782b);
        return new j60.C1051b.a(i, v);
    }

    @Override // j60.AbstractC1056g
    public j60.AbstractC1052c e(e60.AbstractC0782b abstractC0782b, e60.AbstractC0782b abstractC0782b2, e60.V v) throws java.io.IOException {
        int iK = k(abstractC0782b);
        j60.AbstractC1052c abstractC1052c = this.c[iK];
        if (abstractC1052c == null) {
            if (abstractC0782b2 == null) {
                return this;
            }
            this.c[iK] = new j60.C1053d(this.a + 2).e(abstractC0782b, abstractC0782b2, v);
            this.d++;
            return this;
        }
        j60.AbstractC1052c abstractC1052cE = abstractC1052c.e(abstractC0782b, abstractC0782b2, v);
        if (abstractC1052cE != null) {
            if (abstractC1052cE != abstractC1052c) {
                this.c[iK] = abstractC1052cE;
            }
            return this;
        }
        this.c[iK] = null;
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            return null;
        }
        return l(abstractC0782b, v);
    }

    @Override // j60.AbstractC1056g
    public e60.M f(e60.T t) throws java.io.IOException {
        return t.w(j(true, t));
    }

    @Override // j60.AbstractC1052c
    public j60.AbstractC1052c g(j60.C1055f c1055f) {
        int iK = k(c1055f);
        j60.AbstractC1052c abstractC1052c = (j60.AbstractC1052c) this.c[iK];
        if (abstractC1052c == null) {
            this.c[iK] = new j60.C1053d(this.a + 2).g(c1055f);
            this.d++;
        } else {
            j60.AbstractC1052c abstractC1052cG = abstractC1052c.g(c1055f);
            if (abstractC1052cG != abstractC1052c) {
                this.c[iK] = abstractC1052cG;
            }
        }
        return this;
    }

    public final e60.A0 j(boolean z, e60.T t) throws java.io.IOException {
        e60.A0 a0 = new e60.A0(q());
        j60.C1054e c1054e = this.b;
        for (int i = 0; i < 256; i++) {
            j60.AbstractC1056g abstractC1056g = this.c[i];
            if (abstractC1056g != null) {
                byte[] bArr = e;
                byte[] bArr2 = {bArr[i >>> 4], bArr[i & 15]};
                j60.C1054e c1054e2 = c1054e;
                while (c1054e2 != null && c1054e2.S0(bArr2, 0, 2, e60.AbstractC0773A.j) < 0) {
                    c1054e2.Q0(a0);
                    c1054e2 = c1054e2.m;
                }
                a0.e(bArr2, 0, 2, e60.AbstractC0773A.j, z ? abstractC1056g.f(t) : abstractC1056g.c());
                c1054e = c1054e2;
            }
        }
        while (c1054e != null) {
            c1054e.Q0(a0);
            c1054e = c1054e.m;
        }
        return a0;
    }

    public final int k(e60.AbstractC0782b abstractC0782b) {
        return abstractC0782b.A(this.a >> 1);
    }

    public j60.AbstractC1052c l(e60.AbstractC0782b abstractC0782b, e60.V v) throws java.io.IOException {
        if (a(abstractC0782b, v) >= 256) {
            return this;
        }
        j60.AbstractC1052c c1053d = new j60.C1053d(this.a);
        java.util.Iterator<j60.C1055f> itD = d(abstractC0782b, v);
        while (itD.hasNext()) {
            c1053d = c1053d.g(itD.next());
        }
        c1053d.b = this.b;
        return c1053d;
    }

    public j60.AbstractC1056g m(int i) {
        return this.c[i];
    }

    public void o(int i, e60.M m) {
        this.c[i] = new j60.C1051b.C0138b(m);
        this.d++;
    }

    public void p(int i, j60.AbstractC1052c abstractC1052c) {
        this.c[i] = abstractC1052c;
        this.d++;
    }

    public final int q() {
        int iJ = this.d * e60.A0.j(e60.AbstractC0773A.j, 2);
        for (j60.C1054e c1054e = this.b; c1054e != null; c1054e = c1054e.m) {
            iJ += c1054e.T0();
        }
        return iJ;
    }
}
