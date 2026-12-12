package Is;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public static final Is.b a = new Is.b();
    public static volatile boolean b;
    public static volatile long c;

    public final long a() {
        return c;
    }

    public final boolean b() {
        return b;
    }

    public final void c(boolean z) {
        if (b != z) {
            b = z;
        }
        if (b) {
            c = android.os.SystemClock.elapsedRealtime();
        }
    }
}
