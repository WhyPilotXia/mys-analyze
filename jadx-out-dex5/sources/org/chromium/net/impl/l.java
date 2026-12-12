package org.chromium.net.impl;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l {
    public static final java.lang.String a = "l";
    public static final int b = 1;
    public static org.chromium.net.impl.k c;

    @i.n0
    public static final class a implements java.lang.AutoCloseable {
        public a(org.chromium.net.impl.k testLogger) {
            org.chromium.net.impl.l.c(testLogger);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            org.chromium.net.impl.l.c(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002a A[Catch: all -> 0x001c, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0013, B:15:0x001f, B:16:0x0026, B:18:0x002a, B:19:0x0031, B:20:0x0033), top: B:26:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static org.chromium.net.impl.k b(android.content.Context ctx, org.chromium.net.impl.k.d source) {
        org.chromium.net.impl.k kVar;
        synchronized (org.chromium.net.impl.l.class) {
            if (c == null && android.os.Build.VERSION.SDK_INT >= 30 && org.chromium.net.impl.m.c(ctx, source)) {
                try {
                    c = new x50.C1865a(1);
                } catch (java.lang.Exception e) {
                    android.util.Log.e(a, "Exception creating an instance of CronetLoggerImpl", e);
                }
                if (c == null) {
                }
                kVar = c;
            } else {
                if (c == null) {
                    c = new org.chromium.net.impl.w();
                }
                kVar = c;
            }
        }
        return kVar;
    }

    public static void c(@i.Q org.chromium.net.impl.k testingLogger) {
        synchronized (org.chromium.net.impl.l.class) {
            c = testingLogger;
        }
    }
}
