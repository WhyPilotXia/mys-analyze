package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nUserPortraitView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserPortraitView.kt\ncom/mihoyo/hyperion/views/UserPortraitView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,557:1\n254#2:558\n256#2,2:559\n256#2,2:561\n254#2:563\n256#2,2:564\n256#2,2:566\n*S KotlinDebug\n*F\n+ 1 UserPortraitView.kt\ncom/mihoyo/hyperion/views/UserPortraitView\n*L\n115#1:558\n417#1:559,2\n420#1:561,2\n532#1:563\n538#1:564,2\n546#1:566,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserPortraitView extends android.widget.FrameLayout implements ds.InterfaceC0705d {

    @D60.l
    public static final com.mihoyo.hyperion.views.UserPortraitView.b j = new com.mihoyo.hyperion.views.UserPortraitView.b(null);
    public static final int k = 8;
    public static int l = Lj.b.h.uj;

    @D60.l
    public final com.mihoyo.sora.widget.vector.ClipLayout a;
    public int b;

    @D60.l
    public final android.widget.ImageView c;

    @D60.l
    public final android.widget.ImageView d;

    @D60.l
    public final android.widget.ImageView e;
    public float f;

    @D60.l
    public com.mihoyo.hyperion.views.UserPortraitView.a g;
    public int h;
    public boolean i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.hyperion.views.UserPortraitView.a[] $VALUES;
        public static final com.mihoyo.hyperion.views.UserPortraitView.a LARGEST = new com.mihoyo.hyperion.views.UserPortraitView.a("LARGEST", 0);
        public static final com.mihoyo.hyperion.views.UserPortraitView.a SMALLEST = new com.mihoyo.hyperion.views.UserPortraitView.a("SMALLEST", 1);
        public static final com.mihoyo.hyperion.views.UserPortraitView.a AUTOMATIC = new com.mihoyo.hyperion.views.UserPortraitView.a("AUTOMATIC", 2);

        private static final /* synthetic */ com.mihoyo.hyperion.views.UserPortraitView.a[] $values() {
            return new com.mihoyo.hyperion.views.UserPortraitView.a[]{LARGEST, SMALLEST, AUTOMATIC};
        }

        static {
            com.mihoyo.hyperion.views.UserPortraitView.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
        }

        private a(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.hyperion.views.UserPortraitView.a> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.hyperion.views.UserPortraitView.a valueOf(java.lang.String str) {
            return (com.mihoyo.hyperion.views.UserPortraitView.a) java.lang.Enum.valueOf(com.mihoyo.hyperion.views.UserPortraitView.a.class, str);
        }

        public static com.mihoyo.hyperion.views.UserPortraitView.a[] values() {
            return (com.mihoyo.hyperion.views.UserPortraitView.a[]) $VALUES.clone();
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return com.mihoyo.hyperion.views.UserPortraitView.l;
        }

        public final void b(int i) {
            com.mihoyo.hyperion.views.UserPortraitView.l = i;
        }

        public b() {
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mihoyo.hyperion.views.UserPortraitView.a.values().length];
            try {
                iArr[com.mihoyo.hyperion.views.UserPortraitView.a.LARGEST.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.UserPortraitView.a.SMALLEST.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.hyperion.views.UserPortraitView.a.AUTOMATIC.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public UserPortraitView(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    private final int getVerifySize() {
        int iW = Re.U0.w(getViewWidth());
        if (iW >= 0 && iW < 21) {
            return 6;
        }
        if (21 <= iW && iW < 29) {
            return 9;
        }
        if (29 > iW || iW >= 31) {
            if (31 <= iW && iW < 40) {
                return 11;
            }
            if (40 <= iW && iW < 60) {
                return 12;
            }
            if (60 <= iW && iW < 70) {
                return 18;
            }
            if (70 <= iW && iW < 91) {
                return 20;
            }
            if (91 <= iW && iW < 141) {
                return 24;
            }
        }
        return 10;
    }

    private final int getViewWidth() {
        int width = getWidth();
        return width > 0 ? width : android.view.View.MeasureSpec.getSize(getLayoutParams().width);
    }

    public static /* synthetic */ float j(com.mihoyo.hyperion.views.UserPortraitView userPortraitView, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = userPortraitView.d.getVisibility() == 0;
        }
        return userPortraitView.i(z);
    }

    public static final void o(com.mihoyo.hyperion.views.UserPortraitView userPortraitView, java.lang.String str, int i, int i2, boolean z, ds.EnumC0703c enumC0703c, java.lang.String str2, com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType) throws Ky.J {
        v(userPortraitView, str, i, i2, z, enumC0703c, null, null, null, 224, null);
        x(userPortraitView, z, str2, null, null, null, 28, null);
        userPortraitView.y(verifyType, z);
    }

    public static final void s(com.mihoyo.hyperion.views.UserPortraitView userPortraitView, boolean z) throws Ky.J {
        v(userPortraitView, "", 0, 0, z, null, null, null, null, 240, null);
        x(userPortraitView, false, "", null, null, null, 28, null);
        userPortraitView.y(com.mihoyo.hyperion.model.bean.Certification.VerifyType.VERIFIED_NONE, z);
    }

    public static /* synthetic */ void v(com.mihoyo.hyperion.views.UserPortraitView userPortraitView, java.lang.String str, int i, int i2, boolean z, ds.EnumC0703c enumC0703c, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i3, java.lang.Object obj) throws Ky.J {
        userPortraitView.u(str, i, i2, z, (i3 & 16) != 0 ? ds.EnumC0703c.STATIC : enumC0703c, (i3 & 32) != 0 ? "" : str2, (i3 & 64) != 0 ? "" : str3, (i3 & 128) != 0 ? "" : str4);
    }

    public static /* synthetic */ void x(com.mihoyo.hyperion.views.UserPortraitView userPortraitView, boolean z, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        userPortraitView.w(z, str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4);
    }

    @Override // ds.InterfaceC0705d
    public void a(@D60.l java.lang.String str, @D60.l ds.EnumC0703c enumC0703c, @D60.m com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, int i, int i2, boolean z, @D60.m java.lang.String str2, boolean z2) {
        kotlin.jvm.internal.K.p(str, "avatarId");
        kotlin.jvm.internal.K.p(enumC0703c, "avatarShowType");
        m(str, verifyType == null ? com.mihoyo.hyperion.model.bean.Certification.VerifyType.VERIFIED_NONE : verifyType, i, i2, z, str2 == null ? "" : str2, enumC0703c);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    public final float f(boolean z) throws Ky.J {
        int i = com.mihoyo.hyperion.views.UserPortraitView.c.a[this.g.ordinal()];
        if (i == 1) {
            return 1.0f;
        }
        if (i == 2) {
            return this.f;
        }
        if (i != 3) {
            throw new Ky.J();
        }
        if (z) {
            return this.f;
        }
        return 1.0f;
    }

    public final float g(boolean z) {
        int absoluteGravity;
        if (z || (absoluteGravity = android.view.Gravity.getAbsoluteGravity(this.h, getLayoutDirection()) & 7) == 1) {
            return 0.0f;
        }
        return absoluteGravity != 5 ? (-1) * getWidth() * (1 - this.f) * 0.5f : getWidth() * (1 - this.f) * 0.5f;
    }

    public final int getAvatarGravity() {
        return this.h;
    }

    @D60.l
    public final com.mihoyo.hyperion.views.UserPortraitView.a getAvatarMode() {
        return this.g;
    }

    public final int getDefaultPlaceholder() {
        return this.b;
    }

    public final boolean getShowBorderWithPendant() {
        return this.i;
    }

    public final float h(boolean z) {
        int i;
        if (z || (i = this.h & I20.e.y) == 16) {
            return 0.0f;
        }
        return i != 48 ? (-1) * getHeight() * (1 - this.f) * 0.5f : getHeight() * (1 - this.f) * 0.5f;
    }

    public final float i(boolean z) {
        return l(z);
    }

    public final float k(boolean z) {
        float f;
        float width = getWidth() * (1 - f(z)) * 0.5f;
        int absoluteGravity = android.view.Gravity.getAbsoluteGravity(this.h, getLayoutDirection());
        if (z) {
            return width * (-1);
        }
        int i = absoluteGravity & 7;
        if (i == 1) {
            f = -1;
        } else {
            if (i == 5) {
                return 0.0f;
            }
            f = -2;
        }
        return width * f;
    }

    public final float l(boolean z) {
        float f;
        float height = getHeight() * (1 - f(z)) * 0.5f;
        if (z) {
            return height * (-1);
        }
        int i = this.h & I20.e.y;
        if (i == 16) {
            f = -1;
        } else {
            if (i != 48) {
                return 0.0f;
            }
            f = -2;
        }
        return f * height;
    }

    public final void m(@D60.l final java.lang.String str, @D60.l final com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, final int i, @i.n final int i2, boolean z, @D60.l final java.lang.String str2, @D60.l final ds.EnumC0703c enumC0703c) {
        kotlin.jvm.internal.K.p(str, "avatarId");
        kotlin.jvm.internal.K.p(verifyType, "verifyType");
        kotlin.jvm.internal.K.p(str2, "pendantUrl");
        kotlin.jvm.internal.K.p(enumC0703c, "avatarShowType");
        final boolean z2 = z && str2.length() > 0;
        post(new java.lang.Runnable() { // from class: ds.M0
            @Override // java.lang.Runnable
            public final void run() throws Ky.J {
                com.mihoyo.hyperion.views.UserPortraitView.o(this.a, str, i, i2, z2, enumC0703c, str2, verifyType);
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.e.getVisibility() == 0) {
            int iZ = Re.P.Z(java.lang.Integer.valueOf(getVerifySize()));
            int width = (getWidth() - iZ) - getPaddingRight();
            int height = (getHeight() - iZ) - getPaddingBottom();
            this.e.layout(width, height, width + iZ, iZ + height);
        }
        this.a.setAbsRadius(java.lang.Math.min(getWidth(), getHeight()) * 0.5f);
    }

    public final void p(@D60.l java.lang.String str, @D60.l com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, int i, @i.n int i2, boolean z, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "avatarId");
        kotlin.jvm.internal.K.p(verifyType, "verifyType");
        kotlin.jvm.internal.K.p(str2, "pendantUrl");
        kotlin.jvm.internal.K.p(str3, "trackPageName");
        kotlin.jvm.internal.K.p(str4, "trackPageTag");
        kotlin.jvm.internal.K.p(str5, "metricsId");
        boolean z2 = z && str2.length() > 0;
        v(this, str, i, i2, z2, null, str3, str4, str5, 16, null);
        w(z2, str2, str3, str4, str5);
        y(verifyType, z2);
    }

    public final void r() {
        final boolean z = false;
        post(new java.lang.Runnable() { // from class: ds.N0
            @Override // java.lang.Runnable
            public final void run() throws Ky.J {
                com.mihoyo.hyperion.views.UserPortraitView.s(this.a, z);
            }
        });
    }

    public final void setAvatarGravity(int i) {
        this.h = i;
    }

    public final void setAvatarMode(@D60.l com.mihoyo.hyperion.views.UserPortraitView.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "<set-?>");
        this.g = aVar;
    }

    public final void setDefaultPlaceholder(int i) {
        this.b = i;
    }

    public final void setShowBorderWithPendant(boolean z) {
        this.i = z;
    }

    public final void t() {
        this.d.setImageDrawable(null);
    }

    public final void u(java.lang.String str, int i, @i.n int i2, boolean z, ds.EnumC0703c enumC0703c, java.lang.String str2, java.lang.String str3, java.lang.String str4) throws Ky.J {
        com.bumptech.glide.m mVarD;
        android.content.Context context = getContext();
        if (context instanceof android.app.Activity) {
            android.app.Activity activity = (android.app.Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
        }
        float f = f(z);
        this.a.setScaleX(f);
        this.a.setScaleY(f);
        this.a.setTranslationX(g(z));
        this.a.setTranslationY(h(z));
        if (i2 == 0 || i <= 0 || (z && !this.i)) {
            this.a.setStrokeVisible(false);
        } else {
            this.a.setStrokeVisible(true);
            this.a.setStrokeColor(d2.d.getColor(getContext(), i2));
            this.a.setStrokeWidth(this.i ? qz.d.L0(Re.P.Z(java.lang.Integer.valueOf(i)) / f) : Re.P.Z(java.lang.Integer.valueOf(i)));
        }
        if (str.length() == 0) {
            com.bumptech.glide.n nVarN = mf.E.a.n(this);
            if (nVarN != null) {
                nVarN.C(java.lang.Integer.valueOf(this.b));
                return;
            }
            return;
        }
        if (Ie.q.a.e()) {
            int viewWidth = getViewWidth();
            if (!z) {
                viewWidth -= Re.P.Z(java.lang.Integer.valueOf(i));
            }
            new Ie.p.a(this.c, Ge.n.a.B(str), enumC0703c == ds.EnumC0703c.STATIC ? new Ie.p.a.a.e(viewWidth, viewWidth, viewWidth, viewWidth) : new Ie.p.a.a.d()).w(java.lang.Integer.valueOf(l)).i(java.lang.Integer.valueOf(l)).D(str2).E(str3).r(str4).g();
            return;
        }
        com.bumptech.glide.n nVarN2 = mf.E.a.n(this);
        if (nVarN2 == null || (mVarD = nVarN2.D(Ge.z.b(Ge.n.a.B(str), str2, str3, str4, (java.lang.String) null, 8, (java.lang.Object) null))) == null) {
            return;
        }
        int i3 = this.b;
        if (i3 != 0) {
            mVarD = (com.bumptech.glide.m) mVarD.w0(i3).x(this.b);
        }
        if (mVarD != null) {
            mVarD.l1(this.c);
        }
    }

    public final void w(boolean z, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        com.bumptech.glide.m mVarE;
        android.content.Context context = getContext();
        if (context instanceof android.app.Activity) {
            android.app.Activity activity = (android.app.Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
        }
        if (!z || str.length() == 0) {
            this.d.setVisibility(8);
            return;
        }
        this.d.setVisibility(0);
        mf.E e = mf.E.a;
        com.bumptech.glide.n nVarN = e.n(this);
        if (nVarN != null) {
            nVarN.q(this.d);
        }
        this.d.setImageDrawable(null);
        if (Ie.q.a.e()) {
            new Ie.p.a(this.d, str, new Ie.p.a.a.c(getViewWidth(), getViewWidth(), getViewWidth(), getViewWidth(), Ie.p.c.PLAY_GIF, Ie.p.c.STATIC)).D(str2).E(str3).r(str4).g();
            return;
        }
        com.bumptech.glide.n nVarN2 = e.n(this);
        if (nVarN2 == null || (mVarE = nVarN2.E(str)) == null) {
            return;
        }
        mVarE.l1(this.d);
    }

    public final void y(com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, boolean z) {
        if (verifyType == com.mihoyo.hyperion.model.bean.Certification.VerifyType.VERIFIED_NONE) {
            this.e.setVisibility(8);
            return;
        }
        this.e.setTranslationX(k(z));
        this.e.setTranslationY(l(z));
        this.e.setVisibility(0);
        this.e.setImageResource(verifyType.getSmallIcon());
    }

    public /* synthetic */ UserPortraitView(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public UserPortraitView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.sora.widget.vector.ClipLayout clipLayout = new com.mihoyo.sora.widget.vector.ClipLayout(context);
        this.a = clipLayout;
        this.b = l;
        android.widget.ImageView imageView = new android.widget.ImageView(context);
        int i = this.b;
        if (i != 0) {
            imageView.setImageResource(i);
        }
        imageView.setScaleType(android.widget.ImageView.ScaleType.CENTER_CROP);
        imageView.setBackgroundColor(yi.j.A(context, yi.o.e.P0));
        this.c = imageView;
        android.widget.ImageView imageView2 = new android.widget.ImageView(context);
        this.d = imageView2;
        android.widget.ImageView imageView3 = new android.widget.ImageView(context);
        this.e = imageView3;
        this.f = 0.7777778f;
        this.g = com.mihoyo.hyperion.views.UserPortraitView.a.AUTOMATIC;
        this.h = 17;
        clipLayout.addView(imageView, new android.widget.FrameLayout.LayoutParams(-1, -1));
        attachViewToParent(clipLayout, 0, new android.widget.FrameLayout.LayoutParams(-1, -1));
        attachViewToParent(imageView2, 1, new android.widget.FrameLayout.LayoutParams(-1, -1));
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 85;
        Ky.N0 n0 = Ky.N0.a;
        attachViewToParent(imageView3, 2, layoutParams);
    }
}
