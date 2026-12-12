package com.mihoyo.hyperion.views;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class ScrollTopRadioButton extends com.mihoyo.hyperion.main.views.HomeRadioButton {
    public boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollTopRadioButton(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static /* synthetic */ void j0(com.mihoyo.hyperion.views.ScrollTopRadioButton scrollTopRadioButton, boolean z, boolean z2, java.lang.String str, java.lang.String str2, int i, int i2, int i3, int i4, int i5, int i6, int i7, kotlin.jvm.functions.Function1 function1, int i8, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: radioButtonIcon");
        }
        scrollTopRadioButton.i0((i8 & 1) != 0 ? false : z, (i8 & 2) != 0 ? false : z2, (i8 & 4) != 0 ? "" : str, (i8 & 8) == 0 ? str2 : "", (i8 & 16) != 0 ? -1 : i, (i8 & 32) != 0 ? 0 : i2, (i8 & 64) != 0 ? -1 : i3, (i8 & 128) != 0 ? 0 : i4, (i8 & 256) == 0 ? i5 : 0, (i8 & 512) != 0 ? -1 : i6, (i8 & 1024) == 0 ? i7 : -1, (i8 & 2048) != 0 ? null : function1);
    }

    public final boolean getMStickState() {
        return this.w;
    }

    public final boolean h0() {
        return this.w;
    }

    public final void i0(boolean z, boolean z2, @D60.l java.lang.String str, @D60.l java.lang.String str2, int i, int i2, int i3, int i4, int i5, int i6, int i7, @D60.m kotlin.jvm.functions.Function1<? super java.lang.Boolean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(str, "mBtnContent");
        kotlin.jvm.internal.K.p(str2, "mTopBtnName");
        boolean mSelectedStatus = getMSelectedStatus();
        boolean z3 = this.w;
        int selectedImage = getSelectedImage();
        int i8 = (!mSelectedStatus || selectedImage <= 0) ? i6 : selectedImage;
        this.w = z;
        if (!z2) {
            y(str, str, i, i2, i6, i6, i7);
            com.mihoyo.hyperion.main.views.HomeRadioButton.r(this, false, 0, 0, false, 14, (java.lang.Object) null);
            return;
        }
        if (!z) {
            y(str, str, i, i2, i6, i8, i7);
            boolean z4 = mSelectedStatus && z3;
            q(true, z4 ? i5 : 0, i8, z4);
            if (function1 != null) {
                function1.invoke(java.lang.Boolean.FALSE);
                return;
            }
            return;
        }
        boolean z5 = getSelectedImage() != i3;
        y(str2, str, i3, i4, i6, i8, i7);
        boolean z6 = mSelectedStatus && !z3;
        q(true, z6 ? i4 : 0, i8, z6);
        if (function1 != null) {
            function1.invoke(java.lang.Boolean.valueOf(z5));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollTopRadioButton(@D60.l android.content.Context context, @D60.l android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(attributeSet, "attributeSet");
    }
}
