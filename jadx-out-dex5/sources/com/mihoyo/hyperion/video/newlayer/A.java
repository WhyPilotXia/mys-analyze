package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVolumeChangeLayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VolumeChangeLayer.kt\ncom/mihoyo/hyperion/video/newlayer/VolumeChangeLayer\n+ 2 RxBus.kt\ncom/mihoyo/commlib/rx/bus/RxBus\n*L\n1#1,70:1\n24#2:71\n*S KotlinDebug\n*F\n+ 1 VolumeChangeLayer.kt\ncom/mihoyo/hyperion/video/newlayer/VolumeChangeLayer\n*L\n59#1:71\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class A extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int b = 8;

    @D60.m
    public cy.c a;

    @x0.v(parameters = 1)
    public static final class a extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int b = 0;
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public final int a() {
            return this.a;
        }
    }

    public static final Ky.N0 f(com.mihoyo.hyperion.video.newlayer.A a2, Wr.a aVar) {
        a2.d(aVar.a());
        return Ky.N0.a;
    }

    public static final void g(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    @D60.m
    public final cy.c c() {
        return this.a;
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return null;
    }

    public final void d(int i) {
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if (videoView == null || (player = videoView.player()) == null) {
            return;
        }
        player.setMute(i == 0);
    }

    public final void e() {
        cy.c cVar = this.a;
        if (cVar != null) {
            cVar.dispose();
        }
        Wx.B bE = Re.P.E(com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(Wr.a.class));
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.mihoyo.hyperion.video.newlayer.y
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.newlayer.A.f(this.a, (Wr.a) obj);
            }
        };
        this.a = bE.E5(new fy.g() { // from class: com.mihoyo.hyperion.video.newlayer.z
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.video.newlayer.A.g(function1, obj);
            }
        });
    }

    public final void h(@D60.m cy.c cVar) {
        this.a = cVar;
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        super.onBindVideoView(videoView);
        e();
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        super.onUnBindVideoView(videoView);
        cy.c cVar = this.a;
        if (cVar != null) {
            cVar.dispose();
        }
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        super.onVideoViewAttachFromWindow(videoView);
        e();
    }

    public void onVideoViewDetachedFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        super.onVideoViewDetachedFromWindow(videoView);
        cy.c cVar = this.a;
        if (cVar != null) {
            cVar.dispose();
        }
    }

    @D60.l
    public java.lang.String tag() {
        return "VolumeChangeLayer";
    }
}
