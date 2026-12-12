package com.mihoyo.hyperion.video.newlayer;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class m extends com.mihoyo.hyperion.video.newlayer.b {
    public static final int C = 8;

    @D60.m
    public androidx.appcompat.app.g A;
    public float B;
    public final boolean a;

    @D60.l
    public android.view.GestureDetector b;

    @D60.l
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    public final android.view.View.OnTouchListener c;
    public boolean d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public long n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public long s;
    public float t;

    @D60.l
    public android.media.AudioManager u;

    @D60.m
    public android.app.Dialog v;

    @D60.m
    public android.widget.TextView w;

    @D60.m
    public android.widget.TextView x;

    @D60.m
    public android.widget.ImageView y;
    public boolean z;

    @x0.v(parameters = 1)
    public static final class a extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    @x0.v(parameters = 1)
    public static final class b extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    @x0.v(parameters = 1)
    public static final class c extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    public interface d {
        void a();

        void b();
    }

    @x0.v(parameters = 1)
    public static final class e extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int a = 0;
    }

    @x0.v(parameters = 1)
    public static final class f extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int f = 0;
        public final float a;

        @D60.m
        public final java.lang.String b;
        public final long c;

        @D60.l
        public final java.lang.String d;
        public final long e;

        public f(float f2, @D60.m java.lang.String str, long j, @D60.l java.lang.String str2, long j2) {
            kotlin.jvm.internal.K.p(str2, "totalTime");
            this.a = f2;
            this.b = str;
            this.c = j;
            this.d = str2;
            this.e = j2;
        }

        public final float a() {
            return this.a;
        }

        @D60.m
        public final java.lang.String b() {
            return this.b;
        }

        public final long c() {
            return this.c;
        }

        @D60.l
        public final java.lang.String d() {
            return this.d;
        }

        public final long e() {
            return this.e;
        }
    }

    @x0.v(parameters = 1)
    public static final class g extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int b = 0;
        public final int a;

        public g(int i) {
            this.a = i;
        }

        public final int a() {
            return this.a;
        }
    }

    @x0.v(parameters = 1)
    public static final class h extends com.bytedance.playerkit.player.event.LayerEventData {
        public static final int b = 0;
        public final boolean a;

        public h(boolean z) {
            this.a = z;
        }

        public final boolean a() {
            return this.a;
        }
    }

    public static final class i extends android.view.GestureDetector.SimpleOnGestureListener {
        public i() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(android.view.MotionEvent motionEvent) {
            kotlin.jvm.internal.K.p(motionEvent, "e");
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("asdfadfadsf", "onDoubleTap触发了");
            com.mihoyo.hyperion.video.newlayer.m.this.d0(motionEvent);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(android.view.MotionEvent motionEvent) {
            kotlin.jvm.internal.K.p(motionEvent, "e");
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("asdfadfadsf", "长按触发了");
            if (!com.mihoyo.hyperion.video.newlayer.m.this.n() && !com.mihoyo.hyperion.video.newlayer.m.this.o() && !com.mihoyo.hyperion.video.newlayer.m.this.l()) {
                com.mihoyo.hyperion.video.newlayer.m.this.z = true;
                com.mihoyo.hyperion.video.newlayer.m.this.G();
            }
            super.onLongPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(android.view.MotionEvent motionEvent) {
            kotlin.jvm.internal.K.p(motionEvent, "e");
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("asdfadfadsf", "onSingleTapConfirmed触发了");
            if (!com.mihoyo.hyperion.video.newlayer.m.this.n() && !com.mihoyo.hyperion.video.newlayer.m.this.o() && !com.mihoyo.hyperion.video.newlayer.m.this.l()) {
                com.mihoyo.hyperion.video.newlayer.m.this.F(motionEvent);
            }
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    public m() {
        this(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean H(com.mihoyo.hyperion.video.newlayer.m mVar, android.view.View view, android.view.MotionEvent motionEvent) {
        view.getId();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            mVar.e0(x, y);
        } else if (action == 1) {
            mVar.z = false;
            mVar.h0();
            if (mVar.d && mVar.o) {
                return true;
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else {
            if (mVar.z) {
                return true;
            }
            float f2 = x - mVar.e;
            float f3 = y - mVar.f;
            float fAbs = java.lang.Math.abs(f2);
            float fAbs2 = java.lang.Math.abs(f3);
            if (!mVar.i && !mVar.h && !mVar.j) {
                mVar.g0(fAbs, fAbs2);
                mVar.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.m.h(true));
            }
            mVar.f0(f2, f3, y);
        }
        mVar.b.onTouchEvent(motionEvent);
        return false;
    }

    public final float A() {
        return this.t;
    }

    public final long B() {
        return this.s;
    }

    public final boolean C() {
        return this.o;
    }

    public final void D() {
        android.view.WindowManager.LayoutParams attributes;
        android.view.WindowManager.LayoutParams attributes2;
        android.view.WindowManager.LayoutParams attributes3;
        android.view.View decorView;
        android.view.View view = ((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView;
        android.view.WindowManager.LayoutParams layoutParams = null;
        androidx.appcompat.app.g gVar = new androidx.appcompat.app.g(view != null ? view.getContext() : null, Jr.k.r.Le);
        android.view.Window window = gVar.getWindow();
        if (window != null) {
            window.addFlags(8);
        }
        android.view.Window window2 = gVar.getWindow();
        if (window2 != null) {
            window2.addFlags(32);
        }
        android.view.Window window3 = gVar.getWindow();
        if (window3 != null) {
            window3.addFlags(16);
        }
        try {
            gVar.supportRequestWindowFeature(1);
        } catch (java.lang.Exception unused) {
        }
        android.view.Window window4 = gVar.getWindow();
        if (window4 != null && (decorView = window4.getDecorView()) != null) {
            decorView.setSystemUiVisibility(2);
        }
        android.view.Window window5 = gVar.getWindow();
        if (window5 != null) {
            window5.setLayout(-2, -2);
        }
        android.view.Window window6 = gVar.getWindow();
        if (window6 != null) {
            android.view.Window window7 = gVar.getWindow();
            if (window7 == null || (attributes3 = window7.getAttributes()) == null) {
                attributes3 = null;
            } else {
                attributes3.gravity = 48;
            }
            window6.setAttributes(attributes3);
        }
        try {
            int[] iArr = new int[2];
            ((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView.getLocationOnScreen(iArr);
            int i2 = iArr[1];
            android.view.Window window8 = gVar.getWindow();
            if (window8 != null) {
                android.view.Window window9 = gVar.getWindow();
                if (window9 == null || (attributes2 = window9.getAttributes()) == null) {
                    attributes2 = null;
                } else {
                    attributes2.y = i2 > 0 ? Re.P.Z(64) - i2 : Re.P.Z(64);
                }
                window8.setAttributes(attributes2);
            }
        } catch (java.lang.Exception unused2) {
            android.view.Window window10 = gVar.getWindow();
            if (window10 != null) {
                android.view.Window window11 = gVar.getWindow();
                if (window11 != null && (attributes = window11.getAttributes()) != null) {
                    attributes.y = Re.P.Z(64);
                    layoutParams = attributes;
                }
                window10.setAttributes(layoutParams);
            }
        }
        gVar.setContentView(Jr.k.m.d0);
        this.A = gVar;
    }

    public void E(float f2) {
        android.view.View view = ((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView;
        if (view != null) {
            android.content.Context context = view.getContext();
            kotlin.jvm.internal.K.n(context, "null cannot be cast to non-null type android.app.Activity");
            float f3 = ((android.app.Activity) context).getWindow().getAttributes().screenBrightness;
            this.B = f3;
            if (f3 <= 0.0f) {
                this.B = 0.5f;
            } else if (f3 < 0.01f) {
                this.B = 0.01f;
            }
            android.content.Context context2 = view.getContext();
            kotlin.jvm.internal.K.n(context2, "null cannot be cast to non-null type android.app.Activity");
            android.view.WindowManager.LayoutParams attributes = ((android.app.Activity) context2).getWindow().getAttributes();
            float f4 = this.B + f2;
            attributes.screenBrightness = f4;
            if (f4 > 1.0f) {
                attributes.screenBrightness = 1.0f;
            } else if (f4 < 0.01f) {
                attributes.screenBrightness = 0.01f;
            }
            a0(attributes.screenBrightness);
            android.content.Context context3 = view.getContext();
            kotlin.jvm.internal.K.n(context3, "null cannot be cast to non-null type android.app.Activity");
            ((android.app.Activity) context3).getWindow().setAttributes(attributes);
        }
    }

    public final void F(android.view.MotionEvent motionEvent) {
        notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.m.c());
    }

    public final void G() {
        notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.m.b());
    }

    public final void I(boolean z) {
        this.j = z;
    }

    public final void J(float f2) {
        this.B = f2;
    }

    public final void K(boolean z) {
        this.i = z;
    }

    public final void L(boolean z) {
        this.h = z;
    }

    public final void M(@D60.m android.widget.ImageView imageView) {
        this.y = imageView;
    }

    public final void N(@D60.m android.widget.TextView textView) {
        this.w = textView;
    }

    public final void O(@D60.m android.widget.TextView textView) {
        this.x = textView;
    }

    public final void P(long j) {
        this.n = j;
    }

    public final void Q(boolean z) {
        this.k = z;
    }

    public final void R(int i2) {
        this.p = i2;
    }

    public final void S(boolean z) {
        this.d = z;
    }

    public final void T(@D60.m android.app.Dialog dialog) {
        this.v = dialog;
    }

    public final void U(int i2) {
        this.r = i2;
    }

    public final void V(int i2) {
        this.q = i2;
    }

    public final void W(int i2) {
        this.m = i2;
    }

    public final void X(float f2) {
        this.t = f2;
    }

    public final void Y(long j) {
        this.s = j;
    }

    public final void Z(boolean z) {
        this.o = z;
    }

    public final void a0(float f2) {
        android.widget.ProgressBar progressBar;
        android.widget.ImageView imageView;
        if (((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView != null) {
            int i2 = (int) (f2 * 100);
            if (this.A == null) {
                D();
            }
            androidx.appcompat.app.g gVar = this.A;
            if (gVar != null && (imageView = (android.widget.ImageView) gVar.findViewById(Jr.k.j.x7)) != null) {
                imageView.setImageResource(i2 == 1 ? Jr.k.h.yh : (2 > i2 || i2 >= 51) ? Jr.k.h.xh : Jr.k.h.zh);
            }
            androidx.appcompat.app.g gVar2 = this.A;
            if (gVar2 != null && (progressBar = (android.widget.ProgressBar) gVar2.findViewById(Jr.k.j.Qb)) != null) {
                if (i2 == 1) {
                    i2 = 0;
                }
                progressBar.setProgress(i2);
            }
            androidx.appcompat.app.g gVar3 = this.A;
            if (gVar3 != null) {
                gVar3.show();
            }
        }
    }

    public void b0(float f2, @D60.m java.lang.String str, long j, @D60.l java.lang.String str2, long j2) {
        android.app.Dialog dialog;
        android.view.View view;
        android.view.Window window;
        android.view.Window window2;
        android.view.Window window3;
        android.view.Window window4;
        android.view.Window window5;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        kotlin.jvm.internal.K.p(str2, "totalTime");
        long jV = uz.u.v(j, 0L);
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if (videoView != null && (videoLayerHostLayerHost = videoView.layerHost()) != null) {
            videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.SeekStartAction());
        }
        if (this.v == null && (view = ((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView) != null) {
            android.content.Context context = view.getContext();
            android.view.View viewInflate = android.view.LayoutInflater.from(context).inflate(Jr.k.m.G3, (android.view.ViewGroup) null);
            kotlin.jvm.internal.K.o(viewInflate, "inflate(...)");
            if (viewInflate.findViewById(Jr.k.j.rf) instanceof android.widget.TextView) {
                android.view.View viewFindViewById = viewInflate.findViewById(Jr.k.j.rf);
                kotlin.jvm.internal.K.n(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                this.w = (android.widget.TextView) viewFindViewById;
            }
            if (viewInflate.findViewById(Jr.k.j.sf) instanceof android.widget.TextView) {
                android.view.View viewFindViewById2 = viewInflate.findViewById(Jr.k.j.sf);
                kotlin.jvm.internal.K.n(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
                this.x = (android.widget.TextView) viewFindViewById2;
            }
            if (viewInflate.findViewById(Jr.k.j.Ef) instanceof android.widget.ImageView) {
                android.view.View viewFindViewById3 = viewInflate.findViewById(Jr.k.j.Ef);
                kotlin.jvm.internal.K.n(viewFindViewById3, "null cannot be cast to non-null type android.widget.ImageView");
                this.y = (android.widget.ImageView) viewFindViewById3;
            }
            android.app.Dialog dialog2 = new android.app.Dialog(context, Jr.k.r.El);
            this.v = dialog2;
            dialog2.setContentView(viewInflate);
            android.app.Dialog dialog3 = this.v;
            if (dialog3 != null && (window5 = dialog3.getWindow()) != null) {
                window5.addFlags(8);
            }
            android.app.Dialog dialog4 = this.v;
            if (dialog4 != null && (window4 = dialog4.getWindow()) != null) {
                window4.addFlags(32);
            }
            android.app.Dialog dialog5 = this.v;
            if (dialog5 != null && (window3 = dialog5.getWindow()) != null) {
                window3.addFlags(16);
            }
            android.app.Dialog dialog6 = this.v;
            if (dialog6 != null && (window2 = dialog6.getWindow()) != null) {
                window2.setLayout(view.getWidth(), view.getHeight());
            }
            android.app.Dialog dialog7 = this.v;
            kotlin.jvm.internal.K.m(dialog7);
            android.view.Window window6 = dialog7.getWindow();
            kotlin.jvm.internal.K.m(window6);
            android.view.WindowManager.LayoutParams attributes = window6.getAttributes();
            attributes.gravity = 48;
            attributes.width = view.getWidth();
            attributes.height = view.getHeight();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            attributes.x = iArr[0];
            attributes.y = 0;
            android.app.Dialog dialog8 = this.v;
            if (dialog8 != null && (window = dialog8.getWindow()) != null) {
                window.setAttributes(attributes);
            }
        }
        android.app.Dialog dialog9 = this.v;
        if (dialog9 != null && !dialog9.isShowing() && (dialog = this.v) != null) {
            dialog.show();
        }
        android.widget.TextView textView = this.w;
        if (textView != null) {
            textView.setText(str);
        }
        android.widget.TextView textView2 = this.x;
        if (textView2 != null) {
            textView2.setText(" / " + str2);
        }
        android.widget.ImageView imageView = this.y;
        if (imageView != null) {
            imageView.setBackgroundResource(0);
        }
        android.widget.ImageView imageView2 = this.y;
        if (imageView2 != null) {
            imageView2.setImageResource(f2 > 0.0f ? Jr.k.h.Gg : Jr.k.h.Fg);
        }
        long j3 = j2 != 0 ? (long) ((jV / j2) * 100) : 0L;
        com.bytedance.playerkit.player.Player player = player();
        notifyLayerEvent(new com.mihoyo.hyperion.video.bean.GestureProgressAction(j3, player != null ? player.getBufferedPercentage() : 0, jV, j2));
    }

    public final void c0(float f2, int i2) {
        android.widget.ProgressBar progressBar;
        com.bytedance.playerkit.player.Player player;
        android.widget.ImageView imageView;
        if (((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView != null && this.A == null) {
            D();
        }
        androidx.appcompat.app.g gVar = this.A;
        if (gVar != null && (imageView = (android.widget.ImageView) gVar.findViewById(Jr.k.j.x7)) != null) {
            imageView.setImageResource((Integer.MIN_VALUE > i2 || i2 >= 1) ? (1 > i2 || i2 >= 51) ? Jr.k.h.Ah : Jr.k.h.Ch : Jr.k.h.Bh);
        }
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if (videoView != null && (player = videoView.player()) != null) {
            player.setMute(i2 <= 0);
        }
        androidx.appcompat.app.g gVar2 = this.A;
        if (gVar2 != null && (progressBar = (android.widget.ProgressBar) gVar2.findViewById(Jr.k.j.Qb)) != null) {
            progressBar.setProgress(i2);
        }
        androidx.appcompat.app.g gVar3 = this.A;
        if (gVar3 != null) {
            gVar3.show();
        }
    }

    @D60.l
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    public android.view.View createView(@D60.l android.view.ViewGroup viewGroup) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        android.view.View view = new android.view.View(viewGroup.getContext());
        view.setClickable(true);
        view.setOnTouchListener(this.c);
        view.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-1, -1));
        return view;
    }

    public final void d0(android.view.MotionEvent motionEvent) {
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        com.bytedance.playerkit.player.Player player = videoView != null ? videoView.player() : null;
        if (player != null) {
            com.bytedance.playerkit.player.playback.VideoView videoView2 = videoView();
            if (videoView2 != null && (videoLayerHostLayerHost = videoView2.layerHost()) != null) {
                videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.m.g(player.getState()));
            }
            if (player.getState() == 3) {
                player.pause();
            } else if (player.getState() == 4 || player.getState() == 2) {
                player.start();
            }
        }
    }

    public final void e0(float f2, float f3) {
        this.e = f2;
        this.f = f3;
        this.g = 0.0f;
        this.h = false;
        this.i = false;
        this.o = false;
        this.j = false;
        this.k = true;
    }

    public void f0(float f2, float f3, float f4) {
        int i2;
        int i3;
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
        if (videoView == null || (player = videoView.player()) == null || player.getState() != 5) {
            android.view.View view = ((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView;
            if (view != null) {
                android.content.Context context = view.getContext();
                if (context != null) {
                    android.app.Activity activity = (android.app.Activity) context;
                    i3 = com.shuyu.gsyvideoplayer.utils.CommonUtil.getCurrentScreenLand(activity) ? this.r : this.q;
                    i2 = com.shuyu.gsyvideoplayer.utils.CommonUtil.getCurrentScreenLand(activity) ? this.q : this.r;
                } else {
                    i2 = 0;
                    i3 = 0;
                }
                if (this.i) {
                    com.bytedance.playerkit.player.playback.VideoView videoView2 = videoView();
                    long duration = videoView2 != null ? videoView2.getDuration() : 0L;
                    long j = (long) (this.n + (((duration * f2) / i3) / this.t));
                    this.s = j;
                    if (j > duration) {
                        this.s = duration;
                    }
                    Zr.j jVar = Zr.j.a;
                    b0(f2, jVar.a(this.s), this.s, jVar.a(duration), duration);
                } else if (this.h) {
                    float f5 = -f3;
                    float f6 = 3;
                    float f7 = i2;
                    this.u.setStreamVolume(3, this.p + ((int) (((this.u.getStreamMaxVolume(3) * f5) * f6) / f7)), 0);
                    c0(-f5, (int) (((this.p * 100) / r13) + (((f6 * f5) * 100) / f7)));
                } else if (this.j && java.lang.Math.abs(f3) > this.l) {
                    E((-f3) / i2);
                    this.f = f4;
                }
            }
            if ((this.i || this.h || this.j) && Zr.f.a.c()) {
                Zr.i.a.g();
            }
        }
    }

    public void g0(float f2, float f3) {
        android.view.View view;
        com.bytedance.playerkit.player.Player player;
        if (this.a && (view = ((com.bytedance.playerkit.player.playback.VideoLayer) this).mLayerView) != null) {
            int i2 = com.shuyu.gsyvideoplayer.utils.CommonUtil.getCurrentScreenLand((android.app.Activity) view.getContext()) ? this.r : this.q;
            int i3 = this.l;
            if (f2 > i3 || f3 > i3) {
                if (f2 >= i3) {
                    if (java.lang.Math.abs(com.shuyu.gsyvideoplayer.utils.CommonUtil.getScreenWidth(view.getContext()) - this.e) <= this.m) {
                        this.o = true;
                        return;
                    }
                    this.i = true;
                    com.bytedance.playerkit.player.playback.VideoView videoView = videoView();
                    this.n = (videoView == null || (player = videoView.player()) == null) ? 0L : player.getCurrentPosition();
                    return;
                }
                boolean z = java.lang.Math.abs(((float) com.shuyu.gsyvideoplayer.utils.CommonUtil.getScreenHeight(view.getContext())) - this.f) > ((float) this.m);
                if (this.k) {
                    this.j = this.e < ((float) i2) * 0.5f && z;
                    this.k = false;
                }
                if (!this.j) {
                    this.h = z;
                    this.p = this.u.getStreamVolume(3);
                }
                this.o = !z;
            }
        }
    }

    public void h0() {
        com.bytedance.playerkit.player.playback.VideoView videoView;
        com.bytedance.playerkit.player.playback.VideoView videoView2;
        com.bytedance.playerkit.player.Player player;
        com.bytedance.playerkit.player.Player player2;
        com.bytedance.playerkit.player.Player player3;
        com.bytedance.playerkit.player.playback.VideoLayerHost videoLayerHostLayerHost;
        com.bytedance.playerkit.player.Player player4;
        notifyLayerEvent(new com.mihoyo.hyperion.video.newlayer.m.h(false));
        j();
        k();
        i();
        if (this.i) {
            com.bytedance.playerkit.player.playback.VideoView videoView3 = videoView();
            if ((videoView3 == null || (player4 = videoView3.player()) == null || player4.getState() != 4) && (((videoView = videoView()) == null || (player2 = videoView.player()) == null || player2.getState() != 3) && ((videoView2 = videoView()) == null || (player = videoView2.player()) == null || player.getState() != 2))) {
                return;
            }
            try {
                com.bytedance.playerkit.player.playback.VideoView videoView4 = videoView();
                if (videoView4 != null && (videoLayerHostLayerHost = videoView4.layerHost()) != null) {
                    videoLayerHostLayerHost.notifyLayerEvent(new com.mihoyo.hyperion.video.bean.SeekEndAction(this.s));
                }
                com.bytedance.playerkit.player.playback.VideoView videoView5 = videoView();
                if (videoView5 == null || (player3 = videoView5.player()) == null) {
                    return;
                }
                player3.seekTo(this.s);
            } catch (java.lang.Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void i() {
        androidx.appcompat.app.g gVar = this.A;
        if (gVar != null) {
            gVar.dismiss();
        }
        this.A = null;
    }

    public void j() {
        android.app.Dialog dialog = this.v;
        if (dialog != null && dialog != null) {
            dialog.dismiss();
        }
        this.v = null;
    }

    public void k() {
        androidx.appcompat.app.g gVar = this.A;
        if (gVar != null) {
            gVar.dismiss();
        }
        this.A = null;
    }

    public final boolean l() {
        return this.j;
    }

    public final float m() {
        return this.B;
    }

    public final boolean n() {
        return this.i;
    }

    public final boolean o() {
        return this.h;
    }

    public void onBindPlaybackController(@D60.l com.bytedance.playerkit.player.playback.PlaybackController playbackController) {
        kotlin.jvm.internal.K.p(playbackController, "controller");
        super.onBindPlaybackController(playbackController);
        show();
    }

    public void onEvent(@D60.m com.bytedance.playerkit.utils.event.Event event) {
        if (event == null) {
            return;
        }
        if (!(event instanceof com.bytedance.playerkit.player.event.LayerEvent)) {
            if (event instanceof com.bytedance.playerkit.player.event.StateCompleted) {
                j();
                k();
                i();
                return;
            }
            return;
        }
        com.bytedance.playerkit.player.event.LayerEvent layerEvent = (com.bytedance.playerkit.player.event.LayerEvent) event;
        com.bytedance.playerkit.player.event.LayerEventData eventData = layerEvent.getEventData();
        if (!(eventData instanceof com.mihoyo.hyperion.video.newlayer.m.f)) {
            if (eventData instanceof com.mihoyo.hyperion.video.newlayer.m.a) {
                j();
            }
        } else {
            com.bytedance.playerkit.player.event.LayerEventData eventData2 = layerEvent.getEventData();
            kotlin.jvm.internal.K.n(eventData2, "null cannot be cast to non-null type com.mihoyo.hyperion.video.newlayer.GesturePlayerLayer.ShowProgressDialog");
            com.mihoyo.hyperion.video.newlayer.m.f fVar = (com.mihoyo.hyperion.video.newlayer.m.f) eventData2;
            b0(fVar.a(), fVar.b(), fVar.c(), fVar.d(), fVar.e());
        }
    }

    public void onViewRemovedFromHostView(@D60.m android.view.ViewGroup viewGroup) {
        super.onViewRemovedFromHostView(viewGroup);
        i();
        j();
        k();
    }

    @D60.m
    public final android.widget.ImageView p() {
        return this.y;
    }

    @D60.m
    public final android.widget.TextView q() {
        return this.w;
    }

    @D60.m
    public final android.widget.TextView r() {
        return this.x;
    }

    public final long s() {
        return this.n;
    }

    public final boolean t() {
        return this.k;
    }

    @D60.m
    public java.lang.String tag() {
        return "GestureLayer";
    }

    public final int u() {
        return this.p;
    }

    public final boolean v() {
        return this.d;
    }

    @D60.m
    public final android.app.Dialog w() {
        return this.v;
    }

    public final int x() {
        return this.r;
    }

    public final int y() {
        return this.q;
    }

    public final int z() {
        return this.m;
    }

    public /* synthetic */ m(boolean z, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z);
    }

    public m(boolean z) {
        this.a = z;
        this.b = new android.view.GestureDetector(Re.p.b().getApplicationContext(), new com.mihoyo.hyperion.video.newlayer.m.i());
        this.c = new android.view.View.OnTouchListener() { // from class: com.mihoyo.hyperion.video.newlayer.l
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
                return com.mihoyo.hyperion.video.newlayer.m.H(this.a, view, motionEvent);
            }
        };
        this.d = true;
        this.l = 10;
        this.m = Re.P.Z(50);
        this.q = Re.p.b().getResources().getDisplayMetrics().widthPixels;
        this.r = Re.p.b().getResources().getDisplayMetrics().heightPixels;
        this.t = 1.0f;
        java.lang.Object systemService = Re.p.b().getSystemService("audio");
        kotlin.jvm.internal.K.n(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.u = (android.media.AudioManager) systemService;
        this.B = -1.0f;
    }
}
