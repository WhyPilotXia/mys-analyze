package com.mihoyo.hyperion.video;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoDetailActivity.kt\ncom/mihoyo/hyperion/video/VideoDetailActivity\n+ 2 RxBus.kt\ncom/mihoyo/commlib/rx/bus/RxBus\n+ 3 GsonExtensions.kt\ncom/mihoyo/commlib/net/converter/GsonExtensionsKt\n+ 4 ActivityVideoDetail.kt\nkotlinx/android/synthetic/main/activity_video_detail/ActivityVideoDetailKt\n*L\n1#1,135:1\n24#2:136\n64#3:137\n12#4:138\n10#4:139\n12#4:140\n10#4:141\n12#4:142\n10#4:143\n12#4:144\n10#4:145\n12#4:146\n10#4:147\n12#4:148\n10#4:149\n12#4:150\n10#4:151\n*S KotlinDebug\n*F\n+ 1 VideoDetailActivity.kt\ncom/mihoyo/hyperion/video/VideoDetailActivity\n*L\n28#1:136\n59#1:137\n74#1:138\n74#1:139\n81#1:140\n81#1:141\n96#1:142\n96#1:143\n97#1:144\n97#1:145\n127#1:146\n127#1:147\n133#1:148\n133#1:149\n84#1:150\n84#1:151\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoDetailActivity extends com.mihoyo.hyperion.video.BaseVideoDetailActivity {

    @D60.l
    public static final com.mihoyo.hyperion.video.VideoDetailActivity.a k = new com.mihoyo.hyperion.video.VideoDetailActivity.a(null);
    public static final int l = 8;

    @D60.l
    public static final java.lang.String m = "video_info";

    @D60.l
    public static final java.lang.String n = "is_from_detail";

    @D60.l
    public final cy.c h;

    @D60.l
    public final kotlin.Lazy i;
    public boolean j;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(com.mihoyo.hyperion.video.VideoDetailActivity.a aVar, android.content.Context context, com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean, boolean z, int i, java.lang.Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            aVar.a(context, localVideoInfoBean, z);
        }

        public final void a(@D60.l android.content.Context context, @D60.l com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean, boolean z) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(localVideoInfoBean, "video");
            context.startActivity(new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.hyperion.video.VideoDetailActivity.class).putExtra(com.mihoyo.hyperion.video.VideoDetailActivity.m, Me.e.b().toJson(localVideoInfoBean)).putExtra(com.mihoyo.hyperion.video.VideoDetailActivity.n, z));
        }

        public a() {
        }
    }

    public static final class b extends com.google.gson.reflect.TypeToken<com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean> {
    }

    public VideoDetailActivity() {
        Wx.B observable = com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(com.mihoyo.commlib.rx.bus.LoginSuccessEvent.class);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: Jr.m
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.VideoDetailActivity.Z4(this.a, (com.mihoyo.commlib.rx.bus.LoginSuccessEvent) obj);
            }
        };
        fy.g gVar = new fy.g() { // from class: Jr.n
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.video.VideoDetailActivity.a5(function1, obj);
            }
        };
        final kotlin.jvm.functions.Function1 function12 = new kotlin.jvm.functions.Function1() { // from class: Jr.o
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.VideoDetailActivity.b5((java.lang.Throwable) obj);
            }
        };
        cy.c cVarF5 = observable.F5(gVar, new fy.g() { // from class: Jr.p
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.video.VideoDetailActivity.c5(function12, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarF5, "subscribe(...)");
        this.h = Fs.k.f(cVarF5, this);
        this.i = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Jr.q
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.mihoyo.hyperion.video.VideoDetailActivity.d5(this.a));
            }
        });
    }

    private final void X4() {
        java.lang.String uid;
        com.mihoyo.hyperion.user.entities.CommonUserInfo user;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBeanG4 = G4();
        if (localVideoInfoBeanG4 != null) {
            com.bytedance.playerkit.player.source.MediaSource mediaSource = localVideoInfoBeanG4.getMediaSource();
            if (mediaSource == null) {
                mediaSource = as.C0515a.c(as.C0515a.a, localVideoInfoBeanG4, as.C0515a.EnumC0085a.MIX_POST, null, 4, null);
            }
            kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
            ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) findViewByIdCached(this, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).I(localVideoInfoBeanG4, W4());
            mediaSource.putExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, (java.lang.Object) null);
            mediaSource.putExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, localVideoInfoBeanG4.getVideo());
            kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
            ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) findViewByIdCached(this, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).s(mediaSource);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("VideoDetailActivity", "图文帖播放页： " + localVideoInfoBeanG4.getVideo().getCurrentProgress());
            localVideoInfoBeanG4.getVideo().refreshProgress(new kotlin.jvm.functions.Function0() { // from class: Jr.r
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.video.VideoDetailActivity.Y4(this.a);
                }
            });
        }
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBeanG42 = G4();
        if (localVideoInfoBeanG42 == null || (user = localVideoInfoBeanG42.getUser()) == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        E4(uid);
    }

    public static final Ky.N0 Y4(com.mihoyo.hyperion.video.VideoDetailActivity videoDetailActivity) {
        kotlin.jvm.internal.K.n(videoDetailActivity, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) videoDetailActivity.findViewByIdCached(videoDetailActivity, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).N(videoDetailActivity.j);
        return Ky.N0.a;
    }

    public static final Ky.N0 Z4(com.mihoyo.hyperion.video.VideoDetailActivity videoDetailActivity, com.mihoyo.commlib.rx.bus.LoginSuccessEvent loginSuccessEvent) {
        videoDetailActivity.j = false;
        return Ky.N0.a;
    }

    public static final void a5(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 b5(java.lang.Throwable th) {
        return Ky.N0.a;
    }

    public static final void c5(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean d5(com.mihoyo.hyperion.video.VideoDetailActivity videoDetailActivity) {
        return videoDetailActivity.getIntent().getBooleanExtra(n, false);
    }

    @D60.l
    public final cy.c V4() {
        return this.h;
    }

    public final boolean W4() {
        return ((java.lang.Boolean) this.i.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        if (this.j) {
            android.util.Log.d("VideoDetailActivity", "埋点 图文帖详情页finish videoPause");
            kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
            ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) findViewByIdCached(this, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).E();
            kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
            ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) findViewByIdCached(this, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).W();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mihoyo.hyperion.video.BaseVideoDetailActivity
    public void o4() {
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean;
        java.lang.String stringExtra = getIntent().getStringExtra(m);
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (stringExtra.length() <= 0 || (localVideoInfoBean = (com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean) Me.e.b().fromJson(stringExtra, new com.mihoyo.hyperion.video.VideoDetailActivity.b().getType())) == null) {
            return;
        }
        M4(localVideoInfoBean);
        N4(localVideoInfoBean.getPostId());
        O4(localVideoInfoBean.getVideo().getId());
        this.j = localVideoInfoBean.getMediaSource() != null;
        X4();
    }

    public void onDestroy() {
        super.onDestroy();
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) findViewByIdCached(this, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).F();
    }

    @Override // com.mihoyo.hyperion.video.BaseVideoDetailActivity
    public void onPause() {
        android.util.Log.d("VideoDetailActivity", "埋点 图文帖详情页onPause videoPause");
        super.onPause();
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) findViewByIdCached(this, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).E();
        nq.V.Q(nq.V.a, this, (java.lang.String) null, false, 6, (java.lang.Object) null);
    }

    @Override // com.mihoyo.hyperion.video.BaseVideoDetailActivity
    public void onResume() {
        java.lang.String strJ4;
        java.lang.String gameId;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;
        super.onResume();
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBeanG4 = G4();
        if (localVideoInfoBeanG4 == null || (video = localVideoInfoBeanG4.getVideo()) == null || (strJ4 = video.getId()) == null) {
            strJ4 = J4();
        }
        java.lang.String str = strJ4;
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBeanG42 = G4();
        if (localVideoInfoBeanG42 == null || (gameId = localVideoInfoBeanG42.getGameId()) == null) {
            gameId = "";
        }
        nq.l0 l0Var = new nq.l0("VideoPlayPage", str, (java.lang.String) null, (java.util.HashMap) null, Ny.o0.M(new Ky.V[]{Ky.r0.a("game_id", gameId)}), Ny.o0.M(new Ky.V[]{Ky.r0.a("post_id", getPostId())}), (java.lang.String) null, (java.lang.String) null, 0L, (java.lang.String) null, (java.lang.String) null, 1996, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        java.lang.CharSequence charSequence = (java.lang.CharSequence) l0Var.b().get("game_id");
        if (charSequence == null || JA.P.O3(charSequence)) {
            l0Var.b().put("game_id", "0");
        }
        nq.V.Y(nq.V.a, this, l0Var, (java.lang.String) null, false, 12, (java.lang.Object) null);
    }
}
