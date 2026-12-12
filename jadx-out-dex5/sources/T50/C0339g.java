package T50;

/* renamed from: T50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0339g {
    public static final int f = 1024;
    public static final int g = 1048576;
    public long a;
    public int b;
    public double c;
    public int d;
    public java.util.function.Consumer<java.lang.Long> e;

    public C0339g() {
        g(33554432L);
        h(65536);
        k(0.3d);
        i(32);
    }

    public T50.C0339g a(e60.r rVar) {
        long jV = rVar.v(e60.C0802s.a, e60.C0802s.e, e60.C0802s.M, b());
        int iT = rVar.t(e60.C0802s.a, e60.C0802s.e, e60.C0802s.N, c());
        long j = iT;
        if (jV % j != 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().O, java.lang.Long.valueOf(jV), java.lang.Long.valueOf(j)));
        }
        g(jV);
        h(iT);
        i(rVar.t(e60.C0802s.a, e60.C0802s.e, e60.C0802s.O, d()));
        java.lang.String strG = rVar.G(e60.C0802s.a, e60.C0802s.e, e60.C0802s.O0);
        if (strG != null) {
            try {
                k(java.lang.Double.parseDouble(strG));
            } catch (java.lang.NumberFormatException e) {
                throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().M3, e60.C0802s.a, e60.C0802s.e, e60.C0802s.O0, strG), e);
            }
        }
        return this;
    }

    public long b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public java.util.function.Consumer<java.lang.Long> e() {
        return this.e;
    }

    public double f() {
        return this.c;
    }

    public T50.C0339g g(long j) {
        if (j <= 0) {
            throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format(P50.a.d().P, java.lang.Long.valueOf(j)));
        }
        this.a = j;
        return this;
    }

    public T50.C0339g h(int i) {
        int iMax = java.lang.Math.max(512, i);
        if (((iMax - 1) & iMax) != 0) {
            throw new java.lang.IllegalArgumentException(P50.a.d().Q);
        }
        this.b = iMax;
        return this;
    }

    public T50.C0339g i(int i) {
        this.d = i;
        return this;
    }

    public T50.C0339g j(java.util.function.Consumer<java.lang.Long> consumer) {
        this.e = consumer;
        return this;
    }

    public T50.C0339g k(double d) {
        this.c = java.lang.Math.max(0.0d, java.lang.Math.min(d, 1.0d));
        return this;
    }
}
