package com.mihoyo.hyperion.video.view;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nMiHoYoSimpleVideoPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiHoYoSimpleVideoPlayer.kt\ncom/mihoyo/hyperion/video/view/MiHoYoSimpleVideoPlayer\n+ 2 ViewMihoyoSimpleVideo.kt\nkotlinx/android/synthetic/main/view_mihoyo_simple_video/view/ViewMihoyoSimpleVideoKt\n*L\n1#1,113:1\n56#2:114\n56#2:115\n56#2:116\n53#2:117\n59#2:118\n53#2:119\n53#2:120\n*S KotlinDebug\n*F\n+ 1 MiHoYoSimpleVideoPlayer.kt\ncom/mihoyo/hyperion/video/view/MiHoYoSimpleVideoPlayer\n*L\n46#1:114\n50#1:115\n54#1:116\n62#1:117\n70#1:118\n75#1:119\n78#1:120\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MiHoYoSimpleVideoPlayer extends com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer {
    public static final int b = 0;
    public final java.lang.String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MiHoYoSimpleVideoPlayer(@D60.l final android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        java.lang.String simpleName = com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer.class.getSimpleName();
        this.a = simpleName;
        getTitleTextView().setVisibility(8);
        getBackButton().setVisibility(8);
        setPlayTag(simpleName);
        setAutoFullWithSize(false);
        setReleaseWhenLossAudio(true);
        getFullscreenButton().setVisibility(8);
        setIsTouchWiget(false);
        setShowFullAnimation(true);
        android.widget.ImageView fullscreenButton = getFullscreenButton();
        kotlin.jvm.internal.K.o(fullscreenButton, "getFullscreenButton(...)");
        Re.P.o0(fullscreenButton, new kotlin.jvm.functions.Function0() { // from class: bs.c
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer.b(this.a, context);
            }
        });
        cu.l.a(this, al.f1.j.tI, com.mihoyo.commlib.image.MiHoYoImageView.class).setCornerRadius(Re.P.Z(4));
    }

    public static final Ky.N0 b(com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer miHoYoSimpleVideoPlayer, android.content.Context context) {
        miHoYoSimpleVideoPlayer.startWindowFullscreen(context, false, true);
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) cu.l.a(this, al.f1.j.OF, android.widget.FrameLayout.class);
        kotlin.jvm.internal.K.o(frameLayout, "<get-mFlVideoCoverRoot>(...)");
        Re.P.h0(frameLayout);
    }

    public void cloneParams(@D60.l com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer gSYBaseVideoPlayer, @D60.l com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        kotlin.jvm.internal.K.p(gSYBaseVideoPlayer, "from");
        kotlin.jvm.internal.K.p(gSYBaseVideoPlayer2, "to");
        super.cloneParams(gSYBaseVideoPlayer, gSYBaseVideoPlayer2);
        ((com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer) ((com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer) gSYBaseVideoPlayer2)).mShowFullAnimation = ((com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer) ((com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer) gSYBaseVideoPlayer)).mShowFullAnimation;
    }

    public final boolean d() {
        return getCurrentState() == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        startPlayLogic();
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) cu.l.a(this, al.f1.j.OF, android.widget.FrameLayout.class);
        kotlin.jvm.internal.K.o(frameLayout, "<get-mFlVideoCoverRoot>(...)");
        Re.P.h0(frameLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f() {
        Ge.n nVar = Ge.n.a;
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageViewA = cu.l.a(this, al.f1.j.tI, com.mihoyo.commlib.image.MiHoYoImageView.class);
        kotlin.jvm.internal.K.o(miHoYoImageViewA, "<get-mIvVideoCover>(...)");
        nVar.r(context, miHoYoImageViewA, al.f1.h.I6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) cu.l.a(this, al.f1.j.KI, android.widget.FrameLayout.class);
        kotlin.jvm.internal.K.o(frameLayout, "<get-mLlVideoLoadStatus>(...)");
        Re.P.C0(frameLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @D60.l
    public final android.widget.FrameLayout getClickableRootView() {
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) cu.l.a(this, al.f1.j.OF, android.widget.FrameLayout.class);
        kotlin.jvm.internal.K.o(frameLayout, "<get-mFlVideoCoverRoot>(...)");
        return frameLayout;
    }

    public int getLayoutId() {
        return al.f1.m.Ji;
    }

    public void onError(int i, int i2) {
        super/*com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView*/.onError(i, i2);
        if (i != -192) {
            try {
                xe.c.a.h(com.mihoyo.commlib.bean.KibanaAction.VIDEO, "ListVideoPlayerView onerror: what:" + i + ", extra: " + i2);
            } catch (java.lang.Throwable unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setCover(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "cover");
        Ge.n nVar = Ge.n.a;
        com.mihoyo.commlib.image.MiHoYoImageView miHoYoImageViewA = cu.l.a(this, al.f1.j.tI, com.mihoyo.commlib.image.MiHoYoImageView.class);
        kotlin.jvm.internal.K.o(miHoYoImageViewA, "<get-mIvVideoCover>(...)");
        nVar.v(miHoYoImageViewA, str, Re.P.Z(4));
    }

    public final void setVideoUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "videoUrl");
        setUpLazy(str, true, Zr.f.a.g(), (java.util.Map) null, "");
    }

    @D60.l
    public com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer showSmallVideo(@D60.l android.graphics.Point point, boolean z, boolean z2) {
        kotlin.jvm.internal.K.p(point, "size");
        com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer miHoYoSimpleVideoPlayerShowSmallVideo = super/*com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer*/.showSmallVideo(point, z, z2);
        kotlin.jvm.internal.K.n(miHoYoSimpleVideoPlayerShowSmallVideo, "null cannot be cast to non-null type com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer");
        com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer miHoYoSimpleVideoPlayer = miHoYoSimpleVideoPlayerShowSmallVideo;
        ((com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView) miHoYoSimpleVideoPlayer).mStartButton.setVisibility(8);
        ((com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView) miHoYoSimpleVideoPlayer).mStartButton = null;
        return miHoYoSimpleVideoPlayer;
    }

    @D60.l
    public com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer startWindowFullscreen(@D60.l android.content.Context context, boolean z, boolean z2) {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer miHoYoSimpleVideoPlayerStartWindowFullscreen = super.startWindowFullscreen(context, z, z2);
        kotlin.jvm.internal.K.n(miHoYoSimpleVideoPlayerStartWindowFullscreen, "null cannot be cast to non-null type com.mihoyo.hyperion.video.view.MiHoYoSimpleVideoPlayer");
        miHoYoSimpleVideoPlayerStartWindowFullscreen.c();
        return miHoYoSimpleVideoPlayerStartWindowFullscreen;
    }
}
