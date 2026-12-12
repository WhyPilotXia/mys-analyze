package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoPrompViewPlayerWidget extends com.mihoyo.hyperion.video.view.VideoPromptView implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int h = 8;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView g;

    @x0.v(parameters = 1)
    public static final class a extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int b = 0;
        public final long a;

        public a(long j) {
            this.a = j;
        }

        public final long a() {
            return this.a;
        }
    }

    @x0.v(parameters = 1)
    public static final class b extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int b = 0;
        public final long a;

        public b(long j) {
            this.a = j;
        }

        public final long a() {
            return this.a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public VideoPrompViewPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public final void j(long j) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.g;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (videoView == null || (dataSource = videoView.getDataSource()) == null) ? null : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
        if (postCardVideoBean == null || postCardVideoBean.getCurrentState() == com.mihoyo.hyperion.model.bean.common.VideoPlayState.FINISH || j <= 1000) {
            return;
        }
        i("已为您定位至" + Zr.j.a.a(j));
    }

    public final void k(long j) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.g;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (videoView == null || (dataSource = videoView.getDataSource()) == null) ? null : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
        if (Re.l0.a.l()) {
            if (postCardVideoBean == null || postCardVideoBean.isTranscodeSuccess()) {
                if ((postCardVideoBean != null ? java.lang.Boolean.valueOf(postCardVideoBean.isTranscodeSuccess()) : null) == null) {
                    return;
                }
                i("当前为非Wi-Fi播放，预计消耗 " + com.mihoyo.hyperion.utils.CommonNumberUtilsKt.getFormatTrafficLength(j) + " 流量");
            }
        }
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event != null && (event instanceof com.bytedance.playerkit.player.event.LayerEvent)) {
            com.bytedance.playerkit.player.event.LayerEvent layerEvent = (com.bytedance.playerkit.player.event.LayerEvent) event;
            com.bytedance.playerkit.player.event.LayerEventData eventData = layerEvent.getEventData();
            if (eventData instanceof com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.b) {
                com.bytedance.playerkit.player.event.LayerEventData eventData2 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData2, "null cannot be cast to non-null type com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.ShowTrafficPromptTipAction");
                k(((com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.b) eventData2).a());
            } else if (eventData instanceof com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.a) {
                com.bytedance.playerkit.player.event.LayerEventData eventData3 = layerEvent.getEventData();
                kotlin.jvm.internal.K.n(eventData3, "null cannot be cast to non-null type com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.ShowLocatePromptTipAction");
                j(((com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.VideoPrompViewPlayerWidget.a) eventData3).a());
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
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewBindDataSource(this, mediaSource);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.g = videoView;
    }

    public /* synthetic */ VideoPrompViewPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public VideoPrompViewPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
    }
}
