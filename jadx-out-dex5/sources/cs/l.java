package cs;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l implements java.util.concurrent.ThreadFactory {

    @D60.l
    public static final cs.l.a d = new cs.l.a(null);
    public static final int e = 8;
    public static final int f = 5;

    @D60.l
    public final java.lang.String a;
    public final int b;

    @D60.l
    public final java.util.concurrent.atomic.AtomicInteger c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b extends java.lang.Thread {
        public final /* synthetic */ cs.l a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(java.lang.Runnable runnable, cs.l lVar, java.lang.String str) {
            super(runnable, str);
            this.a = lVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                android.os.Process.setThreadPriority(this.a.b());
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
            }
            super.run();
        }
    }

    public l(@D60.l java.lang.String str, int i) {
        kotlin.jvm.internal.K.p(str, "threadPoolName");
        this.a = str;
        this.b = i;
        this.c = new java.util.concurrent.atomic.AtomicInteger(1);
    }

    @D60.l
    public final java.lang.String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    @Override // java.util.concurrent.ThreadFactory
    @D60.l
    public java.lang.Thread newThread(@D60.l java.lang.Runnable runnable) {
        kotlin.jvm.internal.K.p(runnable, "r");
        cs.l.b bVar = new cs.l.b(runnable, this, "mys-" + this.a + "-" + this.c.getAndIncrement());
        if (bVar.isDaemon()) {
            bVar.setDaemon(false);
        }
        return bVar;
    }

    public /* synthetic */ l(java.lang.String str, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 5 : i);
    }
}
