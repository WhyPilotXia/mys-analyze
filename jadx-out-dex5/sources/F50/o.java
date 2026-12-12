package F50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class o<S extends F50.t> {
    public static final F50.b f = new F50.o.a();
    public F50.h a;
    public F50.j<S> b;
    public F50.i<S> c;
    public F50.i<S> d;
    public F50.o<S>.b e;

    public class a extends F50.n {
        @Override // F50.n
        public <S extends F50.t> void h(F50.h hVar, F50.j<S> jVar, F50.i<S> iVar, F50.i<S> iVar2, F50.g gVar) {
            new F50.o(hVar, jVar, iVar, iVar2, gVar, null);
        }
    }

    public class b {
        public F50.o<S>.b.AbstractC0022b a = new F50.o.b.c();
        public F50.o<S>.b.AbstractC0022b b = new F50.o.b.a();
        public int c;
        public int d;
        public int e;
        public int f;
        public F50.g g;

        public class a extends F50.o<S>.b.AbstractC0022b {
            public a() {
                super();
            }

            @Override // F50.o.b.AbstractC0022b
            public final void a(int i, int i2) {
                F50.o.b bVar = F50.o.b.this;
                if (i2 <= bVar.c || i2 + i <= bVar.e) {
                    if (i > bVar.a.e) {
                        this.i = i;
                    } else {
                        this.h = i;
                    }
                }
            }

            @Override // F50.o.b.AbstractC0022b
            public final int e(int i) {
                return i - 1;
            }

            @Override // F50.o.b.AbstractC0022b
            public final int f(int i) {
                return i;
            }

            @Override // F50.o.b.AbstractC0022b
            public final boolean j(int i, int i2) {
                return i < i2;
            }

            @Override // F50.o.b.AbstractC0022b
            public final boolean l(int i, int i2, int i3, long j) {
                F50.o<S>.b.AbstractC0022b abstractC0022b = F50.o.b.this.a;
                if (i2 < abstractC0022b.c || i2 > abstractC0022b.d || ((i + i2) - abstractC0022b.e) % 2 != 0 || i3 > abstractC0022b.h(i, i2)) {
                    return false;
                }
                k(F50.o.b.this.a.g(i, i2), j);
                return true;
            }

            @Override // F50.o.b.AbstractC0022b
            public final int n(int i, int i2) {
                int i3;
                while (true) {
                    F50.o.b bVar = F50.o.b.this;
                    if (i2 <= bVar.c || (i3 = i + i2) <= bVar.e || !F50.o.this.b.a(F50.o.this.c, i2 - 1, F50.o.this.d, i3 - 1)) {
                        break;
                    }
                    i2--;
                }
                return i2;
            }
        }

        /* renamed from: F50.o$b$b, reason: collision with other inner class name */
        public abstract class AbstractC0022b {
            public v60.B a = new v60.B();
            public v60.E b = new v60.E();
            public int c;
            public int d;
            public int e;
            public int f;
            public int g;
            public int h;
            public int i;

            public AbstractC0022b() {
            }

            public abstract void a(int i, int i2);

            public boolean b(int i) {
                long jM;
                int iE;
                this.f = this.c;
                this.g = this.d;
                this.c = c(this.e - i);
                int iC = c(this.e + i);
                this.d = iC;
                for (int i2 = iC; i2 >= this.c; i2 -= 2) {
                    if (java.lang.Thread.interrupted()) {
                        throw new H50.C0249j();
                    }
                    long j = -1;
                    int i3 = -1;
                    if (i2 > this.f) {
                        int i4 = i2 - 1;
                        int iD = d(i - 1, i4);
                        int iE2 = this.a.e(iD);
                        int iN = n(i4, iE2);
                        jM = iE2 != iN ? m(i4, iN) : this.b.e(iD);
                        if (l(i, i4, iN, jM)) {
                            return true;
                        }
                        iE = e(iN);
                    } else {
                        jM = -1;
                        iE = -1;
                    }
                    if (i2 < this.g) {
                        int i5 = i2 + 1;
                        int iD2 = d(i - 1, i5);
                        int iE3 = this.a.e(iD2);
                        int iN2 = n(i5, iE3);
                        long jM2 = iE3 != iN2 ? m(i5, iN2) : this.b.e(iD2);
                        if (l(i, i5, iN2, jM2)) {
                            return true;
                        }
                        int iF = f(iN2);
                        j = jM2;
                        i3 = iF;
                    }
                    if (i2 < this.g && (i2 <= this.f || !j(iE, i3))) {
                        jM = j;
                        iE = i3;
                    }
                    if (l(i, i2, iE, jM)) {
                        return true;
                    }
                    a(i2, iE);
                    int iD3 = d(i, i2);
                    this.a.g(iD3, iE);
                    this.b.g(iD3, jM);
                }
                return false;
            }

            public final int c(int i) {
                int i2 = this.h;
                if (i < i2) {
                    return i2 + ((i ^ i2) & 1);
                }
                int i3 = this.i;
                return i > i3 ? i3 - ((i ^ i3) & 1) : i;
            }

            public final int d(int i, int i2) {
                int i3 = i + i2;
                int i4 = this.e;
                if ((i3 - i4) % 2 == 0) {
                    return (i3 - i4) / 2;
                }
                throw new java.lang.RuntimeException(java.text.MessageFormat.format(P50.a.d().Jc, java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(i2), java.lang.Integer.valueOf(this.e)));
            }

            public abstract int e(int i);

            public abstract int f(int i);

            public final long g(int i, int i2) {
                if (i2 < this.c || i2 > this.d) {
                    throw new java.lang.RuntimeException(java.text.MessageFormat.format(P50.a.d().G6, java.lang.Integer.valueOf(i2), java.lang.Integer.valueOf(this.c), java.lang.Integer.valueOf(this.d)));
                }
                return this.b.e(d(i, i2));
            }

            public final int h(int i, int i2) {
                if (i2 < this.c || i2 > this.d) {
                    throw new java.lang.RuntimeException(java.text.MessageFormat.format(P50.a.d().G6, java.lang.Integer.valueOf(i2), java.lang.Integer.valueOf(this.c), java.lang.Integer.valueOf(this.d)));
                }
                return this.a.e(d(i, i2));
            }

            public void i(int i, int i2, int i3, int i4) {
                this.h = i3;
                this.i = i4;
                this.e = i;
                this.d = i;
                this.c = i;
                this.a.b();
                this.a.a(i2);
                this.b.b();
                this.b.a(m(i, i2));
            }

            public abstract boolean j(int i, int i2);

            public final boolean k(long j, long j2) {
                int iO = o(j);
                int iO2 = o(j2);
                int iP = p(j);
                int iP2 = p(j2);
                if (iO > iO2 || iP > iP2) {
                    iP = iP2;
                    iO = iO2;
                }
                F50.o.b.this.g = new F50.g(iO, iO2, iP, iP2);
                return true;
            }

            public abstract boolean l(int i, int i2, int i3, long j);

            public final long m(int i, int i2) {
                return (i2 << 32) | (i + i2);
            }

            public abstract int n(int i, int i2);

            public final int o(long j) {
                return (int) (j >>> 32);
            }

            public final int p(long j) {
                return (int) j;
            }
        }

        public class c extends F50.o<S>.b.AbstractC0022b {
            public c() {
                super();
            }

            @Override // F50.o.b.AbstractC0022b
            public final void a(int i, int i2) {
                F50.o.b bVar = F50.o.b.this;
                if (i2 >= bVar.d || i2 + i >= bVar.f) {
                    if (i > bVar.b.e) {
                        this.i = i;
                    } else {
                        this.h = i;
                    }
                }
            }

            @Override // F50.o.b.AbstractC0022b
            public final int e(int i) {
                return i;
            }

            @Override // F50.o.b.AbstractC0022b
            public final int f(int i) {
                return i + 1;
            }

            @Override // F50.o.b.AbstractC0022b
            public final boolean j(int i, int i2) {
                return i > i2;
            }

            @Override // F50.o.b.AbstractC0022b
            public final boolean l(int i, int i2, int i3, long j) {
                F50.o<S>.b.AbstractC0022b abstractC0022b = F50.o.b.this.b;
                if (i2 < abstractC0022b.c || i2 > abstractC0022b.d) {
                    return false;
                }
                int i4 = i - 1;
                if (((i4 + i2) - abstractC0022b.e) % 2 != 0 || i3 < abstractC0022b.h(i4, i2)) {
                    return false;
                }
                k(j, F50.o.b.this.b.g(i4, i2));
                return true;
            }

            @Override // F50.o.b.AbstractC0022b
            public final int n(int i, int i2) {
                int i3;
                while (true) {
                    F50.o.b bVar = F50.o.b.this;
                    if (i2 >= bVar.d || (i3 = i + i2) >= bVar.f || !F50.o.this.b.a(F50.o.this.c, i2, F50.o.this.d, i3)) {
                        break;
                    }
                    i2++;
                }
                return i2;
            }
        }

        public b() {
        }

        public F50.g b(int i, int i2, int i3, int i4) {
            if (i == i2 || i3 == i4) {
                return new F50.g(i, i2, i3, i4);
            }
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            int i5 = i3 - i2;
            int i6 = i4 - i;
            this.a.i(i3 - i, i, i5, i6);
            this.b.i(i4 - i2, i2, i5, i6);
            for (int i7 = 1; !this.a.b(i7) && !this.b.b(i7); i7++) {
            }
            return this.g;
        }

        public void c(int i, int i2, int i3, int i4) {
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            int i5 = i3 - i;
            int iN = this.a.n(i5, i);
            this.c = iN;
            this.e = i5 + iN;
            int i6 = i4 - i2;
            int iN2 = this.b.n(i6, i2);
            this.d = iN2;
            this.f = i6 + iN2;
        }
    }

    public o(F50.h hVar, F50.j<S> jVar, F50.i<S> iVar, F50.i<S> iVar2, F50.g gVar) {
        this.e = new F50.o.b();
        this.a = hVar;
        this.b = jVar;
        this.c = iVar;
        this.d = iVar2;
        b(gVar);
    }

    public static void c(java.lang.String[] strArr) {
        if (strArr.length != 2) {
            java.lang.System.err.println(P50.a.d().F7);
            java.lang.System.exit(1);
        }
        try {
            java.lang.System.out.println(f.d(F50.r.a, new F50.q(new java.io.File(strArr[0])), new F50.q(new java.io.File(strArr[1]))).toString());
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public void a(int i, int i2, int i3, int i4) {
        F50.g gVarB = this.e.b(i, i2, i3, i4);
        int i5 = gVarB.a;
        if (i < i5 || i3 < gVarB.c) {
            int i6 = gVarB.c - i5;
            int iN = this.e.b.n(i6, i5);
            a(i, iN, i3, i6 + iN);
        }
        if (gVarB.k() != F50.g.a.EMPTY) {
            F50.h hVar = this.a;
            hVar.add(hVar.size(), gVarB);
        }
        int i7 = gVarB.b;
        if (i2 > i7 || i4 > gVarB.d) {
            int i8 = gVarB.d - i7;
            int iN2 = this.e.a.n(i8, i7);
            a(iN2, i2, i8 + iN2, i4);
        }
    }

    public final void b(F50.g gVar) {
        this.e.c(gVar.a, gVar.b, gVar.c, gVar.d);
        F50.o<S>.b bVar = this.e;
        int i = bVar.c;
        int i2 = bVar.d;
        if (i < i2 || bVar.e < bVar.f) {
            a(i, i2, bVar.e, bVar.f);
        }
    }

    public /* synthetic */ o(F50.h hVar, F50.j jVar, F50.i iVar, F50.i iVar2, F50.g gVar, F50.o oVar) {
        this(hVar, jVar, iVar, iVar2, gVar);
    }
}
