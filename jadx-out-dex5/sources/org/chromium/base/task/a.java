package org.chromium.base.task;

@Mw.b("crbug.com/993421")
@Nw.a
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class a implements org.chromium.base.task.TaskRunnerImpl.a {
    public static Mw.f a;
    public static final /* synthetic */ boolean b = false;

    public static org.chromium.base.task.TaskRunnerImpl.a d() {
        java.lang.Object obj;
        Mw.f fVar = a;
        return (fVar == null || (obj = fVar.a) == null) ? new org.chromium.base.task.a() : (org.chromium.base.task.TaskRunnerImpl.a) obj;
    }

    public static void e(org.chromium.base.task.TaskRunnerImpl.a impl) {
        if (a == null) {
            a = Mw.f.a();
        }
        a.a = impl;
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.a
    public void a(long nativeTaskRunnerAndroid) {
        Mw.c.U0(nativeTaskRunnerAndroid);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.a
    public long b(int taskRunnerType, int taskTraits) {
        return Mw.c.V0(taskRunnerType, taskTraits);
    }

    @Override // org.chromium.base.task.TaskRunnerImpl.a
    public void c(long nativeTaskRunnerAndroid, long delay, int taskIndex) {
        Mw.c.W0(nativeTaskRunnerAndroid, delay, taskIndex);
    }
}
