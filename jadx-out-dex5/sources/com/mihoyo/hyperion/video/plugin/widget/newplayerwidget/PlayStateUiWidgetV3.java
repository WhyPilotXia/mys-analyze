package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPlayStateUiWidgetV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayStateUiWidgetV3.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/PlayStateUiWidgetV3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,176:1\n256#2,2:177\n256#2,2:179\n256#2,2:181\n256#2,2:183\n256#2,2:185\n256#2,2:187\n256#2,2:189\n256#2,2:191\n256#2,2:193\n256#2,2:195\n256#2,2:197\n256#2,2:199\n*S KotlinDebug\n*F\n+ 1 PlayStateUiWidgetV3.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/PlayStateUiWidgetV3\n*L\n128#1:177,2\n129#1:179,2\n131#1:181,2\n138#1:183,2\n139#1:185,2\n140#1:187,2\n147#1:189,2\n148#1:191,2\n149#1:193,2\n162#1:195,2\n163#1:197,2\n164#1:199,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PlayStateUiWidgetV3 extends androidx.constraintlayout.widget.ConstraintLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int c = 8;

    @D60.l
    public final Lr.h a;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView b;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public PlayStateUiWidgetV3(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Ky.N0 D(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidgetV3 playStateUiWidgetV3) {
        playStateUiWidgetV3.F();
        return Ky.N0.a;
    }

    public static final Ky.N0 E(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidgetV3 playStateUiWidgetV3) {
        playStateUiWidgetV3.F();
        return Ky.N0.a;
    }

    public final void F() {
        com.bytedance.playerkit.player.playback.VideoView videoView;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.playback.VideoView videoView2 = this.b;
        int state = (videoView2 == null || (player = videoView2.player()) == null) ? 0 : player.getState();
        com.bytedance.playerkit.player.playback.VideoView videoView3 = this.b;
        if (videoView3 != null && (videoLayerHostLayerHost = videoView3.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.PlayControlViewClickAction(state));
        }
        com.bytedance.playerkit.player.playback.VideoView videoView4 = this.b;
        java.lang.Integer numValueOf = videoView4 != null ? java.lang.Integer.valueOf(videoView4.getPlayScene()) : null;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return;
        }
        if (state != 5) {
            if (state == 6 && (videoView = this.b) != null) {
                videoView.startPlayback();
                return;
            }
            return;
        }
        com.bytedance.playerkit.player.playback.VideoView videoView5 = this.b;
        if (videoView5 != null) {
            videoView5.startPlayback();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G(int i) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.b;
        com.bytedance.playerkit.player.source.MediaSource dataSource2 = videoView != null ? videoView.getDataSource() : null;
        com.bytedance.playerkit.player.playback.VideoView videoView2 = this.b;
        if (videoView2 != null && (dataSource = videoView2.getDataSource()) != null) {
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "sadfdasffadsf PlayStateUiWidget updateView playerState:" + Zr.h.a.c(i));
        if (dataSource2 == null) {
            return;
        }
        if (i != 2001) {
            switch (i) {
                case 2008:
                    this.a.b.setImageResource(Jr.k.h.Sg);
                    this.a.d.setText("重新播放");
                    android.widget.ImageView imageView = this.a.b;
                    kotlin.jvm.internal.K.o(imageView, "playIv");
                    imageView.setVisibility(0);
                    android.widget.TextView textView = this.a.d;
                    kotlin.jvm.internal.K.o(textView, "playTv");
                    textView.setVisibility(0);
                    android.widget.ImageView imageView2 = this.a.c;
                    kotlin.jvm.internal.K.o(imageView2, "playIvV3");
                    imageView2.setVisibility(8);
                    setBackgroundResource(Jr.k.f.g3);
                    break;
                case 2009:
                    this.a.b.setImageResource(Jr.k.h.Pg);
                    this.a.d.setText("加载失败，点击重新加载");
                    android.widget.ImageView imageView3 = this.a.b;
                    kotlin.jvm.internal.K.o(imageView3, "playIv");
                    imageView3.setVisibility(0);
                    android.widget.TextView textView2 = this.a.d;
                    kotlin.jvm.internal.K.o(textView2, "playTv");
                    textView2.setVisibility(0);
                    android.widget.ImageView imageView4 = this.a.c;
                    kotlin.jvm.internal.K.o(imageView4, "playIvV3");
                    imageView4.setVisibility(8);
                    setBackgroundResource(Jr.k.f.g3);
                    break;
            }
            return;
        }
        this.a.c.setImageResource(Jr.k.h.Ej);
        this.a.d.setText("");
        android.widget.ImageView imageView5 = this.a.b;
        kotlin.jvm.internal.K.o(imageView5, "playIv");
        imageView5.setVisibility(8);
        android.widget.ImageView imageView6 = this.a.c;
        kotlin.jvm.internal.K.o(imageView6, "playIvV3");
        imageView6.setVisibility(0);
        android.widget.TextView textView3 = this.a.d;
        kotlin.jvm.internal.K.o(textView3, "playTv");
        textView3.setVisibility(0);
        setBackgroundResource(Jr.k.f.Hm);
    }

    @D60.l
    public final Lr.h getBinding() {
        return this.a;
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event == null) {
        }
        int iCode = event.code();
        if (iCode == 3004) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "PlayStateUiWidget onReceiveEvent VIDEO_RENDERING_START");
            return;
        }
        if (iCode == 3007) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "PlayStateUiWidget onReceiveEvent BUFFERING_START");
        } else {
            if (iCode == 3008) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "PlayStateUiWidget onReceiveEvent BUFFERING_END");
                return;
            }
            switch (iCode) {
                case 2001:
                case 2002:
                case 2003:
                case 2004:
                case 2005:
                case 2006:
                case 2007:
                case 2008:
                case 2009:
                    G(event.code());
                    break;
            }
        }
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onUnBindVideoView(this, videoView);
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewAttachFromWindow(this, videoView);
    }

    public void onVideoViewBindDataSource(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        kotlin.jvm.internal.K.p(mediaSource, "dataSource");
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewBindDataSource(this, mediaSource);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "PlayStateUiWidget onVideoViewBindDataSource");
        G(2001);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.b = videoView;
        this.a.c.setImageResource(Jr.k.h.Ej);
        this.a.d.setText("");
        android.widget.ImageView imageView = this.a.b;
        kotlin.jvm.internal.K.o(imageView, "playIv");
        imageView.setVisibility(8);
        android.widget.TextView textView = this.a.d;
        kotlin.jvm.internal.K.o(textView, "playTv");
        textView.setVisibility(0);
        android.widget.ImageView imageView2 = this.a.c;
        kotlin.jvm.internal.K.o(imageView2, "playIvV3");
        imageView2.setVisibility(0);
        setBackgroundResource(Jr.k.f.Hm);
    }

    public /* synthetic */ PlayStateUiWidgetV3(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public PlayStateUiWidgetV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Lr.h hVarA = Lr.h.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(hVarA, "inflate(...)");
        this.a = hVarA;
        android.widget.ImageView imageView = hVarA.b;
        kotlin.jvm.internal.K.o(imageView, "playIv");
        Re.P.o0(imageView, new kotlin.jvm.functions.Function0() { // from class: Vr.v
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidgetV3.D(this.a);
            }
        });
        android.widget.TextView textView = hVarA.d;
        kotlin.jvm.internal.K.o(textView, "playTv");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: Vr.w
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.PlayStateUiWidgetV3.E(this.a);
            }
        });
    }
}
