package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PlayControlViewClickAction extends com.bytedance.playerkit.player.event.LayerEventData {
    public static final int $stable = 0;
    private final int playerState;

    public PlayControlViewClickAction(int i) {
        this.playerState = i;
    }

    public final int getPlayerState() {
        return this.playerState;
    }
}
