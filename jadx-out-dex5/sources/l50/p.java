package l50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class p implements java.util.concurrent.Executor {
    public final java.util.ArrayDeque<java.lang.Runnable> a = new java.util.ArrayDeque<>();
    public java.lang.Runnable b;

    public final /* synthetic */ void b(java.lang.Runnable runnable) {
        try {
            runnable.run();
        } finally {
            c();
        }
    }

    public synchronized void c() {
        java.lang.Runnable runnablePoll = this.a.poll();
        this.b = runnablePoll;
        if (runnablePoll != null) {
            l50.d.i.execute(runnablePoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(final java.lang.Runnable r) {
        this.a.offer(new java.lang.Runnable() { // from class: l50.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(r);
            }
        });
        if (this.b == null) {
            c();
        }
    }
}
