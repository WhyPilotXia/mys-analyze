package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nTimeProgressBarPlayerWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeProgressBarPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/TimeProgressBarPlayerWidget\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,257:1\n256#2,2:258\n256#2,2:260\n256#2,2:262\n256#2,2:264\n*S KotlinDebug\n*F\n+ 1 TimeProgressBarPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/TimeProgressBarPlayerWidget\n*L\n123#1:258,2\n124#1:260,2\n131#1:262,2\n132#1:264,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class TimeProgressBarPlayerWidget extends android.widget.LinearLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int h = 8;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoView a;

    @D60.m
    public com.bytedance.playerkit.player.playback.VideoLayer b;

    @D60.m
    public android.widget.SeekBar c;

    @D60.m
    public android.widget.TextView d;

    @D60.m
    public android.widget.TextView e;
    public boolean f;
    public int g;

    public static final class a implements android.widget.SeekBar.OnSeekBarChangeListener {
        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(android.widget.SeekBar seekBar, int i, boolean z) {
            kotlin.jvm.internal.K.p(seekBar, "seekBar");
            com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.f(z, i);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(android.widget.SeekBar seekBar) {
            com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
            kotlin.jvm.internal.K.p(seekBar, "seekBar");
            com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.g = seekBar.getProgress();
            com.bytedance.playerkit.player.playback.VideoLayer videoLayer = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.b;
            if (videoLayer != null) {
                videoLayer.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.SeekingProgressBarData(true));
            }
            com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.setMSeeking(true);
            com.bytedance.playerkit.player.playback.VideoView videoView = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.a;
            if (videoView == null || (videoLayerHostLayerHost = videoView.layerHost()) == null) {
                return;
            }
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.SeekStartAction());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(android.widget.SeekBar seekBar) {
            com.bytedance.playerkit.player.playback.VideoView videoView;
            com.bytedance.playerkit.player.playback.PlaybackController playbackControllerController;
            com.bytedance.playerkit.player.Player player;
            com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
            com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost2;
            kotlin.jvm.internal.K.p(seekBar, "seekBar");
            com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.setMSeeking(false);
            com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.g = 0;
            if (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.a == null || (videoView = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.a) == null || (playbackControllerController = videoView.controller()) == null || (player = playbackControllerController.player()) == null) {
                return;
            }
            float progress = (seekBar.getProgress() / seekBar.getMax()) * r0.getDuration();
            com.bytedance.playerkit.player.playback.VideoLayer videoLayer = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.b;
            if (videoLayer != null) {
                videoLayer.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.SeekingProgressBarData(false));
            }
            com.bytedance.playerkit.player.playback.VideoView videoView2 = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.a;
            if (videoView2 != null && (videoLayerHostLayerHost2 = videoView2.layerHost()) != null) {
                videoLayerHostLayerHost2.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.m.a());
            }
            long jV = uz.u.v(0L, (long) progress);
            com.bytedance.playerkit.player.playback.VideoView videoView3 = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.a;
            if (videoView3 != null && (videoLayerHostLayerHost = videoView3.layerHost()) != null) {
                videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.SeekEndAction(jV));
            }
            if (!player.isInPlaybackState()) {
                com.bytedance.playerkit.player.playback.VideoView videoView4 = com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.this.a;
                if (videoView4 != null) {
                    videoView4.startPlayback();
                    return;
                }
                return;
            }
            if (!player.isCompleted()) {
                player.seekTo(jV);
            } else {
                player.start();
                player.seekTo(jV);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public TimeProgressBarPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public final void d() {
        android.widget.TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(8);
        }
        android.widget.TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public final void e(long j, int i, long j2, long j3, boolean z) {
        android.widget.TextView textView;
        android.widget.SeekBar seekBar;
        com.bytedance.playerkit.player.Player player;
        android.widget.SeekBar seekBar2 = this.c;
        if (seekBar2 == null) {
            return;
        }
        if (!this.f || z) {
            if ((j >= 0 || z) && seekBar2 != null) {
                seekBar2.setProgress((int) j);
            }
            com.bytedance.playerkit.player.playback.VideoView videoView = this.a;
            int bufferedPercentage = (videoView == null || (player = videoView.player()) == null) ? 0 : player.getBufferedPercentage();
            if (bufferedPercentage > 0) {
                i = bufferedPercentage;
            }
            if (i > 94) {
                i = 100;
            }
            if (i >= 0 && (seekBar = this.c) != null) {
                seekBar.setSecondaryProgress(i);
            }
            if (j2 >= 0 && (textView = this.d) != null) {
                textView.setText(Zr.j.a.a(j2));
            }
            com.bytedance.playerkit.player.playback.VideoView videoView2 = this.a;
            long duration = videoView2 != null ? videoView2.getDuration() : 0L;
            if (duration > 0) {
                j3 = duration;
            }
            android.widget.TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setText(Zr.j.a.a(j3));
            }
        }
    }

    public final void f(boolean z, int i) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        android.widget.TextView textView;
        if (z) {
            com.bytedance.playerkit.player.playback.VideoView videoView = this.a;
            long duration = videoView != null ? videoView.getDuration() : 0L;
            if (duration > 0 && (textView = this.d) != null) {
                textView.setText(Zr.j.a.a((i * duration) / 100));
            }
            com.bytedance.playerkit.player.playback.VideoView videoView2 = this.a;
            if (videoView2 == null || videoView2.getPlayScene() != 8) {
                int i2 = i - this.g;
                com.bytedance.playerkit.player.playback.VideoView videoView3 = this.a;
                if (videoView3 == null || (videoLayerHostLayerHost = videoView3.layerHost()) == null) {
                    return;
                }
                float f = i2;
                Zr.j jVar = Zr.j.a;
                long j = (i * duration) / 100;
                videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.m.f(f, jVar.a(j), j, jVar.a(duration), duration));
            }
        }
    }

    public final void g() {
        android.widget.TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(0);
        }
        android.widget.TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
    }

    public final boolean getMSeeking() {
        return this.f;
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        com.bytedance.playerkit.player.source.MediaSource dataSource;
        android.widget.SeekBar seekBar;
        if (event instanceof com.bytedance.playerkit.player.event.InfoProgressUpdate) {
            com.bytedance.playerkit.player.event.InfoProgressUpdate infoProgressUpdate = (com.bytedance.playerkit.player.event.InfoProgressUpdate) event;
            long j = infoProgressUpdate.duration;
            long j2 = infoProgressUpdate.currentPosition;
            if (j > 0) {
                e((long) ((j2 / j) * 100), -1, j2, j, false);
                return;
            }
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.InfoBufferingUpdate) {
            int i = ((com.bytedance.playerkit.player.event.InfoBufferingUpdate) event).percent;
            if (i < 0 || (seekBar = this.c) == null) {
                return;
            }
            seekBar.setSecondaryProgress(i);
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.event.StatePrepared) {
            com.bytedance.playerkit.player.playback.VideoView videoView = this.a;
            com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean = null;
            com.bytedance.playerkit.player.Player player = videoView != null ? videoView.player() : null;
            com.bytedance.playerkit.player.playback.VideoView videoView2 = this.a;
            if (videoView2 != null && (dataSource = videoView2.getDataSource()) != null) {
                postCardVideoBean = (com.mihoyo.hyperion.model.bean.common.PostCardVideoBean) dataSource.getExtra(com.mihoyo.hyperion.video.bean.ResolutionBeanKt.DATA_SOURCE_KEY_VIDEO_INFO, com.mihoyo.hyperion.model.bean.common.PostCardVideoBean.class);
            }
            if (postCardVideoBean == null || postCardVideoBean.getDuration() <= 0) {
                return;
            }
            int currentProgress = postCardVideoBean.getCurrentProgress();
            int duration = postCardVideoBean.getDuration();
            e((long) ((currentProgress / duration) * 100), player != null ? player.getBufferedPercentage() : 0, currentProgress, duration, false);
            return;
        }
        if (!(event instanceof com.bytedance.playerkit.player.event.LayerEvent)) {
            boolean z = event instanceof com.bytedance.playerkit.player.event.StateCompleted;
            return;
        }
        com.bytedance.playerkit.player.event.LayerEventData eventData = ((com.bytedance.playerkit.player.event.LayerEvent) event).getEventData();
        if (eventData instanceof com.mihoyo.hyperion.video.bean.GestureProgressAction) {
            this.f = true;
            com.mihoyo.hyperion.video.bean.GestureProgressAction gestureProgressAction = (com.mihoyo.hyperion.video.bean.GestureProgressAction) eventData;
            e(gestureProgressAction.getProgressInt(), gestureProgressAction.getCacheProgressPercent(), gestureProgressAction.getCurrentTime(), gestureProgressAction.getTotalTime(), true);
        } else {
            if (!(eventData instanceof com.mihoyo.hyperion.video.newlayer.m.h) || ((com.mihoyo.hyperion.video.newlayer.m.h) eventData).a()) {
                return;
            }
            this.f = false;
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
        this.a = videoView;
        this.b = videoLayer;
    }

    public final void setMSeeking(boolean z) {
        this.f = z;
    }

    public /* synthetic */ TimeProgressBarPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public TimeProgressBarPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        android.view.LayoutInflater.from(context).inflate(Jr.k.m.a2, (android.view.ViewGroup) this, true);
        this.c = (android.widget.SeekBar) findViewById(Jr.k.j.Pb);
        this.d = (android.widget.TextView) findViewById(Jr.k.j.X3);
        this.e = (android.widget.TextView) findViewById(Jr.k.j.Re);
        android.widget.SeekBar seekBar = this.c;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.TimeProgressBarPlayerWidget.a());
        }
    }
}
