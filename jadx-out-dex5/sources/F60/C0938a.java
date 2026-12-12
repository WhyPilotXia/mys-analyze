package f60;

/* renamed from: f60.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0938a {
    public static final java.util.concurrent.ScheduledThreadPoolExecutor a;
    public static final java.lang.Object b;

    /* renamed from: f60.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0130a implements java.util.concurrent.ThreadFactory {
        public final java.util.concurrent.ThreadFactory a = java.util.concurrent.Executors.defaultThreadFactory();

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable runnable) {
            java.lang.Thread threadNewThread = this.a.newThread(runnable);
            threadNewThread.setName("JGit-WorkQueue");
            threadNewThread.setContextClassLoader(null);
            threadNewThread.setDaemon(true);
            return threadNewThread;
        }
    }

    /* renamed from: f60.a$b */
    public class b {
        public void finalize() {
            f60.C0938a.a.shutdownNow();
        }
    }

    static {
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new java.util.concurrent.ScheduledThreadPoolExecutor(1, new f60.C0938a.ThreadFactoryC0130a());
        a = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setContinueExistingPeriodicTasksAfterShutdownPolicy(false);
        scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
        scheduledThreadPoolExecutor.prestartAllCoreThreads();
        scheduledThreadPoolExecutor.setThreadFactory(java.util.concurrent.Executors.defaultThreadFactory());
        b = new f60.C0938a.b();
    }

    public static java.util.concurrent.ScheduledThreadPoolExecutor b() {
        return a;
    }
}
