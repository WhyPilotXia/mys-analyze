package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FollowStatusChanged extends com.bytedance.playerkit.player.event.LayerEventData {
    public static final int $stable = 0;
    private final boolean isFollowing;

    public FollowStatusChanged(boolean z) {
        this.isFollowing = z;
    }

    public final boolean isFollowing() {
        return this.isFollowing;
    }
}
