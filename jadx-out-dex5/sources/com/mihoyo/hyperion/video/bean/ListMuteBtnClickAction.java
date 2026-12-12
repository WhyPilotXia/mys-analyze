package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ListMuteBtnClickAction extends com.bytedance.playerkit.player.event.LayerEventData {
    public static final int $stable = 0;
    private final boolean isVolumeOn;

    public ListMuteBtnClickAction(boolean z) {
        this.isVolumeOn = z;
    }

    public final boolean isVolumeOn() {
        return this.isVolumeOn;
    }
}
