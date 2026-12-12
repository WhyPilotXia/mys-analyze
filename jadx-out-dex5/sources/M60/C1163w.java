package m60;

/* renamed from: m60.w, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1163w extends m60.AbstractC1161u {
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 16;
    public static final int r = 8;
    public static final int s = 0;
    public static final int t = 1;
    public static final int u = 2;
    public final m60.O g;
    public final m60.C1152k h;
    public int i;
    public int j;
    public int k;
    public int l;
    public java.util.LinkedList<m60.F> m;
    public m60.C1163w.a n;

    /* renamed from: m60.w$a */
    public static class a {
        public final m60.C1163w.a a;
        public final m60.F b;
        public final int c;

        public a(m60.C1163w.a aVar, m60.F f, int i) {
            this.a = aVar;
            this.b = f;
            this.c = i;
        }
    }

    public C1163w(m60.O o2) {
        super(o2.E1());
        this.l = -1;
        this.m = new java.util.LinkedList<>();
        this.g = o2;
        this.h = new m60.C1152k(this.a);
    }

    private void e(m60.F f) {
        int iP = this.g.P();
        int i = this.i | iP;
        this.i = i;
        int i2 = f.l;
        if ((i & i2) != 0) {
            throw new java.lang.IllegalStateException(java.text.MessageFormat.format(P50.a.d().pb, f.Q()));
        }
        f.l = iP | i2;
        this.h.d(f);
    }

    @Override // m60.AbstractC1161u
    public m60.F a() throws java.io.IOException {
        while (!this.m.isEmpty()) {
            m60.F fRemove = this.m.remove();
            if ((fRemove.l & this.l) == 0) {
                return fRemove;
            }
        }
        return null;
    }

    @Override // m60.AbstractC1161u
    public int b() {
        return 0;
    }

    public final m60.F d() throws java.io.IOException {
        while (true) {
            m60.F fA = this.h.a();
            if (fA == null) {
                return null;
            }
            for (m60.F f : fA.o) {
                int i = f.l;
                if ((i & 2) == 0) {
                    if ((i & 1) == 0) {
                        f.a1(this.g);
                    }
                    f.l |= 2;
                    this.h.d(f);
                }
            }
            int i2 = fA.l;
            int i3 = this.i;
            int i4 = i2 & i3;
            boolean z = i4 == i3;
            if (z) {
                i4 |= this.l | 8;
            }
            f(fA, i4);
            int i5 = fA.l;
            if ((i5 & 8) == 0) {
                fA.l = i5 | 16;
                if (z) {
                    fA.l = i5 | 24;
                    return fA;
                }
            } else if (this.h.j(8)) {
                return null;
            }
        }
    }

    public final void f(m60.F f, int i) {
        this.n = null;
        while (true) {
            g(f, i);
            m60.C1163w.a aVar = this.n;
            if (aVar == null) {
                return;
            }
            m60.F f2 = aVar.b;
            int i2 = aVar.c;
            this.n = aVar.a;
            f = f2;
            i = i2;
        }
    }

    public final void g(m60.F f, int i) {
        do {
            m60.F[] fArr = f.o;
            if (fArr == null || fArr.length == 0) {
                return;
            }
            int length = fArr.length - 1;
            for (int i2 = 0; i2 < length; i2++) {
                m60.F f2 = fArr[i2];
                if (h(f2, i) == 0) {
                    this.n = new m60.C1163w.a(this.n, f2, i);
                }
            }
            f = fArr[length];
        } while (h(f, i) == 0);
    }

    public final int h(m60.F f, int i) {
        int i2 = f.l;
        int i3 = (i2 & i) == i ? 1 : 0;
        int i4 = i | i2;
        f.l = i4;
        if ((this.k & i4) != this.j) {
            return i3;
        }
        f.l = i4 & (-17);
        this.h.d(f);
        this.n = new m60.C1163w.a(this.n, f, this.i | 8);
        return 2;
    }

    public void i(m60.AbstractC1142a abstractC1142a) throws java.io.IOException {
        while (true) {
            try {
                m60.F fA = abstractC1142a.a();
                if (fA == null) {
                    break;
                } else {
                    e(fA);
                }
            } catch (java.lang.Throwable th) {
                this.g.R0(this.i | this.l);
                throw th;
            }
        }
        int i = this.i;
        this.j = i | 16;
        this.k = i | 24;
        this.l = this.g.P();
        while (true) {
            m60.F fD = d();
            if (fD == null) {
                this.g.R0(this.i | this.l);
                return;
            }
            this.m.add(fD);
        }
    }
}
