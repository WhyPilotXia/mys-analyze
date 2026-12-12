package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nGestureGuidePlayerWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureGuidePlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/GestureGuidePlayerWidget\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,66:1\n256#2,2:67\n256#2,2:69\n*S KotlinDebug\n*F\n+ 1 GestureGuidePlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/GestureGuidePlayerWidget\n*L\n45#1:67,2\n49#1:69,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GestureGuidePlayerWidget extends androidx.constraintlayout.widget.ConstraintLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int c = 8;

    @D60.l
    public final Lr.e a;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView b;

    @x0.v(parameters = 1)
    public static final class a extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    @x0.v(parameters = 1)
    public static final class b extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public GestureGuidePlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ky.N0 C(com.bytedance.playerkit.player.playback.VideoView videoView, com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.GestureGuidePlayerWidget gestureGuidePlayerWidget) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = videoView.layerHost();
        if (videoLayerHostLayerHost != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.GestureGuidePlayerWidget.a());
        }
        Zr.i.a.g();
        gestureGuidePlayerWidget.setVisibility(8);
        return Ky.N0.a;
    }

    @D60.l
    public final Lr.e getBinding() {
        return this.a;
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public void onVideoViewPlaySceneChanged(int i, int i2) {
        final com.bytedance.playerkit.player.playback.VideoView videoView;
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
        if (i2 != 6 || (videoView = this.b) == null || (player = videoView.player()) == null || !Zr.f.a.c() || player.getState() == 5 || player.getState() == 6) {
            return;
        }
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost = videoView.layerHost();
        if (videoLayerHostLayerHost != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.GestureGuidePlayerWidget.b());
        }
        setVisibility(0);
        Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: Vr.m
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.GestureGuidePlayerWidget.C(videoView, this);
            }
        });
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.b = videoView;
    }

    public /* synthetic */ GestureGuidePlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public GestureGuidePlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Lr.e eVarA = Lr.e.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(eVarA, "inflate(...)");
        this.a = eVarA;
    }
}
