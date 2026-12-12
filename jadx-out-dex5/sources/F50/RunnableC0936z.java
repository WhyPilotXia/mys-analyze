package f50;

@Lw.m
/* renamed from: f50.z, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class RunnableC0936z implements java.lang.Runnable {
    public static final /* synthetic */ boolean c = false;
    public java.lang.Runnable a;
    public java.lang.Thread b;

    public RunnableC0936z(java.lang.Runnable runnable) {
        this.a = runnable;
    }

    public void c() {
        this.a = null;
        if (Kw.a.a) {
            this.b = java.lang.Thread.currentThread();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        java.lang.Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
