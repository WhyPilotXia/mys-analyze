package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BackClickAction extends com.bytedance.playerkit.player.event.LayerEventData {
    public static final int $stable = 0;
    private final int lastPlayScene;

    public BackClickAction(int i) {
        this.lastPlayScene = i;
    }

    public final int getLastPlayScene() {
        return this.lastPlayScene;
    }
}
