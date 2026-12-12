package R50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class h {
    public static final java.util.Random g = new java.util.Random();
    public final java.util.concurrent.ScheduledExecutorService a;
    public final y60.a b;
    public final java.lang.String c;
    public final java.lang.String d;
    public final java.lang.String e;
    public final java.lang.String f;

    public class a extends R50.d {
        public final /* synthetic */ e60.n0 t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(R50.h hVar, e60.n0 n0Var) {
            super(hVar);
            this.t = n0Var;
        }

        @Override // R50.d
        public e60.n0 p() {
            this.t.R0();
            return this.t;
        }
    }

    public static class b {
        public static final R60.c a = R60.e.l(R50.h.class);
        public static final java.util.concurrent.ScheduledExecutorService b = a();

        public class a implements java.util.concurrent.ThreadFactory {
            public final java.util.concurrent.atomic.AtomicInteger a = new java.util.concurrent.atomic.AtomicInteger();

            @Override // java.util.concurrent.ThreadFactory
            public java.lang.Thread newThread(java.lang.Runnable runnable) {
                int iIncrementAndGet = this.a.incrementAndGet();
                java.lang.Thread thread = new java.lang.Thread(runnable);
                thread.setName("KetchExecutor-" + iIncrementAndGet);
                return thread;
            }
        }

        public static java.util.concurrent.ScheduledExecutorService a() {
            int iMax = java.lang.Math.max(5, java.lang.Runtime.getRuntime().availableProcessors());
            a.C("Using {} threads", java.lang.Integer.valueOf(iMax));
            return java.util.concurrent.Executors.newScheduledThreadPool(iMax, new R50.h.b.a());
        }
    }

    public h() {
        this(c(), new y60.b(), R50.C0317b.a);
    }

    public static java.util.concurrent.ScheduledExecutorService c() {
        return R50.h.b.b;
    }

    public static java.lang.String f(e60.r rVar) {
        return rVar.G(R50.C0317b.f, null, "name");
    }

    public static boolean l(e60.r rVar, java.lang.String str) {
        return rVar.G("remote", str, R50.C0317b.g) != null;
    }

    public R50.d a(e60.n0 n0Var) throws java.net.URISyntaxException {
        R50.h.a aVar = new R50.h.a(this, n0Var);
        aVar.u(b(aVar, n0Var));
        return aVar;
    }

    public java.util.List<R50.g> b(R50.d dVar, e60.n0 n0Var) throws java.net.URISyntaxException {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        e60.u0 u0VarZ = n0Var.z();
        java.lang.String strF = f(u0VarZ);
        for (java.lang.String str : u0VarZ.I("remote")) {
            if (l(u0VarZ, str)) {
                R50.u uVarH = R50.u.h(u0VarZ, str);
                if (str.equals(strF)) {
                    arrayList.add(new R50.m(dVar, str, uVarH));
                } else {
                    org.eclipse.jgit.transport.W0 w0 = new org.eclipse.jgit.transport.W0(u0VarZ, str);
                    java.util.List<org.eclipse.jgit.transport.G1> listH = w0.h();
                    if (listH.isEmpty()) {
                        listH = w0.m();
                    }
                    java.util.List<org.eclipse.jgit.transport.G1> list = listH;
                    for (org.eclipse.jgit.transport.G1 g1 : list) {
                        arrayList.add(new R50.t(dVar, list.size() == 1 ? str : g1.e(), g1, uVarH, w0));
                        u0VarZ = u0VarZ;
                    }
                }
            }
        }
        return arrayList;
    }

    public y60.a d() {
        return this.b;
    }

    public java.util.concurrent.ScheduledExecutorService e() {
        return this.a;
    }

    public java.time.Duration g() {
        return java.time.Duration.ofSeconds(5L);
    }

    public java.lang.String h() {
        return this.d;
    }

    public java.lang.String i() {
        return this.e;
    }

    public java.lang.String j() {
        return this.c;
    }

    public java.lang.String k() {
        return this.f;
    }

    public e60.X m(y60.c cVar) {
        return new e60.X(R50.C0317b.f, "ketch@system", cVar);
    }

    @A50.b
    public java.lang.String n() {
        return java.lang.String.format("%06x", java.lang.Integer.valueOf(g.nextInt(16777216)));
    }

    public boolean o() {
        return false;
    }

    public h(java.util.concurrent.ScheduledExecutorService scheduledExecutorService, y60.a aVar, java.lang.String str) {
        this.a = scheduledExecutorService;
        this.b = aVar;
        this.c = str;
        this.d = java.lang.String.valueOf(str) + R50.C0317b.b;
        this.e = java.lang.String.valueOf(str) + R50.C0317b.c;
        this.f = java.lang.String.valueOf(str) + "stage/";
    }
}
