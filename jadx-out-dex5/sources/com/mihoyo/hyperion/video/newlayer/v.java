package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class v extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int b = 8;

    @D60.l
    public final com.bytedance.playerkit.utils.event.Dispatcher.EventListener a = new com.bytedance.playerkit.utils.event.Dispatcher.EventListener() { // from class: com.mihoyo.hyperion.video.newlayer.u
        public final void onEvent(com.bytedance.playerkit.utils.event.Event event) {
            com.mihoyo.hyperion.video.newlayer.v.b(this.a, event);
        }
    };

    public static final void b(com.mihoyo.hyperion.video.newlayer.v vVar, com.bytedance.playerkit.utils.event.Event event) {
        kotlin.jvm.internal.K.p(event, "event");
        if (event instanceof com.bytedance.playerkit.player.event.ActionStart) {
            ((com.bytedance.playerkit.player.Player) event.owner(com.bytedance.playerkit.player.Player.class)).setSpeed(Zr.f.a.h());
            return;
        }
        if (event instanceof com.bytedance.playerkit.player.playback.event.StateBindPlayer) {
            com.bytedance.playerkit.player.playback.PlaybackController playbackControllerController = vVar.controller();
            com.bytedance.playerkit.player.Player player = playbackControllerController != null ? playbackControllerController.player() : null;
            if (player != null) {
                player.setSpeed(Zr.f.a.h());
            }
        }
    }

    @D60.l
    public final com.bytedance.playerkit.utils.event.Dispatcher.EventListener c() {
        return this.a;
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return null;
    }

    public void onBindPlaybackController(@D60.l com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        kotlin.jvm.internal.K.p(playbackController, "controller");
        super.onBindPlaybackController(playbackController);
        playbackController.addPlaybackListener(this.a);
    }

    public void onUnbindPlaybackController(@D60.l com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        kotlin.jvm.internal.K.p(playbackController, "controller");
        super.onUnbindPlaybackController(playbackController);
        playbackController.removePlaybackListener(this.a);
    }

    @D60.l
    public java.lang.String tag() {
        return "PlayerSpeedConfigLayer";
    }
}
