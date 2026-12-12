package ys;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b implements Iu.b {

    @D60.l
    public static final ys.b a = new ys.b();
    public static final int b = 5;

    @D60.l
    public static final java.lang.String c = "webcache_match_url_time";
    public static final int d = 0;

    public static /* synthetic */ void d(ys.b bVar, long j, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        bVar.c(j, str, str2);
    }

    public void a(long j, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "matchUrl");
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() - j;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("checkSourceUrlMatchOverTime: " + jElapsedRealtime);
        if (jElapsedRealtime > 5) {
            d(this, jElapsedRealtime, null, str, 2, null);
        }
    }

    public void b(long j, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "endpoint");
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() - j;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("checkEndPointMatchOverTime: " + jElapsedRealtime);
        if (jElapsedRealtime > 5) {
            d(this, jElapsedRealtime, str, null, 4, null);
        }
    }

    public final void c(long j, java.lang.String str, java.lang.String str2) {
        aq.a.e(c, Ny.o0.M(new Ky.V[]{Ky.r0.a("endpoint", str), Ky.r0.a("match_url", str2)}), Ny.o0.M(new Ky.V[]{Ky.r0.a("cost", java.lang.Double.valueOf(j))}));
    }
}
