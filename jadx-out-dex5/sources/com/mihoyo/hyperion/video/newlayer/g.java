package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class g extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int d = 8;

    @D60.m
    public final android.media.AudioManager a = (android.media.AudioManager) Re.p.b().getSystemService("audio");

    @D60.l
    public final kotlin.Lazy b = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: com.mihoyo.hyperion.video.newlayer.d
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.video.newlayer.g.h(this.a);
        }
    });

    @D60.l
    public final com.bytedance.playerkit.utils.event.Dispatcher.EventListener c = new com.bytedance.playerkit.utils.event.Dispatcher.EventListener() { // from class: com.mihoyo.hyperion.video.newlayer.e
        public final void onEvent(com.bytedance.playerkit.utils.event.Event event) {
            com.mihoyo.hyperion.video.newlayer.g.e(this.a, event);
        }
    };

    public static final void e(com.mihoyo.hyperion.video.newlayer.g gVar, com.bytedance.playerkit.utils.event.Event event) {
        kotlin.jvm.internal.K.p(event, "event");
        if ((event instanceof com.bytedance.playerkit.player.playback.event.StateBindPlayer) || (event instanceof com.bytedance.playerkit.player.event.StatePreparing)) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "ssssss requestAudioFocus event: " + event);
            android.media.AudioManager audioManager = gVar.a;
            if (audioManager != null) {
                audioManager.requestAudioFocus(gVar.g(), 3, 2);
                return;
            }
            return;
        }
        if ((event instanceof com.bytedance.playerkit.player.playback.event.StateUnbindPlayer) || (event instanceof com.bytedance.playerkit.player.event.StateCompleted) || (event instanceof com.bytedance.playerkit.player.event.StateReleased)) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, " ssssss abandonAudioFocus event: " + event);
            android.media.AudioManager audioManager2 = gVar.a;
            if (audioManager2 != null) {
                audioManager2.abandonAudioFocus(gVar.g());
            }
        }
    }

    public static final android.media.AudioManager.OnAudioFocusChangeListener h(final com.mihoyo.hyperion.video.newlayer.g gVar) {
        return new android.media.AudioManager.OnAudioFocusChangeListener() { // from class: com.mihoyo.hyperion.video.newlayer.f
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                com.mihoyo.hyperion.video.newlayer.g.i(this.a, i);
            }
        };
    }

    public static final void i(com.mihoyo.hyperion.video.newlayer.g gVar, int i) {
        if (i == -3) {
            gVar.m();
        } else if (i == -2) {
            gVar.l();
        } else {
            if (i != -1) {
                return;
            }
            gVar.k();
        }
    }

    private final void n() {
        try {
            if (kotlin.jvm.internal.K.g(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
                if (videoView != null) {
                    videoView.pausePlayback();
                }
            } else {
                new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.hyperion.video.newlayer.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mihoyo.hyperion.video.newlayer.g.o(this.a);
                    }
                });
            }
        } catch (java.lang.Throwable th) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "pausePlayback error: " + th);
        }
    }

    public static final void o(com.mihoyo.hyperion.video.newlayer.g gVar) {
        com.bytedance.playerkit.player.playback.VideoView videoView = gVar.videoView();
        if (videoView != null) {
            videoView.pausePlayback();
        }
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return null;
    }

    @D60.l
    public final com.bytedance.playerkit.utils.event.Dispatcher.EventListener f() {
        return this.c;
    }

    @D60.l
    public final android.media.AudioManager.OnAudioFocusChangeListener g() {
        return (android.media.AudioManager.OnAudioFocusChangeListener) this.b.getValue();
    }

    public final void j() {
    }

    public final void k() {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "ssssss onLossAudio pausePlayback");
        n();
    }

    public final void l() {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "ssssss onLossTransientAudio pausePlayback");
        n();
    }

    public final void m() {
    }

    public void onBindPlaybackController(@D60.l com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        kotlin.jvm.internal.K.p(playbackController, "controller");
        super.onBindPlaybackController(playbackController);
        playbackController.addPlaybackListener(this.c);
    }

    public void onUnbindPlaybackController(@D60.l com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        kotlin.jvm.internal.K.p(playbackController, "controller");
        super.onUnbindPlaybackController(playbackController);
        playbackController.removePlaybackListener(this.c);
    }

    @D60.l
    public java.lang.String tag() {
        return "AudioFocusChangeLayer";
    }
}
