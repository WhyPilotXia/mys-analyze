package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GestureProgressAction extends com.bytedance.playerkit.player.event.LayerEventData {
    public static final int $stable = 0;
    private final int cacheProgressPercent;
    private final long currentTime;
    private final long progressInt;
    private final long totalTime;

    public GestureProgressAction(long j, int i, long j2, long j3) {
        this.progressInt = j;
        this.cacheProgressPercent = i;
        this.currentTime = j2;
        this.totalTime = j3;
    }

    public final int getCacheProgressPercent() {
        return this.cacheProgressPercent;
    }

    public final long getCurrentTime() {
        return this.currentTime;
    }

    public final long getProgressInt() {
        return this.progressInt;
    }

    public final long getTotalTime() {
        return this.totalTime;
    }
}
