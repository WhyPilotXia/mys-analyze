package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class c extends n60.k {
    public final int f;

    public static class a extends n60.c {
        public a(long j) {
            super(j);
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) throws java.io.IOException, H50.K {
            if (f.l1() >= this.f) {
                return true;
            }
            throw H50.K.b;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return java.lang.String.valueOf(super.toString()) + "(" + new java.util.Date(this.f * 1000) + ")";
        }
    }

    public static class b extends n60.c {
        public b(long j) {
            super(j);
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) throws java.io.IOException, H50.K {
            return f.l1() <= this.f;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return java.lang.String.valueOf(super.toString()) + "(" + new java.util.Date(this.f * 1000) + ")";
        }
    }

    /* renamed from: n60.c$c, reason: collision with other inner class name */
    public static class C0150c extends n60.c {
        public final int g;

        public C0150c(long j, long j2) {
            super(j);
            this.g = (int) (j2 / 1000);
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) throws java.io.IOException, H50.K {
            return f.l1() <= this.g && f.l1() >= this.f;
        }

        @Override // n60.k
        public java.lang.String toString() {
            return java.lang.String.valueOf(super.toString()) + "(" + new java.util.Date(this.f * 1000) + " - " + new java.util.Date(this.g * 1000) + ")";
        }
    }

    public c(long j) {
        this.f = (int) (j / 1000);
    }

    public static final n60.k e(long j) {
        return new n60.c.a(j);
    }

    public static final n60.k f(java.util.Date date) {
        return e(date.getTime());
    }

    public static final n60.k g(long j) {
        return new n60.c.b(j);
    }

    public static final n60.k h(java.util.Date date) {
        return g(date.getTime());
    }

    public static final n60.k i(long j, long j2) {
        return new n60.c.C0150c(j, j2);
    }

    public static final n60.k j(java.util.Date date, java.util.Date date2) {
        return i(date.getTime(), date2.getTime());
    }

    @Override // n60.k
    /* renamed from: a */
    public n60.k clone() {
        return this;
    }

    @Override // n60.k
    public boolean d() {
        return false;
    }
}
