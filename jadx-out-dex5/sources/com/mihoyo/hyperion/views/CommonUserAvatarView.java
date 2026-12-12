package com.mihoyo.hyperion.views;

@Ky.l(message = "用UserPortraitView替换使用")
@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CommonUserAvatarView extends android.widget.FrameLayout implements ds.InterfaceC0705d {
    public static final int f = 8;

    @D60.l
    public final android.widget.ImageView a;

    @D60.l
    public final android.widget.ImageView b;

    @D60.l
    public final android.widget.ImageView c;

    @D60.l
    public final kotlin.Lazy d;
    public float e;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mihoyo.hyperion.model.bean.Certification.VerifyType.values().length];
            try {
                iArr[com.mihoyo.hyperion.model.bean.Certification.VerifyType.VERIFIED_PLAYER.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.hyperion.model.bean.Certification.VerifyType.VERIFIED_OFFICIAL.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.hyperion.model.bean.Certification.VerifyType.VERIFIED_ORGANIZATION.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final class b extends com.bumptech.glide.request.target.n<android.graphics.drawable.Drawable> {
        public b() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(android.graphics.drawable.Drawable drawable, Nc.f<? super android.graphics.drawable.Drawable> fVar) {
            kotlin.jvm.internal.K.p(drawable, "resource");
            com.mihoyo.hyperion.views.CommonUserAvatarView.this.a.setBackground(drawable);
        }
    }

    public static final class c implements Mc.h<android.graphics.drawable.Drawable> {
        public c() {
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(android.graphics.drawable.Drawable drawable, java.lang.Object obj, com.bumptech.glide.request.target.p<android.graphics.drawable.Drawable> pVar, tc.a aVar, boolean z) {
            return false;
        }

        public boolean onLoadFailed(vc.q qVar, java.lang.Object obj, com.bumptech.glide.request.target.p<android.graphics.drawable.Drawable> pVar, boolean z) {
            com.mihoyo.hyperion.views.CommonUserAvatarView.this.b.setImageDrawable(null);
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonUserAvatarView(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        android.widget.ImageView imageView = new android.widget.ImageView(getContext());
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(Lj.b.h.uj);
        imageView.setBackgroundResource(Lj.b.h.To);
        this.a = imageView;
        android.widget.ImageView imageView2 = new android.widget.ImageView(getContext());
        imageView2.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-1, -1));
        this.b = imageView2;
        this.c = new android.widget.ImageView(getContext());
        this.d = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ds.f0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.CommonUserAvatarView.l(this.a);
            }
        });
        this.e = 0.7777778f;
        k();
    }

    private final android.graphics.Bitmap getPlaceholderBitmap() {
        return (android.graphics.Bitmap) this.d.getValue();
    }

    private final int getViewWidth() {
        return y(getWidth(), new kotlin.jvm.functions.Function0() { // from class: ds.i0
            public final java.lang.Object invoke() {
                return java.lang.Integer.valueOf(com.mihoyo.hyperion.views.CommonUserAvatarView.h(this.a));
            }
        });
    }

    public static final int h(com.mihoyo.hyperion.views.CommonUserAvatarView commonUserAvatarView) {
        return android.view.View.MeasureSpec.getSize(commonUserAvatarView.getLayoutParams().width);
    }

    public static final android.graphics.Bitmap l(com.mihoyo.hyperion.views.CommonUserAvatarView commonUserAvatarView) {
        return android.graphics.BitmapFactory.decodeResource(commonUserAvatarView.getResources(), Lj.b.h.uj);
    }

    public static final void o(com.mihoyo.hyperion.views.CommonUserAvatarView commonUserAvatarView, java.lang.String str, int i, int i2, boolean z, java.lang.String str2, boolean z2, ds.EnumC0703c enumC0703c, com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType) {
        commonUserAvatarView.s(str, i, i2, z, str2, z2, enumC0703c);
        commonUserAvatarView.v(z, str2);
        commonUserAvatarView.x(verifyType, z && str2 != null && str2.length() > 0);
    }

    public static final void p(com.mihoyo.hyperion.views.CommonUserAvatarView commonUserAvatarView, java.lang.String str, int i, int i2, boolean z, java.lang.String str2, boolean z2, ds.EnumC0703c enumC0703c, com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType) {
        com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType2;
        boolean z3 = false;
        commonUserAvatarView.s(str, i, i2, z && str2 != null && str2.length() > 0, str2, z2, enumC0703c);
        commonUserAvatarView.v(z, str2);
        if (!z || str2 == null || str2.length() <= 0) {
            verifyType2 = verifyType;
        } else {
            verifyType2 = verifyType;
            z3 = true;
        }
        commonUserAvatarView.x(verifyType2, z3);
    }

    public static final void u(boolean z, com.mihoyo.hyperion.views.CommonUserAvatarView commonUserAvatarView, java.lang.String str, int i, ds.EnumC0703c enumC0703c, java.lang.String str2, boolean z2, int i2) {
        int viewWidth = z ? (int) (commonUserAvatarView.getViewWidth() * commonUserAvatarView.e) : (commonUserAvatarView.getViewWidth() - commonUserAvatarView.getPaddingLeft()) - commonUserAvatarView.getPaddingRight();
        if (viewWidth < 1) {
            viewWidth = 1;
        }
        commonUserAvatarView.a.getLayoutParams().height = viewWidth;
        commonUserAvatarView.a.getLayoutParams().width = viewWidth;
        android.content.Context context = commonUserAvatarView.getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        android.graphics.Bitmap bitmapCreateScaledBitmap = android.graphics.Bitmap.createScaledBitmap(commonUserAvatarView.getPlaceholderBitmap(), viewWidth, viewWidth, false);
        kotlin.jvm.internal.K.o(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        Te.f fVar = new Te.f(context, bitmapCreateScaledBitmap, false, 0, 0, 24, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        boolean z3 = !z || str == null || str.length() == 0;
        if (Ie.q.a.e()) {
            int iZ = z3 ? viewWidth - Re.P.Z(java.lang.Integer.valueOf(i)) : viewWidth;
            new Ie.p.a(commonUserAvatarView.a, Ge.n.a.B(str2), enumC0703c == ds.EnumC0703c.STATIC ? new Ie.p.a.a.e(iZ, iZ, iZ, iZ) : new Ie.p.a.a.d()).x(viewWidth / 2).z(android.widget.ImageView.ScaleType.CENTER).C(true).v(fVar).h(fVar).u(iZ).t(iZ).d(z2).f();
        } else {
            Ge.n nVar = Ge.n.a;
            Ge.n.i(nVar, commonUserAvatarView.a, nVar.B(str2), viewWidth / 2, true, false, android.widget.ImageView.ScaleType.CENTER, fVar, z3 ? viewWidth - Re.P.Z(java.lang.Integer.valueOf(i)) : viewWidth, z3 ? viewWidth - Re.P.Z(java.lang.Integer.valueOf(i)) : viewWidth, 0, 0, false, (kotlin.jvm.functions.Function0) null, (kotlin.jvm.functions.Function0) null, fVar, z2, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 474640, (java.lang.Object) null);
        }
        if (commonUserAvatarView.getContext() != null) {
            android.content.Context context2 = commonUserAvatarView.getContext();
            kotlin.jvm.internal.K.n(context2, "null cannot be cast to non-null type android.app.Activity");
            if (((android.app.Activity) context2).isFinishing()) {
                return;
            }
            android.content.Context context3 = commonUserAvatarView.getContext();
            kotlin.jvm.internal.K.n(context3, "null cannot be cast to non-null type android.app.Activity");
            if (((android.app.Activity) context3).isDestroyed() || !z3 || i <= 0 || i2 == -1) {
                return;
            }
            android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(viewWidth, viewWidth, android.graphics.Bitmap.Config.RGB_565);
            kotlin.jvm.internal.K.o(bitmapCreateBitmap, "createBitmap(...)");
            bitmapCreateBitmap.eraseColor(commonUserAvatarView.getResources().getColor(i2));
            Ge.e.k(commonUserAvatarView).d0(bitmapCreateBitmap).Q2(new Ge.s(viewWidth / 2.0f)).i1(commonUserAvatarView.new b());
        }
    }

    public static final Ky.N0 w(com.mihoyo.hyperion.views.CommonUserAvatarView commonUserAvatarView) {
        commonUserAvatarView.b.setImageDrawable(null);
        return Ky.N0.a;
    }

    @Override // ds.InterfaceC0705d
    public void a(@D60.l final java.lang.String str, @D60.l final ds.EnumC0703c enumC0703c, @D60.m final com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, final int i, @i.n final int i2, final boolean z, @D60.m final java.lang.String str2, final boolean z2) {
        kotlin.jvm.internal.K.p(str, "avatarId");
        kotlin.jvm.internal.K.p(enumC0703c, "avatarShowType");
        post(new java.lang.Runnable() { // from class: ds.k0
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.views.CommonUserAvatarView.p(this.a, str, i, i2, z, str2, z2, enumC0703c, verifyType);
            }
        });
    }

    public final void k() {
        addView(this.a);
        addView(this.b);
        addView(this.c);
    }

    public final void m(@D60.l final java.lang.String str, @D60.m final com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, final int i, @i.n final int i2, final boolean z, @D60.m final java.lang.String str2, final boolean z2, @D60.l final ds.EnumC0703c enumC0703c) {
        kotlin.jvm.internal.K.p(str, "avatarId");
        kotlin.jvm.internal.K.p(enumC0703c, "avatarShowType");
        post(new java.lang.Runnable() { // from class: ds.g0
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.views.CommonUserAvatarView.o(this.a, str, i, i2, z, str2, z2, enumC0703c, verifyType);
            }
        });
    }

    public final void q() {
        android.widget.ImageView imageView = this.a;
        android.view.ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        imageView.setLayoutParams(layoutParams);
        imageView.setPadding(0, 0, 0, 0);
        imageView.setImageResource(Lj.b.h.uj);
        imageView.setBackgroundResource(Lj.b.h.To);
        imageView.setScaleType(android.widget.ImageView.ScaleType.CENTER_CROP);
        this.b.setImageDrawable(null);
        Re.P.h0(this.c);
    }

    public final void r() {
        this.b.setImageDrawable(null);
    }

    public final void s(final java.lang.String str, final int i, @i.n final int i2, final boolean z, final java.lang.String str2, final boolean z2, final ds.EnumC0703c enumC0703c) {
        if (kotlin.jvm.internal.K.g(str, "default")) {
            return;
        }
        this.a.post(new java.lang.Runnable() { // from class: ds.h0
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.views.CommonUserAvatarView.u(z, this, str2, i, enumC0703c, str, z2, i2);
            }
        });
    }

    public final void v(boolean z, java.lang.String str) {
        if (z) {
            android.content.Context context = getContext();
            kotlin.jvm.internal.K.n(context, "null cannot be cast to non-null type android.app.Activity");
            if (((android.app.Activity) context).isFinishing()) {
                return;
            }
            android.content.Context context2 = getContext();
            kotlin.jvm.internal.K.n(context2, "null cannot be cast to non-null type android.app.Activity");
            if (((android.app.Activity) context2).isDestroyed()) {
                return;
            }
            if (str == null || str.length() == 0) {
                this.b.setImageDrawable(null);
            } else if (Ie.q.a.e()) {
                new Ie.p.a(this.b, str, new Ie.p.a.a.c(getViewWidth(), getViewWidth(), getViewWidth(), getViewWidth(), Ie.p.c.PLAY_GIF, Ie.p.c.STATIC)).n(new kotlin.jvm.functions.Function0() { // from class: ds.j0
                    public final java.lang.Object invoke() {
                        return com.mihoyo.hyperion.views.CommonUserAvatarView.w(this.a);
                    }
                }).g();
            } else {
                Ge.e.k(this).j0(str).i2(new com.mihoyo.hyperion.views.CommonUserAvatarView.c()).l1(this.b);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(com.mihoyo.hyperion.model.bean.Certification.VerifyType verifyType, boolean z) {
        int i;
        int viewWidth;
        int iW = Re.U0.w(getViewWidth());
        if (iW >= 0 && iW < 21) {
            i = 6;
        } else if (21 <= iW && iW < 29) {
            i = 9;
        } else if (29 > iW || iW >= 31) {
            i = (31 > iW || iW >= 40) ? (40 > iW || iW >= 60) ? (60 > iW || iW >= 70) ? (70 > iW || iW >= 91) ? (91 > iW || iW >= 141) ? 10 : 24 : 20 : 18 : 12 : 11;
        }
        int iZ = Re.P.Z(java.lang.Integer.valueOf(i));
        if (z) {
            float f2 = 1;
            viewWidth = (int) (((getViewWidth() * (f2 - this.e)) / 2) - (((getViewWidth() * this.e) * f2) / 82.0f));
        } else {
            viewWidth = 0;
        }
        android.widget.ImageView imageView = this.c;
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(iZ, iZ);
        layoutParams.gravity = 85;
        layoutParams.bottomMargin = viewWidth;
        layoutParams.rightMargin = viewWidth;
        imageView.setLayoutParams(layoutParams);
        int i2 = verifyType == null ? -1 : com.mihoyo.hyperion.views.CommonUserAvatarView.a.a[verifyType.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            Re.P.C0(this.c);
        } else {
            Re.P.h0(this.c);
        }
        this.c.setImageResource(verifyType != null ? verifyType.getSmallIcon() : 0);
    }

    public final int y(int i, kotlin.jvm.functions.Function0<java.lang.Integer> function0) {
        return i <= 0 ? ((java.lang.Number) function0.invoke()).intValue() : i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonUserAvatarView(@D60.l android.content.Context context, @D60.l android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(attributeSet, "attributes");
        android.widget.ImageView imageView = new android.widget.ImageView(getContext());
        android.widget.FrameLayout.LayoutParams layoutParams = new android.widget.FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(Lj.b.h.uj);
        imageView.setBackgroundResource(Lj.b.h.To);
        this.a = imageView;
        android.widget.ImageView imageView2 = new android.widget.ImageView(getContext());
        imageView2.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-1, -1));
        this.b = imageView2;
        this.c = new android.widget.ImageView(getContext());
        this.d = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ds.f0
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.CommonUserAvatarView.l(this.a);
            }
        });
        this.e = 0.7777778f;
        k();
    }
}
