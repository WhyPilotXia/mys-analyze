package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MaskImageView extends android.widget.FrameLayout {

    @D60.l
    public static final com.mihoyo.hyperion.views.MaskImageView.a h = new com.mihoyo.hyperion.views.MaskImageView.a(null);
    public static final int i = 8;

    @D60.l
    public final kotlin.Lazy a;
    public boolean b;
    public float c;

    @D60.l
    public java.lang.String d;

    @D60.m
    public com.mihoyo.hyperion.model.bean.Crop e;

    @D60.l
    public final com.mihoyo.commlib.image.MiHoYoImageView f;

    @D60.l
    public final com.mihoyo.hyperion.richtext.parser.view.ImageInfoDescView g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo a(boolean z, @D60.m com.mihoyo.hyperion.model.bean.PostImageBean postImageBean) {
            return com.mihoyo.hyperion.utils.InstantPicHelper.INSTANCE.buildViewMeasureInfo(z, postImageBean);
        }

        public final int b() {
            return Re.P.Z(7);
        }

        public a() {
        }
    }

    @x0.v(parameters = 0)
    public static final class b {
        public static final int d = com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo.$stable;
        public final int a;
        public final int b;

        @D60.l
        public final com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo c;

        public b(int i, int i2, @D60.l com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo measureInfo) {
            kotlin.jvm.internal.K.p(measureInfo, "viewMeasureInfo");
            this.a = i;
            this.b = i2;
            this.c = measureInfo;
        }

        public static /* synthetic */ com.mihoyo.hyperion.views.MaskImageView.b e(com.mihoyo.hyperion.views.MaskImageView.b bVar, int i, int i2, com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo measureInfo, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                i = bVar.a;
            }
            if ((i3 & 2) != 0) {
                i2 = bVar.b;
            }
            if ((i3 & 4) != 0) {
                measureInfo = bVar.c;
            }
            return bVar.d(i, i2, measureInfo);
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        @D60.l
        public final com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo c() {
            return this.c;
        }

        @D60.l
        public final com.mihoyo.hyperion.views.MaskImageView.b d(int i, int i2, @D60.l com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo measureInfo) {
            kotlin.jvm.internal.K.p(measureInfo, "viewMeasureInfo");
            return new com.mihoyo.hyperion.views.MaskImageView.b(i, i2, measureInfo);
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.mihoyo.hyperion.views.MaskImageView.b)) {
                return false;
            }
            com.mihoyo.hyperion.views.MaskImageView.b bVar = (com.mihoyo.hyperion.views.MaskImageView.b) obj;
            return this.a == bVar.a && this.b == bVar.b && kotlin.jvm.internal.K.g(this.c, bVar.c);
        }

        public final int f() {
            return this.b;
        }

        public final int g() {
            return this.a;
        }

        @D60.l
        public final com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo h() {
            return this.c;
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.a) * 31) + java.lang.Integer.hashCode(this.b)) * 31) + this.c.hashCode();
        }

        @D60.l
        public java.lang.String toString() {
            return "MaskImageMeasureInfo(originWidth=" + this.a + ", originHeight=" + this.b + ", viewMeasureInfo=" + this.c + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskImageView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ds.o0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.MaskImageView.b();
            }
        });
        this.c = 1.0f;
        this.d = "";
        android.view.View miHoYoImageView = new com.mihoyo.commlib.image.MiHoYoImageView(context);
        miHoYoImageView.setBoundWidth(2);
        miHoYoImageView.setBoundColor(Re.U0.f(miHoYoImageView, al.f1.f.D1));
        this.f = miHoYoImageView;
        android.view.View imageInfoDescView = new com.mihoyo.hyperion.richtext.parser.view.ImageInfoDescView(context);
        this.g = imageInfoDescView;
        addView(miHoYoImageView, -1, -1);
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        Ky.N0 n0 = Ky.N0.a;
        addView(imageInfoDescView, layoutParams);
    }

    public static final com.mihoyo.hyperion.views.a b() {
        return new com.mihoyo.hyperion.views.a();
    }

    private final com.mihoyo.hyperion.views.a getCdnOptManager() {
        return (com.mihoyo.hyperion.views.a) this.a.getValue();
    }

    public final void c(@D60.l com.mihoyo.hyperion.views.MaskImageView.b bVar, @D60.l java.lang.String str, int i2, int i3, int i4, int i5, int i6, boolean z, @D60.m com.mihoyo.hyperion.model.bean.Crop crop, boolean z2, boolean z3, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, int i7) {
        kotlin.jvm.internal.K.p(bVar, "measureInfo");
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, "trackPageName");
        kotlin.jvm.internal.K.p(str3, "trackPageTag");
        kotlin.jvm.internal.K.p(str4, "metricsId");
        this.e = crop;
        this.d = str;
        this.f.j(z, android.widget.ImageView.ScaleType.CENTER_CROP);
        getCdnOptManager().b(this.f, str, bVar, i3, i4, i5, i6, str2, str3, str4, i7);
        com.mihoyo.hyperion.richtext.parser.view.ImageInfoDescView.e(this.g, i2, z3 && JA.P.l3(str, ".gif", true), false, 0, 0, z2, 28, (java.lang.Object) null);
    }

    @D60.l
    public final com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo e(@D60.m com.mihoyo.hyperion.model.bean.PostImageBean postImageBean, boolean z) {
        this.b = false;
        com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo measureInfoA = h.a(z, postImageBean);
        setLayoutParams(new android.view.ViewGroup.LayoutParams(measureInfoA.getImageViewWidth(), measureInfoA.getImageViewHeight()));
        this.f.setLayoutParams(new android.widget.FrameLayout.LayoutParams(measureInfoA.getImageViewWidth(), measureInfoA.getImageViewHeight()));
        return new com.mihoyo.hyperion.utils.InstantPicHelper.MeasureInfo(measureInfoA.getImageViewWidth(), measureInfoA.getImageViewHeight());
    }

    public final void f(int i2, int i3) {
        this.b = true;
        this.c = (i3 * 1.0f) / i2;
        android.view.ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new android.view.ViewGroup.LayoutParams(0, 0);
        }
        layoutParams.width = -1;
        layoutParams.height = -2;
        setLayoutParams(layoutParams);
        this.f.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-1, -1));
    }

    @D60.m
    public final com.mihoyo.hyperion.model.bean.Crop getCrop() {
        return this.e;
    }

    @D60.l
    public final java.lang.String getDisplayImageUrl() {
        return this.d;
    }

    @D60.l
    public final com.mihoyo.commlib.image.MiHoYoImageView getImageView() {
        return this.f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.b) {
            i3 = android.view.View.MeasureSpec.makeMeasureSpec((int) (android.view.View.MeasureSpec.getSize(i2) * this.c), 1073741824);
        }
        super.onMeasure(i2, i3);
    }

    public final void setCrop(@D60.m com.mihoyo.hyperion.model.bean.Crop crop) {
        this.e = crop;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaskImageView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaskImageView(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "context");
    }
}
