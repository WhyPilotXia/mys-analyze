package l50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class j extends java.util.concurrent.ThreadPoolExecutor {
    public static final int a;
    public static final int b;
    public static final int c;
    public static final int d = 30;
    public static final java.util.concurrent.ThreadFactory e;
    public static final java.util.concurrent.BlockingQueue<java.lang.Runnable> f;
    public static final int g = 32;

    public class a implements java.util.concurrent.ThreadFactory {
        public final java.util.concurrent.atomic.AtomicInteger a = new java.util.concurrent.atomic.AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public java.lang.Thread newThread(java.lang.Runnable r) {
            return new java.lang.Thread(r, "CrAsyncTask #" + this.a.getAndIncrement());
        }
    }

    static {
        int iAvailableProcessors = java.lang.Runtime.getRuntime().availableProcessors();
        a = iAvailableProcessors;
        b = java.lang.Math.max(2, java.lang.Math.min(iAvailableProcessors - 1, 4));
        c = (iAvailableProcessors * 2) + 1;
        e = new l50.j.a();
        f = new java.util.concurrent.ArrayBlockingQueue(128);
    }

    public j() {
        this(b, c, 30L, java.util.concurrent.TimeUnit.SECONDS, f, e);
    }

    public static java.lang.String b(java.lang.Runnable runnable) {
        java.lang.Class clsC = runnable.getClass();
        if (clsC == l50.d.a.class) {
            clsC = ((l50.d.a) runnable).c();
        } else if (clsC.getEnclosingClass() == android.os.AsyncTask.class) {
            clsC = android.os.AsyncTask.class;
        }
        return clsC.getName();
    }

    public final java.lang.String a(java.util.Map<java.lang.String, java.lang.Integer> counts) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.util.Map.Entry<java.lang.String, java.lang.Integer> entry : counts.entrySet()) {
            if (entry.getValue().intValue() > 32) {
                sb.append(entry.getKey());
                sb.append(' ');
            }
        }
        return sb.length() == 0 ? "NO CLASSES FOUND" : sb.toString();
    }

    public final java.util.Map<java.lang.String, java.lang.Integer> c() {
        java.util.HashMap map = new java.util.HashMap();
        for (java.lang.Runnable runnable : (java.lang.Runnable[]) getQueue().toArray(new java.lang.Runnable[0])) {
            java.lang.String strB = b(runnable);
            map.put(strB, java.lang.Integer.valueOf((map.containsKey(strB) ? ((java.lang.Integer) map.get(strB)).intValue() : 0) + 1));
        }
        return map;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(java.lang.Runnable r) {
        try {
            super.execute(r);
        } catch (java.util.concurrent.RejectedExecutionException e2) {
            throw new java.util.concurrent.RejectedExecutionException("Prominent classes in AsyncTask: " + a(c()), e2);
        }
    }

    @i.n0
    public j(int corePoolSize, int maximumPoolSize, long keepAliveTime, java.util.concurrent.TimeUnit unit, java.util.concurrent.BlockingQueue<java.lang.Runnable> workQueue, java.util.concurrent.ThreadFactory threadFactory) {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory);
        allowCoreThreadTimeOut(true);
    }
}
