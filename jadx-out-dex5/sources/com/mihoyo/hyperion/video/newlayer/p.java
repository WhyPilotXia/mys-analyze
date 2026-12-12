package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nHeadSetLayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeadSetLayer.kt\ncom/mihoyo/hyperion/video/newlayer/HeadSetLayer\n+ 2 RxBus.kt\ncom/mihoyo/commlib/rx/bus/RxBus\n*L\n1#1,113:1\n24#2:114\n*S KotlinDebug\n*F\n+ 1 HeadSetLayer.kt\ncom/mihoyo/hyperion/video/newlayer/HeadSetLayer\n*L\n61#1:114\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class p extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int c = 8;
    public final boolean a;

    @D60.m
    public cy.c b;

    public p() {
        this(false, 1, null);
    }

    public static final Ky.N0 f(com.mihoyo.hyperion.video.newlayer.p pVar, Nr.a aVar) {
        com.bytedance.playerkit.player.Player player;
        int iA = aVar.a();
        if (iA == 1000) {
            pVar.d();
        } else if (iA == 2000) {
            pVar.i();
        } else if (iA == 3000) {
            pVar.d();
        } else if (iA == 4000) {
            com.bytedance.playerkit.player.playback.VideoView videoView = pVar.videoView();
            if (videoView == null || (player = videoView.player()) == null || !player.isPlaying()) {
                pVar.i();
            } else {
                pVar.d();
            }
        } else if (iA == 5000 || iA == 6000 || iA == 7000) {
            pVar.d();
        }
        return Ky.N0.a;
    }

    public static final void g(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    @D60.m
    public final cy.c c() {
        return this.b;
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return null;
    }

    public final void d() {
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if (videoView == null || (player = videoView.player()) == null || !player.isInPlaybackState()) {
            return;
        }
        if (this.a) {
            com.bytedance.playerkit.player.playback.VideoView videoView2 = videoView();
            if (videoView2 != null) {
                videoView2.stopPlayback();
                return;
            }
            return;
        }
        com.bytedance.playerkit.player.playback.VideoView videoView3 = videoView();
        if (videoView3 != null) {
            videoView3.pausePlayback();
        }
    }

    public final void e() {
        cy.c cVar = this.b;
        if (cVar != null) {
            cVar.dispose();
        }
        Wx.B bE = Re.P.E(com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(Nr.a.class));
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.mihoyo.hyperion.video.newlayer.n
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.video.newlayer.p.f(this.a, (Nr.a) obj);
            }
        };
        this.b = bE.E5(new fy.g() { // from class: com.mihoyo.hyperion.video.newlayer.o
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.video.newlayer.p.g(function1, obj);
            }
        });
    }

    public final void h(@D60.m cy.c cVar) {
        this.b = cVar;
    }

    public final void i() {
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.playback.VideoView videoView;
        androidx.lifecycle.K kX;
        androidx.lifecycle.z lifecycle;
        androidx.lifecycle.z.b bVarD;
        com.bytedance.playerkit.player.playback.VideoView videoView2;
        com.bytedance.playerkit.player.Player player2;
        com.bytedance.playerkit.player.playback.VideoView videoView3 = videoView();
        if (videoView3 == null || (player = videoView3.player()) == null || !player.isPaused() || (videoView = videoView()) == null || (kX = Re.P.X(videoView)) == null || (lifecycle = kX.getLifecycle()) == null || (bVarD = lifecycle.d()) == null || !bVarD.isAtLeast(androidx.lifecycle.z.b.RESUMED) || (videoView2 = videoView()) == null || (player2 = videoView2.player()) == null) {
            return;
        }
        player2.start();
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        super.onBindVideoView(videoView);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("HeadSetLayer", "VolumeChangeLayer onBindVideoView 绑定音量监听了");
        e();
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        super.onUnBindVideoView(videoView);
        cy.c cVar = this.b;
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
        cy.c cVar = this.b;
        if (cVar != null) {
            cVar.dispose();
        }
    }

    @D60.l
    public java.lang.String tag() {
        return "HeadSetLayer";
    }

    public /* synthetic */ p(boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public p(boolean z) {
        this.a = z;
    }
}
