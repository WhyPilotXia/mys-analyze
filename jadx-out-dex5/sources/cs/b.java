package cs;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public static final cs.b a = new cs.b();
    public static final long b = 30;
    public static final int c = 5;
    public static final int d = 0;

    public static /* synthetic */ java.util.concurrent.ThreadPoolExecutor b(cs.b bVar, int i, int i2, long j, java.util.concurrent.LinkedBlockingQueue linkedBlockingQueue, java.lang.String str, int i3, int i4, java.lang.Object obj) {
        if ((i4 & 1) != 0) {
            i = 2;
        }
        if ((i4 & 2) != 0) {
            i2 = 4;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            j = 30;
        }
        long j2 = j;
        if ((i4 & 8) != 0) {
            linkedBlockingQueue = new java.util.concurrent.LinkedBlockingQueue();
        }
        java.util.concurrent.LinkedBlockingQueue linkedBlockingQueue2 = linkedBlockingQueue;
        if ((i4 & 16) != 0) {
            str = "mys-preload-pool";
        }
        java.lang.String str2 = str;
        if ((i4 & 32) != 0) {
            i3 = 5;
        }
        return bVar.a(i, i5, j2, linkedBlockingQueue2, str2, i3);
    }

    @D60.l
    public final java.util.concurrent.ThreadPoolExecutor a(int i, int i2, long j, @D60.l java.util.concurrent.LinkedBlockingQueue<java.lang.Runnable> linkedBlockingQueue, @D60.l java.lang.String str, int i3) {
        kotlin.jvm.internal.K.p(linkedBlockingQueue, "queue");
        kotlin.jvm.internal.K.p(str, "poolName");
        return new java.util.concurrent.ThreadPoolExecutor(i, i2, j, java.util.concurrent.TimeUnit.SECONDS, linkedBlockingQueue, new cs.l(str, i3));
    }
}
