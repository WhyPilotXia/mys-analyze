package n60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class l extends n60.k {
    public final m60.I f;

    public static class a extends n60.l {
        public a(m60.I i) {
            super(i);
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) throws java.io.IOException {
            return f.X0(this.f);
        }

        @Override // n60.k
        public boolean d() {
            return false;
        }
    }

    public static class b extends n60.l {
        public b(m60.I i) {
            super(i);
        }

        @Override // n60.k
        public boolean b(m60.O o, m60.F f) throws java.io.IOException {
            return f.Y0(this.f);
        }

        @Override // n60.k
        public boolean d() {
            return false;
        }
    }

    public l(m60.I i) {
        this.f = i;
    }

    public static n60.k e(m60.H h) {
        m60.I i = new m60.I();
        i.add(h);
        return new n60.l.a(i);
    }

    public static n60.k f(m60.I i) {
        return new n60.l.a(new m60.I(i));
    }

    public static n60.k g(m60.H... hArr) {
        m60.I i = new m60.I();
        i.addAll(java.util.Arrays.asList(hArr));
        return new n60.l.a(i);
    }

    public static n60.k h(m60.I i) {
        return new n60.l.b(new m60.I(i));
    }

    public static n60.k i(m60.H... hArr) {
        m60.I i = new m60.I();
        i.addAll(java.util.Arrays.asList(hArr));
        return new n60.l.b(i);
    }

    @Override // n60.k
    /* renamed from: a */
    public n60.k clone() {
        return this;
    }

    @Override // n60.k
    public java.lang.String toString() {
        return java.lang.String.valueOf(super.toString()) + this.f;
    }
}
