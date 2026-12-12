package f50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class Q0 implements java.io.Closeable {
    public static f50.Q0 a() {
        if (Kw.a.q) {
            return new f50.Q0();
        }
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("StrictModeContext.allowAllThreadPolicies");
        try {
            android.os.StrictMode.ThreadPolicy threadPolicy = android.os.StrictMode.getThreadPolicy();
            android.os.StrictMode.setThreadPolicy(android.os.StrictMode.ThreadPolicy.LAX);
            f50.Q0.a aVar = new f50.Q0.a(threadPolicy);
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return aVar;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static f50.Q0 b() {
        if (Kw.a.q) {
            return new f50.Q0();
        }
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("StrictModeContext.allowAllVmPolicies");
        try {
            android.os.StrictMode.VmPolicy vmPolicy = android.os.StrictMode.getVmPolicy();
            android.os.StrictMode.setVmPolicy(android.os.StrictMode.VmPolicy.LAX);
            f50.Q0.a aVar = new f50.Q0.a(vmPolicy);
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return aVar;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static f50.Q0 c() {
        if (Kw.a.q) {
            return new f50.Q0();
        }
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("StrictModeContext.allowDiskReads");
        try {
            f50.Q0.a aVar = new f50.Q0.a(android.os.StrictMode.allowThreadDiskReads());
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return aVar;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static f50.Q0 d() {
        if (Kw.a.q) {
            return new f50.Q0();
        }
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("StrictModeContext.allowDiskWrites");
        try {
            f50.Q0.a aVar = new f50.Q0.a(android.os.StrictMode.allowThreadDiskWrites());
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return aVar;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static f50.Q0 e() {
        if (Kw.a.q) {
            return new f50.Q0();
        }
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("StrictModeContext.allowSlowCalls");
        try {
            android.os.StrictMode.ThreadPolicy threadPolicy = android.os.StrictMode.getThreadPolicy();
            android.os.StrictMode.setThreadPolicy(new android.os.StrictMode.ThreadPolicy.Builder(threadPolicy).permitCustomSlowCalls().build());
            f50.Q0.a aVar = new f50.Q0.a(threadPolicy);
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return aVar;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static f50.Q0 f() {
        if (Kw.a.q) {
            return new f50.Q0();
        }
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("StrictModeContext.allowUnbufferedIo");
        try {
            android.os.StrictMode.ThreadPolicy threadPolicy = android.os.StrictMode.getThreadPolicy();
            android.os.StrictMode.setThreadPolicy(new android.os.StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
            f50.Q0.a aVar = new f50.Q0.a(threadPolicy);
            if (traceEventA0 != null) {
                traceEventA0.close();
            }
            return aVar;
        } catch (java.lang.Throwable th) {
            if (traceEventA0 != null) {
                try {
                    traceEventA0.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public static class a extends f50.Q0 {
        public final android.os.StrictMode.ThreadPolicy a;
        public final android.os.StrictMode.VmPolicy b;

        @Override // f50.Q0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            android.os.StrictMode.ThreadPolicy threadPolicy = this.a;
            if (threadPolicy != null) {
                android.os.StrictMode.setThreadPolicy(threadPolicy);
            }
            android.os.StrictMode.VmPolicy vmPolicy = this.b;
            if (vmPolicy != null) {
                android.os.StrictMode.setVmPolicy(vmPolicy);
            }
            org.chromium.base.TraceEvent.w("StrictModeContext", hashCode());
        }

        public a(android.os.StrictMode.ThreadPolicy threadPolicy, android.os.StrictMode.VmPolicy vmPolicy) {
            this.a = threadPolicy;
            this.b = vmPolicy;
        }

        public a(android.os.StrictMode.ThreadPolicy threadPolicy) {
            this(threadPolicy, (android.os.StrictMode.VmPolicy) null);
        }

        public a(android.os.StrictMode.VmPolicy vmPolicy) {
            this((android.os.StrictMode.ThreadPolicy) null, vmPolicy);
        }
    }
}
