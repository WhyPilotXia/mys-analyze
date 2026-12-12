package com.mihoyo.reactlibrary.view;

@Ky.l(message = "old architecture is deprecated")
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MHYReactRootView extends com.facebook.react.ReactRootView {
    public volatile boolean a;
    public volatile boolean b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public MHYReactRootView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void removeAllViews() {
        if (this.a) {
            this.a = false;
        } else {
            super/*android.view.ViewGroup*/.removeAllViews();
        }
    }

    public final void setBlockRemoveAllViews(boolean z) {
        this.a = z;
    }

    public final void setBlockRestId(boolean z) {
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setId(int i) {
        if (this.b && i == -1) {
            this.b = false;
        } else {
            super/*android.view.View*/.setId(i);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public MHYReactRootView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ MHYReactRootView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public MHYReactRootView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
    }
}
