package m60;

/* renamed from: m60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1142a extends m60.AbstractC1161u {
    public static final m60.AbstractC1142a h = new m60.AbstractC1142a.C0144a(null);
    public int g;

    /* renamed from: m60.a$a, reason: collision with other inner class name */
    public static class C0144a extends m60.AbstractC1142a {
        public /* synthetic */ C0144a(m60.AbstractC1142a.C0144a c0144a) {
            this();
        }

        @Override // m60.AbstractC1142a, m60.AbstractC1161u
        public m60.F a() {
            return null;
        }

        @Override // m60.AbstractC1142a
        public void d(m60.F f) {
            throw new java.lang.UnsupportedOperationException();
        }

        @Override // m60.AbstractC1142a
        public boolean g(int i) {
            return false;
        }

        @Override // m60.AbstractC1142a
        public void h() {
        }

        @Override // m60.AbstractC1142a
        public boolean j(int i) {
            return true;
        }

        public C0144a() {
            super(false);
        }
    }

    public AbstractC1142a(boolean z) {
        super(z);
    }

    public static void i(java.lang.StringBuilder sb, m60.F f) {
        sb.append(f.toString());
        sb.append('\n');
    }

    @Override // m60.AbstractC1161u
    public abstract m60.F a();

    @Override // m60.AbstractC1161u
    public int b() {
        return this.g;
    }

    public abstract void d(m60.F f);

    public final void e(m60.F f, m60.H h2) {
        if (f.W0(h2)) {
            return;
        }
        f.Q0(h2);
        d(f);
    }

    public final void f(m60.F f, m60.H h2) {
        m60.F[] fArr = f.o;
        if (fArr == null) {
            return;
        }
        for (int i = 0; i < fArr.length; i++) {
            if (this.a && i > 0) {
                return;
            }
            e(fArr[i], h2);
        }
    }

    public abstract boolean g(int i);

    public abstract void h();

    public abstract boolean j(int i);
}
