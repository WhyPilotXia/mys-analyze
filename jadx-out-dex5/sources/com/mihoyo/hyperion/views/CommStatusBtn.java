package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CommStatusBtn extends androidx.appcompat.widget.AppCompatButton {

    @D60.l
    public static final com.mihoyo.hyperion.views.CommStatusBtn.a b = new com.mihoyo.hyperion.views.CommStatusBtn.a(null);
    public static final int c = 8;

    @D60.l
    public static final java.lang.String d = "blue_link_third";

    @D60.l
    public static final java.lang.String e = "blue_login_btn";

    @D60.l
    public static final java.lang.String f = "blue_postdetail_del_dialog";

    @D60.l
    public java.lang.String a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommStatusBtn(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static /* synthetic */ void b(com.mihoyo.hyperion.views.CommStatusBtn commStatusBtn, boolean z, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = commStatusBtn.a;
        }
        commStatusBtn.a(z, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "uiType");
        setEnabled(z);
        setClickable(z);
        setTextColor(Re.U0.f(this, Lj.b.f.sk));
        setGravity(17);
        setBackground(getContext().getDrawable(Lj.b.h.I1));
        setAlpha(z ? 1.0f : 0.4f);
    }

    public final void setBtnUIType(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "type");
        this.a = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public CommStatusBtn(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ CommStatusBtn(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public CommStatusBtn(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = d;
        b(this, isEnabled(), null, 2, null);
    }
}
