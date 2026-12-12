package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nTranscodeTipPlayerWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TranscodeTipPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/TranscodeTipPlayerWidget\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,77:1\n256#2,2:78\n256#2,2:80\n256#2,2:82\n256#2,2:84\n*S KotlinDebug\n*F\n+ 1 TranscodeTipPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/TranscodeTipPlayerWidget\n*L\n69#1:78,2\n70#1:80,2\n71#1:82,2\n74#1:84,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class TranscodeTipPlayerWidget extends androidx.constraintlayout.widget.ConstraintLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int c = 8;

    @D60.l
    public final Lr.g a;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView b;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public TranscodeTipPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(android.view.View view, android.view.MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D(@D60.l com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        kotlin.jvm.internal.K.p(postCardVideoBean, com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO);
        if (postCardVideoBean.isTranscodeSuccess()) {
            setVisibility(8);
            return;
        }
        this.a.b.setImageResource(Jr.k.h.Tg);
        this.a.c.setText("视频转码中");
        android.widget.ImageView imageView = this.a.b;
        kotlin.jvm.internal.K.o(imageView, "playIv");
        imageView.setVisibility(0);
        android.widget.TextView textView = this.a.c;
        kotlin.jvm.internal.K.o(textView, "playTv");
        textView.setVisibility(0);
        setVisibility(0);
        com.bytedance.playerkit.player.playback.VideoView videoView = this.b;
        if (videoView == null || (videoLayerHostLayerHost = videoView.layerHost()) == null) {
            return;
        }
        videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.ShowTransCodeTipAction());
    }

    @D60.l
    public final Lr.g getBinding() {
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
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        kotlin.jvm.internal.K.p(mediaSource, "dataSource");
        com.bytedance.playerkit.player.playback.VideoView videoView = this.b;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = null;
        com.bytedance.playerkit.player.source.MediaSource dataSource2 = videoView != null ? videoView.getDataSource() : null;
        com.bytedance.playerkit.player.playback.VideoView videoView2 = this.b;
        if (videoView2 != null && (dataSource = videoView2.getDataSource()) != null) {
            postCardVideoBean = (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
        }
        if (dataSource2 == null || postCardVideoBean == null) {
            return;
        }
        D(postCardVideoBean);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.b = videoView;
    }

    public /* synthetic */ TranscodeTipPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public TranscodeTipPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Lr.g gVarA = Lr.g.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(gVarA, "inflate(...)");
        this.a = gVarA;
        setOnTouchListener(new android.view.View.OnTouchListener() { // from class: Vr.F
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TranscodeTipPlayerWidget.C(view, motionEvent);
            }
        });
    }
}
