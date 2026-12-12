package org.chromium.base;

@Lw.m
@Mw.d("base::android")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class TraceEvent implements java.lang.AutoCloseable {
    public static volatile boolean b;
    public static volatile boolean c;
    public static boolean d;
    public final java.lang.String a;

    public static class a {
        public java.lang.String a;
        public java.util.ArrayList<org.chromium.base.TraceEvent.g> b = new java.util.ArrayList<>(125);

        public a(java.lang.String activityName) {
            this.a = activityName;
        }
    }

    @i.n0
    public static class b implements android.util.Printer {

        @i.n0
        public static final java.lang.String b = "Looper.dispatch: ";

        @i.n0
        public static final java.lang.String c = "Looper.dispatch: EVENT_NAME_FILTERED";
        public static final int d = 18;
        public static final /* synthetic */ boolean e = false;
        public java.lang.String a;

        public static java.lang.String c(java.lang.String logLine) {
            int iIndexOf = logLine.indexOf(40, d);
            int iIndexOf2 = iIndexOf == -1 ? -1 : logLine.indexOf(41, iIndexOf);
            return iIndexOf2 != -1 ? logLine.substring(iIndexOf + 1, iIndexOf2) : "";
        }

        public static java.lang.String d(java.lang.String logLine) {
            int iIndexOf = logLine.indexOf(125, d);
            int iIndexOf2 = iIndexOf == -1 ? -1 : logLine.indexOf(58, iIndexOf);
            if (iIndexOf2 == -1) {
                iIndexOf2 = logLine.length();
            }
            return iIndexOf != -1 ? logLine.substring(iIndexOf + 2, iIndexOf2) : "";
        }

        @i.n0
        public static java.lang.String e(java.lang.String line) {
            if (org.chromium.base.TraceEvent.d) {
                return c;
            }
            return b + c(line) + "(" + d(line) + ")";
        }

        public void a(final java.lang.String line) {
            boolean zH = org.chromium.base.EarlyTraceEvent.h();
            if (org.chromium.base.TraceEvent.b || zH) {
                this.a = e(line);
                if (org.chromium.base.TraceEvent.b) {
                    org.chromium.base.l.x().c(this.a);
                } else {
                    org.chromium.base.EarlyTraceEvent.a(this.a, true);
                }
            }
        }

        public void b(final java.lang.String line) {
            boolean zH = org.chromium.base.EarlyTraceEvent.h();
            if ((org.chromium.base.TraceEvent.b || zH) && this.a != null) {
                if (org.chromium.base.TraceEvent.b) {
                    org.chromium.base.l.x().f();
                } else {
                    org.chromium.base.EarlyTraceEvent.i(this.a, true);
                }
            }
            this.a = null;
        }

        @Override // android.util.Printer
        public void println(final java.lang.String line) {
            if (line.startsWith(">")) {
                a(line);
            } else {
                b(line);
            }
        }
    }

    public static final class c extends org.chromium.base.TraceEvent.b implements android.os.MessageQueue.IdleHandler {
        public static final java.lang.String l = "TraceEvt_LooperMonitor";
        public static final java.lang.String m = "Looper.queueIdle";
        public static final long n = 16;
        public static final long o = 16;
        public static final long p = 48;
        public long f;
        public long g;
        public int h;
        public int i;
        public int j;
        public boolean k;

        public static void g(int level, java.lang.String message) {
            org.chromium.base.TraceEvent.z("TraceEvent.LooperMonitor:IdleStats", message);
            android.util.Log.println(level, l, message);
        }

        @Override // org.chromium.base.TraceEvent.b
        public final void a(final java.lang.String line) {
            if (this.j == 0) {
                org.chromium.base.TraceEvent.j(m);
            }
            this.g = f50.U0.c();
            f();
            super.a(line);
        }

        @Override // org.chromium.base.TraceEvent.b
        public final void b(final java.lang.String line) {
            long jC = f50.U0.c() - this.g;
            if (jC > 16) {
                g(5, "observed a task that took " + jC + "ms: " + line);
            }
            super.b(line);
            f();
            this.h++;
            this.j++;
        }

        public final void f() {
            if (org.chromium.base.TraceEvent.b && !this.k) {
                this.f = f50.U0.c();
                android.os.Looper.myQueue().addIdleHandler(this);
                this.k = true;
                android.util.Log.v(l, "attached idle handler");
                return;
            }
            if (!this.k || org.chromium.base.TraceEvent.b) {
                return;
            }
            android.os.Looper.myQueue().removeIdleHandler(this);
            this.k = false;
            android.util.Log.v(l, "detached idle handler");
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long jC = f50.U0.c();
            if (this.f == 0) {
                this.f = jC;
            }
            long j = jC - this.f;
            this.i++;
            org.chromium.base.TraceEvent.f(m, this.j + " tasks since last idle.");
            if (j > 48) {
                g(3, this.h + " tasks and " + this.i + " idles processed so far, " + this.j + " tasks bursted and " + j + "ms elapsed since last idle");
            }
            this.f = jC;
            this.j = 0;
            return true;
        }

        public c() {
        }
    }

    public static final class d {
        public static final org.chromium.base.TraceEvent.b a;

        static {
            a = f50.C0864D.f().k(f50.C0914o.E) ? new org.chromium.base.TraceEvent.c() : new org.chromium.base.TraceEvent.b();
        }
    }

    public interface e {
        boolean a();

        void b(long startTimeMs, long durationMs);

        void c(java.lang.String target);

        void d(java.lang.String name, long durMs);

        void e();

        void f();

        void g(int blockReason, int allowReason, int snapshotDiff);

        void h(long activityId, long startTimeMs);

        void i(int id, int parentId, boolean isShown, boolean isDirty, java.lang.String className, java.lang.String resourceName, long activityProtoPtr);

        void j(java.lang.String name, long id);

        void k(java.lang.String arg, long flow);

        void l(long id, java.lang.Object list);

        void m(java.lang.String name, java.lang.String arg);

        void n(long startTimeMs, long durationMs);

        void o(long id);

        void p(java.lang.String name, int arg);

        void q(java.lang.String name, java.lang.String arg);

        long r(java.lang.String name, long dumpProtoPtr);

        void s(long startTimeMs, long durationMs);

        void t(long startTimeMs, long durationMs, boolean includedGlobalStartup);

        void u(long startTimeMs, long durationMs, int startCallSite, int finishCallSite, int startupMode);

        void v(long activityId, long startTimeMs, int launchCause);

        void w(long activityId, long startTimeMs, long durationMs);
    }

    public static final class f implements android.os.MessageQueue.IdleHandler {
        public static final long b = 1000;
        public static org.chromium.base.TraceEvent.f c;
        public long a;

        public static void c(org.chromium.base.TraceEvent.a collection, int parentId, android.view.View v) {
            org.chromium.base.ThreadUtils.f();
            int id = v.getId();
            collection.b.add(new org.chromium.base.TraceEvent.g(id, parentId, v.isShown(), v.isDirty(), v.getClass().getSimpleName(), v.getResources()));
            if (v instanceof android.view.ViewGroup) {
                android.view.ViewGroup viewGroup = (android.view.ViewGroup) v;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    c(collection, id, viewGroup.getChildAt(i));
                }
            }
        }

        public static /* synthetic */ void d() {
            e(org.chromium.base.l.x().a());
        }

        public static void e(boolean value) {
            org.chromium.base.ThreadUtils.f();
            org.chromium.base.TraceEvent.f fVar = c;
            if (fVar == null && value) {
                c = new org.chromium.base.TraceEvent.f();
                android.os.Looper.myQueue().addIdleHandler(c);
            } else {
                if (fVar == null || value) {
                    return;
                }
                android.os.Looper.myQueue().removeIdleHandler(c);
                c = null;
            }
        }

        public static void f() {
            org.chromium.base.task.PostTask.D(7, new java.lang.Runnable() { // from class: f50.X0
                @Override // java.lang.Runnable
                public final void run() {
                    org.chromium.base.TraceEvent.f.d();
                }
            });
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long jC = f50.U0.c();
            long j = this.a;
            if (j != 0 && jC - j <= 1000) {
                return true;
            }
            this.a = jC;
            org.chromium.base.TraceEvent.m0();
            return true;
        }
    }

    public static class g {
        public final int a;
        public final int b;
        public final boolean c;
        public final boolean d;
        public final java.lang.String e;
        public final android.content.res.Resources f;

        public g(int id, int parentId, boolean isShown, boolean isDirty, java.lang.String className, android.content.res.Resources res) {
            this.a = id;
            this.b = parentId;
            this.c = isShown;
            this.d = isDirty;
            this.e = className;
            this.f = res;
        }
    }

    public TraceEvent(java.lang.String name, java.lang.String arg) {
        this.a = name;
        f(name, arg);
    }

    public static void B(java.lang.String name, long durMs) {
        if (b) {
            org.chromium.base.l.x().d(name, durMs);
        }
    }

    public static void F0(long activityId, long startTimeMs, long durationMs) {
        if (b) {
            org.chromium.base.l.x().w(activityId, startTimeMs, durationMs);
        }
    }

    public static void I0(long startTimeMs, long durationMs, boolean includedGlobalStartup) {
        if (b) {
            org.chromium.base.l.x().t(startTimeMs, durationMs, includedGlobalStartup);
        }
    }

    public static void M0(long startTimeMs, long durationMs) {
        if (b) {
            org.chromium.base.l.x().s(startTimeMs, durationMs);
        }
    }

    public static void P(int blockReason, int allowReason, int snapshotDiff) {
        if (b) {
            org.chromium.base.l.x().g(blockReason, allowReason, snapshotDiff);
        }
    }

    public static /* synthetic */ void Q(long j, java.util.ArrayList arrayList) {
        org.chromium.base.l.x().l(j, arrayList);
    }

    public static void R(boolean readCommandLine) {
        if (readCommandLine) {
            org.chromium.base.EarlyTraceEvent.l();
        }
        if (org.chromium.base.EarlyTraceEvent.h()) {
            org.chromium.base.ThreadUtils.j().setMessageLogging(org.chromium.base.TraceEvent.d.a);
        }
    }

    public static void R0(long startTimeMs, long durationMs) {
        if (b) {
            org.chromium.base.l.x().b(startTimeMs, durationMs);
        }
    }

    public static void U0(long startTimeMs, long durationMs, int startCallSite, int finishCallSite, int startupMode) {
        if (b) {
            org.chromium.base.l.x().u(startTimeMs, durationMs, startCallSite, finishCallSite, startupMode);
        }
    }

    public static void V() {
        org.chromium.base.l.x().e();
    }

    public static void W0(long startTimeMs, long durationMs) {
        if (b) {
            org.chromium.base.l.x().n(startTimeMs, durationMs);
        }
    }

    public static void X() {
        c = true;
        if (b) {
            org.chromium.base.TraceEvent.f.f();
        }
    }

    public static org.chromium.base.TraceEvent a0(java.lang.String name) {
        return l0(name, null);
    }

    public static void d(java.lang.String name) {
        f(name, null);
    }

    @internal.org.jni_zero.CalledByNative
    public static void dumpViewHierarchy(long dumpProtoPtr, java.lang.Object list) {
        java.lang.String resourceName;
        if (org.chromium.base.ApplicationStatus.s()) {
            java.util.Iterator it = ((java.util.ArrayList) list).iterator();
            while (it.hasNext()) {
                org.chromium.base.TraceEvent.a aVar = (org.chromium.base.TraceEvent.a) it.next();
                long jR = org.chromium.base.l.x().r(aVar.a, dumpProtoPtr);
                java.util.Iterator<org.chromium.base.TraceEvent.g> it2 = aVar.b.iterator();
                while (it2.hasNext()) {
                    org.chromium.base.TraceEvent.g next = it2.next();
                    try {
                        resourceName = next.f != null ? (next.a == 0 || next.a == -1) ? "__no_id__" : next.f.getResourceName(next.a) : "__no_resources__";
                    } catch (android.content.res.Resources.NotFoundException unused) {
                        resourceName = "__name_not_found__";
                    }
                    org.chromium.base.l.x().i(next.a, next.b, next.c, next.d, next.e, resourceName, jR);
                }
            }
        }
    }

    public static void e(java.lang.String name, int arg) {
        org.chromium.base.EarlyTraceEvent.a(name, false);
        if (b) {
            org.chromium.base.l.x().p(name, arg);
        }
    }

    public static void f(java.lang.String name, java.lang.String arg) {
        org.chromium.base.EarlyTraceEvent.a(name, false);
        if (b) {
            org.chromium.base.l.x().m(name, arg);
        }
    }

    public static boolean g() {
        return b;
    }

    public static void j(java.lang.String name) {
        o(name, null);
    }

    public static org.chromium.base.TraceEvent k0(java.lang.String name, int arg) {
        if (org.chromium.base.EarlyTraceEvent.h() || g()) {
            return new org.chromium.base.TraceEvent(name, arg);
        }
        return null;
    }

    public static org.chromium.base.TraceEvent l0(java.lang.String name, java.lang.String arg) {
        if (org.chromium.base.EarlyTraceEvent.h() || g()) {
            return new org.chromium.base.TraceEvent(name, arg);
        }
        return null;
    }

    public static void m0() {
        if (b && org.chromium.base.l.x().a()) {
            d("instantAndroidViewHierarchy");
            final java.util.ArrayList<org.chromium.base.TraceEvent.a> arrayListO0 = o0();
            if (arrayListO0.isEmpty()) {
                j("instantAndroidViewHierarchy");
                return;
            }
            final long jHashCode = arrayListO0.hashCode();
            org.chromium.base.task.PostTask.A(0, new java.lang.Runnable() { // from class: f50.V0
                @Override // java.lang.Runnable
                public final void run() {
                    org.chromium.base.TraceEvent.Q(jHashCode, arrayListO0);
                }
            });
            r("instantAndroidViewHierarchy", null, jHashCode);
        }
    }

    public static void o(java.lang.String name, java.lang.String arg) {
        r(name, arg, 0L);
    }

    public static java.util.ArrayList<org.chromium.base.TraceEvent.a> o0() {
        if (!org.chromium.base.ApplicationStatus.s()) {
            return new java.util.ArrayList<>();
        }
        java.util.ArrayList<org.chromium.base.TraceEvent.a> arrayList = new java.util.ArrayList<>(2);
        for (android.app.Activity activity : org.chromium.base.ApplicationStatus.m()) {
            arrayList.add(new org.chromium.base.TraceEvent.a(activity.getClass().getName()));
            org.chromium.base.TraceEvent.f.c(arrayList.get(arrayList.size() - 1), 0, activity.getWindow().getDecorView().getRootView());
        }
        return arrayList;
    }

    public static void p0(java.lang.String name, long id) {
        org.chromium.base.EarlyTraceEvent.o(name, id);
        if (b) {
            org.chromium.base.l.x().j(name, id);
        }
    }

    public static void r(java.lang.String name, java.lang.String arg, long flow) {
        org.chromium.base.EarlyTraceEvent.i(name, false);
        if (b) {
            org.chromium.base.l.x().k(arg, flow);
        }
    }

    public static boolean s() {
        return d;
    }

    @internal.org.jni_zero.CalledByNative
    public static void setEnabled(boolean enabled) {
        if (enabled) {
            org.chromium.base.EarlyTraceEvent.b();
        }
        if (b != enabled) {
            b = enabled;
            org.chromium.base.ThreadUtils.j().setMessageLogging(enabled ? org.chromium.base.TraceEvent.d.a : null);
        }
        if (b) {
            org.chromium.base.EarlyTraceEvent.c();
        }
        if (c) {
            org.chromium.base.TraceEvent.f.f();
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static void setEventNameFilteringEnabled(boolean enabled) {
        d = enabled;
    }

    public static void v0(long activityId, long startTimeMs) {
        if (b) {
            org.chromium.base.l.x().h(activityId, startTimeMs);
        } else {
            org.chromium.base.EarlyTraceEvent.p(activityId, startTimeMs);
        }
    }

    public static void w(java.lang.String name, long id) {
        org.chromium.base.EarlyTraceEvent.j(name, id);
        if (b) {
            org.chromium.base.l.x().o(id);
        }
    }

    public static void w0(long activityId, int launchCause) {
        if (b) {
            org.chromium.base.l.x().v(activityId, android.os.SystemClock.uptimeMillis(), launchCause);
        } else {
            org.chromium.base.EarlyTraceEvent.q(activityId, launchCause);
        }
    }

    public static void x(java.lang.String name) {
        if (b) {
            org.chromium.base.l.x().q(name, null);
        }
    }

    public static void z(java.lang.String name, java.lang.String arg) {
        if (b) {
            org.chromium.base.l.x().q(name, arg);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        j(this.a);
    }

    public TraceEvent(java.lang.String name, int arg) {
        this.a = name;
        e(name, arg);
    }
}
