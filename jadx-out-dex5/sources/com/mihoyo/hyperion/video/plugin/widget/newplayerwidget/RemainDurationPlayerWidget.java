package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RemainDurationPlayerWidget extends android.widget.TextView implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int c = 8;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView a;
    public boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public RemainDurationPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public final boolean a() {
        return this.b;
    }

    public final void b(int i) {
        java.lang.String strA;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.a;
        if (videoView == null) {
            return;
        }
        com.bytedance.playerkit.player.Player player = videoView != null ? videoView.player() : null;
        if (i == 2004) {
            strA = Zr.j.a.a(videoView.getDuration() - (player != null ? player.getCurrentPosition() : 0L));
        } else {
            strA = Zr.j.a.a(videoView.getDuration());
        }
        setText(strA);
        if (this.b) {
            setBackgroundResource(Jr.k.f.Hm);
        }
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event == null) {
            return;
        }
        if ((event instanceof com.bytedance.playerkit.player.event.StateIDLE) || (event instanceof com.bytedance.playerkit.player.event.StatePreparing) || (event instanceof com.bytedance.playerkit.player.event.StatePrepared) || (event instanceof com.bytedance.playerkit.player.event.StateStarted) || (event instanceof com.bytedance.playerkit.player.event.StatePaused) || (event instanceof com.bytedance.playerkit.player.event.StateStopped) || (event instanceof com.bytedance.playerkit.player.event.StateCompleted) || (event instanceof com.bytedance.playerkit.player.event.StateError) || (event instanceof com.bytedance.playerkit.player.event.StateReleased)) {
            b(event.code());
        } else if (event instanceof com.bytedance.playerkit.player.event.InfoProgressUpdate) {
            com.bytedance.playerkit.player.event.InfoProgressUpdate infoProgressUpdate = (com.bytedance.playerkit.player.event.InfoProgressUpdate) event;
            setText(Zr.j.a.a(infoProgressUpdate.duration - infoProgressUpdate.currentPosition));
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
        b(2001);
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

    public final void setNewVideoStyleV2(boolean z) {
        this.b = z;
    }

    public /* synthetic */ RemainDurationPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public RemainDurationPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        setTextColor(Re.p.b().getResources().getColor(Jr.k.f.sk));
        setTextSize(12.0f);
    }
}
