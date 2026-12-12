package org.chromium.base;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class MemoryPressureListener {
    public static final java.lang.String a = "org.chromium.base.ACTION_LOW_MEMORY";
    public static final java.lang.String b = "org.chromium.base.ACTION_TRIM_MEMORY";
    public static final java.lang.String c = "org.chromium.base.ACTION_TRIM_MEMORY_RUNNING_CRITICAL";
    public static final java.lang.String d = "org.chromium.base.ACTION_TRIM_MEMORY_MODERATE";
    public static org.chromium.base.j<h50.InterfaceC0986a> e;
    public static org.chromium.base.j<h50.InterfaceC0988c> f;
    public static volatile android.os.Handler g;
    public static final /* synthetic */ boolean h = false;

    public interface a {
        void a();

        void b(int pressure);

        boolean c();
    }

    @internal.org.jni_zero.CalledByNative
    public static void addNativeCallback() {
        org.chromium.base.ThreadUtils.f();
        c(new h50.InterfaceC0986a() { // from class: f50.o0
            @Override // h50.InterfaceC0986a
            public final void a(int i) {
                org.chromium.base.MemoryPressureListener.g(i);
            }
        });
    }

    public static void c(h50.InterfaceC0986a callback) {
        org.chromium.base.ThreadUtils.f();
        if (e == null) {
            e = new org.chromium.base.j<>();
        }
        e.k(callback);
    }

    public static void d(h50.InterfaceC0988c callback) {
        if (f == null) {
            f = new org.chromium.base.j<>();
        }
        f.k(callback);
        if (g == null) {
            g = new android.os.Handler();
        }
    }

    public static boolean e(android.app.Activity activity, java.lang.String action) {
        org.chromium.base.ThreadUtils.f();
        if (a.equals(action)) {
            n(activity);
            return true;
        }
        if (b.equals(action)) {
            o(activity, 80);
            return true;
        }
        if (c.equals(action)) {
            o(activity, 15);
            return true;
        }
        if (!d.equals(action)) {
            return false;
        }
        o(activity, 60);
        return true;
    }

    public static boolean f() {
        if (org.chromium.base.library_loader.LibraryLoader.getInstance().isInitialized()) {
            return org.chromium.base.i.d().c();
        }
        return false;
    }

    public static /* synthetic */ void g(int i) {
        org.chromium.base.i.d().b(i);
    }

    public static /* synthetic */ void h() {
        org.chromium.base.j<h50.InterfaceC0988c> jVar = f;
        if (jVar == null) {
            return;
        }
        java.util.Iterator<h50.InterfaceC0988c> it = jVar.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public static void i(int pressure) {
        org.chromium.base.ThreadUtils.f();
        org.chromium.base.j<h50.InterfaceC0986a> jVar = e;
        if (jVar == null) {
            return;
        }
        java.util.Iterator<h50.InterfaceC0986a> it = jVar.iterator();
        while (it.hasNext()) {
            it.next().a(pressure);
        }
    }

    public static void j() {
        org.chromium.base.ThreadUtils.f();
        if (g != null) {
            g.post(new java.lang.Runnable() { // from class: f50.p0
                @Override // java.lang.Runnable
                public final void run() {
                    org.chromium.base.MemoryPressureListener.h();
                }
            });
        }
    }

    public static void k() {
        if (org.chromium.base.library_loader.LibraryLoader.getInstance().isInitialized()) {
            org.chromium.base.i.d().a();
        }
    }

    public static void l(h50.InterfaceC0986a callback) {
        org.chromium.base.ThreadUtils.f();
        org.chromium.base.j<h50.InterfaceC0986a> jVar = e;
        if (jVar == null) {
            return;
        }
        jVar.v(callback);
    }

    public static void m(h50.InterfaceC0988c callback) {
        ((org.chromium.base.j) Kw.b.b(f)).v(callback);
    }

    public static void n(android.app.Activity activity) {
        activity.getApplication().onLowMemory();
        activity.onLowMemory();
    }

    public static void o(android.app.Activity activity, int level) {
        activity.getApplication().onTrimMemory(level);
        activity.onTrimMemory(level);
    }
}
