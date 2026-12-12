package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nSingleLineTagView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleLineTagView.kt\ncom/mihoyo/hyperion/views/common/SingleLineTagView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ViewBindingHelper.kt\ncom/mihoyo/hyperion/utils/ViewBindingHelperKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,50:1\n1869#2,2:51\n37#3,2:53\n63#3,24:55\n37#3,2:79\n63#3,24:81\n256#4,2:105\n256#4,2:107\n*S KotlinDebug\n*F\n+ 1 SingleLineTagView.kt\ncom/mihoyo/hyperion/views/common/SingleLineTagView\n*L\n23#1:51,2\n41#1:53,2\n41#1:55,24\n45#1:79,2\n45#1:81,24\n46#1:105,2\n47#1:107,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SingleLineTagView extends android.widget.LinearLayout {
    public static final int a = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public SingleLineTagView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public final void a(boolean z, @D60.l java.util.List<java.lang.String> list) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.K.p(list, "tags");
        removeAllViews();
        if (z) {
            android.widget.LinearLayout linearLayoutA = c().a();
            kotlin.jvm.internal.K.o(linearLayoutA, "getRoot(...)");
            addView(linearLayoutA);
        }
        for (java.lang.String str : list) {
            if (getChildCount() % 2 != 0) {
                addView(d());
            }
            dk.V0 v0B = b();
            v0B.d.setText(str);
            addView(v0B.a());
        }
    }

    public final dk.V0 b() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        android.view.LayoutInflater layoutInflaterFrom = android.view.LayoutInflater.from(getContext());
        kotlin.jvm.internal.K.o(layoutInflaterFrom, "from(...)");
        java.lang.Object objInvoke = dk.V0.class.getMethod("b", android.view.LayoutInflater.class, android.view.ViewGroup.class, java.lang.Boolean.TYPE).invoke(null, layoutInflaterFrom, this, java.lang.Boolean.FALSE);
        if (!(objInvoke instanceof dk.V0)) {
            throw new android.view.InflateException("Cant inflate ViewBinding " + dk.V0.class.getName());
        }
        dk.V0 v0 = (q5.b) objInvoke;
        android.widget.ImageView imageView = v0.b;
        kotlin.jvm.internal.K.o(imageView, "ivDelete");
        imageView.setVisibility(8);
        android.widget.Space space = v0.c;
        kotlin.jvm.internal.K.o(space, "spaceRight");
        space.setVisibility(0);
        return v0;
    }

    public final dk.O0 c() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        android.view.LayoutInflater layoutInflaterFrom = android.view.LayoutInflater.from(getContext());
        kotlin.jvm.internal.K.o(layoutInflaterFrom, "from(...)");
        java.lang.Object objInvoke = dk.O0.class.getMethod("b", android.view.LayoutInflater.class, android.view.ViewGroup.class, java.lang.Boolean.TYPE).invoke(null, layoutInflaterFrom, this, java.lang.Boolean.FALSE);
        if (objInvoke instanceof dk.O0) {
            return (q5.b) objInvoke;
        }
        throw new android.view.InflateException("Cant inflate ViewBinding " + dk.O0.class.getName());
    }

    public final android.widget.Space d() {
        android.widget.Space space = new android.widget.Space(getContext());
        space.setLayoutParams(new android.widget.LinearLayout.LayoutParams(Re.P.Z(6), 1));
        return space;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public SingleLineTagView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ SingleLineTagView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public SingleLineTagView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
    }
}
