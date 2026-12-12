package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SeekingProgressBarData extends com.bytedance.playerkit.player.event.LayerEventData {
    public static final int $stable = 0;
    private final boolean isSeeking;

    public SeekingProgressBarData() {
        this(false, 1, null);
    }

    public final boolean isSeeking() {
        return this.isSeeking;
    }

    public /* synthetic */ SeekingProgressBarData(boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public SeekingProgressBarData(boolean z) {
        this.isSeeking = z;
    }
}
