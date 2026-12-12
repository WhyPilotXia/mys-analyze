package org.chromium.net.impl;

@Mw.d("cronet")
@i.n0
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CronetLibraryLoader {
    public static final java.lang.Object a = new java.lang.Object();

    @javax.annotation.concurrent.GuardedBy("sLoadLock")
    public static boolean b = false;
    public static final java.lang.String c;
    public static final java.lang.String d;
    public static boolean e = false;

    @i.n0
    public static final java.lang.String f;
    public static final android.os.HandlerThread g;
    public static final android.os.ConditionVariable h;
    public static final android.os.ConditionVariable i;

    @i.n0
    public static final java.lang.String j = "debug.cronet.trace_netlog";
    public static final /* synthetic */ boolean k = false;

    public interface a {
        void a(int traceNetLogCaptureMode);

        int b();

        void c(boolean initializePerfetto);

        java.lang.String d();

        void e(int loggingLevel);
    }

    static {
        java.lang.String str = "cronet." + org.chromium.net.impl.ImplVersion.getCronetVersion();
        c = str;
        d = str + "_for_testing";
        f = org.chromium.net.impl.CronetLibraryLoader.class.getSimpleName();
        g = new android.os.HandlerThread("CronetInit");
        h = new android.os.ConditionVariable();
        i = new android.os.ConditionVariable();
    }

    public static boolean b(android.content.Context applicationContext, final org.chromium.net.impl.h builder) {
        return c(applicationContext, builder, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0051 A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:37:0x006e, B:44:0x007c, B:43:0x0079, B:45:0x007d, B:48:0x0097, B:49:0x009a, B:51:0x00ac, B:52:0x00c7, B:56:0x00ce, B:57:0x00e5, B:64:0x00f1, B:63:0x00ee, B:17:0x0032, B:46:0x0083, B:30:0x0057, B:32:0x005d, B:35:0x0069, B:40:0x0074, B:23:0x0046, B:60:0x00e9), top: B:77:0x0009, outer: #1, inners: #0, #3, #4, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:37:0x006e, B:44:0x007c, B:43:0x0079, B:45:0x007d, B:48:0x0097, B:49:0x009a, B:51:0x00ac, B:52:0x00c7, B:56:0x00ce, B:57:0x00e5, B:64:0x00f1, B:63:0x00ee, B:17:0x0032, B:46:0x0083, B:30:0x0057, B:32:0x005d, B:35:0x0069, B:40:0x0074, B:23:0x0046, B:60:0x00e9), top: B:77:0x0009, outer: #1, inners: #0, #3, #4, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097 A[Catch: all -> 0x0015, TRY_ENTER, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:37:0x006e, B:44:0x007c, B:43:0x0079, B:45:0x007d, B:48:0x0097, B:49:0x009a, B:51:0x00ac, B:52:0x00c7, B:56:0x00ce, B:57:0x00e5, B:64:0x00f1, B:63:0x00ee, B:17:0x0032, B:46:0x0083, B:30:0x0057, B:32:0x005d, B:35:0x0069, B:40:0x0074, B:23:0x0046, B:60:0x00e9), top: B:77:0x0009, outer: #1, inners: #0, #3, #4, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac A[Catch: all -> 0x0015, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:37:0x006e, B:44:0x007c, B:43:0x0079, B:45:0x007d, B:48:0x0097, B:49:0x009a, B:51:0x00ac, B:52:0x00c7, B:56:0x00ce, B:57:0x00e5, B:64:0x00f1, B:63:0x00ee, B:17:0x0032, B:46:0x0083, B:30:0x0057, B:32:0x005d, B:35:0x0069, B:40:0x0074, B:23:0x0046, B:60:0x00e9), top: B:77:0x0009, outer: #1, inners: #0, #3, #4, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce A[Catch: all -> 0x0015, TRY_ENTER, TryCatch #2 {, blocks: (B:5:0x0009, B:7:0x000d, B:14:0x0018, B:16:0x002c, B:19:0x003f, B:27:0x004e, B:26:0x004b, B:29:0x0051, B:37:0x006e, B:44:0x007c, B:43:0x0079, B:45:0x007d, B:48:0x0097, B:49:0x009a, B:51:0x00ac, B:52:0x00c7, B:56:0x00ce, B:57:0x00e5, B:64:0x00f1, B:63:0x00ee, B:17:0x0032, B:46:0x0083, B:30:0x0057, B:32:0x005d, B:35:0x0069, B:40:0x0074, B:23:0x0046, B:60:0x00e9), top: B:77:0x0009, outer: #1, inners: #0, #3, #4, #5, #6, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(android.content.Context applicationContext, final org.chromium.net.impl.h builder, boolean libAlreadyLoaded) {
        java.lang.String cronetVersion;
        i50.C1030i c1030iA = i50.C1030i.a("CronetLibraryLoader#ensureInitialized");
        try {
            synchronized (a) {
                if (b) {
                    if (c1030iA == null) {
                        return false;
                    }
                    c1030iA.close();
                    return false;
                }
                f50.C0864D.m(new java.lang.String[]{"cronet"});
                f50.C0869I.h(applicationContext);
                android.os.HandlerThread handlerThread = g;
                if (!handlerThread.isAlive()) {
                    i50.C1030i c1030iA2 = i50.C1030i.a("CronetLibraryLoader#ensureInitialized starting init thread");
                    try {
                        handlerThread.start();
                        j(new java.lang.Runnable() { // from class: v50.i1
                            @Override // java.lang.Runnable
                            public final void run() {
                                org.chromium.net.impl.CronetLibraryLoader.f();
                            }
                        });
                        if (c1030iA2 != null) {
                            c1030iA2.close();
                        }
                        if (libAlreadyLoaded) {
                            i50.C1030i c1030iA3 = i50.C1030i.a("CronetLibraryLoader#ensureInitialized loading native library");
                            try {
                                if (builder.P() != null) {
                                    builder.P().a(c);
                                } else {
                                    h();
                                }
                                if (c1030iA3 != null) {
                                    c1030iA3.close();
                                }
                                c1030iA2 = i50.C1030i.a("CronetLibraryLoader#ensureInitialized calling nativeInit");
                                try {
                                    f50.C0864D.f().u();
                                    org.chromium.net.impl.j.f().c(org.chromium.net.impl.m.f(applicationContext));
                                    if (c1030iA2 != null) {
                                        c1030iA2.close();
                                    }
                                    cronetVersion = org.chromium.net.impl.ImplVersion.getCronetVersion();
                                    if (cronetVersion.equals(org.chromium.net.impl.j.f().d())) {
                                        throw new java.lang.RuntimeException(java.lang.String.format("Expected Cronet version number %s, actual version number %s.", cronetVersion, org.chromium.net.impl.j.f().d()));
                                    }
                                    f50.C0909l0.v(f, "Cronet version: %s, arch: %s", cronetVersion, java.lang.System.getProperty("os.arch"));
                                    l();
                                    org.chromium.base.TraceEvent.V();
                                    h.open();
                                    b = true;
                                    if (c1030iA != null) {
                                        c1030iA.close();
                                    }
                                    return true;
                                } finally {
                                    if (c1030iA2 != null) {
                                        try {
                                            c1030iA2.close();
                                        } catch (java.lang.Throwable th) {
                                            th.addSuppressed(th);
                                        }
                                    }
                                }
                            } finally {
                            }
                        }
                        c1030iA2 = i50.C1030i.a("CronetLibraryLoader#ensureInitialized calling nativeInit");
                        f50.C0864D.f().u();
                        org.chromium.net.impl.j.f().c(org.chromium.net.impl.m.f(applicationContext));
                        if (c1030iA2 != null) {
                        }
                        cronetVersion = org.chromium.net.impl.ImplVersion.getCronetVersion();
                        if (cronetVersion.equals(org.chromium.net.impl.j.f().d())) {
                        }
                    } finally {
                    }
                } else if (libAlreadyLoaded) {
                }
            }
        } catch (java.lang.Throwable th2) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static int d() {
        int i2;
        java.lang.String strC = v50.C1739z0.c(j, "heavily_redacted");
        if (strC.equals("heavily_redacted")) {
            i2 = 0;
        } else if (strC.equals(org.eclipse.jgit.transport.C1336h1.L)) {
            i2 = 1;
        } else if (strC.equals("include_sensitive")) {
            i2 = 2;
        } else if (strC.equals("everything")) {
            i2 = 3;
        } else {
            f50.C0909l0.N(f, "Unknown value for %s system property, ignoring: %s", j, strC);
            i2 = 0;
        }
        if (i2 > 0) {
            java.lang.String strD = v50.C1737y0.c().d();
            if (!strD.equals("userdebug") && !strD.equals("eng") && (2 & f50.C0869I.f().getApplicationInfo().flags) == 0) {
                f50.C0909l0.N(f, "Ignoring requested Cronet trace netlog capture mode (%s=%s) because neither the device nor app are debuggable", j, strC);
                return 0;
            }
        }
        return i2;
    }

    public static int e() {
        return org.chromium.net.impl.j.f().b();
    }

    @internal.org.jni_zero.CalledByNative
    public static void ensureInitializedFromNative() {
        c(f50.C0869I.f(), null, true);
    }

    public static void f() {
        i50.C1030i c1030iA = i50.C1030i.a("CronetLibraryLoader#initializeOnInitThread");
        try {
            org.chromium.net.impl.r.a(f50.C0869I.f(), org.chromium.net.impl.u.j0());
            i.open();
            org.chromium.net.NetworkChangeNotifier.init();
            org.chromium.net.NetworkChangeNotifier.w(new org.chromium.net.r0(), false);
            int iD = d();
            i50.C1030i c1030iA2 = i50.C1030i.a("CronetLibraryLoader#initializeOnInitThread waiting on library load");
            try {
                h.block();
                if (c1030iA2 != null) {
                    c1030iA2.close();
                }
                c1030iA2 = i50.C1030i.a("CronetLibraryLoader#ensureInitialized calling cronetInitOnInitThread");
                try {
                    org.chromium.net.impl.j.f().a(iD);
                    if (c1030iA2 != null) {
                        c1030iA2.close();
                    }
                    if (c1030iA != null) {
                        c1030iA.close();
                    }
                } finally {
                }
            } finally {
            }
        } catch (java.lang.Throwable th) {
            if (c1030iA != null) {
                try {
                    c1030iA.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @internal.org.jni_zero.CalledByNative
    public static byte[] getBaseFeatureOverrides() {
        return u50.C1619a.d(org.chromium.net.impl.r.a(f50.C0869I.f(), org.chromium.net.impl.u.j0())).toByteArray();
    }

    @internal.org.jni_zero.CalledByNative
    public static java.lang.String getDefaultUserAgent() {
        return v50.L1.b(f50.C0869I.f());
    }

    @i.n0
    public static void h() {
        if (!e) {
            java.lang.System.loadLibrary(c);
        } else {
            java.lang.System.loadLibrary(d);
            org.chromium.net.impl.j.f().e(-2);
        }
    }

    public static boolean i() {
        return g.getLooper() == android.os.Looper.myLooper();
    }

    public static void j(java.lang.Runnable r) {
        if (i()) {
            r.run();
        } else {
            new android.os.Handler(g.getLooper()).post(r);
        }
    }

    public static void k() {
        h();
    }

    public static void l() {
        int i2;
        if (e) {
            return;
        }
        if (f50.C0909l0.I("chromium", 2)) {
            i2 = -2;
        } else if (!f50.C0909l0.I("chromium", 3)) {
            return;
        } else {
            i2 = -1;
        }
        org.chromium.net.impl.j.f().e(i2);
    }

    @i.n0
    public static void m() {
        e = true;
    }

    @internal.org.jni_zero.CalledByNative
    public static void setNetworkThreadPriorityOnNetworkThread(int priority) throws java.lang.SecurityException, java.lang.IllegalArgumentException {
        f50.C0909l0.a(f, "Setting network thread priority to " + priority, new java.lang.Object[0]);
        android.os.Process.setThreadPriority(priority);
    }
}
