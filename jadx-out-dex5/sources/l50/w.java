package l50;

@Lw.m
@Mw.d("base")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class w extends org.chromium.base.task.TaskRunnerImpl implements l50.m {
    public w(int traits) {
        super(traits, "UiThreadTaskRunner", 2);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    public boolean k(java.lang.Runnable task, long delay) {
        if (!org.chromium.base.task.PostTask.e(this.a)) {
            return false;
        }
        org.chromium.base.ThreadUtils.i().postDelayed(task, delay);
        return true;
    }

    @Override // org.chromium.base.task.TaskRunnerImpl
    public void l() {
        if (org.chromium.base.task.PostTask.e(this.a)) {
            org.chromium.base.ThreadUtils.i().post(this.e);
        }
    }
}
