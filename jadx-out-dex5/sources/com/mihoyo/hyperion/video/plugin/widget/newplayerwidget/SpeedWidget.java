package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@android.annotation.SuppressLint({"ClickableViewAccessibility"})
@kotlin.jvm.internal.r0({"SMAP\nSpeedWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeedWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/SpeedWidget\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,188:1\n256#2,2:189\n254#2:191\n256#2,2:192\n256#2,2:194\n256#2,2:196\n256#2,2:198\n256#2,2:200\n*S KotlinDebug\n*F\n+ 1 SpeedWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/SpeedWidget\n*L\n88#1:189,2\n100#1:191\n101#1:192,2\n121#1:194,2\n160#1:196,2\n124#1:198,2\n129#1:200,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SpeedWidget extends android.widget.FrameLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {

    @D60.l
    public static final com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.a e = new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.a(null);
    public static final int f = 8;

    @D60.l
    public static final java.lang.String g = "guide_is_show";
    public static final float h = 2.0f;
    public static final long i = 4000;

    @D60.l
    public final kotlin.Lazy a;

    @D60.l
    public final Lr.i b;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView c;
    public float d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            Re.E0.z(com.mihoyo.commlib.utils.SPUtils.INSTANCE.getInstance(com.mihoyo.commlib.utils.SPUtils.a.SP_VIDEO_LONG_PRESS_GUIDE), com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.g, false);
        }

        public a() {
        }
    }

    public static final class b implements org.libpag.PAGView.PAGViewListener {
        public final /* synthetic */ org.libpag.PAGView a;
        public final /* synthetic */ com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget b;

        public b(org.libpag.PAGView pAGView, com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget speedWidget) {
            this.a = pAGView;
            this.b = speedWidget;
        }

        @Override // org.libpag.PAGView.PAGViewListener
        public void onAnimationCancel(org.libpag.PAGView pAGView) {
        }

        @Override // org.libpag.PAGView.PAGViewListener
        public void onAnimationEnd(org.libpag.PAGView pAGView) {
            this.a.setPath(null);
            this.b.k();
        }

        @Override // org.libpag.PAGView.PAGViewListener
        public void onAnimationRepeat(org.libpag.PAGView pAGView) {
        }

        @Override // org.libpag.PAGView.PAGViewListener
        public void onAnimationStart(org.libpag.PAGView pAGView) {
        }

        @Override // org.libpag.PAGView.PAGViewListener
        public void onAnimationUpdate(org.libpag.PAGView pAGView) {
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nSpeedWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeedWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/SpeedWidget$showGuideBgDismissAni$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,188:1\n256#2,2:189\n*S KotlinDebug\n*F\n+ 1 SpeedWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/SpeedWidget$showGuideBgDismissAni$1$1\n*L\n173#1:189,2\n*E\n"})
    public static final class c implements android.animation.Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
            android.widget.FrameLayout frameLayout = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.this.getBinding().c;
            kotlin.jvm.internal.K.o(frameLayout, "guideView");
            frameLayout.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(android.animation.Animator animator) {
            kotlin.jvm.internal.K.p(animator, "animation");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public SpeedWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Ky.N0 g(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget speedWidget) {
        android.widget.FrameLayout frameLayout = speedWidget.b.c;
        kotlin.jvm.internal.K.o(frameLayout, "guideView");
        frameLayout.setVisibility(8);
        speedWidget.b.d.setPath(null);
        return Ky.N0.a;
    }

    private final android.content.SharedPreferences getSp() {
        return (android.content.SharedPreferences) this.a.getValue();
    }

    public static final boolean h(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget speedWidget, android.view.View view) {
        android.widget.FrameLayout frameLayout = speedWidget.b.c;
        kotlin.jvm.internal.K.o(frameLayout, "guideView");
        frameLayout.setVisibility(8);
        speedWidget.b.d.setPath(null);
        return true;
    }

    public static final void i(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget speedWidget) {
        speedWidget.f();
    }

    public static final android.content.SharedPreferences m() {
        return com.mihoyo.commlib.utils.SPUtils.INSTANCE.getInstance(com.mihoyo.commlib.utils.SPUtils.a.SP_VIDEO_LONG_PRESS_GUIDE);
    }

    public final void f() {
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.Player player2;
        com.bytedance.playerkit.player.Player player3;
        com.bytedance.playerkit.player.Player player4;
        com.bytedance.playerkit.player.Player player5;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.c;
        if (videoView == null || (player = videoView.player()) == null || !player.isPlaying()) {
            return;
        }
        boolean z = getSp().getBoolean(g, false);
        com.bytedance.playerkit.player.playback.VideoView videoView2 = this.c;
        long currentPosition = 0;
        long duration = (videoView2 == null || (player5 = videoView2.player()) == null) ? 0L : player5.getDuration();
        com.bytedance.playerkit.player.playback.VideoView videoView3 = this.c;
        if (videoView3 != null && (player4 = videoView3.player()) != null) {
            currentPosition = player4.getCurrentPosition();
        }
        if (z || duration - currentPosition <= i) {
            android.widget.FrameLayout frameLayout = this.b.c;
            kotlin.jvm.internal.K.o(frameLayout, "guideView");
            frameLayout.setVisibility(8);
            return;
        }
        com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
        com.bytedance.playerkit.player.playback.VideoView videoView4 = this.c;
        java.lang.Long lValueOf = null;
        java.lang.Long lValueOf2 = (videoView4 == null || (player3 = videoView4.player()) == null) ? null : java.lang.Long.valueOf(player3.getDuration());
        com.bytedance.playerkit.player.playback.VideoView videoView5 = this.c;
        if (videoView5 != null && (player2 = videoView5.player()) != null) {
            lValueOf = java.lang.Long.valueOf(player2.getCurrentPosition());
        }
        logUtils.d("duration " + lValueOf2 + ", progress " + lValueOf);
        android.widget.FrameLayout frameLayout2 = this.b.c;
        kotlin.jvm.internal.K.o(frameLayout2, "guideView");
        frameLayout2.setVisibility(0);
        this.b.b.setAlpha(1.0f);
        android.widget.FrameLayout frameLayout3 = this.b.c;
        kotlin.jvm.internal.K.o(frameLayout3, "guideView");
        Re.P.o0(frameLayout3, new kotlin.jvm.functions.Function0() { // from class: Vr.B
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.g(this.a);
            }
        });
        this.b.c.setOnLongClickListener(new android.view.View.OnLongClickListener() { // from class: Vr.C
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(android.view.View view) {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.h(this.a, view);
            }
        });
        org.libpag.PAGView pAGView = this.b.d;
        pAGView.setPath("assets://mys_video/long_press_speed_guide.pag");
        pAGView.play();
        pAGView.addListener(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.b(pAGView, this));
        Re.E0.z(getSp(), g, true);
    }

    @D60.l
    public final Lr.i getBinding() {
        return this.b;
    }

    public final void j() {
        com.bytedance.playerkit.player.Player player;
        com.mihoyo.sora.widget.vector.ClipLayout clipLayout = this.b.e;
        kotlin.jvm.internal.K.o(clipLayout, "speedView");
        if (clipLayout.getVisibility() == 0) {
            com.mihoyo.sora.widget.vector.ClipLayout clipLayout2 = this.b.e;
            kotlin.jvm.internal.K.o(clipLayout2, "speedView");
            clipLayout2.setVisibility(8);
            Zr.f.a.o(this.d);
            com.bytedance.playerkit.player.playback.VideoView videoView = this.c;
            if (videoView == null || (player = videoView.player()) == null) {
                return;
            }
            player.setSpeed(this.d);
        }
    }

    public final void k() {
        android.view.ViewPropertyAnimator viewPropertyAnimatorAlpha = this.b.b.animate().alpha(0.0f);
        viewPropertyAnimatorAlpha.setDuration(200L);
        viewPropertyAnimatorAlpha.setListener(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.c());
        viewPropertyAnimatorAlpha.start();
    }

    public final void l() {
        com.bytedance.playerkit.player.Player player;
        com.mihoyo.sora.widget.vector.ClipLayout clipLayout = this.b.e;
        kotlin.jvm.internal.K.o(clipLayout, "speedView");
        clipLayout.setVisibility(0);
        Zr.f fVar = Zr.f.a;
        this.d = fVar.h();
        if (2.0f == fVar.h()) {
            return;
        }
        fVar.o(2.0f);
        com.bytedance.playerkit.player.playback.VideoView videoView = this.c;
        if (videoView == null || (player = videoView.player()) == null) {
            return;
        }
        player.setSpeed(2.0f);
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        if (event == null) {
            return;
        }
        if (!(event instanceof com.bytedance.playerkit.player.event.LayerEvent)) {
            int iCode = event.code();
            if (iCode == 2004) {
                this.b.getRoot().postDelayed(new java.lang.Runnable() { // from class: Vr.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.i(this.a);
                    }
                }, 100L);
                return;
            } else {
                if (iCode != 2008) {
                    return;
                }
                j();
                return;
            }
        }
        com.bytedance.playerkit.player.event.LayerEvent layerEvent = (com.bytedance.playerkit.player.event.LayerEvent) event;
        com.bytedance.playerkit.player.event.LayerEventData eventData = layerEvent.getEventData();
        if (!(eventData instanceof com.mihoyo.hyperion.video.newlayer.m.b)) {
            if (eventData instanceof com.mihoyo.hyperion.video.newlayer.m.h) {
                com.bytedance.playerkit.player.event.LayerEventData eventData2 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData2, "null cannot be cast to non-null type com.mihoyo.hyperion.video.newlayer.GesturePlayerLayer.TouchGestureAction");
                if (((com.mihoyo.hyperion.video.newlayer.m.h) eventData2).a()) {
                    return;
                }
                j();
                return;
            }
            return;
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = this.c;
        if (videoView == null || (player = videoView.player()) == null || !player.isPlaying()) {
            return;
        }
        com.bytedance.playerkit.player.playback.VideoView videoView2 = this.c;
        if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.m.e());
        }
        l();
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onUnBindVideoView(this, videoView);
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewAttachFromWindow(this, videoView);
    }

    public void onVideoViewBindDataSource(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewBindDataSource(this, mediaSource);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i2, int i3) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i2, i3);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.c = videoView;
    }

    public /* synthetic */ SpeedWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public SpeedWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: Vr.A
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.SpeedWidget.m();
            }
        });
        Lr.i iVarA = Lr.i.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(iVarA, "inflate(...)");
        this.b = iVarA;
        this.d = 1.0f;
    }
}
