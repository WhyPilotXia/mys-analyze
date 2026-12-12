package e60;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class r0 {
    public static final R60.c e = R60.e.l(e60.r0.class);
    public static final e60.r0 f = new e60.r0();
    public final java.util.concurrent.ConcurrentHashMap<e60.r0.b, e60.n0> a = new java.util.concurrent.ConcurrentHashMap<>();
    public final e60.r0.c[] b = new e60.r0.c[4];
    public java.util.concurrent.ScheduledFuture<?> c;
    public volatile long d;

    public static class a implements e60.r0.b {
        public final java.io.File a;
        public final v60.AbstractC1745f b;

        public a(java.io.File file, v60.AbstractC1745f abstractC1745f) {
            this.a = b(file);
            this.b = abstractC1745f;
        }

        public static java.io.File b(java.io.File file) {
            try {
                return file.getCanonicalFile();
            } catch (java.io.IOException unused) {
                return file.getAbsoluteFile();
            }
        }

        public static e60.r0.a c(java.io.File file, v60.AbstractC1745f abstractC1745f) {
            return new e60.r0.a(file, abstractC1745f);
        }

        public static boolean e(java.io.File file, v60.AbstractC1745f abstractC1745f) {
            if (abstractC1745f.P(file, e60.C0805v.J).exists() && abstractC1745f.P(file, "refs").exists()) {
                return abstractC1745f.P(file, "reftable").exists() || f(new java.io.File(file, "HEAD"));
            }
            return false;
        }

        public static boolean f(java.io.File file) {
            java.lang.String strH = h(file);
            if (strH != null) {
                return strH.startsWith("ref: refs/") || e60.M.L0(strH);
            }
            return false;
        }

        public static e60.r0.a g(java.io.File file, v60.AbstractC1745f abstractC1745f) {
            java.io.File fileI = i(file, abstractC1745f);
            if (fileI != null) {
                file = fileI;
            }
            return new e60.r0.a(file, abstractC1745f);
        }

        public static java.lang.String h(java.io.File file) {
            try {
                byte[] bArrE = v60.A.e(file, 4096);
                int length = bArrE.length;
                if (length == 0) {
                    return null;
                }
                if (bArrE[length - 1] == 10) {
                    length--;
                }
                return v60.O.i(bArrE, 0, length);
            } catch (java.io.IOException unused) {
                return null;
            }
        }

        public static java.io.File i(java.io.File file, v60.AbstractC1745f abstractC1745f) {
            if (e(file, abstractC1745f)) {
                return file;
            }
            if (e(new java.io.File(file, ".git"), abstractC1745f)) {
                return new java.io.File(file, ".git");
            }
            java.lang.String name = file.getName();
            java.io.File parentFile = file.getParentFile();
            if (!e(new java.io.File(parentFile, java.lang.String.valueOf(name) + ".git"), abstractC1745f)) {
                return null;
            }
            return new java.io.File(parentFile, java.lang.String.valueOf(name) + ".git");
        }

        @Override // e60.r0.b
        public e60.n0 a(boolean z) throws java.io.IOException {
            if (!z || e(this.a, this.b)) {
                return new U50.F(this.a);
            }
            throw new H50.H(this.a);
        }

        public final java.io.File d() {
            return this.a;
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof e60.r0.a) && this.a.equals(((e60.r0.a) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public java.lang.String toString() {
            return this.a.toString();
        }
    }

    public interface b {
        e60.n0 a(boolean z) throws java.io.IOException;
    }

    public static class c {
        public c() {
        }

        public /* synthetic */ c(e60.r0.c cVar) {
            this();
        }
    }

    public r0() {
        int i = 0;
        while (true) {
            e60.r0.c[] cVarArr = this.b;
            if (i >= cVarArr.length) {
                g(new e60.s0());
                return;
            } else {
                cVarArr[i] = new e60.r0.c(null);
                i++;
            }
        }
    }

    public static void b() {
        f.c();
    }

    public static void e() {
        f.d();
    }

    public static void f(@A50.a e60.n0 n0Var) {
        if (n0Var.B() != null) {
            f.v(e60.r0.a.c(n0Var.B(), n0Var.P()));
        }
    }

    public static java.util.Collection<e60.r0.b> i() {
        return f.h();
    }

    public static boolean j(@A50.a e60.n0 n0Var) {
        java.io.File fileB = n0Var.B();
        if (fileB == null) {
            return false;
        }
        return f.a.get(new e60.r0.a(fileB, n0Var.P())) == n0Var;
    }

    public static /* synthetic */ void l() {
        try {
            f.d();
        } catch (java.lang.Throwable th) {
            e.b(th.getMessage(), th);
        }
    }

    public static e60.n0 n(e60.r0.b bVar) throws java.io.IOException {
        return o(bVar, true);
    }

    public static e60.n0 o(e60.r0.b bVar, boolean z) throws java.io.IOException {
        return f.p(bVar, z);
    }

    public static void q(e60.s0 s0Var) {
        f.g(s0Var);
    }

    public static void r(e60.n0 n0Var) {
        if (n0Var.B() != null) {
            f.s(e60.r0.a.c(n0Var.B(), n0Var.P()), n0Var);
        }
    }

    public static void t(e60.n0 n0Var) {
        if (n0Var.B() != null) {
            u(e60.r0.a.c(n0Var.B(), n0Var.P()));
        }
    }

    public static void u(e60.r0.b bVar) {
        f.w(bVar);
    }

    public final void c() {
        java.util.Iterator it = this.a.keySet().iterator();
        while (it.hasNext()) {
            v((e60.r0.b) it.next());
        }
    }

    public final void d() {
        for (e60.n0 n0Var : this.a.values()) {
            if (k(n0Var)) {
                f(n0Var);
            }
        }
    }

    public final void g(e60.s0 s0Var) {
        this.d = s0Var.c();
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutorB = f60.C0938a.b();
        synchronized (scheduledThreadPoolExecutorB) {
            try {
                java.util.concurrent.ScheduledFuture<?> scheduledFuture = this.c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                long jB = s0Var.b();
                if (jB == 0) {
                    return;
                }
                this.c = scheduledThreadPoolExecutorB.scheduleWithFixedDelay(new java.lang.Runnable() { // from class: e60.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        e60.r0.l();
                    }
                }, jB, jB, java.util.concurrent.TimeUnit.MILLISECONDS);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final java.util.Collection<e60.r0.b> h() {
        return new java.util.ArrayList(this.a.keySet());
    }

    public final boolean k(e60.n0 n0Var) {
        return n0Var != null && n0Var.a.get() <= 0 && java.lang.System.currentTimeMillis() - n0Var.b.get() > this.d;
    }

    public final e60.r0.c m(e60.r0.b bVar) {
        return this.b[(bVar.hashCode() >>> 1) % this.b.length];
    }

    public final e60.n0 p(e60.r0.b bVar, boolean z) throws java.io.IOException {
        e60.n0 n0Var = this.a.get(bVar);
        if (n0Var == null) {
            synchronized (m(bVar)) {
                try {
                    n0Var = this.a.get(bVar);
                    if (n0Var == null) {
                        e60.n0 n0VarA = bVar.a(z);
                        this.a.put(bVar, n0VarA);
                        n0Var = n0VarA;
                    } else {
                        n0Var.R0();
                    }
                } finally {
                }
            }
        } else {
            n0Var.R0();
        }
        return n0Var;
    }

    public final void s(e60.r0.b bVar, e60.n0 n0Var) {
        e60.n0 n0VarPut = this.a.put(bVar, n0Var);
        if (n0VarPut != null) {
            n0VarPut.close();
        }
    }

    public final void v(e60.r0.b bVar) {
        synchronized (m(bVar)) {
            try {
                e60.n0 n0VarW = w(bVar);
                if (n0VarW != null) {
                    n0VarW.f();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final e60.n0 w(e60.r0.b bVar) {
        return this.a.remove(bVar);
    }
}
