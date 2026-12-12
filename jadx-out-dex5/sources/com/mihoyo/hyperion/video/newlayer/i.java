package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i extends com.bytedance.playerkit.player.playback.VideoLayer {
    public static final int e = 8;

    @D60.l
    public final com.mihoyo.hyperion.video.newlayer.i.b a;
    public int b;

    @D60.m
    public androidx.lifecycle.z c;

    @D60.l
    public final androidx.lifecycle.J d;

    @x0.v(parameters = 1)
    public static final class a extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    public interface b {
        boolean a();
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[androidx.lifecycle.z.a.values().length];
            try {
                iArr[androidx.lifecycle.z.a.ON_PAUSE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.lifecycle.z.a.ON_RESUME.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.lifecycle.z.a.ON_DESTROY.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public i(@D60.l com.mihoyo.hyperion.video.newlayer.i.b bVar) {
        kotlin.jvm.internal.K.p(bVar, "fetchEnableAutoContinuePlayListener");
        this.a = bVar;
        this.b = -1;
        this.d = new androidx.lifecycle.G() { // from class: com.mihoyo.hyperion.video.newlayer.h
            public final void onStateChanged(androidx.lifecycle.K k, androidx.lifecycle.z.a aVar) {
                com.mihoyo.hyperion.video.newlayer.i.d(this.a, k, aVar);
            }
        };
    }

    public static final void d(com.mihoyo.hyperion.video.newlayer.i iVar, androidx.lifecycle.K k, androidx.lifecycle.z.a aVar) {
        com.bytedance.playerkit.player.Player player;
        kotlin.jvm.internal.K.p(k, "source");
        kotlin.jvm.internal.K.p(aVar, "event");
        int i = com.mihoyo.hyperion.video.newlayer.i.c.a[aVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                try {
                    iVar.e(iVar.b);
                    return;
                } catch (java.lang.Exception unused) {
                    return;
                }
            } else {
                if (i != 3) {
                    return;
                }
                iVar.f();
                return;
            }
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = iVar.videoView();
        int state = (videoView == null || (player = videoView.player()) == null) ? -1 : player.getState();
        iVar.b = state;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(Zr.h.b, "dsafdsaf 退出前 mPlayerLastStatus:" + state);
    }

    public final void b(com.bytedance.playerkit.player.playback.VideoView videoView) {
        if (videoView.getContext() instanceof androidx.lifecycle.K) {
            androidx.lifecycle.K context = videoView.getContext();
            androidx.lifecycle.K k = context instanceof androidx.lifecycle.K ? context : null;
            androidx.lifecycle.z lifecycle = k != null ? k.getLifecycle() : null;
            if (lifecycle != null) {
                c(lifecycle);
            }
        }
    }

    public final void c(androidx.lifecycle.z zVar) {
        androidx.lifecycle.z zVar2 = this.c;
        if (zVar != zVar2) {
            if (zVar2 != null && zVar2 != null) {
                zVar2.g(this.d);
            }
            this.c = zVar;
            if (zVar != null) {
                zVar.c(this.d);
            }
        }
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return null;
    }

    public final void e(int i) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.playback.VideoView videoView;
        com.bytedance.playerkit.player.Player player;
        int i2;
        com.bytedance.playerkit.player.playback.VideoView videoView2;
        com.bytedance.playerkit.player.playback.PlaybackController playbackControllerController;
        if ((i == 1 || i == 3) && this.a.a()) {
            if (kotlin.jvm.internal.K.g(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
                com.bytedance.playerkit.player.playback.VideoView videoView3 = videoView();
                if (videoView3 != null && (videoLayerHostLayerHost = videoView3.layerHost()) != null) {
                    videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.i.a());
                }
                com.bytedance.playerkit.player.playback.VideoView videoView4 = videoView();
                if (videoView4 != null) {
                    videoView4.startPlayback();
                    return;
                }
                return;
            }
            return;
        }
        if (this.b == -1 || (videoView = videoView()) == null || (player = videoView.player()) == null || player.getState() != 8 || (i2 = this.b) == 1 || i2 == 3) {
            return;
        }
        Zr.h.a.a("current video released and resume re create");
        if (!kotlin.jvm.internal.K.g(android.os.Looper.myLooper(), android.os.Looper.getMainLooper()) || (videoView2 = videoView()) == null || (playbackControllerController = videoView2.controller()) == null) {
            return;
        }
        playbackControllerController.preparePlayback();
    }

    public final void f() {
        androidx.lifecycle.z zVar = this.c;
        if (zVar != null) {
            if (zVar != null) {
                zVar.g(this.d);
            }
            this.c = null;
        }
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        super.onBindVideoView(videoView);
        b(videoView);
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        super.onUnBindVideoView(videoView);
        f();
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        super.onVideoViewAttachFromWindow(videoView);
        if (videoView != null) {
            b(videoView);
        }
    }

    @D60.l
    public java.lang.String tag() {
        return "AutoContinuePlayLayer";
    }
}
