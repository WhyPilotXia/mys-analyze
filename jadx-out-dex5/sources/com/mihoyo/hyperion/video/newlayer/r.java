package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class r extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int f = 8;
    public boolean a;
    public boolean d;
    public boolean b = true;
    public boolean c = true;

    @D60.l
    public final Re.h0 e = new Re.h0() { // from class: com.mihoyo.hyperion.video.newlayer.q
        public final void c(boolean z, boolean z2, boolean z3) {
            com.mihoyo.hyperion.video.newlayer.r.b(this.a, z, z2, z3);
        }
    };

    @x0.v(parameters = 1)
    public static final class a extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    @x0.v(parameters = 1)
    public static final class b extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    public static final void b(com.mihoyo.hyperion.video.newlayer.r rVar, boolean z, boolean z2, boolean z3) {
        if (rVar.a && rVar.b == z && rVar.c == z2 && rVar.d == z3) {
            return;
        }
        rVar.a = true;
        rVar.b = z;
        rVar.c = z2;
        rVar.d = z3;
        if (z) {
            if (z2) {
                rVar.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.r.b());
            } else if (z3) {
                rVar.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.r.a());
            }
        }
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return null;
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        super.onBindVideoView(videoView);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "NetworkTipsPlayerWidget onBindVideoView: 绑定网络监听了");
        Re.l0 l0Var = Re.l0.a;
        l0Var.p(this.e);
        l0Var.d();
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        super.onUnBindVideoView(videoView);
        Re.l0.a.w(this.e);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "NetworkTipsPlayerWidget onUnBindVideoView: 解绑网络监听了");
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        super.onVideoViewAttachFromWindow(videoView);
        Re.l0 l0Var = Re.l0.a;
        l0Var.p(this.e);
        l0Var.d();
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "NetworkTipsPlayerWidget onVideoViewAttachFromWindow: 绑定网络监听了");
    }

    public void onVideoViewDetachedFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        super.onVideoViewDetachedFromWindow(videoView);
        Re.l0.a.w(this.e);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "NetworkTipsPlayerWidget onVideoViewDetachedFromWindow: 解绑网络监听了");
    }

    @D60.l
    public java.lang.String tag() {
        return "NetworkChangeLayer";
    }
}
