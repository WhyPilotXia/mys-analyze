package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BottomProgressBarPlayerWidget extends android.widget.ProgressBar implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int b = 8;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView a;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public BottomProgressBarPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public final void a(@D60.l com.bytedance.playerkit.utils.event.Event event) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        kotlin.jvm.internal.K.p(event, "playerState");
        if ((event instanceof com.bytedance.playerkit.player.event.StateCompleted) || (event instanceof com.bytedance.playerkit.player.event.StateError) || (event instanceof com.bytedance.playerkit.player.event.StateIDLE) || (event instanceof com.bytedance.playerkit.player.event.StatePreparing) || (event instanceof com.bytedance.playerkit.player.event.StatePaused) || (event instanceof com.bytedance.playerkit.player.event.StateStarted) || (event instanceof com.bytedance.playerkit.player.event.StateStopped) || (event instanceof com.bytedance.playerkit.player.event.StateReleased) || !(event instanceof com.bytedance.playerkit.player.event.StatePrepared)) {
            return;
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = this.a;
        com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = (videoView == null || (dataSource = videoView.getDataSource()) == null) ? null : (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
        if (postCardVideoBean == null || postCardVideoBean.getDuration() <= 0) {
            return;
        }
        setProgress((int) ((postCardVideoBean.getCurrentProgress() / postCardVideoBean.getDuration()) * 100));
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event == null) {
            return;
        }
        if ((event instanceof com.bytedance.playerkit.player.event.StateIDLE) || (event instanceof com.bytedance.playerkit.player.event.StatePreparing) || (event instanceof com.bytedance.playerkit.player.event.StatePrepared) || (event instanceof com.bytedance.playerkit.player.event.StateStarted) || (event instanceof com.bytedance.playerkit.player.event.StatePaused) || (event instanceof com.bytedance.playerkit.player.event.StateStopped) || (event instanceof com.bytedance.playerkit.player.event.StateCompleted) || (event instanceof com.bytedance.playerkit.player.event.StateError) || (event instanceof com.bytedance.playerkit.player.event.StateReleased)) {
            a(event);
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.InfoProgressUpdate) {
            long j = ((com.bytedance.playerkit.player.event.InfoProgressUpdate) event).duration;
            if (j > 0) {
                float f = (r8.currentPosition / j) * 100;
                if (f >= 0.0f) {
                    setProgress((int) f);
                    return;
                }
                return;
            }
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.LayerEvent) {
            com.bytedance.playerkit.player.event.LayerEventData eventData = ((com.bytedance.playerkit.player.event.LayerEvent) event).getEventData();
            if (eventData instanceof com.mihoyo.hyperion.video.bean.GestureProgressAction) {
                com.mihoyo.hyperion.video.bean.GestureProgressAction gestureProgressAction = (com.mihoyo.hyperion.video.bean.GestureProgressAction) eventData;
                if (gestureProgressAction.getProgressInt() > 0) {
                    float currentTime = (gestureProgressAction.getCurrentTime() / gestureProgressAction.getTotalTime()) * 100;
                    if (currentTime >= 0.0f) {
                        setProgress((int) currentTime);
                    }
                }
                if (gestureProgressAction.getCacheProgressPercent() > 0) {
                    setSecondaryProgress(gestureProgressAction.getCacheProgressPercent());
                }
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
        a(new com.bytedance.playerkit.player.event.StateIDLE());
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
        this.a = videoView;
    }

    public /* synthetic */ BottomProgressBarPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public BottomProgressBarPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        setBackgroundColor(Re.U0.f(this, Jr.k.f.vi));
        setProgressDrawable(Re.p.b().getResources().getDrawable(Jr.k.h.Lk));
        setProgress(0);
        setMax(100);
    }
}
