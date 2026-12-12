package Yr;

@x0.v(parameters = 0)
/* renamed from: Yr.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0466a {
    public static final int f = 8;
    public final int a;
    public float b;
    public long c;
    public long d;
    public boolean e;

    public C0466a() {
        this(0, 1, null);
    }

    public final void a() {
        this.b = 0.0f;
        this.c = 0L;
        this.d = 0L;
        this.e = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float b(long j) {
        if (this.c != 0) {
            long j2 = this.d;
            if (j2 < 1000) {
                this.c = android.os.SystemClock.uptimeMillis();
                this.d = j;
                this.b = 0.0f;
            } else {
                long j3 = j - j2;
                long jUptimeMillis = android.os.SystemClock.uptimeMillis() - this.c;
                if (j3 >= 1000 && jUptimeMillis > this.a) {
                    this.c = android.os.SystemClock.uptimeMillis();
                    this.d = j;
                    if (this.e) {
                        this.b = (j3 * 1000.0f) / jUptimeMillis;
                    } else {
                        this.e = true;
                    }
                }
            }
        }
        return this.b;
    }

    public C0466a(int i) {
        this.a = i;
    }

    public /* synthetic */ C0466a(int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1000 : i);
    }
}
