package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nCommActionBarView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommActionBarView.kt\ncom/mihoyo/hyperion/views/CommActionBarView\n+ 2 ViewCommActionBar.kt\nkotlinx/android/synthetic/main/view_comm_action_bar/view/ViewCommActionBarKt\n*L\n1#1,128:1\n14#2:129\n23#2:130\n26#2:131\n20#2:132\n8#2:133\n11#2:134\n23#2:135\n23#2:136\n26#2:137\n17#2:138\n11#2:139\n23#2:140\n26#2:141\n26#2:142\n23#2:143\n23#2:144\n11#2:145\n17#2:146\n20#2:147\n23#2:148\n23#2:149\n26#2:150\n26#2:151\n*S KotlinDebug\n*F\n+ 1 CommActionBarView.kt\ncom/mihoyo/hyperion/views/CommActionBarView\n*L\n35#1:129\n44#1:130\n47#1:131\n54#1:132\n58#1:133\n62#1:134\n66#1:135\n70#1:136\n74#1:137\n78#1:138\n81#1:139\n86#1:140\n92#1:141\n93#1:142\n101#1:143\n105#1:144\n113#1:145\n114#1:146\n115#1:147\n116#1:148\n117#1:149\n118#1:150\n119#1:151\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class CommActionBarView extends android.widget.FrameLayout {
    public static final int c = 8;

    @D60.m
    public com.mihoyo.hyperion.views.CommActionBarView.a a;

    @D60.m
    public android.view.View b;

    public interface a {

        /* renamed from: com.mihoyo.hyperion.views.CommActionBarView$a$a, reason: collision with other inner class name */
        public static final class C0089a {
            public static void a(@D60.l com.mihoyo.hyperion.views.CommActionBarView.a aVar) {
            }

            public static void b(@D60.l com.mihoyo.hyperion.views.CommActionBarView.a aVar) {
            }

            public static void c(@D60.l com.mihoyo.hyperion.views.CommActionBarView.a aVar) {
            }
        }

        void a();

        void b();

        void onBackClick();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommActionBarView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static final Ky.N0 d(com.mihoyo.hyperion.views.CommActionBarView commActionBarView) {
        nq.r.z(new nq.g0("Back", (java.lang.String) null, "ToolBar", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4090, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, false, 14, (java.lang.Object) null);
        com.mihoyo.hyperion.views.CommActionBarView.a aVar = commActionBarView.a;
        if (aVar != null) {
            aVar.onBackClick();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 e(com.mihoyo.hyperion.views.CommActionBarView commActionBarView) {
        com.mihoyo.hyperion.views.CommActionBarView.a aVar = commActionBarView.a;
        if (aVar != null) {
            aVar.b();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 f(com.mihoyo.hyperion.views.CommActionBarView commActionBarView) {
        com.mihoyo.hyperion.views.CommActionBarView.a aVar = commActionBarView.a;
        if (aVar != null) {
            aVar.a();
        }
        return Ky.N0.a;
    }

    public final void g(@i.n int i) {
        ((android.widget.ImageView) cu.l.a(this, Lj.b.j.h1, android.widget.ImageView.class)).setBackgroundTintList(android.content.res.ColorStateList.valueOf(Re.U0.f(this, i)));
    }

    public final android.widget.ImageView getBackIv() {
        return (android.widget.ImageView) cu.l.a(this, Lj.b.j.h1, android.widget.ImageView.class);
    }

    @D60.l
    public final android.widget.TextView getMenu2Tv() {
        com.mihoyo.commlib.views.text.DrawableTextView drawableTextViewA = cu.l.a(this, Lj.b.j.k1, com.mihoyo.commlib.views.text.DrawableTextView.class);
        kotlin.jvm.internal.K.o(drawableTextViewA, "<get-action_bar_menu2_tv>(...)");
        return drawableTextViewA;
    }

    @D60.l
    public final android.widget.TextView getMenuTv() {
        com.mihoyo.commlib.views.text.DrawableTextView drawableTextViewA = cu.l.a(this, Lj.b.j.o1, com.mihoyo.commlib.views.text.DrawableTextView.class);
        kotlin.jvm.internal.K.o(drawableTextViewA, "<get-action_bar_menu_tv>(...)");
        return drawableTextViewA;
    }

    @D60.l
    public final android.widget.TextView getPageInfoTv() {
        android.widget.TextView textView = (android.widget.TextView) cu.l.a(this, Lj.b.j.be, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-page_info_tv>(...)");
        return textView;
    }

    public final void h(@i.n int i) {
        int iF = Re.U0.f(this, i);
        ((android.widget.ImageView) cu.l.a(this, Lj.b.j.h1, android.widget.ImageView.class)).setBackgroundTintList(android.content.res.ColorStateList.valueOf(iF));
        ((android.widget.TextView) cu.l.a(this, Lj.b.j.be, android.widget.TextView.class)).setTextColor(iF);
        ((android.widget.TextView) cu.l.a(this, Lj.b.j.t1, android.widget.TextView.class)).setTextColor(iF);
        cu.l.a(this, Lj.b.j.o1, com.mihoyo.commlib.views.text.DrawableTextView.class).setTextColor(iF);
        androidx.core.widget.q.s(cu.l.a(this, Lj.b.j.o1, com.mihoyo.commlib.views.text.DrawableTextView.class), android.content.res.ColorStateList.valueOf(iF));
        cu.l.a(this, Lj.b.j.k1, com.mihoyo.commlib.views.text.DrawableTextView.class).setTextColor(iF);
        androidx.core.widget.q.s(cu.l.a(this, Lj.b.j.k1, com.mihoyo.commlib.views.text.DrawableTextView.class), android.content.res.ColorStateList.valueOf(iF));
    }

    public final void setActionBarBgColor(@i.n int i) {
        ((android.widget.RelativeLayout) cu.l.a(this, Lj.b.j.Ha, android.widget.RelativeLayout.class)).setBackgroundColor(Re.U0.f(this, i));
    }

    public final void setCommActionBarListener(@D60.l com.mihoyo.hyperion.views.CommActionBarView.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "listener");
        this.a = aVar;
    }

    public final void setMenu2Bg(int i) throws android.content.res.Resources.NotFoundException {
        android.graphics.drawable.Drawable drawable = getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth() / 2, drawable.getMinimumHeight() / 2);
        cu.l.a(this, Lj.b.j.k1, com.mihoyo.commlib.views.text.DrawableTextView.class).setCompoundDrawablesWithIntrinsicBounds(drawable, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null);
        cu.l.a(this, Lj.b.j.k1, com.mihoyo.commlib.views.text.DrawableTextView.class).getLeft();
    }

    public final void setMenuBg(int i) throws android.content.res.Resources.NotFoundException {
        android.graphics.drawable.Drawable drawable = getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth() / 2, drawable.getMinimumHeight() / 2);
        cu.l.a(this, Lj.b.j.o1, com.mihoyo.commlib.views.text.DrawableTextView.class).setCompoundDrawablesWithIntrinsicBounds(drawable, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null);
    }

    public final void setMenuClickEnable(boolean z) {
        cu.l.a(this, Lj.b.j.o1, com.mihoyo.commlib.views.text.DrawableTextView.class).setEnabled(z);
    }

    public final void setMenuText(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "text");
        cu.l.a(this, Lj.b.j.o1, com.mihoyo.commlib.views.text.DrawableTextView.class).setText(str);
    }

    public final void setMenuTextColor(int i) {
        cu.l.a(this, Lj.b.j.o1, com.mihoyo.commlib.views.text.DrawableTextView.class).setTextColor(getContext().getColorStateList(i));
    }

    public final void setTitleText(@D60.m java.lang.String str) {
        ((android.widget.TextView) cu.l.a(this, Lj.b.j.t1, android.widget.TextView.class)).setText(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommActionBarView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ CommActionBarView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommActionBarView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.b = android.view.LayoutInflater.from(context).inflate(Lj.b.m.w4, this);
        android.view.View viewA = cu.l.a(this, Lj.b.j.Ck, android.view.View.class);
        kotlin.jvm.internal.K.o(viewA, "<get-view_back>(...)");
        Re.P.o0(viewA, new kotlin.jvm.functions.Function0() { // from class: ds.f
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.CommActionBarView.d(this.a);
            }
        });
        com.mihoyo.commlib.views.text.DrawableTextView drawableTextViewA = cu.l.a(this, Lj.b.j.o1, com.mihoyo.commlib.views.text.DrawableTextView.class);
        kotlin.jvm.internal.K.o(drawableTextViewA, "<get-action_bar_menu_tv>(...)");
        Re.P.o0(drawableTextViewA, new kotlin.jvm.functions.Function0() { // from class: ds.g
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.CommActionBarView.e(this.a);
            }
        });
        com.mihoyo.commlib.views.text.DrawableTextView drawableTextViewA2 = cu.l.a(this, Lj.b.j.k1, com.mihoyo.commlib.views.text.DrawableTextView.class);
        kotlin.jvm.internal.K.o(drawableTextViewA2, "<get-action_bar_menu2_tv>(...)");
        Re.P.o0(drawableTextViewA2, new kotlin.jvm.functions.Function0() { // from class: ds.h
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.CommActionBarView.f(this.a);
            }
        });
    }
}
