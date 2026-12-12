package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PostCommentLikeView extends com.mihoyo.hyperion.views.common.CommonLikeView {
    public static final int H = 8;
    public boolean G;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PostCommentLikeView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    @Override // com.mihoyo.hyperion.views.common.CommonLikeView
    public int getGifDrawableId() {
        if (this.G) {
            return 0;
        }
        return al.f1.h.O5;
    }

    @Override // com.mihoyo.hyperion.views.common.CommonLikeView
    public boolean getGifSpeed() {
        return false;
    }

    @Override // com.mihoyo.hyperion.views.common.CommonLikeView
    public int getNormalImageDrawableId() {
        return this.G ? al.f1.h.as : al.f1.h.P5;
    }

    @Override // com.mihoyo.hyperion.views.common.CommonLikeView
    public int getSelectedImageDrawableId() {
        return this.G ? al.f1.h.bs : al.f1.h.Q5;
    }

    @Override // com.mihoyo.hyperion.views.common.CommonLikeView
    public int getTextAppearance() {
        return al.f1.s.sb;
    }

    @Override // com.mihoyo.hyperion.views.common.CommonLikeView
    public int getTextColorId() {
        return this.G ? al.f1.f.ul : al.f1.f.tl;
    }

    public final boolean getUseLatestPostAssets() {
        return this.G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setUseLatestPostAssets(boolean z) {
        this.G = z;
        setTextColor(getContext().getColorStateList(getTextColorId()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PostCommentLikeView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ PostCommentLikeView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PostCommentLikeView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
    }
}
