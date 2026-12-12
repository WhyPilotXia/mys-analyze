package T50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class B {
    public static volatile /* synthetic */ int[] p;
    public final T50.a0 a;
    public final java.lang.String b;
    public T50.AbstractC0348p.d c;
    public long d;
    public long[] e;
    public int[] f;
    public long g;
    public long h;
    public long i;
    public long j;
    public p60.b k;
    public X50.y.d l;
    public int m;
    public int n;
    public long o;

    public B(T50.a0 a0Var, java.lang.String str, @A50.a T50.AbstractC0348p.d dVar) {
        this.a = a0Var;
        int iLastIndexOf = str.lastIndexOf(46);
        this.b = iLastIndexOf >= 0 ? str.substring(0, iLastIndexOf) : str;
        this.c = dVar;
        int length = W50.q.e().length;
        this.e = new long[length];
        this.f = new int[length];
    }

    public static java.util.Comparator<T50.B> A() {
        return B(T50.AbstractC0348p.d.DEFAULT_COMPARATOR);
    }

    public static java.util.Comparator<T50.B> B(java.util.Comparator<T50.AbstractC0348p.d> comparator) {
        return java.util.Comparator.comparing(new java.util.function.Function() { // from class: T50.y
            @Override // java.util.function.Function
            public final java.lang.Object apply(java.lang.Object obj) {
                return ((T50.B) obj).q();
            }
        }, comparator).thenComparing(new java.util.Comparator() { // from class: T50.z
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return T50.B.x((T50.B) obj, (T50.B) obj2);
            }
        });
    }

    public static java.util.Comparator<T50.B> C() {
        return new java.util.Comparator() { // from class: T50.A
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return T50.B.y((T50.B) obj, (T50.B) obj2);
            }
        };
    }

    public static java.util.Comparator<T50.B> D() {
        return new java.util.Comparator() { // from class: T50.x
            @Override // java.util.Comparator
            public final int compare(java.lang.Object obj, java.lang.Object obj2) {
                return T50.B.z((T50.B) obj, (T50.B) obj2);
            }
        };
    }

    public static /* synthetic */ int[] a() {
        int[] iArr = p;
        if (iArr != null) {
            return iArr;
        }
        int[] iArr2 = new int[T50.AbstractC0348p.d.valuesCustom().length];
        try {
            iArr2[T50.AbstractC0348p.d.COMPACT.ordinal()] = 3;
        } catch (java.lang.NoSuchFieldError unused) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.GC.ordinal()] = 4;
        } catch (java.lang.NoSuchFieldError unused2) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.GC_REST.ordinal()] = 5;
        } catch (java.lang.NoSuchFieldError unused3) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.GC_TXN.ordinal()] = 6;
        } catch (java.lang.NoSuchFieldError unused4) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.INSERT.ordinal()] = 1;
        } catch (java.lang.NoSuchFieldError unused5) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.RECEIVE.ordinal()] = 2;
        } catch (java.lang.NoSuchFieldError unused6) {
        }
        try {
            iArr2[T50.AbstractC0348p.d.UNREACHABLE_GARBAGE.ordinal()] = 7;
        } catch (java.lang.NoSuchFieldError unused7) {
        }
        p = iArr2;
        return iArr2;
    }

    public static boolean w(T50.AbstractC0348p.d dVar) {
        int i = a()[dVar.ordinal()];
        return i == 4 || i == 5 || i == 6;
    }

    public static /* synthetic */ int x(T50.B b, T50.B b2) {
        T50.AbstractC0348p.d dVarQ = b.q();
        if (dVarQ == b2.q() && w(dVarQ)) {
            W50.q qVar = W50.q.d;
            int iSignum = java.lang.Long.signum(b.k(qVar) - b2.k(qVar));
            if (iSignum != 0) {
                return iSignum;
            }
        }
        int iSignum2 = java.lang.Long.signum(b2.m() - b.m());
        return iSignum2 != 0 ? iSignum2 : java.lang.Long.signum(b.p() - b2.p());
    }

    public static /* synthetic */ int y(T50.B b, T50.B b2) {
        int iCompare = T50.AbstractC0348p.d.DEFAULT_COMPARATOR.reversed().compare(b.q(), b2.q());
        if (iCompare != 0) {
            return iCompare;
        }
        int iSignum = java.lang.Long.signum(b.n() - b2.n());
        return iSignum != 0 ? iSignum : java.lang.Long.signum(b.m() - b2.m());
    }

    public static /* synthetic */ int z(T50.B b, T50.B b2) {
        T50.AbstractC0348p.d dVarQ = b.q();
        if (dVarQ != b2.q() || !w(dVarQ)) {
            return 0;
        }
        W50.q qVar = W50.q.d;
        return java.lang.Long.signum(b2.k(qVar) - b.k(qVar));
    }

    public T50.B E(W50.q qVar, int i) {
        int iC = qVar.c();
        int[] iArr = this.f;
        if (iC >= iArr.length) {
            this.f = java.util.Arrays.copyOf(iArr, iC + 1);
        }
        this.f[iC] = java.lang.Math.max(0, i);
        return this;
    }

    public T50.B F(long j) {
        this.h = java.lang.Math.max(0L, j);
        return this;
    }

    public T50.B G(long j) {
        this.o = java.lang.Math.max(0L, j);
        return this;
    }

    public T50.B H(W50.q qVar, long j) {
        int iC = qVar.c();
        long[] jArr = this.e;
        if (iC >= jArr.length) {
            this.e = java.util.Arrays.copyOf(jArr, iC + 1);
        }
        this.e[iC] = java.lang.Math.max(0L, j);
        return this;
    }

    public T50.B I(int i) {
        this.n = i;
        return this;
    }

    public T50.B J(long j) {
        this.d = j;
        return this;
    }

    public T50.B K(long j) {
        this.j = j;
        return this;
    }

    public T50.B L(long j) {
        this.i = j;
        return this;
    }

    public T50.B M(long j) {
        this.g = java.lang.Math.max(0L, j);
        return this;
    }

    public T50.B N(@A50.a T50.AbstractC0348p.d dVar) {
        this.c = dVar;
        return this;
    }

    public T50.B O(p60.b bVar) {
        this.k = bVar;
        H(W50.q.d, bVar.B());
        M(bVar.D());
        F(bVar.C());
        return this;
    }

    public void P(X50.y.d dVar) {
        this.l = dVar;
        L(dVar.e());
        K(dVar.d());
        W50.q qVar = W50.q.h;
        H(qVar, dVar.r());
        E(qVar, dVar.l());
    }

    public void e(W50.q qVar) {
        this.m = qVar.a() | this.m;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof T50.B) {
            T50.B b = (T50.B) obj;
            if (this.b.equals(b.b) && t().equals(b.t())) {
                return true;
            }
        }
        return false;
    }

    public T50.B f() {
        this.k = null;
        this.l = null;
        return this;
    }

    public int g(W50.q qVar) {
        int iC = qVar.c();
        int[] iArr = this.f;
        if (iC < iArr.length) {
            return iArr[iC];
        }
        return 0;
    }

    public long h() {
        return this.h;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public long i() {
        return this.o;
    }

    public java.lang.String j(W50.q qVar) {
        return java.lang.String.valueOf(this.b) + '.' + qVar.b();
    }

    public long k(W50.q qVar) {
        int iC = qVar.c();
        long[] jArr = this.e;
        if (iC < jArr.length) {
            return jArr[iC];
        }
        return 0L;
    }

    public int l() {
        return this.n;
    }

    public long m() {
        return this.d;
    }

    public long n() {
        return this.j;
    }

    public long o() {
        return this.i;
    }

    public long p() {
        return this.g;
    }

    @A50.a
    public T50.AbstractC0348p.d q() {
        return this.c;
    }

    public p60.b r() {
        return this.k;
    }

    public X50.y.d s() {
        return this.l;
    }

    public T50.a0 t() {
        return this.a;
    }

    public java.lang.String toString() {
        return j(W50.q.d);
    }

    public T50.b0 u(W50.q qVar) {
        return T50.b0.a(t(), j(qVar), qVar);
    }

    public boolean v(W50.q qVar) {
        return (qVar.a() & this.m) != 0;
    }
}
