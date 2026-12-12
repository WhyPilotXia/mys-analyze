package v60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class g0 {
    public static final R60.c e = R60.e.l(v60.g0.class);
    public static final v60.g0 f;
    public static java.lang.Boolean g;
    public static java.lang.Boolean h;
    public static volatile v60.g0 i;
    public e60.K a;
    public java.util.concurrent.atomic.AtomicReference<o60.C1253a> b = new java.util.concurrent.atomic.AtomicReference<>();
    public java.util.concurrent.atomic.AtomicReference<o60.C1253a> c = new java.util.concurrent.atomic.AtomicReference<>();
    public java.util.concurrent.atomic.AtomicReference<o60.C1253a> d = new java.util.concurrent.atomic.AtomicReference<>();

    public static class a extends v60.g0 {
        public static final /* synthetic */ boolean k = false;
        public volatile java.lang.String j;

        /* renamed from: v60.g0$a$a, reason: collision with other inner class name */
        public class C0180a extends o60.C1253a {
            public C0180a(e60.r rVar, java.io.File file, v60.AbstractC1745f abstractC1745f) {
                super(rVar, file, abstractC1745f);
            }

            @Override // o60.C1253a, e60.u0
            public void i0() {
            }

            @Override // o60.C1253a
            public boolean m0() {
                return false;
            }
        }

        public a() {
        }

        @Override // v60.g0
        public o60.C1253a A(e60.r rVar, v60.AbstractC1745f abstractC1745f) {
            return new o60.C1253a(rVar, new java.io.File(abstractC1745f.l0(), ".gitconfig"), abstractC1745f);
        }

        public final java.nio.file.Path E(v60.AbstractC1745f abstractC1745f) {
            java.lang.String strT = t(e60.C0805v.Z);
            if (v60.e0.e(strT)) {
                strT = new java.io.File(abstractC1745f.l0(), ".config").getAbsolutePath();
            }
            try {
                return java.nio.file.Paths.get(strT, new java.lang.String[0]);
            } catch (java.nio.file.InvalidPathException e) {
                v60.g0.e.F(P50.a.d().a7, strT, e);
                return null;
            }
        }

        @Override // v60.g0
        public long f() {
            return java.lang.System.currentTimeMillis();
        }

        @Override // v60.g0
        public java.lang.String h() {
            if (this.j == null) {
                try {
                    this.j = java.net.InetAddress.getLocalHost().getCanonicalHostName();
                } catch (java.net.UnknownHostException unused) {
                    this.j = "localhost";
                }
            }
            return this.j;
        }

        @Override // v60.g0
        public java.lang.String m(java.lang.String str) {
            return java.lang.System.getProperty(str);
        }

        @Override // v60.g0
        public int r(long j) {
            return q().getOffset(j) / 60000;
        }

        @Override // v60.g0
        public java.lang.String t(java.lang.String str) {
            return java.lang.System.getenv(str);
        }

        @Override // v60.g0
        public o60.C1253a y(e60.r rVar, v60.AbstractC1745f abstractC1745f) {
            java.nio.file.Path pathE = E(abstractC1745f);
            return pathE != null ? new o60.C1253a(rVar, pathE.resolve("jgit").resolve("config").toFile(), abstractC1745f) : new o60.C1253a(rVar, new java.io.File(abstractC1745f.l0(), ".jgitconfig"), abstractC1745f);
        }

        @Override // v60.g0
        public o60.C1253a z(e60.r rVar, v60.AbstractC1745f abstractC1745f) {
            java.io.File fileT;
            return (!v60.e0.e(t(e60.C0805v.Y)) || (fileT = abstractC1745f.t()) == null) ? new v60.g0.a.C0180a(rVar, null, abstractC1745f) : new o60.C1253a(rVar, fileT, abstractC1745f);
        }

        public /* synthetic */ a(v60.g0.a aVar) {
            this();
        }
    }

    static {
        v60.g0.a aVar = new v60.g0.a(null);
        aVar.u();
        f = aVar;
        i = aVar;
    }

    public static void B(v60.g0 g0Var) {
        g = null;
        h = null;
        if (g0Var == null) {
            i = f;
        } else {
            g0Var.u();
            i = g0Var;
        }
    }

    public static v60.g0 i() {
        return i;
    }

    public abstract o60.C1253a A(e60.r rVar, v60.AbstractC1745f abstractC1745f);

    public final void C() {
        this.a = new e60.K().Q(w()).P(v());
    }

    public final void D(e60.r rVar) throws H50.C0246g, java.io.IOException {
        if (rVar == null) {
            return;
        }
        D(rVar.m());
        if (rVar instanceof o60.C1253a) {
            o60.C1253a c1253a = (o60.C1253a) rVar;
            if (c1253a.m0()) {
                e.G("loading config {}", c1253a);
                c1253a.i0();
            }
        }
    }

    public void c(java.lang.String str) throws H50.C0247h {
        this.a.h(str);
    }

    public void d(byte[] bArr) throws H50.C0247h {
        this.a.i(bArr, 0, bArr.length);
    }

    public y60.a e() {
        return new y60.b();
    }

    public abstract long f();

    public java.text.DateFormat g(int i2, int i3) {
        return java.text.DateFormat.getDateTimeInstance(i2, i3);
    }

    public abstract java.lang.String h();

    public e60.u0 j() throws H50.C0246g, java.io.IOException {
        o60.C1253a c1253a = this.d.get();
        if (c1253a == null) {
            B.s0.a(this.d, (java.lang.Object) null, y(null, v60.AbstractC1745f.f));
            c1253a = this.d.get();
        }
        D(c1253a);
        return c1253a;
    }

    public java.util.Locale k() {
        return java.util.Locale.getDefault();
    }

    public final java.lang.String l() {
        return (java.lang.String) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction() { // from class: v60.f0
            @Override // java.security.PrivilegedAction
            public final java.lang.Object run() {
                return this.a.x();
            }
        });
    }

    public abstract java.lang.String m(java.lang.String str);

    public java.text.SimpleDateFormat n(java.lang.String str) {
        return new java.text.SimpleDateFormat(str);
    }

    public java.text.SimpleDateFormat o(java.lang.String str, java.util.Locale locale) {
        return new java.text.SimpleDateFormat(str, locale);
    }

    public e60.u0 p() throws H50.C0246g, java.io.IOException {
        o60.C1253a c1253a = this.b.get();
        if (c1253a == null) {
            B.s0.a(this.b, (java.lang.Object) null, z(j(), v60.AbstractC1745f.f));
            c1253a = this.b.get();
        }
        D(c1253a);
        return c1253a;
    }

    public java.util.TimeZone q() {
        return java.util.TimeZone.getDefault();
    }

    public abstract int r(long j);

    public e60.u0 s() throws H50.C0246g, java.io.IOException {
        o60.C1253a c1253a = this.c.get();
        if (c1253a == null) {
            B.s0.a(this.c, (java.lang.Object) null, A(p(), v60.AbstractC1745f.f));
            c1253a = this.c.get();
        }
        D(c1253a);
        return c1253a;
    }

    public abstract java.lang.String t(java.lang.String str);

    public final void u() {
        if (this.a == null) {
            C();
        }
    }

    public boolean v() {
        if (g == null) {
            java.lang.String strL = l();
            g = java.lang.Boolean.valueOf("Mac OS X".equals(strL) || "Darwin".equals(strL));
        }
        return g.booleanValue();
    }

    public boolean w() {
        if (h == null) {
            h = java.lang.Boolean.valueOf(l().startsWith("Windows"));
        }
        return h.booleanValue();
    }

    public final /* synthetic */ java.lang.String x() {
        return m("os.name");
    }

    public abstract o60.C1253a y(e60.r rVar, v60.AbstractC1745f abstractC1745f);

    public abstract o60.C1253a z(e60.r rVar, v60.AbstractC1745f abstractC1745f);
}
