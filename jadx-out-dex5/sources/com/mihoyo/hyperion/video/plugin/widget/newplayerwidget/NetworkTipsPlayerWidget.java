package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nNetworkTipsPlayerWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkTipsPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/NetworkTipsPlayerWidget\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,236:1\n254#2:237\n254#2:238\n256#2,2:239\n256#2,2:241\n256#2,2:243\n256#2,2:245\n*S KotlinDebug\n*F\n+ 1 NetworkTipsPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/NetworkTipsPlayerWidget\n*L\n85#1:237\n122#1:238\n125#1:239,2\n152#1:241,2\n169#1:243,2\n174#1:245,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class NetworkTipsPlayerWidget extends android.widget.LinearLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int f = 8;

    @D60.l
    public final Lr.l a;
    public boolean b;

    @D60.m
    public androidx.lifecycle.z c;

    @D60.l
    public final androidx.lifecycle.J d;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView e;

    @x0.v(parameters = 1)
    public static final class a extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    @x0.v(parameters = 1)
    public static final class b extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[androidx.lifecycle.z.a.values().length];
            try {
                iArr[androidx.lifecycle.z.a.ON_PAUSE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.z.a.ON_RESUME.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.lifecycle.z.a.ON_DESTROY.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @x0.v(parameters = 1)
    public static final class d extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int b = 0;
        public final boolean a;

        public d(boolean z) {
            this.a = z;
        }

        public final boolean a() {
            return this.a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public NetworkTipsPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(android.view.View view, android.view.MotionEvent motionEvent) {
        return true;
    }

    public static final void i(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget networkTipsPlayerWidget, androidx.lifecycle.K k, androidx.lifecycle.z.a aVar) {
        kotlin.jvm.internal.K.p(k, "source");
        kotlin.jvm.internal.K.p(aVar, "event");
        int i = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.c.a[aVar.ordinal()];
        if (i == 1) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "NetworkTipsPlayerWidget ON_PAUSE ");
            networkTipsPlayerWidget.b = true;
        } else if (i == 2) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "NetworkTipsPlayerWidget ON_RESUME ");
            networkTipsPlayerWidget.b = false;
        } else {
            if (i != 3) {
                return;
            }
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "NetworkTipsPlayerWidget ON_DESTROY unBindLifeCycle");
            networkTipsPlayerWidget.m();
        }
    }

    public static final void j(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget networkTipsPlayerWidget) {
        com.bytedance.playerkit.player.playback.VideoView videoView = networkTipsPlayerWidget.e;
        if (videoView != null) {
            videoView.startPlayback();
        }
    }

    public static final Ky.N0 l(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget networkTipsPlayerWidget, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        com.bytedance.playerkit.player.playback.VideoView videoView;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        Zr.f.a.n(true);
        com.bytedance.playerkit.player.playback.VideoView videoView2 = networkTipsPlayerWidget.e;
        if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.a());
        }
        networkTipsPlayerWidget.setVisibility(8);
        if (postCardVideoBean != null && postCardVideoBean.isTranscodeSuccess() && (videoView = networkTipsPlayerWidget.e) != null) {
            videoView.startPlayback();
        }
        return Ky.N0.a;
    }

    public final void f(com.bytedance.playerkit.player.playback.VideoView videoView) {
        if (videoView.getContext() instanceof androidx.lifecycle.K) {
            androidx.lifecycle.K context = videoView.getContext();
            androidx.lifecycle.K k = context instanceof androidx.lifecycle.K ? context : null;
            androidx.lifecycle.z lifecycle = k != null ? k.getLifecycle() : null;
            if (lifecycle != null) {
                g(lifecycle);
            }
        }
    }

    public final void g(androidx.lifecycle.z zVar) {
        androidx.lifecycle.z zVar2 = this.c;
        if (zVar != zVar2) {
            if (zVar2 != null && zVar2 != null) {
                zVar2.g(this.d);
            }
            this.c = zVar;
            if (zVar != null) {
                zVar.c(this.d);
            }
        }
    }

    @D60.l
    public final Lr.l getBinding() {
        return this.a;
    }

    public final boolean h() {
        return this.b;
    }

    public final void k() {
        java.lang.String str;
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        setVisibility(0);
        com.bytedance.playerkit.player.playback.VideoView videoView = this.e;
        final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (videoView == null || (dataSource = videoView.getDataSource()) == null) ? null : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
        com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBeanD = Zr.a.a.d(postCardVideoBean != null ? postCardVideoBean.getResolutionList() : null);
        if (resolutionBeanD.getSize() == 0) {
            str = "当前为非WIFI播放";
        } else {
            str = "当前为非WIFI播放，预计消耗 " + com.mihoyo.hyperion.utils.CommonNumberUtilsKt.getFormatTrafficLength(resolutionBeanD.getSize()) + " 流量";
        }
        this.a.c.setText(str);
        android.widget.FrameLayout frameLayout = this.a.b;
        kotlin.jvm.internal.K.o(frameLayout, "btnTrafficPlay");
        frameLayout.setVisibility(0);
        android.widget.FrameLayout frameLayout2 = this.a.b;
        kotlin.jvm.internal.K.o(frameLayout2, "btnTrafficPlay");
        Re.P.o0(frameLayout2, new kotlin.jvm.functions.Function0() { // from class: Vr.s
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.l(this.a, postCardVideoBean);
            }
        });
    }

    public final void m() {
        androidx.lifecycle.z zVar = this.c;
        if (zVar != null) {
            if (zVar != null) {
                zVar.g(this.d);
            }
            this.c = null;
        }
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
        f(videoView);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "AutoContinuePlayLayer onBindVideoView");
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost2;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost3;
        com.bytedance.playerkit.player.source.MediaSource dataSource2;
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.Player player2;
        if (event != null && (event instanceof com.bytedance.playerkit.player.event.LayerEvent)) {
            com.bytedance.playerkit.player.event.LayerEventData eventData = ((com.bytedance.playerkit.player.event.LayerEvent) event).getEventData();
            if (eventData instanceof com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.b) {
                k();
                return;
            }
            if (eventData instanceof com.mihoyo.hyperion.video.bean.ResolutionChangeAction) {
                if (getVisibility() == 0) {
                    k();
                    return;
                }
                return;
            }
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = null;
            if (!(eventData instanceof com.mihoyo.hyperion.video.newlayer.r.a)) {
                if ((eventData instanceof com.mihoyo.hyperion.video.newlayer.r.b) && getVisibility() == 0) {
                    com.bytedance.playerkit.player.playback.VideoView videoView = this.e;
                    if (videoView != null && (videoLayerHostLayerHost = videoView.layerHost()) != null) {
                        videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.d(this.b));
                    }
                    setVisibility(8);
                    if (this.b) {
                        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("resumeFromWifi break by page pause");
                        return;
                    }
                    com.bytedance.playerkit.player.playback.VideoView videoView2 = this.e;
                    if (videoView2 != null && (dataSource = videoView2.getDataSource()) != null) {
                        postCardVideoBean = (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
                    }
                    if (postCardVideoBean == null || !postCardVideoBean.isTranscodeSuccess()) {
                        return;
                    }
                    if (!kotlin.jvm.internal.K.g(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: Vr.p
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.j(this.a);
                            }
                        });
                        return;
                    }
                    com.bytedance.playerkit.player.playback.VideoView videoView3 = this.e;
                    if (videoView3 != null) {
                        videoView3.startPlayback();
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.playerkit.player.playback.VideoView videoView4 = this.e;
            if (videoView4 == null || (player2 = videoView4.player()) == null || player2.getState() != 5) {
                com.bytedance.playerkit.player.playback.VideoView videoView5 = this.e;
                if (videoView5 == null || (player = videoView5.player()) == null || player.getState() != 6) {
                    com.bytedance.playerkit.player.playback.VideoView videoView6 = this.e;
                    if (videoView6 != null && (dataSource2 = videoView6.getDataSource()) != null) {
                        postCardVideoBean = (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource2.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
                    }
                    if (postCardVideoBean == null || !postCardVideoBean.isTranscodeSuccess()) {
                        return;
                    }
                    Zr.f fVar = Zr.f.a;
                    if (fVar.f() || fVar.a()) {
                        com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBeanD = Zr.a.a.d(postCardVideoBean.getResolutionList());
                        com.bytedance.playerkit.player.playback.VideoView videoView7 = this.e;
                        if (videoView7 == null || (videoLayerHostLayerHost2 = videoView7.layerHost()) == null) {
                            return;
                        }
                        videoLayerHostLayerHost2.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.b(resolutionBeanD.getSize()));
                        return;
                    }
                    com.bytedance.playerkit.player.playback.VideoView videoView8 = this.e;
                    if (videoView8 != null && (videoLayerHostLayerHost3 = videoView8.layerHost()) != null) {
                        videoLayerHostLayerHost3.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.b());
                    }
                    com.bytedance.playerkit.player.playback.VideoView videoView9 = this.e;
                    if (videoView9 != null) {
                        videoView9.pausePlayback();
                    }
                }
            }
        }
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onUnBindVideoView(this, videoView);
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewAttachFromWindow(this, videoView);
        if (videoView != null) {
            f(videoView);
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "AutoContinuePlayLayer onVideoViewAttachFromWindow");
    }

    public void onVideoViewBindDataSource(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewBindDataSource(this, mediaSource);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.e = videoView;
    }

    public final void setPagePause(boolean z) {
        this.b = z;
    }

    public /* synthetic */ NetworkTipsPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public NetworkTipsPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Lr.l lVarA = Lr.l.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(lVarA, "inflate(...)");
        this.a = lVarA;
        setOnTouchListener(new android.view.View.OnTouchListener() { // from class: Vr.q
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.e(view, motionEvent);
            }
        });
        this.d = new androidx.lifecycle.G() { // from class: Vr.r
            public final void onStateChanged(androidx.lifecycle.K k, androidx.lifecycle.z.a aVar) {
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.NetworkTipsPlayerWidget.i(this.a, k, aVar);
            }
        };
    }
}
