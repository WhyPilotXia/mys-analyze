package com.mihoyo.hyperion.views.postcard.view;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPostCardHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostCardHeaderView.kt\ncom/mihoyo/hyperion/views/postcard/view/PostCardHeaderView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,140:1\n256#2,2:141\n256#2,2:143\n256#2,2:145\n*S KotlinDebug\n*F\n+ 1 PostCardHeaderView.kt\ncom/mihoyo/hyperion/views/postcard/view/PostCardHeaderView\n*L\n98#1:141,2\n100#1:143,2\n121#1:145,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PostCardHeaderView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;

    @D60.l
    public final Pj.F a;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public PostCardHeaderView(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Ky.N0 J(kotlin.jvm.functions.Function0 function0) {
        function0.invoke();
        return Ky.N0.a;
    }

    private final void L(com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfo) {
        com.mihoyo.hyperion.views.SandBoxLabel.e(this.a.j, false, commonUserInfo.isShowingMissing(), 1, null);
    }

    public static final Ky.N0 N(is.l lVar) {
        lVar.e().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 O(is.l lVar) {
        lVar.e().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 P(is.l lVar) {
        lVar.e().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 Q(is.l lVar) {
        lVar.e().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 R(is.l lVar) {
        lVar.e().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 S(is.l lVar) {
        lVar.e().invoke();
        return Ky.N0.a;
    }

    public final void I(@D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "ivOptionClickCallback");
        androidx.appcompat.widget.AppCompatImageView appCompatImageView = this.a.b;
        kotlin.jvm.internal.K.o(appCompatImageView, "mIvOptions");
        appCompatImageView.setVisibility(0);
        androidx.appcompat.widget.AppCompatImageView appCompatImageView2 = this.a.b;
        kotlin.jvm.internal.K.o(appCompatImageView2, "mIvOptions");
        Re.P.o0(appCompatImageView2, new kotlin.jvm.functions.Function0() { // from class: is.e
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.PostCardHeaderView.J(function0);
            }
        });
    }

    public final void K(is.l lVar, boolean z) {
        com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfoD = lVar.d();
        this.a.c.t();
        java.lang.String pendant = commonUserInfoD.getPendant();
        if (pendant == null || pendant.length() == 0) {
            com.mihoyo.hyperion.views.UserPortraitView userPortraitView = this.a.c;
            java.lang.String avatar = commonUserInfoD.getAvatar();
            ds.EnumC0703c enumC0703c = ds.EnumC0703c.STATIC;
            com.mihoyo.hyperion.model.bean.Certification certification = commonUserInfoD.getCertification();
            ds.InterfaceC0705d.a.a(userPortraitView, avatar, enumC0703c, certification != null ? certification.getType() : null, 1, Lj.b.f.F2, false, commonUserInfoD.getPendant(), false, 128, null);
        } else {
            com.mihoyo.hyperion.views.UserPortraitView userPortraitView2 = this.a.c;
            java.lang.String avatar2 = commonUserInfoD.getAvatar();
            ds.EnumC0703c enumC0703c2 = ds.EnumC0703c.STATIC;
            com.mihoyo.hyperion.model.bean.Certification certification2 = commonUserInfoD.getCertification();
            ds.InterfaceC0705d.a.a(userPortraitView2, avatar2, enumC0703c2, certification2 != null ? certification2.getType() : null, 1, Lj.b.f.F2, true, commonUserInfoD.getPendant(), false, 128, null);
        }
        this.a.e.setText(commonUserInfoD.getNickname());
        if (JA.P.O3(lVar.a())) {
            android.widget.TextView textView = this.a.i;
            kotlin.jvm.internal.K.o(textView, "officicalTag");
            textView.setVisibility(8);
        } else {
            android.widget.TextView textView2 = this.a.i;
            kotlin.jvm.internal.K.o(textView2, "officicalTag");
            textView2.setVisibility(0);
            this.a.i.setText(lVar.a());
        }
        if (!z) {
            this.a.d.setVisibility(8);
            return;
        }
        this.a.d.setVisibility(0);
        android.widget.ImageView imageView = this.a.d;
        ds.L0 l0 = ds.L0.a;
        com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean level_exp = commonUserInfoD.getLevel_exp();
        imageView.setImageResource(l0.a(level_exp != null ? level_exp.getLevel() : 1));
    }

    public final void M(@D60.l final is.l lVar) {
        kotlin.jvm.internal.K.p(lVar, "postCardHeaderViewModel");
        K(lVar, lVar.b());
        L(lVar.d());
        this.a.f.setText(lVar.c());
        com.mihoyo.hyperion.views.UserPortraitView userPortraitView = this.a.c;
        kotlin.jvm.internal.K.o(userPortraitView, "mPostCard1TvAvatar");
        Re.P.o0(userPortraitView, new kotlin.jvm.functions.Function0() { // from class: is.f
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.PostCardHeaderView.N(lVar);
            }
        });
        android.widget.TextView textView = this.a.i;
        kotlin.jvm.internal.K.o(textView, "officicalTag");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: is.g
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.PostCardHeaderView.O(lVar);
            }
        });
        android.widget.TextView textView2 = this.a.e;
        kotlin.jvm.internal.K.o(textView2, "mPostCard1TvName");
        Re.P.o0(textView2, new kotlin.jvm.functions.Function0() { // from class: is.h
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.PostCardHeaderView.P(lVar);
            }
        });
        android.widget.ImageView imageView = this.a.d;
        kotlin.jvm.internal.K.o(imageView, "mPostCard1TvLevel");
        Re.P.o0(imageView, new kotlin.jvm.functions.Function0() { // from class: is.i
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.PostCardHeaderView.Q(lVar);
            }
        });
        android.widget.TextView textView3 = this.a.f;
        kotlin.jvm.internal.K.o(textView3, "mPostCard1TvTime");
        Re.P.o0(textView3, new kotlin.jvm.functions.Function0() { // from class: is.j
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.PostCardHeaderView.R(lVar);
            }
        });
        android.widget.TextView textView4 = this.a.i;
        kotlin.jvm.internal.K.o(textView4, "officicalTag");
        Re.P.o0(textView4, new kotlin.jvm.functions.Function0() { // from class: is.k
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.PostCardHeaderView.S(lVar);
            }
        });
    }

    public /* synthetic */ PostCardHeaderView(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public PostCardHeaderView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.F fB = Pj.F.b(android.view.LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.K.o(fB, "inflate(...)");
        this.a = fB;
        setLayoutParams(new android.view.ViewGroup.MarginLayoutParams(-1, -2));
    }
}
