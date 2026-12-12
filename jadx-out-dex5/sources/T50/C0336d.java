package T50;

/* renamed from: T50.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0336d {
    public static final int f = 10;
    public static final int g = 22;
    public int a;
    public int b;
    public final T50.C0336d.a[] c;
    public T50.C0336d.a d;
    public T50.C0336d.a e;

    /* renamed from: T50.d$a */
    public static class a {
        public final T50.b0 a;
        public final long b;
        public final int c;
        public final byte[] d;
        public T50.C0336d.a e;
        public T50.C0336d.a f;
        public T50.C0336d.a g;

        public a(T50.b0 b0Var, long j, int i, byte[] bArr) {
            this.a = b0Var;
            this.b = j;
            this.c = i;
            this.d = bArr;
        }
    }

    public C0336d(T50.M m) {
        this(m.c1().b());
    }

    public static int e(long j) {
        return (((int) j) << 22) >>> 22;
    }

    public T50.C0336d.a a(T50.b0 b0Var, long j) {
        for (T50.C0336d.a aVar = this.c[e(j)]; aVar != null; aVar = aVar.e) {
            if (aVar.b == j && b0Var.equals(aVar.a)) {
                h(aVar);
                return aVar;
            }
        }
        return null;
    }

    public int b() {
        return this.b;
    }

    public int c() {
        int length = 0;
        for (T50.C0336d.a aVar = this.d; aVar != null; aVar = aVar.g) {
            length += aVar.d.length;
        }
        return length;
    }

    public int d() {
        int length = 0;
        for (T50.C0336d.a aVar : this.c) {
            for (; aVar != null; aVar = aVar.e) {
                length += aVar.d.length;
            }
        }
        return length;
    }

    public final void f(T50.C0336d.a aVar) {
        T50.C0336d.a aVar2 = this.d;
        aVar.g = aVar2;
        if (aVar2 != null) {
            aVar2.f = aVar;
        } else {
            this.e = aVar;
        }
        aVar.f = null;
        this.d = aVar;
    }

    public final void g(T50.C0336d.a aVar) {
        T50.C0336d.a aVar2 = aVar.f;
        T50.C0336d.a aVar3 = aVar.g;
        if (aVar2 != null) {
            aVar2.g = aVar3;
        } else {
            this.d = aVar3;
        }
        if (aVar3 != null) {
            aVar3.f = aVar2;
        } else {
            this.e = aVar2;
        }
    }

    public final void h(T50.C0336d.a aVar) {
        if (aVar != this.d) {
            g(aVar);
            f(aVar);
        }
    }

    public void i(T50.b0 b0Var, long j, int i, byte[] bArr) {
        if (bArr.length > this.a) {
            return;
        }
        this.b += bArr.length;
        j();
        int iE = e(j);
        T50.C0336d.a aVar = new T50.C0336d.a(b0Var, j, i, bArr);
        T50.C0336d.a[] aVarArr = this.c;
        aVar.e = aVarArr[iE];
        aVarArr[iE] = aVar;
        f(aVar);
    }

    public final void j() {
        T50.C0336d.a aVar;
        while (true) {
            int i = this.b;
            if (i <= this.a || (aVar = this.e) == null) {
                return;
            }
            this.b = i - aVar.d.length;
            g(aVar);
            k(aVar);
        }
    }

    public final void k(T50.C0336d.a aVar) {
        int iE = e(aVar.b);
        T50.C0336d.a[] aVarArr = this.c;
        T50.C0336d.a aVar2 = aVarArr[iE];
        if (aVar2 == aVar) {
            aVarArr[iE] = aVar.e;
            return;
        }
        while (aVar2 != null) {
            T50.C0336d.a aVar3 = aVar2.e;
            if (aVar3 == aVar) {
                aVar2.e = aVar.e;
                return;
            }
            aVar2 = aVar3;
        }
        throw new java.lang.IllegalStateException(java.lang.String.format("entry for %s:%d not in table", aVar.a, java.lang.Long.valueOf(aVar.b)));
    }

    public C0336d(int i) {
        this.a = i;
        this.c = new T50.C0336d.a[1024];
    }
}
