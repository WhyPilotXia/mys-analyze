package com.mihoyo.hyperion.video;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nBaseVideoDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseVideoDetailActivity.kt\ncom/mihoyo/hyperion/video/BaseVideoDetailActivity\n+ 2 ActivityVideoDetail.kt\nkotlinx/android/synthetic/main/activity_video_detail/ActivityVideoDetailKt\n+ 3 RetrofitClient.kt\ncom/mihoyo/hyperion/net/RetrofitClient\n*L\n1#1,89:1\n12#2:90\n10#2:91\n12#2:93\n10#2:94\n161#3:92\n*S KotlinDebug\n*F\n+ 1 BaseVideoDetailActivity.kt\ncom/mihoyo/hyperion/video/BaseVideoDetailActivity\n*L\n74#1:90\n74#1:91\n86#1:93\n86#1:94\n85#1:92\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class BaseVideoDetailActivity extends com.mihoyo.commlib.base.BaseActivity {
    public static final int g = 8;

    @D60.m
    public com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean c;
    public boolean f;

    @D60.l
    public java.lang.String a = "";

    @D60.l
    public java.lang.String b = "";

    @D60.l
    public final java.lang.String d = "MixPostVideoDetail";

    @D60.l
    public final kotlin.Lazy e = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Jr.b
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.video.BaseVideoDetailActivity.L4(this.a);
        }
    });

    public static final class a extends android.content.ContextWrapper {
        public a(android.content.Context context) {
            super(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public java.lang.Object getSystemService(java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "name");
            return kotlin.jvm.internal.K.g("audio", str) ? getApplicationContext().getSystemService(str) : super.getSystemService(str);
        }
    }

    public static final Ky.N0 F4(com.mihoyo.hyperion.video.BaseVideoDetailActivity baseVideoDetailActivity, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        kotlin.jvm.internal.K.p(commonResponseInfo, "it");
        kotlin.jvm.internal.K.n(baseVideoDetailActivity, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) baseVideoDetailActivity.findViewByIdCached(baseVideoDetailActivity, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).X((com.mihoyo.hyperion.video.bean.VideoFollowBean) commonResponseInfo.getData());
        return Ky.N0.a;
    }

    public static final Vm.c L4(com.mihoyo.hyperion.video.BaseVideoDetailActivity baseVideoDetailActivity) {
        return new Vm.c(baseVideoDetailActivity.d, false, (java.lang.String) null, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    public final void E4(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "uid");
        bn.r.h(((com.mihoyo.hyperion.video.api.VideoApiService) bn.A.a.n(com.mihoyo.hyperion.video.api.VideoApiService.class)).fetchVideoFollowData(str), new kotlin.jvm.functions.Function1() { // from class: Jr.a
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.BaseVideoDetailActivity.F4(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        });
    }

    @D60.m
    public final com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean G4() {
        return this.c;
    }

    @D60.l
    public final Vm.c H4() {
        return (Vm.c) this.e.getValue();
    }

    @D60.l
    public final java.lang.String I4() {
        return this.d;
    }

    @D60.l
    public final java.lang.String J4() {
        return this.b;
    }

    public final boolean K4() {
        return this.f;
    }

    public final void M4(@D60.m com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean) {
        this.c = localVideoInfoBean;
    }

    public final void N4(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.a = str;
    }

    public final void O4(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.b = str;
    }

    public void attachBaseContext(@D60.m android.content.Context context) {
        super.attachBaseContext(new com.mihoyo.hyperion.video.BaseVideoDetailActivity.a(context));
    }

    @D60.l
    public final java.lang.String getPostId() {
        return this.a;
    }

    public abstract void o4();

    public void onBackPressed() {
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        if (((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) findViewByIdCached(this, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).B()) {
            return;
        }
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
    }

    public void onConfigurationChanged(@D60.l android.content.res.Configuration configuration) {
        kotlin.jvm.internal.K.p(configuration, "newConfig");
        super/*androidx.appcompat.app.AppCompatActivity*/.onConfigurationChanged(configuration);
    }

    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(al.f1.m.A1);
        o4();
        H4().H(this);
    }

    public void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        com.mihoyo.hyperion.video.MihoyoHeadSetReceiver.d.b(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        try {
            getWindow().addFlags(128);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
        com.mihoyo.hyperion.video.MihoyoHeadSetReceiver.d.b(true);
        super.onResume();
    }
}
