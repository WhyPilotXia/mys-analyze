package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class x extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int d = 8;
    public final boolean a;

    @D60.l
    public final com.mihoyo.hyperion.video.newlayer.x.a b;

    @D60.l
    public final com.bytedance.playerkit.utils.event.Dispatcher.EventListener c;

    public interface a {
        long a();
    }

    public /* synthetic */ x(boolean z, com.mihoyo.hyperion.video.newlayer.x.a aVar, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, aVar);
    }

    public static final void b(com.mihoyo.hyperion.video.newlayer.x xVar, com.bytedance.playerkit.utils.event.Event event) {
        kotlin.jvm.internal.K.p(event, "event");
        int iCode = event.code();
        if (iCode == 1002) {
            com.bytedance.playerkit.player.Player player = (com.bytedance.playerkit.player.Player) event.owner(com.bytedance.playerkit.player.Player.class);
            com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            long jA = xVar.b.a();
            com.bytedance.playerkit.player.playback.VideoView videoView = xVar.videoView();
            logUtils.d(Zr.h.b, " PREPARE recordedTimeByApp: " + jA + ", player: " + (videoView != null ? videoView.player() : null));
            player.setStartTime(xVar.b.a());
            return;
        }
        if (iCode == 1003 && !xVar.a) {
            com.bytedance.playerkit.player.Player player2 = (com.bytedance.playerkit.player.Player) event.owner(com.bytedance.playerkit.player.Player.class);
            if (player2.isPrepared()) {
                return;
            }
            long jA2 = xVar.b.a();
            com.mihoyo.commlib.utils.LogUtils logUtils2 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            com.bytedance.playerkit.player.playback.VideoView videoView2 = xVar.videoView();
            logUtils2.d(Zr.h.b, " START recordedTimeByApp: " + jA2 + ", player: " + (videoView2 != null ? videoView2.player() : null));
            if (java.lang.Math.abs(player2.getCurrentPosition() - jA2) >= 1000) {
                player2.seekTo(jA2);
            }
        }
    }

    @D60.l
    public final com.bytedance.playerkit.utils.event.Dispatcher.EventListener c() {
        return this.c;
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return null;
    }

    @D60.l
    public final com.mihoyo.hyperion.video.newlayer.x.a d() {
        return this.b;
    }

    public final boolean e() {
        return this.a;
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
        return "PlayerSynProgressLayer";
    }

    public x(boolean z, @D60.l com.mihoyo.hyperion.video.newlayer.x.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "fetchStartTimeCallback");
        this.a = z;
        this.b = aVar;
        this.c = new com.bytedance.playerkit.utils.event.Dispatcher.EventListener() { // from class: com.mihoyo.hyperion.video.newlayer.w
            public final void onEvent(com.bytedance.playerkit.utils.event.Event event) {
                com.mihoyo.hyperion.video.newlayer.x.b(this.a, event);
            }
        };
    }
}
