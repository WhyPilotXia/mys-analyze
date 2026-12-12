package com.mihoyo.hyperion.views.postcard.view.feedcardV3;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CardHorizontalImage1ViewV3 extends com.mihoyo.hyperion.views.postcard.view.feedcardV3.MarkedImageViewV3 {
    public static final int e = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage1ViewV3(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        d();
    }

    public final void d() {
        setLayoutParams(new android.widget.LinearLayout.LayoutParams(-1, -1));
    }

    public final void i(@D60.l com.mihoyo.hyperion.views.postcard.bean.PostCardImageViewModel postCardImageViewModel) {
        kotlin.jvm.internal.K.p(postCardImageViewModel, "postCardImageViewModel");
        e(postCardImageViewModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage1ViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        d();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHorizontalImage1ViewV3(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        d();
    }
}
