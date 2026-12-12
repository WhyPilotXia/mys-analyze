package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SeekEndAction extends com.bytedance.playerkit.player.event.LayerEventData {
    public static final int $stable = 0;
    private final long seekTime;

    public SeekEndAction(long j) {
        this.seekTime = j;
    }

    public final long getSeekTime() {
        return this.seekTime;
    }
}
