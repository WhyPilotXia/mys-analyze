package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class StartBtnPlayerWidget extends android.widget.ImageView implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int b = 8;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView a;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public StartBtnPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final void b(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.StartBtnPlayerWidget startBtnPlayerWidget, android.view.View view) {
        startBtnPlayerWidget.c();
    }

    public final void c() {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.playback.VideoView videoView = this.a;
        com.bytedance.playerkit.player.Player player = videoView != null ? videoView.player() : null;
        com.bytedance.playerkit.player.playback.VideoView videoView2 = this.a;
        if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.StartBtnClickAction());
        }
        if (player == null) {
            com.bytedance.playerkit.player.playback.VideoView videoView3 = this.a;
            if (videoView3 != null) {
                videoView3.startPlayback();
                return;
            }
            return;
        }
        if (!player.isInPlaybackState()) {
            com.bytedance.playerkit.player.playback.VideoView videoView4 = this.a;
            if (videoView4 != null) {
                videoView4.startPlayback();
                return;
            }
            return;
        }
        if (player.isPlaying()) {
            player.pause();
        } else if (player.isCompleted()) {
            player.start();
        } else {
            player.start();
        }
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event == null) {
        }
        switch (event.code()) {
            case 2002:
                setImageResource(Jr.k.h.Cg);
                break;
            case 2003:
                setImageResource(Jr.k.h.Cg);
                break;
            case 2004:
                setImageResource(Jr.k.h.Bg);
                break;
            case 2005:
                setImageResource(Jr.k.h.Cg);
                break;
            case 2006:
                setImageResource(Jr.k.h.Cg);
                break;
            case 2008:
                setImageResource(Jr.k.h.Cg);
                break;
            case 2009:
                setImageResource(Jr.k.h.Cg);
                break;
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

    public /* synthetic */ StartBtnPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public StartBtnPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        setImageResource(Jr.k.h.Cg);
        setOnClickListener(new android.view.View.OnClickListener() { // from class: Vr.E
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.StartBtnPlayerWidget.b(this.a, view);
            }
        });
    }
}
