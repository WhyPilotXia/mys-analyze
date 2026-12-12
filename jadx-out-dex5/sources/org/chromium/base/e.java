package org.chromium.base;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class e implements org.chromium.base.EarlyTraceEvent.e {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.base.EarlyTraceEvent.e g() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.e() : (org.chromium.base.EarlyTraceEvent.e) obj;
    }

    public static void h(org.chromium.base.EarlyTraceEvent.e impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void a(java.lang.String name, long timeNanos, int threadId, long threadMillis) {
        Mw.c.q(name, timeNanos, threadId, threadMillis);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void b(java.lang.String name, long timeNanos, int threadId, long threadMillis) {
        Mw.c.t(name, timeNanos, threadId, threadMillis);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void c(java.lang.String name, long id, long timeNanos) {
        Mw.c.o(name, id, timeNanos);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void d(java.lang.String name, long timeNanos, int threadId, long threadMillis) {
        Mw.c.s(name, timeNanos, threadId, threadMillis);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void e(java.lang.String name, long timeNanos, int threadId, long threadMillis) {
        Mw.c.r(name, timeNanos, threadId, threadMillis);
    }

    @Override // org.chromium.base.EarlyTraceEvent.e
    public void f(long id, long timeNanos) {
        Mw.c.p(id, timeNanos);
    }
}
