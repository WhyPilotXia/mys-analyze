package com.mihoyo.hyperion.video;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoResolutionSelectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoResolutionSelectDialog.kt\ncom/mihoyo/hyperion/video/VideoResolutionSelectDialog\n+ 2 DialogSelectVideoResolution.kt\nkotlinx/android/synthetic/main/dialog_select_video_resolution/DialogSelectVideoResolutionKt\n*L\n1#1,171:1\n34#2:172\n28#2:173\n16#2:174\n10#2:175\n34#2:176\n28#2:177\n25#2:178\n19#2:179\n25#2:180\n19#2:181\n25#2:182\n19#2,7:183\n*S KotlinDebug\n*F\n+ 1 VideoResolutionSelectDialog.kt\ncom/mihoyo/hyperion/video/VideoResolutionSelectDialog\n*L\n58#1:172\n58#1:173\n76#1:174\n76#1:175\n78#1:176\n78#1:177\n80#1:178\n80#1:179\n81#1:180\n81#1:181\n84#1:182\n84#1:183,7\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoResolutionSelectDialog extends androidx.appcompat.app.g implements cu.a {
    public static final int h = 8;
    public boolean a;

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.video.bean.ResolutionBean> b;

    @D60.l
    public com.mihoyo.hyperion.video.bean.ResolutionBean c;

    @D60.l
    public final com.mihoyo.hyperion.video.VideoResolutionSelectDialog.a d;

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> e;

    @D60.l
    public final com.mihoyo.hyperion.video.VideoResolutionSelectDialog.b f;

    @D60.l
    public cu.j g;

    public final class ResolutionItem extends androidx.appcompat.widget.AppCompatTextView implements com.mihoyo.lifeclean.common.recyclerview.a<com.mihoyo.hyperion.video.bean.ResolutionBean> {
        public final /* synthetic */ com.mihoyo.hyperion.video.VideoResolutionSelectDialog a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ResolutionItem(@D60.l com.mihoyo.hyperion.video.VideoResolutionSelectDialog videoResolutionSelectDialog, android.content.Context context) {
            super(context);
            kotlin.jvm.internal.K.p(context, "context");
            this.a = videoResolutionSelectDialog;
            setTextSize(16.0f);
            setGravity(17);
            setBackgroundResource(al.f1.h.E8);
            setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, Re.P.Z(50)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final Ky.N0 w(com.mihoyo.hyperion.video.VideoResolutionSelectDialog.ResolutionItem resolutionItem, com.mihoyo.hyperion.video.VideoResolutionSelectDialog videoResolutionSelectDialog, com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
            resolutionItem.setSelected(true);
            videoResolutionSelectDialog.d.a(resolutionBean);
            return Ky.N0.a;
        }

        @Override // com.mihoyo.lifeclean.common.recyclerview.a
        public int getTrackPos() {
            return com.mihoyo.lifeclean.common.recyclerview.a.C0101a.a(this);
        }

        @Override // com.mihoyo.lifeclean.common.recyclerview.a
        public void setNewTrackPosition(int i) {
            com.mihoyo.lifeclean.common.recyclerview.a.C0101a.b(this, i);
        }

        @Override // com.mihoyo.lifeclean.common.recyclerview.a
        public void setupPositionTopOffset(int i) {
            com.mihoyo.lifeclean.common.recyclerview.a.C0101a.c(this, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.mihoyo.lifeclean.common.recyclerview.a
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public void d(@D60.l final com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean, int i) {
            kotlin.jvm.internal.K.p(resolutionBean, "data");
            setTextColor(kotlin.jvm.internal.K.g(this.a.k().getDefinition(), resolutionBean.getDefinition()) ? Re.U0.f(this, al.f1.f.Ik) : yi.j.A(getContext(), yi.o.e.P0));
            setText(resolutionBean.getLabel());
            final com.mihoyo.hyperion.video.VideoResolutionSelectDialog videoResolutionSelectDialog = this.a;
            Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: Jr.B
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.video.VideoResolutionSelectDialog.ResolutionItem.w(this.a, videoResolutionSelectDialog, resolutionBean);
                }
            });
        }
    }

    public interface a {
        void a(@D60.l com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean);
    }

    public static final class b extends Es.c<com.mihoyo.hyperion.video.bean.ResolutionBean> {
        public final /* synthetic */ android.content.Context h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(android.content.Context context) {
            super(null, 1, null);
            this.h = context;
        }

        @Override // Es.a
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public int i(com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
            kotlin.jvm.internal.K.p(resolutionBean, "data");
            return 0;
        }

        @Override // Es.a
        public com.mihoyo.lifeclean.common.recyclerview.a<?> f(int i) {
            return new com.mihoyo.hyperion.video.VideoResolutionSelectDialog.ResolutionItem(com.mihoyo.hyperion.video.VideoResolutionSelectDialog.this, this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoResolutionSelectDialog(@D60.l android.content.Context context, boolean z, @D60.l java.util.List<com.mihoyo.hyperion.video.bean.ResolutionBean> list, @D60.l com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean, @D60.l com.mihoyo.hyperion.video.VideoResolutionSelectDialog.a aVar, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        super(context, al.f1.s.J4);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(list, "resolutionList");
        kotlin.jvm.internal.K.p(resolutionBean, "currentResolution");
        kotlin.jvm.internal.K.p(aVar, "onSelectListener");
        kotlin.jvm.internal.K.p(function0, "onDismiss");
        this.a = z;
        this.b = list;
        this.c = resolutionBean;
        this.d = aVar;
        this.e = function0;
        this.f = new com.mihoyo.hyperion.video.VideoResolutionSelectDialog.b(context);
        this.g = new cu.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l() {
        android.view.View decorView;
        android.view.View decorView2;
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            android.view.Window window = getWindow();
            if (window == null || (decorView2 = window.getDecorView()) == null) {
                return;
            }
            decorView2.setSystemUiVisibility(3074);
            return;
        }
        android.view.Window window2 = getWindow();
        if (window2 == null || (decorView = window2.getDecorView()) == null) {
            return;
        }
        decorView.setSystemUiVisibility(2562);
    }

    public static final Ky.N0 n(com.mihoyo.hyperion.video.VideoResolutionSelectDialog videoResolutionSelectDialog) {
        videoResolutionSelectDialog.dismiss();
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void r() {
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(getContext().getColor(al.f1.f.b0));
        gradientDrawable.setCornerRadii(new float[]{Re.P.Z(7), Re.P.Z(7), this.a ? Re.P.Z(7) : 0, this.a ? Re.P.Z(7) : 0, 0.0f, 0.0f, this.a ? 0 : Re.P.Z(7), this.a ? 0 : Re.P.Z(7)});
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        ((android.widget.FrameLayout) findViewByIdCached(this, al.f1.j.te, android.widget.FrameLayout.class)).setBackground(gradientDrawable);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView = (android.widget.TextView) findViewByIdCached(this, al.f1.j.W8, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-cancelTv>(...)");
        km.a.j(textView, this.a);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        findViewByIdCached(this, al.f1.j.e20, androidx.recyclerview.widget.RecyclerView.class).setAdapter(this.f);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        findViewByIdCached(this, al.f1.j.e20, androidx.recyclerview.widget.RecyclerView.class).setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext(), 1, false));
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        androidx.recyclerview.widget.RecyclerView recyclerViewFindViewByIdCached = findViewByIdCached(this, al.f1.j.e20, androidx.recyclerview.widget.RecyclerView.class);
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.view.ViewGroup.LayoutParams layoutParams = findViewByIdCached(this, al.f1.j.e20, androidx.recyclerview.widget.RecyclerView.class).getLayoutParams();
        layoutParams.width = this.a ? -1 : Re.P.Z(210);
        recyclerViewFindViewByIdCached.setLayoutParams(layoutParams);
        this.f.z().clear();
        this.f.z().addAll(this.b);
        this.f.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void s() {
        android.view.Window window = getWindow();
        if (window != null) {
            window.setGravity(this.a ? 80 : 8388613);
        }
        android.view.Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(this.a ? al.f1.s.K4 : al.f1.s.L4);
        }
        android.view.Window window3 = getWindow();
        if (window3 != null) {
            window3.setLayout(this.a ? -1 : Re.P.Z(210), this.a ? -2 : -1);
        }
    }

    @D60.m
    public final <T extends android.view.View> T findViewByIdCached(@D60.l cu.c cVar, int i, @D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cVar, "owner");
        kotlin.jvm.internal.K.p(cls, "viewClass");
        return (T) this.g.findViewByIdCached(cVar, i, cls);
    }

    @D60.l
    public final com.mihoyo.hyperion.video.bean.ResolutionBean k() {
        return this.c;
    }

    public final boolean m() {
        return this.a;
    }

    public final void o(@D60.l com.mihoyo.hyperion.video.bean.ResolutionBean resolutionBean) {
        kotlin.jvm.internal.K.p(resolutionBean, "<set-?>");
        this.c = resolutionBean;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        super.onCreate(bundle);
        setContentView(al.f1.m.I3);
        android.view.Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        kotlin.jvm.internal.K.n(this, "null cannot be cast to non-null type com.mihoyo.sora.kace.runtime.AndroidExtensionsBase");
        android.widget.TextView textView = (android.widget.TextView) findViewByIdCached(this, al.f1.j.W8, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-cancelTv>(...)");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: Jr.A
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.video.VideoResolutionSelectDialog.n(this.a);
            }
        });
        s();
        l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.app.Dialog*/.onDetachedFromWindow();
        this.e.invoke();
    }

    public final void q(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        s();
        super/*android.app.Dialog*/.show();
        r();
    }
}
