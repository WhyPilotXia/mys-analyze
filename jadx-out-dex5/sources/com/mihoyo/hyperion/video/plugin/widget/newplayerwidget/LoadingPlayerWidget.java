package com.mihoyo.hyperion.video.plugin.widget.newplayerwidget;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nLoadingPlayerWidget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/LoadingPlayerWidget\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,103:1\n256#2,2:104\n256#2,2:106\n256#2,2:108\n256#2,2:110\n256#2,2:112\n256#2,2:114\n256#2,2:116\n256#2,2:118\n*S KotlinDebug\n*F\n+ 1 LoadingPlayerWidget.kt\ncom/mihoyo/hyperion/video/plugin/widget/newplayerwidget/LoadingPlayerWidget\n*L\n42#1:104,2\n43#1:106,2\n44#1:108,2\n45#1:110,2\n91#1:112,2\n92#1:114,2\n93#1:116,2\n94#1:118,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoadingPlayerWidget extends androidx.constraintlayout.widget.ConstraintLayout implements com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget {
    public static final int d = 8;

    @D60.l
    public final android.os.Handler a;

    @D60.l
    public final Lr.f b;

    @D60.l
    public final java.lang.Runnable c;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public LoadingPlayerWidget(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final void D(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget) {
        loadingPlayerWidget.E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void E() {
        this.b.c.setImageResource(Jr.k.h.R1);
        this.b.d.setText("正在缓冲");
        android.widget.ImageView imageView = this.b.c;
        kotlin.jvm.internal.K.o(imageView, "playIv");
        imageView.setVisibility(0);
        android.widget.TextView textView = this.b.d;
        kotlin.jvm.internal.K.o(textView, "playTv");
        textView.setVisibility(0);
        android.widget.ImageView imageView2 = this.b.b;
        kotlin.jvm.internal.K.o(imageView2, "loadingIv");
        imageView2.setVisibility(0);
        setVisibility(0);
        this.b.b.setImageResource(Jr.k.h.h1);
        android.graphics.drawable.Drawable drawable = this.b.b.getDrawable();
        kotlin.jvm.internal.K.n(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
        ((android.graphics.drawable.AnimationDrawable) drawable).start();
        setBackgroundResource(Jr.k.f.Hm);
    }

    public static /* synthetic */ void G(com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget loadingPlayerWidget, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        loadingPlayerWidget.F(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        android.widget.ImageView imageView = this.b.c;
        kotlin.jvm.internal.K.o(imageView, "playIv");
        imageView.setVisibility(8);
        android.widget.TextView textView = this.b.d;
        kotlin.jvm.internal.K.o(textView, "playTv");
        textView.setVisibility(8);
        android.widget.ImageView imageView2 = this.b.b;
        kotlin.jvm.internal.K.o(imageView2, "loadingIv");
        imageView2.setVisibility(8);
        setVisibility(8);
        this.a.removeCallbacks(this.c);
        if (this.b.b.getDrawable() != null && (this.b.b.getDrawable() instanceof android.graphics.drawable.AnimationDrawable)) {
            android.graphics.drawable.Drawable drawable = this.b.b.getDrawable();
            kotlin.jvm.internal.K.n(drawable, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
            ((android.graphics.drawable.AnimationDrawable) drawable).stop();
        }
        setBackgroundResource(Jr.k.f.Hm);
    }

    public final void F(boolean z) {
        if (!z) {
            E();
        } else {
            this.a.removeCallbacks(this.c);
            this.a.postDelayed(this.c, 1000L);
        }
    }

    @D60.l
    public final Lr.f getBinding() {
        return this.b;
    }

    public void onBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onBindVideoView(this, videoView);
    }

    public void onReceiveEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event == null) {
        }
        int iCode = event.code();
        if (iCode == 2002) {
            G(this, false, 1, null);
            return;
        }
        if (iCode == 3004) {
            C();
            return;
        }
        switch (iCode) {
            case 3006:
                C();
                break;
            case 3007:
                G(this, false, 1, null);
                break;
            case 3008:
                C();
                break;
        }
    }

    public void onUnBindVideoView(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onUnBindVideoView(this, videoView);
    }

    public void onVideoViewAttachFromWindow(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewAttachFromWindow(this, videoView);
    }

    public void onVideoViewBindDataSource(@D60.l com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewBindDataSource(this, mediaSource);
    }

    public void onVideoViewDetachedFromWindow(@D60.l com.bytedance.playerkit.player.playback.VideoView videoView) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewDetachedFromWindow(this, videoView);
    }

    public void onVideoViewPlaySceneChanged(int i, int i2) {
        com.bytedance.playerkit.player.playback.widgets.VideoPlayerWidget.DefaultImpls.onVideoViewPlaySceneChanged(this, i, i2);
    }

    public void onViewCreated(@D60.m com.bytedance.playerkit.player.playback.VideoView videoView, @D60.m com.bytedance.playerkit.player.playback.VideoLayer videoLayer) {
    }

    public /* synthetic */ LoadingPlayerWidget(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public LoadingPlayerWidget(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = new android.os.Handler(android.os.Looper.getMainLooper());
        Lr.f fVarA = Lr.f.a(android.view.LayoutInflater.from(context), this);
        kotlin.jvm.internal.K.o(fVarA, "inflate(...)");
        this.b = fVarA;
        this.c = new java.lang.Runnable() { // from class: Vr.n
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.LoadingPlayerWidget.D(this.a);
            }
        };
    }
}
