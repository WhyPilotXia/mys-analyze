package x50;

/* renamed from: x50.g, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1871g {
    public static final long e = 1000;
    public final int b;
    public int c;
    public final java.lang.Object a = new java.lang.Object();
    public long d = Long.MIN_VALUE;

    public C1871g(int samplesPerSeconds) {
        if (samplesPerSeconds <= 0) {
            throw new java.lang.IllegalArgumentException("Expect sample rate to be > 0 sample(s) per second");
        }
        this.b = samplesPerSeconds;
    }

    public boolean a() {
        synchronized (this.a) {
            try {
                long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                if (this.d + 1000 <= jElapsedRealtime) {
                    this.c = 1;
                    this.d = jElapsedRealtime;
                    return true;
                }
                int i = this.c;
                if (i >= this.b) {
                    return false;
                }
                this.c = i + 1;
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
