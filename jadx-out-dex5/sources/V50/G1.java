package v50;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class G1 {
    public static final /* synthetic */ boolean c = false;
    public final java.util.concurrent.atomic.AtomicInteger a = new java.util.concurrent.atomic.AtomicInteger(1);
    public final java.lang.Runnable b;

    public G1(java.lang.Runnable delegate) {
        this.b = delegate;
    }

    public void a() {
        if (this.a.decrementAndGet() == 0) {
            this.b.run();
        }
    }

    public void b() {
        this.a.incrementAndGet();
    }
}
