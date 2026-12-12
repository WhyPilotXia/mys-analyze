package Xr;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoTracker.kt\ncom/mihoyo/hyperion/video/track/VideoTracker\n+ 2 RetrofitClient.kt\ncom/mihoyo/hyperion/net/RetrofitClient\n*L\n1#1,509:1\n161#2:510\n*S KotlinDebug\n*F\n+ 1 VideoTracker.kt\ncom/mihoyo/hyperion/video/track/VideoTracker\n*L\n79#1:510\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {
    public static boolean A = false;

    @D60.m
    public static nq.l0 D = null;
    public static final boolean b = true;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 0;
    public static final int n = 1;
    public static final int o = 2;
    public static final int p = 3;
    public static final int q = 4;
    public static final int r = 5;
    public static long v;
    public static long w;
    public static long x;
    public static boolean z;

    @D60.l
    public static final Xr.b a = new Xr.b();

    @D60.l
    public static java.lang.String s = "";

    @D60.l
    public static java.lang.String t = "";
    public static int u = 1;
    public static final long c = 15000;
    public static long y = c;
    public static final long d = 5000;
    public static long B = d;

    @D60.l
    public static final com.mihoyo.hyperion.video.api.VideoApiService C = (com.mihoyo.hyperion.video.api.VideoApiService) bn.A.a.n(com.mihoyo.hyperion.video.api.VideoApiService.class);
    public static final int E = 8;

    public static final Ky.N0 n(com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        kotlin.jvm.internal.K.p(commonResponseInfo, "it");
        return Ky.N0.a;
    }

    public final int b(@D60.m java.lang.Integer num) {
        if (num != null && num.intValue() == 2) {
            return 1;
        }
        if (num != null && num.intValue() == 5) {
            return 1;
        }
        if (num != null && num.intValue() == 4) {
            return 1;
        }
        return ((num != null && num.intValue() == 7) || num == null || num.intValue() != 6) ? 1 : 0;
    }

    public final int c(@D60.m java.lang.Integer num) {
        if (num != null && num.intValue() == 2) {
            return 0;
        }
        if (num != null && num.intValue() == 4) {
            return 0;
        }
        return ((num != null && num.intValue() == 5) || (num != null && num.intValue() == 7) || (num != null && num.intValue() == 6)) ? 1 : 0;
    }

    @D60.l
    public final java.lang.String d() {
        return t;
    }

    public final java.lang.String e() {
        int iD = Re.l0.a.d();
        return iD != 0 ? iD != 1 ? iD != 5 ? "NONE" : "Cellular" : "WIFI" : "NONE";
    }

    public final nq.l0 f(boolean z2) {
        nq.l0 l0Var;
        return (z2 || (l0Var = D) == null) ? nq.V.a.w() : l0Var;
    }

    public final java.lang.String g(boolean z2) {
        return z2 ? "1" : "0";
    }

    public final void h(java.lang.String str) {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoTrack", str);
    }

    public final void i(@D60.l java.lang.String str, @D60.l java.lang.String str2, long j2, int i2, @D60.m java.util.List<com.mihoyo.hyperion.video.bean.ResolutionBean> list, int i3, int i4, boolean z2, long j3, boolean z3, float f2) {
        kotlin.jvm.internal.K.p(str, "videoId");
        kotlin.jvm.internal.K.p(str2, "postId");
        if (!kotlin.jvm.internal.K.g(str, t)) {
            h("track " + str + " pause with different VideoId cur : " + t + org.eclipse.jgit.transport.M.c);
            return;
        }
        o();
        nq.r.y(new nq.g0("VideoPlay", (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("video_play", Me.e.b().toJson(new com.mihoyo.hyperion.video.track.VideoTrackBean(s, t, str2, java.lang.String.valueOf(u), j2 + "%", e(), Zr.a.a.d(list).getDefinition(), g(z2), java.lang.String.valueOf(i3), java.lang.String.valueOf(i4), java.lang.String.valueOf(i2), java.lang.String.valueOf(v), java.lang.String.valueOf(java.lang.System.currentTimeMillis()), java.lang.String.valueOf(f2))))}), (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4062, (kotlin.jvm.internal.DefaultConstructorMarker) null), f(z3), true);
        h("track pause videoId:" + t + ", playId:" + s + "mCurrentStartTime " + v + ",");
        v = java.lang.System.currentTimeMillis();
        w = j3;
    }

    public final void k(@D60.l java.lang.String str, long j2, int i2) {
        kotlin.jvm.internal.K.p(str, "videoId");
        D = nq.V.a.x();
        A = false;
        B = d;
        o();
        s = java.lang.String.valueOf(java.lang.System.currentTimeMillis()) + str;
        t = str;
        u = i2;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        v = jCurrentTimeMillis;
        w = j2;
        h("track playStart videoId:" + str + "  playId:" + s + "mCurrentStartTime:" + jCurrentTimeMillis);
    }

    public final void l(@D60.l java.lang.String str, @D60.l java.lang.String str2, long j2, @D60.m java.util.List<com.mihoyo.hyperion.video.bean.ResolutionBean> list, int i2, int i3, long j3, boolean z2, boolean z3, float f2) {
        kotlin.jvm.internal.K.p(str, "videoId");
        kotlin.jvm.internal.K.p(str2, "postId");
        if (!kotlin.jvm.internal.K.g(str, t)) {
            h("track " + str + " playing with different VideoId cur : " + t + org.eclipse.jgit.transport.M.c);
            return;
        }
        if (x == 0) {
            x = java.lang.System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        long j4 = jCurrentTimeMillis - x;
        y -= j4;
        long j5 = B - j4;
        B = j5;
        if (j5 <= 0 && !A) {
            h("track playing " + str + " 上报播放次数");
            bn.r.h(C.reportVideoWatch(new com.mihoyo.hyperion.model.bean.vo.ReportViewBody(t)), new kotlin.jvm.functions.Function1() { // from class: Xr.a
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return Xr.b.n((com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
                }
            });
            A = true;
        }
        x = jCurrentTimeMillis;
        if (y <= 0) {
            o();
            nq.r.y(new nq.g0("VideoPlay", (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("video_play", Me.e.b().toJson(new com.mihoyo.hyperion.video.track.VideoTrackBean(s, t, str2, java.lang.String.valueOf(u), j2 + "%", e(), Zr.a.a.d(list).getDefinition(), g(z2), java.lang.String.valueOf(i2), java.lang.String.valueOf(i3), "2", java.lang.String.valueOf(v), java.lang.String.valueOf(java.lang.System.currentTimeMillis()), java.lang.String.valueOf(f2))))}), (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4062, (kotlin.jvm.internal.DefaultConstructorMarker) null), f(z3), true);
            h("track playIng videoId:" + t + ", playId:" + s + ",mCurrentStartTime " + v);
            v = java.lang.System.currentTimeMillis();
            w = j3;
        }
    }

    public final void o() {
        x = 0L;
        y = c;
    }

    public final void p(@D60.l java.lang.String str, long j2) {
        kotlin.jvm.internal.K.p(str, "videoId");
        if (!kotlin.jvm.internal.K.g(str, t)) {
            h("track " + str + " restart with different VideoId cur : " + t + org.eclipse.jgit.transport.M.c);
            k(str, j2, 1);
            return;
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        v = jCurrentTimeMillis;
        w = j2;
        h("track restart videoId:" + t + ", playId:" + s + ", mCurrentStartTime " + jCurrentTimeMillis);
    }

    public final void q(@D60.l java.lang.String str, @D60.l java.lang.String str2, long j2, @D60.m java.util.List<com.mihoyo.hyperion.video.bean.ResolutionBean> list, int i2, int i3, long j3, boolean z2, float f2) {
        kotlin.jvm.internal.K.p(str, "videoId");
        kotlin.jvm.internal.K.p(str2, "postId");
        if (!kotlin.jvm.internal.K.g(str, t)) {
            h("track " + str + " seekEnd with different VideoId cur : " + t + org.eclipse.jgit.transport.M.c);
            return;
        }
        o();
        nq.r.z(new nq.g0("VideoPlay", (java.lang.String) null, (java.lang.String) null, (java.lang.Integer) null, (java.lang.String) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("video_play", Me.e.b().toJson(new com.mihoyo.hyperion.video.track.VideoTrackBean(s, t, str2, java.lang.String.valueOf(u), j2 + "%", e(), Zr.a.a.d(list).getDefinition(), g(z2), java.lang.String.valueOf(i2), java.lang.String.valueOf(i3), "1", java.lang.String.valueOf(v), java.lang.String.valueOf(java.lang.System.currentTimeMillis()), java.lang.String.valueOf(f2))))}), (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4062, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, true, 6, (java.lang.Object) null);
        h("track seekEnd videoId:" + t + ", playId:" + s + ",mCurrentStartTime " + v);
        v = java.lang.System.currentTimeMillis();
        w = j3;
    }

    public final void s(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "videoId");
        if (kotlin.jvm.internal.K.g(str, t)) {
            if (z) {
                return;
            }
            z = true;
            h("track seekStart " + str);
            return;
        }
        h("track " + str + " seekStart with different VideoId cur : " + t + org.eclipse.jgit.transport.M.c);
    }
}
