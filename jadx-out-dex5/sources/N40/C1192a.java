package n40;

/* renamed from: n40.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C1192a implements T30.d {
    public final x40.InterfaceC1864d<c40.C0547b> a;
    public final n40.InterfaceC1203l b;
    public final java.util.Map<c40.C0547b, java.lang.Long> c;
    public final java.util.Map<c40.C0547b, java.lang.Long> d;
    public long e;
    public double f;
    public int g;

    public C1192a(x40.InterfaceC1864d<c40.C0547b> interfaceC1864d) {
        this(interfaceC1864d, new n40.K());
    }

    @Override // T30.d
    public void a(c40.C0547b c0547b) {
        synchronized (this.a) {
            try {
                int iG = this.a.g(c0547b);
                java.lang.Long lD = d(this.d, c0547b);
                long jA = this.b.a();
                if (jA - lD.longValue() < this.e) {
                    return;
                }
                this.a.i(c0547b, c(iG));
                this.d.put(c0547b, java.lang.Long.valueOf(jA));
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // T30.d
    public void b(c40.C0547b c0547b) {
        synchronized (this.a) {
            try {
                int iG = this.a.g(c0547b);
                int i = this.g;
                if (iG < i) {
                    i = iG + 1;
                }
                java.lang.Long lD = d(this.c, c0547b);
                java.lang.Long lD2 = d(this.d, c0547b);
                long jA = this.b.a();
                if (jA - lD.longValue() >= this.e && jA - lD2.longValue() >= this.e) {
                    this.a.i(c0547b, i);
                    this.c.put(c0547b, java.lang.Long.valueOf(jA));
                }
            } finally {
            }
        }
    }

    public final int c(int i) {
        if (i <= 1) {
            return 1;
        }
        return (int) java.lang.Math.floor(this.f * i);
    }

    public final java.lang.Long d(java.util.Map<c40.C0547b, java.lang.Long> map, c40.C0547b c0547b) {
        java.lang.Long l = map.get(c0547b);
        if (l == null) {
            return 0L;
        }
        return l;
    }

    public void e(double d) {
        if (d <= 0.0d || d >= 1.0d) {
            throw new java.lang.IllegalArgumentException("backoffFactor must be 0.0 < f < 1.0");
        }
        this.f = d;
    }

    public void f(long j) {
        if (this.e <= 0) {
            throw new java.lang.IllegalArgumentException("cooldownMillis must be positive");
        }
        this.e = j;
    }

    public void g(int i) {
        if (i < 1) {
            throw new java.lang.IllegalArgumentException("perHostConnectionCap must be >= 1");
        }
        this.g = i;
    }

    public C1192a(x40.InterfaceC1864d<c40.C0547b> interfaceC1864d, n40.InterfaceC1203l interfaceC1203l) {
        this.e = Xr.b.d;
        this.f = 0.5d;
        this.g = 2;
        this.b = interfaceC1203l;
        this.a = interfaceC1864d;
        this.c = new java.util.HashMap();
        this.d = new java.util.HashMap();
    }
}
