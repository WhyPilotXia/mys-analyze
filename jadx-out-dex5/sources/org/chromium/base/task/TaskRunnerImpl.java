package org.chromium.base.task;

@Lw.m
@Mw.d("base")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class TaskRunnerImpl implements l50.s {

    @javax.annotation.concurrent.GuardedBy("sPendingTaskLock")
    public static final java.lang.Runnable[] l;

    @javax.annotation.concurrent.GuardedBy("sPendingTaskLock")
    public static int m;
    public static final /* synthetic */ boolean p = false;
    public final int a;
    public final java.lang.String b;
    public final int c;
    public volatile long d;
    public final java.lang.Runnable e;
    public final java.lang.Object f;

    @javax.annotation.concurrent.GuardedBy("mPreNativeTaskLock")
    public boolean g;

    @javax.annotation.concurrent.GuardedBy("mPreNativeTaskLock")
    public java.util.Queue<java.lang.Runnable> h;

    @javax.annotation.concurrent.GuardedBy("mPreNativeTaskLock")
    public java.util.List<android.util.Pair<java.lang.Runnable, java.lang.Long>> i;
    public static final java.lang.ref.ReferenceQueue<java.lang.Object> j = new java.lang.ref.ReferenceQueue<>();
    public static final java.lang.Object k = new java.lang.Object();

    @javax.annotation.concurrent.GuardedBy("sPendingTaskLock")
    public static final java.util.Map<java.lang.Integer, java.lang.Runnable> n = new java.util.HashMap();

    @javax.annotation.concurrent.GuardedBy("sCleaners")
    public static final java.util.Set<org.chromium.base.task.TaskRunnerImpl.b> o = new java.util.HashSet();

    public interface a {
        void a(long nativeTaskRunnerAndroid);

        long b(int taskRunnerType, int taskTraits);

        void c(long nativeTaskRunnerAndroid, long delay, int taskIndex);
    }

    public static class b extends java.lang.ref.WeakReference<org.chromium.base.task.TaskRunnerImpl> {
        public final long a;

        public b(org.chromium.base.task.TaskRunnerImpl runner) {
            super(runner, org.chromium.base.task.TaskRunnerImpl.j);
            this.a = runner.d;
        }

        public void a() {
            org.chromium.base.task.a.d().a(this.a);
        }
    }

    static {
        java.lang.Runnable[] runnableArr = new java.lang.Runnable[50];
        l = runnableArr;
        m = runnableArr.length;
    }

    public TaskRunnerImpl(int traits) {
        this(traits, "TaskRunnerImpl", 0);
        e();
    }

    public static java.lang.Runnable d(int taskIndex) {
        java.lang.Runnable runnableRemove;
        synchronized (k) {
            try {
                java.lang.Runnable[] runnableArr = l;
                if (taskIndex < runnableArr.length) {
                    runnableRemove = runnableArr[taskIndex];
                    runnableArr[taskIndex] = null;
                } else {
                    runnableRemove = n.remove(java.lang.Integer.valueOf(taskIndex));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return runnableRemove;
    }

    public static void e() {
        while (true) {
            org.chromium.base.task.TaskRunnerImpl.b bVar = (org.chromium.base.task.TaskRunnerImpl.b) j.poll();
            if (bVar == null) {
                return;
            }
            bVar.a();
            java.util.Set<org.chromium.base.task.TaskRunnerImpl.b> set = o;
            synchronized (set) {
                set.remove(bVar);
            }
        }
    }

    public static void h(long nativeTaskRunnerAndroid, java.lang.Runnable task, long delay) {
        org.chromium.base.task.a.d().c(nativeTaskRunnerAndroid, delay, i(task, delay == 0));
    }

    public static int i(java.lang.Runnable task, boolean useTable) {
        synchronized (k) {
            int i = 0;
            while (useTable) {
                try {
                    java.lang.Runnable[] runnableArr = l;
                    if (i >= runnableArr.length) {
                        break;
                    }
                    if (runnableArr[i] == null) {
                        runnableArr[i] = task;
                        return i;
                    }
                    i++;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            int i2 = m;
            m = i2 + 1;
            n.put(java.lang.Integer.valueOf(i2), task);
            return i2;
        }
    }

    @internal.org.jni_zero.CalledByNative
    @i.n0
    public static void runTask(int taskIndex) {
        d(taskIndex).run();
    }

    public int c() {
        int size;
        synchronized (this.f) {
            try {
                if (this.h != null) {
                    java.util.List list = (java.util.List) Kw.b.b(this.i);
                    size = this.h.size() + list.size();
                    this.h.clear();
                    list.clear();
                } else {
                    size = 0;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return size;
    }

    @Override // l50.s
    public final void c1(java.lang.Runnable task, long delay) {
        if (org.chromium.base.task.PostTask.b) {
            task = org.chromium.base.task.PostTask.y(new l50.q(), task);
        }
        if (this.d != 0) {
            h(this.d, task, delay);
            return;
        }
        synchronized (this.f) {
            try {
                g();
                if (this.d != 0) {
                    h(this.d, task, delay);
                    return;
                }
                if (delay == 0) {
                    ((java.util.Queue) Kw.b.b(this.h)).add(task);
                    l();
                } else if (!k(task, delay)) {
                    ((java.util.List) Kw.b.b(this.i)).add(new android.util.Pair(task, java.lang.Long.valueOf(delay)));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable task) {
        c1(task, 0L);
    }

    public void f() {
        long jB = org.chromium.base.task.a.d().b(this.c, this.a);
        synchronized (this.f) {
            try {
                java.util.Queue<java.lang.Runnable> queue = this.h;
                if (queue != null) {
                    java.util.Iterator<java.lang.Runnable> it = queue.iterator();
                    while (it.hasNext()) {
                        h(jB, it.next(), 0L);
                    }
                    this.h = null;
                }
                java.util.List<android.util.Pair<java.lang.Runnable, java.lang.Long>> list = this.i;
                if (list != null) {
                    for (android.util.Pair<java.lang.Runnable, java.lang.Long> pair : list) {
                        h(jB, (java.lang.Runnable) pair.first, ((java.lang.Long) pair.second).longValue());
                    }
                    this.i = null;
                }
                this.d = jB;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        java.util.Set<org.chromium.base.task.TaskRunnerImpl.b> set = o;
        synchronized (set) {
            set.add(new org.chromium.base.task.TaskRunnerImpl.b(this));
        }
        e();
    }

    @javax.annotation.concurrent.GuardedBy("mPreNativeTaskLock")
    public final void g() {
        if (this.g) {
            return;
        }
        this.g = true;
        if (!org.chromium.base.task.PostTask.B(this)) {
            f();
        } else {
            this.h = new java.util.ArrayDeque();
            this.i = new java.util.ArrayList();
        }
    }

    public void j() {
        org.chromium.base.TraceEvent traceEventA0 = org.chromium.base.TraceEvent.a0(this.b);
        try {
            synchronized (this.f) {
                java.util.Queue<java.lang.Runnable> queue = this.h;
                if (queue == null) {
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                    }
                } else {
                    queue.poll().run();
                    if (traceEventA0 != null) {
                        traceEventA0.close();
                    }
                }
            }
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

    public boolean k(java.lang.Runnable task, long delay) {
        org.chromium.base.task.PostTask.a aVarN = org.chromium.base.task.PostTask.n();
        if (aVarN == null) {
            return false;
        }
        aVarN.a(task, delay);
        return true;
    }

    public void l() {
        org.chromium.base.task.PostTask.o().execute(this.e);
    }

    public TaskRunnerImpl(int traits, java.lang.String traceCategory, int taskRunnerType) {
        this.e = new java.lang.Runnable() { // from class: l50.t
            @Override // java.lang.Runnable
            public final void run() {
                this.a.j();
            }
        };
        this.f = new java.lang.Object();
        this.a = traits;
        this.b = traceCategory + ".PreNativeTask.run";
        this.c = taskRunnerType;
    }
}
