package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class l implements org.chromium.base.TraceEvent.e {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.base.TraceEvent.e x() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.l() : (org.chromium.base.TraceEvent.e) obj;
    }

    public static void y(org.chromium.base.TraceEvent.e impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.TraceEvent.e
    public boolean a() {
        return Mw.c.x0();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void b(long startTimeMs, long durationMs) {
        Mw.c.A0(startTimeMs, durationMs);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void c(java.lang.String target) {
        Mw.c.i0(target);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void d(java.lang.String name, long durMs) {
        Mw.c.p0(name, durMs);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void e() {
        Mw.c.r0();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void f() {
        Mw.c.l0();
    }

    @Override // org.chromium.base.TraceEvent.e
    public void g(int blockReason, int allowReason, int snapshotDiff) {
        Mw.c.q0(blockReason, allowReason, snapshotDiff);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void h(long activityId, long startTimeMs) {
        Mw.c.u0(activityId, startTimeMs);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void i(int id, int parentId, boolean isShown, boolean isDirty, java.lang.String className, java.lang.String resourceName, long activityProtoPtr) {
        Mw.c.g0(id, parentId, isShown, isDirty, className, resourceName, activityProtoPtr);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void j(java.lang.String name, long id) {
        Mw.c.t0(name, id);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void k(java.lang.String arg, long flow) {
        Mw.c.k0(arg, flow);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void l(long id, java.lang.Object list) {
        Mw.c.n0(id, list);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void m(java.lang.String name, java.lang.String arg) {
        Mw.c.h0(name, arg);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void n(long startTimeMs, long durationMs) {
        Mw.c.C0(startTimeMs, durationMs);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void o(long id) {
        Mw.c.m0(id);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void p(java.lang.String name, int arg) {
        Mw.c.j0(name, arg);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void q(java.lang.String name, java.lang.String arg) {
        Mw.c.o0(name, arg);
    }

    @Override // org.chromium.base.TraceEvent.e
    public long r(java.lang.String name, long dumpProtoPtr) {
        return Mw.c.s0(name, dumpProtoPtr);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void s(long startTimeMs, long durationMs) {
        Mw.c.z0(startTimeMs, durationMs);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void t(long startTimeMs, long durationMs, boolean includedGlobalStartup) {
        Mw.c.y0(startTimeMs, durationMs, includedGlobalStartup);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void u(long startTimeMs, long durationMs, int startCallSite, int finishCallSite, int startupMode) {
        Mw.c.B0(startTimeMs, durationMs, startCallSite, finishCallSite, startupMode);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void v(long activityId, long startTimeMs, int launchCause) {
        Mw.c.v0(activityId, startTimeMs, launchCause);
    }

    @Override // org.chromium.base.TraceEvent.e
    public void w(long activityId, long startTimeMs, long durationMs) {
        Mw.c.w0(activityId, startTimeMs, durationMs);
    }
}
