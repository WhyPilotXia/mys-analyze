package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k extends com.bytedance.playerkit.player.playback.VideoLayer implements com.bytedance.playerkit.player.playback.VideoLayerHost.BackPressedHandler {

    @D60.l
    public static final com.mihoyo.hyperion.video.newlayer.k.b c = new com.mihoyo.hyperion.video.newlayer.k.b(null);
    public static final int d = 8;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;

    @D60.l
    public static final java.lang.String h = "call_by_user_click";

    @D60.l
    public static final java.lang.String i = "call_by_user_back_press";

    @D60.m
    public Zr.c.a a;

    @D60.m
    public Zr.c.a b;

    @x0.v(parameters = 1)
    public static final class a extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.mihoyo.hyperion.video.newlayer.k a(com.bytedance.playerkit.player.playback.VideoView videoView) {
            com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
            if (videoView == null || (videoLayerHostLayerHost = videoView.layerHost()) == null) {
                return null;
            }
            return (com.mihoyo.hyperion.video.newlayer.k) videoLayerHostLayerHost.findLayer(com.mihoyo.hyperion.video.newlayer.k.class);
        }

        public final void b(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView, int i) {
            com.mihoyo.hyperion.video.newlayer.k kVarA;
            kotlin.jvm.internal.K.p(videoView, "videoView");
            if ((i != 6 && i != 7) || (kVarA = a(videoView)) == null || kVarA.g()) {
                return;
            }
            kVarA.c("restore_instance_state", i == 6);
        }

        public final void c(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView, @D60.l java.lang.String str, boolean z) {
            kotlin.jvm.internal.K.p(videoView, "videoView");
            kotlin.jvm.internal.K.p(str, "callAction");
            com.mihoyo.hyperion.video.newlayer.k kVarA = a(videoView);
            if (kVarA != null) {
                kVarA.c(str, z);
            }
        }

        public b() {
        }
    }

    @x0.v(parameters = 1)
    public static final class c extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int e = 0;
        public final boolean a;
        public final int b;
        public final int c;

        @D60.l
        public final java.lang.String d;

        public c(boolean z, int i, int i2, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "callAction");
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = str;
        }

        @D60.l
        public final java.lang.String a() {
            return this.d;
        }

        public final int b() {
            return this.c;
        }

        public final int c() {
            return this.b;
        }

        public final boolean d() {
            return this.a;
        }
    }

    public static final void i(android.app.Activity activity, int i2) {
        try {
            activity.setRequestedOrientation(i2);
        } catch (java.lang.Exception unused) {
        }
    }

    public final void c(java.lang.String str, boolean z) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("showPortraitNormalScreen ivExpandVideo click");
        if (g()) {
            e(true, str);
            return;
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if (videoView != null && (videoLayerHostLayerHost = videoView.layerHost()) != null) {
            int i2 = z ? 2 : 1;
            com.bytedance.playerkit.player.playback.VideoView videoView2 = videoView();
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.k.c(true, i2, videoView2 != null ? videoView2.getPlayScene() : 4, str));
        }
        d(z);
    }

    @D60.m
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return null;
    }

    public final void d(boolean z) {
        com.bytedance.playerkit.player.playback.VideoView videoView;
        com.bytedance.playerkit.player.playback.VideoView videoView2 = videoView();
        android.content.Context context = videoView2 != null ? videoView2.getContext() : null;
        androidx.appcompat.app.AppCompatActivity appCompatActivity = context instanceof androidx.appcompat.app.AppCompatActivity ? (androidx.appcompat.app.AppCompatActivity) context : null;
        if (appCompatActivity == null || g() || (videoView = videoView()) == null || !(videoView.getParent() instanceof android.view.ViewGroup)) {
            return;
        }
        int i2 = z ? 6 : 7;
        this.a = Zr.c.a.i.a(videoView);
        if (this.b == null) {
            appCompatActivity.getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
            android.view.View viewFindViewById = appCompatActivity.findViewById(android.R.id.content);
            kotlin.jvm.internal.K.n(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) viewFindViewById;
            this.b = new Zr.c.a(i2, Zr.g.a.a(viewGroup), viewGroup, 3, -1.0f, videoView.getRatioMode(), new android.view.ViewGroup.LayoutParams(-1, -1), z ? f(appCompatActivity) : appCompatActivity.getWindow().getDecorView().getSystemUiVisibility());
        }
        Zr.c cVar = Zr.c.a;
        Zr.c.a aVar = this.b;
        kotlin.jvm.internal.K.m(aVar);
        cVar.a(videoView, aVar);
        if (!z) {
            androidx.appcompat.app.a supportActionBar = appCompatActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.C0();
                return;
            }
            return;
        }
        androidx.appcompat.app.a supportActionBar2 = appCompatActivity.getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.C();
        }
        appCompatActivity.getWindow().setFlags(1024, 1024);
        h(appCompatActivity.getRequestedOrientation() != 8 ? 0 : 8);
    }

    public final void e(boolean z, java.lang.String str) {
        com.bytedance.playerkit.player.playback.VideoView videoView;
        Zr.c.a aVar;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        if (g()) {
            com.bytedance.playerkit.player.playback.VideoView videoView2 = videoView();
            if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
                com.bytedance.playerkit.player.playback.VideoView videoView3 = videoView();
                videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.k.c(false, 3, videoView3 != null ? videoView3.getPlayScene() : 6, str));
            }
            com.bytedance.playerkit.player.playback.VideoView videoView4 = videoView();
            android.content.Context context = videoView4 != null ? videoView4.getContext() : null;
            androidx.fragment.app.FragmentActivity fragmentActivity = context instanceof androidx.fragment.app.FragmentActivity ? (androidx.fragment.app.FragmentActivity) context : null;
            if (fragmentActivity == null || (videoView = videoView()) == null || (aVar = this.a) == null) {
                return;
            }
            Zr.c cVar = Zr.c.a;
            kotlin.jvm.internal.K.m(aVar);
            cVar.a(videoView, aVar);
            fragmentActivity.getWindow().clearFlags(1024);
            if (z) {
                h(1);
            }
        }
    }

    public final int f(android.app.Activity activity) {
        android.view.View decorView = activity.getWindow().getDecorView();
        kotlin.jvm.internal.K.o(decorView, "getDecorView(...)");
        return decorView.getSystemUiVisibility() | 3846;
    }

    public final boolean g() {
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if (videoView == null) {
            return false;
        }
        android.view.ViewParent parent = videoView.getParent();
        kotlin.jvm.internal.K.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        if (((android.view.ViewGroup) parent).getId() == 16908290) {
            return videoView.getPlayScene() == 6 || videoView.getPlayScene() == 7;
        }
        return false;
    }

    public final void h(final int i2) {
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        android.content.Context context = videoView != null ? videoView.getContext() : null;
        final android.app.Activity activity = context instanceof android.app.Activity ? (android.app.Activity) context : null;
        if (activity == null || activity.getRequestedOrientation() == i2) {
            return;
        }
        activity.runOnUiThread(new java.lang.Runnable() { // from class: com.mihoyo.hyperion.video.newlayer.j
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.video.newlayer.k.i(activity, i2);
            }
        });
    }

    public boolean onBackPressed() {
        if (!g()) {
            return false;
        }
        e(true, i);
        return true;
    }

    public void onBindLayerHost(@D60.l com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHost) {
        kotlin.jvm.internal.K.p(videoLayerHost, "layerHost");
        videoLayerHost.registerBackPressedHandler(this, 0);
    }

    public void onEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        super.onEvent(event);
        if ((event instanceof com.bytedance.playerkit.player.event.LayerEvent) && (((com.bytedance.playerkit.player.event.LayerEvent) event).getEventData() instanceof com.mihoyo.hyperion.video.newlayer.k.a)) {
            onBackPressed();
        }
    }

    public void onUnbindLayerHost(@D60.l com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHost) {
        kotlin.jvm.internal.K.p(videoLayerHost, "layerHost");
        videoLayerHost.unregisterBackPressedHandler(this);
    }

    @D60.l
    public java.lang.String tag() {
        return "FullScreenLayer";
    }
}
