package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FullScreenPlayerWidget extends android.widget.ImageView implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int b = 8;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView a;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public FullScreenPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Ky.N0 b(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.FullScreenPlayerWidget fullScreenPlayerWidget) {
        com.bytedance.playerkit.player.playback.VideoView videoView = fullScreenPlayerWidget.a;
        if (videoView != null) {
            if (videoView.getPlayScene() == 4) {
                com.bytedance.playerkit.player.source.MediaSource dataSource = videoView.getDataSource();
                com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = dataSource != null ? (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class) : null;
                if (postCardVideoBean == null || postCardVideoBean.isVertical()) {
                    com.mihoyo.hyperion.video.newlayer.k.c.c(videoView, com.mihoyo.hyperion.video.newlayer.k.h, false);
                } else {
                    com.mihoyo.hyperion.video.newlayer.k.c.c(videoView, com.mihoyo.hyperion.video.newlayer.k.h, true);
                }
            } else {
                com.mihoyo.hyperion.video.newlayer.k.c.c(videoView, com.mihoyo.hyperion.video.newlayer.k.h, true);
            }
        }
        return Ky.N0.a;
    }

    public final void c() {
        com.bytedance.playerkit.player.playback.VideoView videoView = this.a;
        java.lang.Integer numValueOf = videoView != null ? java.lang.Integer.valueOf(videoView.getPlayScene()) : null;
        if (numValueOf != null && numValueOf.intValue() == 4) {
            e();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            e();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            d();
        } else if (numValueOf != null && numValueOf.intValue() == 7) {
            d();
        }
    }

    public final void d() {
        setImageResource(Jr.k.h.vh);
    }

    public final void e() {
        setImageResource(Jr.k.h.Eg);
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
        kotlin.jvm.internal.K.p(mediaSource, "dataSource");
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewBindDataSource(this, mediaSource);
        c();
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
        c();
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.a = videoView;
    }

    public /* synthetic */ FullScreenPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public FullScreenPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: Vr.l
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.FullScreenPlayerWidget.b(this.a);
            }
        });
    }
}
