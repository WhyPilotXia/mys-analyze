package l50;

@Lw.m
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class n extends org.chromium.base.task.TaskRunnerImpl implements l50.m {
    public final java.util.concurrent.atomic.AtomicInteger q;
    public volatile boolean r;

    public n(int traits) {
        super(traits, "SequencedTaskRunnerImpl", 1);
        this.q = new java.util.concurrent.atomic.AtomicInteger();
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    public void f() {
        this.r = true;
        if (this.q.getAndIncrement() == 0) {
            super.f();
        }
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    public void j() {
        super.j();
        if (this.q.decrementAndGet() > 0) {
            if (this.r) {
                super.f();
            } else {
                super.l();
            }
        }
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    public void l() {
        if (this.q.getAndIncrement() == 0) {
            super.l();
        }
    }
}
