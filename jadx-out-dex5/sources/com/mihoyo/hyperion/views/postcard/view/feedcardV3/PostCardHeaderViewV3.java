package com.mihoyo.hyperion.views.postcard.view.feedcardV3;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nPostCardHeaderViewV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostCardHeaderViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/PostCardHeaderViewV3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,126:1\n256#2,2:127\n256#2,2:129\n256#2,2:131\n256#2,2:133\n256#2,2:135\n*S KotlinDebug\n*F\n+ 1 PostCardHeaderViewV3.kt\ncom/mihoyo/hyperion/views/postcard/view/feedcardV3/PostCardHeaderViewV3\n*L\n90#1:127,2\n91#1:129,2\n93#1:131,2\n94#1:133,2\n111#1:135,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PostCardHeaderViewV3 extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int b = 8;

    @D60.l
    public final Pj.G a;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public PostCardHeaderViewV3(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final Ky.N0 H(kotlin.jvm.functions.Function0 function0) {
        function0.invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 K(js.C1066f c1066f) {
        c1066f.d().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 L(js.C1066f c1066f) {
        c1066f.d().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 M(js.C1066f c1066f) {
        c1066f.d().invoke();
        return Ky.N0.a;
    }

    public static final Ky.N0 N(js.C1066f c1066f) {
        c1066f.d().invoke();
        return Ky.N0.a;
    }

    public final void G(@D60.l final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(function0, "ivOptionClickCallback");
        androidx.appcompat.widget.AppCompatImageView appCompatImageView = this.a.b;
        kotlin.jvm.internal.K.o(appCompatImageView, "mIvOptions");
        appCompatImageView.setVisibility(0);
        androidx.appcompat.widget.AppCompatImageView appCompatImageView2 = this.a.b;
        kotlin.jvm.internal.K.o(appCompatImageView2, "mIvOptions");
        Re.P.o0(appCompatImageView2, new kotlin.jvm.functions.Function0() { // from class: js.g
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.feedcardV3.PostCardHeaderViewV3.H(function0);
            }
        });
    }

    public final void I(js.C1066f c1066f, boolean z) {
        com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfoC = c1066f.c();
        this.a.c.t();
        java.lang.String pendant = commonUserInfoC.getPendant();
        if (pendant == null || pendant.length() == 0) {
            com.mihoyo.hyperion.views.UserPortraitView userPortraitView = this.a.c;
            java.lang.String avatar = commonUserInfoC.getAvatar();
            ds.EnumC0703c enumC0703c = ds.EnumC0703c.STATIC;
            com.mihoyo.hyperion.model.bean.Certification certification = commonUserInfoC.getCertification();
            ds.InterfaceC0705d.a.a(userPortraitView, avatar, enumC0703c, certification != null ? certification.getType() : null, 1, Lj.b.f.F2, false, commonUserInfoC.getPendant(), false, 128, null);
        } else {
            com.mihoyo.hyperion.views.UserPortraitView userPortraitView2 = this.a.c;
            java.lang.String avatar2 = commonUserInfoC.getAvatar();
            ds.EnumC0703c enumC0703c2 = ds.EnumC0703c.STATIC;
            com.mihoyo.hyperion.model.bean.Certification certification2 = commonUserInfoC.getCertification();
            ds.InterfaceC0705d.a.a(userPortraitView2, avatar2, enumC0703c2, certification2 != null ? certification2.getType() : null, 1, Lj.b.f.F2, true, commonUserInfoC.getPendant(), false, 128, null);
        }
        this.a.e.setText(commonUserInfoC.getNickname());
        if (JA.P.O3(c1066f.a())) {
            android.widget.TextView textView = this.a.g;
            kotlin.jvm.internal.K.o(textView, "officicalTag");
            textView.setVisibility(8);
            com.mihoyo.sora.widget.vector.ClipLayout clipLayout = this.a.h;
            kotlin.jvm.internal.K.o(clipLayout, "officicalTagLayout");
            clipLayout.setVisibility(8);
        } else {
            android.widget.TextView textView2 = this.a.g;
            kotlin.jvm.internal.K.o(textView2, "officicalTag");
            textView2.setVisibility(0);
            com.mihoyo.sora.widget.vector.ClipLayout clipLayout2 = this.a.h;
            kotlin.jvm.internal.K.o(clipLayout2, "officicalTagLayout");
            clipLayout2.setVisibility(0);
            this.a.g.setText(c1066f.a());
        }
        if (!z) {
            this.a.d.setVisibility(8);
            return;
        }
        this.a.d.setVisibility(0);
        android.widget.ImageView imageView = this.a.d;
        ds.L0 l0 = ds.L0.a;
        com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean level_exp = commonUserInfoC.getLevel_exp();
        imageView.setImageResource(l0.a(level_exp != null ? level_exp.getLevel() : 1));
    }

    public final void J(@D60.l final js.C1066f c1066f) {
        kotlin.jvm.internal.K.p(c1066f, "postCardHeaderViewModelV3");
        I(c1066f, c1066f.b());
        com.mihoyo.hyperion.views.UserPortraitView userPortraitView = this.a.c;
        kotlin.jvm.internal.K.o(userPortraitView, "mPostCard1TvAvatar");
        Re.P.o0(userPortraitView, new kotlin.jvm.functions.Function0() { // from class: js.h
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.feedcardV3.PostCardHeaderViewV3.K(c1066f);
            }
        });
        android.widget.TextView textView = this.a.e;
        kotlin.jvm.internal.K.o(textView, "mPostCard1TvName");
        Re.P.o0(textView, new kotlin.jvm.functions.Function0() { // from class: js.i
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.feedcardV3.PostCardHeaderViewV3.L(c1066f);
            }
        });
        android.widget.ImageView imageView = this.a.d;
        kotlin.jvm.internal.K.o(imageView, "mPostCard1TvLevel");
        Re.P.o0(imageView, new kotlin.jvm.functions.Function0() { // from class: js.j
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.feedcardV3.PostCardHeaderViewV3.M(c1066f);
            }
        });
        android.widget.TextView textView2 = this.a.g;
        kotlin.jvm.internal.K.o(textView2, "officicalTag");
        Re.P.o0(textView2, new kotlin.jvm.functions.Function0() { // from class: js.k
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.postcard.view.feedcardV3.PostCardHeaderViewV3.N(c1066f);
            }
        });
    }

    public /* synthetic */ PostCardHeaderViewV3(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public PostCardHeaderViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        Pj.G gB = Pj.G.b(android.view.LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.K.o(gB, "inflate(...)");
        this.a = gB;
        setLayoutParams(new android.view.ViewGroup.MarginLayoutParams(-1, -2));
    }
}
