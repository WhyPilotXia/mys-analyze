package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class t extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int b = 8;

    @D60.l
    public final com.bytedance.playerkit.utils.event.Dispatcher.EventListener a = new com.bytedance.playerkit.utils.event.Dispatcher.EventListener() { // from class: com.mihoyo.hyperion.video.newlayer.s
        public final void onEvent(com.bytedance.playerkit.utils.event.Event event) {
            com.mihoyo.hyperion.video.newlayer.t.b(this.a, event);
        }
    };

    public static final void b(com.mihoyo.hyperion.video.newlayer.t tVar, com.bytedance.playerkit.utils.event.Event event) {
        com.bytedance.playerkit.player.playback.PlaybackController playbackControllerController;
        com.bytedance.playerkit.player.Player player;
        kotlin.jvm.internal.K.p(event, "event");
        if (event instanceof com.bytedance.playerkit.player.event.ActionStart) {
            ((com.bytedance.playerkit.player.Player) event.owner(com.bytedance.playerkit.player.Player.class)).setMute(Zr.f.a.i());
        } else {
            if (!(event instanceof com.bytedance.playerkit.player.playback.event.StateBindPlayer) || (playbackControllerController = tVar.controller()) == null || (player = playbackControllerController.player()) == null) {
                return;
            }
            player.setMute(Zr.f.a.i());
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
        return "PlayerMuteLayer";
    }
}
