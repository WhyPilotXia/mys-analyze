package l50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class i {
    public static final /* synthetic */ boolean f = false;

    @javax.annotation.concurrent.GuardedBy("mTasks")
    public boolean b;
    public volatile boolean c;
    public final java.util.ArrayDeque<android.util.Pair<java.lang.Integer, java.lang.Runnable>> a = new java.util.ArrayDeque<>();
    public final int d = org.chromium.base.task.PostTask.l;
    public final java.lang.Runnable e = new l50.i.a();

    public class a implements java.lang.Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l50.i.this.d != org.chromium.base.task.PostTask.l) {
                l50.i.this.f();
            }
            if (l50.i.this.c) {
                return;
            }
            android.util.Pair pair = (android.util.Pair) l50.i.this.a.pop();
            org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0("ChainedTask.run: " + ((java.lang.Runnable) pair.second).getClass().getName());
            try {
                ((java.lang.Runnable) pair.second).run();
                if (traceEventA0 != null) {
                    traceEventA0.close();
                }
                if (l50.i.this.a.isEmpty()) {
                    return;
                }
                org.chromium.base.task.PostTask.A(((java.lang.Integer) ((android.util.Pair) l50.i.this.a.peek()).first).intValue(), this);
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
    }

    public void e(int traits, java.lang.Runnable task) {
        if (org.chromium.base.task.PostTask.b) {
            task = org.chromium.base.task.PostTask.y(new l50.q(), task);
        }
        synchronized (this.a) {
            this.a.add(new android.util.Pair<>(java.lang.Integer.valueOf(traits), task));
        }
    }

    public void f() {
        synchronized (this.a) {
            this.b = true;
            this.c = true;
        }
    }

    public final /* synthetic */ void g() {
        java.util.Iterator<android.util.Pair<java.lang.Integer, java.lang.Runnable>> it = this.a.iterator();
        while (it.hasNext()) {
            ((java.lang.Runnable) it.next().second).run();
            if (this.c) {
                return;
            }
        }
    }

    public void h(final boolean coalesceTasks) {
        synchronized (this.a) {
            this.b = true;
        }
        if (this.a.isEmpty()) {
            return;
        }
        if (coalesceTasks) {
            org.chromium.base.task.PostTask.D(((java.lang.Integer) this.a.peek().first).intValue(), new java.lang.Runnable() { // from class: l50.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g();
                }
            });
        } else {
            org.chromium.base.task.PostTask.A(((java.lang.Integer) this.a.peek().first).intValue(), this.e);
        }
    }
}
