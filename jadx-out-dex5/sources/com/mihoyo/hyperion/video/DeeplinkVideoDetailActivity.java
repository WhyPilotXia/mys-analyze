package com.mihoyo.hyperion.video;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nDeeplinkVideoDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeeplinkVideoDetailActivity.kt\ncom/mihoyo/hyperion/video/DeeplinkVideoDetailActivity\n+ 2 ActivityVideoDetail.kt\nkotlinx/android/synthetic/main/activity_video_detail/ActivityVideoDetailKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n12#2:121\n10#2:122\n12#2:123\n10#2:124\n12#2:126\n10#2:127\n12#2:128\n10#2:129\n12#2:130\n10#2:131\n12#2:132\n10#2:133\n1#3:125\n*S KotlinDebug\n*F\n+ 1 DeeplinkVideoDetailActivity.kt\ncom/mihoyo/hyperion/video/DeeplinkVideoDetailActivity\n*L\n111#1:121\n111#1:122\n118#1:123\n118#1:124\n66#1:126\n66#1:127\n79#1:128\n79#1:129\n80#1:130\n80#1:131\n81#1:132\n81#1:133\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DeeplinkVideoDetailActivity extends com.mihoyo.hyperion.video.BaseVideoDetailActivity {

    @D60.l
    public static final com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.a h = new com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.a(null);
    public static final int i = 0;

    @D60.l
    public static final java.lang.String j = "EXTRA_POST_ID";

    @D60.l
    public static final java.lang.String k = "EXTRA_VIDEO_ID";
    public static final int l = 500;
    public static long m;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@D60.l android.content.Context context, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(str, "postId");
            kotlin.jvm.internal.K.p(str2, "videoId");
            long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
            if (jCurrentTimeMillis - com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.m <= 500) {
                return;
            }
            com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.m = jCurrentTimeMillis;
            android.content.Intent intentPutExtra = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.class).putExtra(com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.j, str).putExtra(com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.k, str2);
            kotlin.jvm.internal.K.o(intentPutExtra, "putExtra(...)");
            if (!(context instanceof android.app.Activity)) {
                intentPutExtra.addFlags(x60.c.C);
            }
            context.startActivity(intentPutExtra);
        }

        public a() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Be.a */
    public static final Ky.N0 U4(com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity deeplinkVideoDetailActivity, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) throws Be.a {
        java.lang.Object next;
        kotlin.jvm.internal.K.p(commonResponseInfo, "it");
        com.mihoyo.hyperion.model.bean.post.PostInfoBean post = ((com.mihoyo.hyperion.model.bean.common.PostDetailPostWrapper) commonResponseInfo.getData()).getPost().getPost();
        java.util.Iterator it = ((com.mihoyo.hyperion.model.bean.common.PostDetailPostWrapper) commonResponseInfo.getData()).getPost().getVideoList().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.K.g(((com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) next).getId(), deeplinkVideoDetailActivity.J4())) {
                break;
            }
        }
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) next;
        if (postCardVideoBean == null) {
            throw new Be.a(-1, "视频不存在", 0, 4, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        }
        deeplinkVideoDetailActivity.M4(new com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean(postCardVideoBean, post.getGameId(), post.getPostId(), post.getReviewId(), "", post.getSubject(), post.getCreatedAt(), ((com.mihoyo.hyperion.model.bean.common.PostDetailPostWrapper) commonResponseInfo.getData()).getPost().getUser(), ((com.mihoyo.hyperion.model.bean.common.PostDetailPostWrapper) commonResponseInfo.getData()).getPost(), null, 512, null));
        deeplinkVideoDetailActivity.W4();
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean V4(com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity deeplinkVideoDetailActivity, int i2, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        kotlin.jvm.internal.K.n(deeplinkVideoDetailActivity, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) deeplinkVideoDetailActivity.findViewByIdCached(deeplinkVideoDetailActivity, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).J();
        if (i2 != 1101 && i2 != 1102) {
            return false;
        }
        Re.P.I0(deeplinkVideoDetailActivity, "帖子不存在", false, false, 6, (java.lang.Object) null);
        return false;
    }

    public static final Ky.N0 X4(com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean, com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity deeplinkVideoDetailActivity) {
        com.bytedance.playerkit.player.source.MediaSource mediaSourceC = as.C0515a.c(as.C0515a.a, localVideoInfoBean, as.C0515a.EnumC0085a.MIX_POST, null, 4, null);
        kotlin.jvm.internal.K.n(deeplinkVideoDetailActivity, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) deeplinkVideoDetailActivity.findViewByIdCached(deeplinkVideoDetailActivity, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).I(localVideoInfoBean, false);
        kotlin.jvm.internal.K.n(deeplinkVideoDetailActivity, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) deeplinkVideoDetailActivity.findViewByIdCached(deeplinkVideoDetailActivity, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).s(mediaSourceC);
        kotlin.jvm.internal.K.n(deeplinkVideoDetailActivity, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) deeplinkVideoDetailActivity.findViewByIdCached(deeplinkVideoDetailActivity, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).N(false);
        return Ky.N0.a;
    }

    public final void W4() {
        final com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBeanG4 = G4();
        if (localVideoInfoBeanG4 != null) {
            localVideoInfoBeanG4.getVideo().refreshProgress(new kotlin.jvm.functions.Function0() { // from class: Jr.g
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.X4(localVideoInfoBeanG4, this);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mihoyo.hyperion.video.BaseVideoDetailActivity
    public void o4() {
        java.lang.String stringExtra = getIntent().getStringExtra(j);
        if (stringExtra == null) {
            stringExtra = "";
        }
        N4(stringExtra);
        java.lang.String stringExtra2 = getIntent().getStringExtra(k);
        O4(stringExtra2 != null ? stringExtra2 : "");
        bn.r.j(new com.mihoyo.hyperion.post.detail.x1().X(getPostId()), new kotlin.jvm.functions.Function1() { // from class: Jr.h
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.U4(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: Jr.i
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(com.mihoyo.hyperion.video.DeeplinkVideoDetailActivity.V4(this.a, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null);
    }

    public void onDestroy() {
        super.onDestroy();
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView) findViewByIdCached(this, al.f1.j.Ig, com.mihoyo.hyperion.video.view.NewDetailVideoPlayerView.class)).F();
    }

    @Override // com.mihoyo.hyperion.video.BaseVideoDetailActivity
    public void onPause() {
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
