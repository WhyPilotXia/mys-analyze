package com.mihoyo.hyperion.video.view;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nLandOptionSelectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LandOptionSelectDialog.kt\ncom/mihoyo/hyperion/video/view/LandOptionSelectDialog\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n*L\n1#1,158:1\n20#2:159\n*S KotlinDebug\n*F\n+ 1 LandOptionSelectDialog.kt\ncom/mihoyo/hyperion/video/view/LandOptionSelectDialog\n*L\n32#1:159\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LandOptionSelectDialog extends androidx.appcompat.app.g {
    public static final int e = 8;

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> a;

    @D60.l
    public java.util.List<bs.m> b;

    @D60.l
    public final kotlin.Lazy c;

    @D60.l
    public final com.mihoyo.hyperion.video.view.LandOptionSelectDialog.a d;

    public final class OptionItem extends androidx.appcompat.widget.AppCompatTextView implements com.mihoyo.lifeclean.common.recyclerview.a<bs.m> {
        public final /* synthetic */ com.mihoyo.hyperion.video.view.LandOptionSelectDialog a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OptionItem(@D60.l com.mihoyo.hyperion.video.view.LandOptionSelectDialog landOptionSelectDialog, android.content.Context context) {
            super(context);
            kotlin.jvm.internal.K.p(context, "context");
            this.a = landOptionSelectDialog;
            setTextSize(16.0f);
            setGravity(17);
            setBackgroundResource(Jr.k.h.e2);
            setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, Re.P.Z(50)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final Ky.N0 w(com.mihoyo.hyperion.video.view.LandOptionSelectDialog.OptionItem optionItem, bs.m mVar) {
            optionItem.setSelected(true);
            mVar.b().a(mVar);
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
        public void d(@D60.l final bs.m mVar, int i) {
            kotlin.jvm.internal.K.p(mVar, "data");
            setTextColor(mVar.d() ? Re.U0.f(this, Jr.k.f.Mj) : Re.U0.f(this, Jr.k.f.C3));
            setText(mVar.c());
            Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: bs.b
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.video.view.LandOptionSelectDialog.OptionItem.w(this.a, mVar);
                }
            });
        }
    }

    public static final class a extends Es.c<bs.m> {
        public final /* synthetic */ android.content.Context h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(android.content.Context context) {
            super(null, 1, null);
            this.h = context;
        }

        @Override // Es.a
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public int i(bs.m mVar) {
            kotlin.jvm.internal.K.p(mVar, "data");
            return 0;
        }

        @Override // Es.a
        public com.mihoyo.lifeclean.common.recyclerview.a<?> f(int i) {
            return new com.mihoyo.hyperion.video.view.LandOptionSelectDialog.OptionItem(com.mihoyo.hyperion.video.view.LandOptionSelectDialog.this, this.h);
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nViewBindingHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$5\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n*L\n1#1,115:1\n42#2:116\n59#2,11:117\n86#2:128\n*S KotlinDebug\n*F\n+ 1 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt$lazyBind$5\n*L\n20#1:116\n20#1:117,11\n20#1:128\n*E\n"})
    public static final class b implements kotlin.jvm.functions.Function0<Lr.b> {
        public final /* synthetic */ android.app.Dialog a;

        public b(android.app.Dialog dialog) {
            this.a = dialog;
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [Lr.b, q5.b] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Lr.b invoke() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
            android.view.LayoutInflater layoutInflaterFrom = android.view.LayoutInflater.from(this.a.getContext());
            kotlin.jvm.internal.K.o(layoutInflaterFrom, "from(...)");
            java.lang.Object objInvoke = Lr.b.class.getMethod("inflate", android.view.LayoutInflater.class).invoke(null, layoutInflaterFrom);
            if (objInvoke instanceof Lr.b) {
                return (q5.b) objInvoke;
            }
            throw new android.view.InflateException("Cant inflate ViewBinding " + Lr.b.class.getName());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LandOptionSelectDialog(@D60.l android.content.Context context, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        super(context, Jr.k.r.Ke);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(function0, "onDismiss");
        this.a = function0;
        this.b = new java.util.ArrayList();
        this.c = Ky.G.c(new com.mihoyo.hyperion.video.view.LandOptionSelectDialog.b(this));
        this.d = new com.mihoyo.hyperion.video.view.LandOptionSelectDialog.a(context);
    }

    private final Lr.b h() {
        return (Lr.b) this.c.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void k() {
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void m() {
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(getContext().getColor(Jr.k.f.b0));
        gradientDrawable.setCornerRadii(new float[]{Re.P.Z(7), Re.P.Z(7), 0.0f, 0.0f, 0.0f, 0.0f, Re.P.Z(7), Re.P.Z(7)});
        h().b.setBackground(gradientDrawable);
        h().c.setAdapter(this.d);
        h().c.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext(), 1, false));
        androidx.recyclerview.widget.RecyclerView recyclerView = h().c;
        android.view.ViewGroup.LayoutParams layoutParams = h().c.getLayoutParams();
        layoutParams.width = Re.P.Z(210);
        recyclerView.setLayoutParams(layoutParams);
        this.d.z().clear();
        this.d.z().addAll(this.b);
        this.d.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n() {
        android.view.Window window = getWindow();
        if (window != null) {
            window.setGravity(8388613);
        }
        android.view.Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(Jr.k.r.A4);
        }
        android.view.Window window3 = getWindow();
        if (window3 != null) {
            window3.setLayout(Re.P.Z(210), -1);
        }
    }

    @D60.l
    public final java.util.List<bs.m> i() {
        return this.b;
    }

    public final void l(@D60.l java.util.List<bs.m> list) {
        kotlin.jvm.internal.K.p(list, "<set-?>");
        this.b = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        android.view.WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        try {
            requestWindowFeature(1);
            supportRequestWindowFeature(1);
        } catch (java.lang.Exception unused) {
        }
        setContentView(h().getRoot());
        android.view.Window window = getWindow();
        if (window != null) {
            android.view.Window window2 = getWindow();
            if (window2 == null || (attributes = window2.getAttributes()) == null) {
                attributes = null;
            } else {
                attributes.dimAmount = 0.0f;
            }
            window.setAttributes(attributes);
        }
        android.view.Window window3 = getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawableResource(Jr.k.f.Hm);
        }
        n();
        k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.app.Dialog*/.onDetachedFromWindow();
        this.a.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        n();
        super/*android.app.Dialog*/.show();
        m();
    }
}
