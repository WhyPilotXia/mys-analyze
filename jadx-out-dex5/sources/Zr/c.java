package Zr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c {

    @D60.l
    public static final Zr.c a = new Zr.c();

    @D60.l
    public static final java.lang.String b = "PlaySceneNavigator";
    public static final int c = 0;

    @x0.v(parameters = 0)
    public static final class a {

        @D60.l
        public static final Zr.c.a.C0084a i = new Zr.c.a.C0084a(null);
        public static final int j = 8;
        public final int a;

        @D60.l
        public final android.view.WindowManager.LayoutParams b;

        @D60.l
        public final android.view.ViewGroup c;
        public final int d;
        public final float e;
        public final int f;

        @D60.l
        public final android.view.ViewGroup.LayoutParams g;
        public final int h;

        /* renamed from: Zr.c$a$a, reason: collision with other inner class name */
        public static final class C0084a {
            public /* synthetic */ C0084a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @D60.m
            public final Zr.c.a a(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
                kotlin.jvm.internal.K.p(videoView, "videoView");
                android.content.Context context = videoView.getContext();
                android.app.Activity activity = context instanceof android.app.Activity ? (android.app.Activity) context : null;
                if (activity == null) {
                    return null;
                }
                android.view.View decorView = activity.getWindow().getDecorView();
                kotlin.jvm.internal.K.o(decorView, "getDecorView(...)");
                int playScene = videoView.getPlayScene();
                android.view.WindowManager.LayoutParams layoutParamsA = Zr.g.a.a(videoView);
                android.view.ViewParent parent = videoView.getParent();
                kotlin.jvm.internal.K.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                int displayMode = videoView.getDisplayMode();
                float ratio = videoView.getRatio();
                int ratioMode = videoView.getRatioMode();
                android.view.ViewGroup.LayoutParams layoutParams = videoView.getLayoutParams();
                kotlin.jvm.internal.K.o(layoutParams, "getLayoutParams(...)");
                return new Zr.c.a(playScene, layoutParamsA, (android.view.ViewGroup) parent, displayMode, ratio, ratioMode, layoutParams, decorView.getSystemUiVisibility());
            }

            public C0084a() {
            }
        }

        public a(int i2, @D60.l android.view.WindowManager.LayoutParams layoutParams, @D60.l android.view.ViewGroup viewGroup, int i3, float f, int i4, @D60.l android.view.ViewGroup.LayoutParams layoutParams2, int i5) {
            kotlin.jvm.internal.K.p(layoutParams, "windowLp");
            kotlin.jvm.internal.K.p(viewGroup, "container");
            kotlin.jvm.internal.K.p(layoutParams2, "lp");
            this.a = i2;
            this.b = layoutParams;
            this.c = viewGroup;
            this.d = i3;
            this.e = f;
            this.f = i4;
            this.g = layoutParams2;
            this.h = i5;
        }

        @D60.l
        public final android.view.ViewGroup a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        @D60.l
        public final android.view.ViewGroup.LayoutParams c() {
            return this.g;
        }

        public final float d() {
            return this.e;
        }

        public final int e() {
            return this.f;
        }

        public final int f() {
            return this.h;
        }

        public final int g() {
            return this.a;
        }

        @D60.l
        public final android.view.WindowManager.LayoutParams h() {
            return this.b;
        }
    }

    public final void a(@D60.l final com.bytedance.playerkit.player.playback.VideoView videoView, @D60.l Zr.c.a aVar) {
        kotlin.jvm.internal.K.p(videoView, "videoView");
        kotlin.jvm.internal.K.p(aVar, "playerModeInfo");
        Zr.g.a.c(videoView);
        aVar.a().addView((android.view.View) videoView, aVar.c());
        videoView.setRatio(aVar.d());
        videoView.setRatioMode(aVar.e());
        videoView.setDisplayMode(aVar.b());
        videoView.setPlayScene(aVar.g());
        b(videoView, aVar);
        videoView.post(new java.lang.Runnable() { // from class: Zr.b
            @Override // java.lang.Runnable
            public final void run() {
                videoView.requestLayout();
            }
        });
    }

    public final void b(com.bytedance.playerkit.player.playback.VideoView videoView, Zr.c.a aVar) {
        android.content.Context context = videoView.getContext();
        android.app.Activity activity = context instanceof android.app.Activity ? (android.app.Activity) context : null;
        if (activity == null) {
            return;
        }
        android.view.View decorView = activity.getWindow().getDecorView();
        kotlin.jvm.internal.K.o(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(aVar.f());
        activity.getWindow().setAttributes(aVar.h());
    }
}
