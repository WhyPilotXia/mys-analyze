package com.mihoyo.hyperion.views.common;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class PostCommentDisLikeView extends com.mihoyo.hyperion.views.common.CommentDislikeView {
    public static final int f = 8;
    public boolean e;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public PostCommentDisLikeView(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    @Override // com.mihoyo.hyperion.views.common.CommentDislikeView
    public int getDislikeImageDrawableId() {
        return this.e ? al.f1.h.Xp : al.f1.h.N5;
    }

    @Override // com.mihoyo.hyperion.views.common.CommentDislikeView
    public int getGifDrawableId() {
        return 0;
    }

    @Override // com.mihoyo.hyperion.views.common.CommentDislikeView
    public int getNormalImageDrawableId() {
        return this.e ? al.f1.h.Yp : al.f1.h.M5;
    }

    public final boolean getUseLatestPostAssets() {
        return this.e;
    }

    public final void setUseLatestPostAssets(boolean z) {
        this.e = z;
    }

    public /* synthetic */ PostCommentDisLikeView(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public PostCommentDisLikeView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
    }
}
