package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ResolutionChangeAction extends com.bytedance.playerkit.player.event.LayerEventData {
    public static final int $stable = 8;

    @D60.l
    private final com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean;

    public ResolutionChangeAction(@D60.l com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
        kotlin.jvm.internal.K.p(resolutionBean, "resolutionBean");
        this.resolutionBean = resolutionBean;
    }

    @D60.l
    public final com.mihoyo.hyperion.video.bean.ResolutionBean getResolutionBean() {
        return this.resolutionBean;
    }
}
