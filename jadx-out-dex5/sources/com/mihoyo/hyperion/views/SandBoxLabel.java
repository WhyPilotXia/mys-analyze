package com.mihoyo.hyperion.views;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nSandBoxLabel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SandBoxLabel.kt\ncom/mihoyo/hyperion/views/SandBoxLabel\n+ 2 SandBoxLayout.kt\nkotlinx/android/synthetic/main/sand_box_layout/view/SandBoxLayoutKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,74:1\n8#2:75\n11#2:76\n8#2:77\n11#2:80\n8#2:83\n11#2:86\n8#2:89\n11#2:92\n8#2:95\n11#2:98\n8#2:105\n11#2:108\n8#2:111\n11#2:114\n256#3,2:78\n256#3,2:81\n256#3,2:84\n256#3,2:87\n256#3,2:90\n256#3,2:93\n256#3,2:96\n256#3,2:99\n256#3,2:101\n256#3,2:103\n256#3,2:106\n256#3,2:109\n256#3,2:112\n256#3,2:115\n*S KotlinDebug\n*F\n+ 1 SandBoxLabel.kt\ncom/mihoyo/hyperion/views/SandBoxLabel\n*L\n24#1:75\n25#1:76\n26#1:77\n27#1:80\n36#1:83\n37#1:86\n41#1:89\n42#1:92\n44#1:95\n45#1:98\n66#1:105\n67#1:108\n69#1:111\n70#1:114\n26#1:78,2\n27#1:81,2\n36#1:84,2\n37#1:87,2\n41#1:90,2\n42#1:93,2\n44#1:96,2\n45#1:99,2\n54#1:101,2\n56#1:103,2\n66#1:106,2\n67#1:109,2\n69#1:112,2\n70#1:115,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SandBoxLabel extends android.widget.LinearLayout {
    public static final int a = 0;

    /* JADX WARN: Illegal instructions before constructor call */
    @kz.j
    public SandBoxLabel(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.util.AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static /* synthetic */ void e(com.mihoyo.hyperion.views.SandBoxLabel sandBoxLabel, boolean z, boolean z2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        sandBoxLabel.d(z, z2);
    }

    public final void a(boolean z) {
        if (com.mihoyo.hyperion.manager.AppConfig.get().getReplyShowReviewStatus()) {
            androidx.appcompat.widget.AppCompatImageView appCompatImageViewA = cu.l.a(this, Lj.b.j.Qf, androidx.appcompat.widget.AppCompatImageView.class);
            kotlin.jvm.internal.K.o(appCompatImageViewA, "<get-reviewStateImageView>(...)");
            appCompatImageViewA.setVisibility(z ? 0 : 8);
            android.widget.TextView textView = (android.widget.TextView) cu.l.a(this, Lj.b.j.Rf, android.widget.TextView.class);
            kotlin.jvm.internal.K.o(textView, "<get-reviewStateTextView>(...)");
            textView.setVisibility(z ? 0 : 8);
            return;
        }
        androidx.appcompat.widget.AppCompatImageView appCompatImageViewA2 = cu.l.a(this, Lj.b.j.Qf, androidx.appcompat.widget.AppCompatImageView.class);
        kotlin.jvm.internal.K.o(appCompatImageViewA2, "<get-reviewStateImageView>(...)");
        appCompatImageViewA2.setVisibility(8);
        android.widget.TextView textView2 = (android.widget.TextView) cu.l.a(this, Lj.b.j.Rf, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView2, "<get-reviewStateTextView>(...)");
        textView2.setVisibility(8);
    }

    public final void b(boolean z) {
        if (com.mihoyo.hyperion.manager.AppConfig.get().getReplyShowReviewStatus()) {
            setVisibility(z ? 0 : 8);
        } else {
            setVisibility(8);
        }
        a(z);
    }

    public final void c(int i, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "stateText");
        cu.l.a(this, Lj.b.j.Qf, androidx.appcompat.widget.AppCompatImageView.class).setImageResource(i);
        ((android.widget.TextView) cu.l.a(this, Lj.b.j.Rf, android.widget.TextView.class)).setText(str);
        androidx.appcompat.widget.AppCompatImageView appCompatImageViewA = cu.l.a(this, Lj.b.j.Qf, androidx.appcompat.widget.AppCompatImageView.class);
        kotlin.jvm.internal.K.o(appCompatImageViewA, "<get-reviewStateImageView>(...)");
        appCompatImageViewA.setVisibility(0);
        android.widget.TextView textView = (android.widget.TextView) cu.l.a(this, Lj.b.j.Rf, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView, "<get-reviewStateTextView>(...)");
        textView.setVisibility(0);
    }

    public final void d(boolean z, boolean z2) {
        if (z) {
            androidx.appcompat.widget.AppCompatImageView appCompatImageViewA = cu.l.a(this, Lj.b.j.Qf, androidx.appcompat.widget.AppCompatImageView.class);
            kotlin.jvm.internal.K.o(appCompatImageViewA, "<get-reviewStateImageView>(...)");
            appCompatImageViewA.setVisibility(z2 ? 0 : 8);
            android.widget.TextView textView = (android.widget.TextView) cu.l.a(this, Lj.b.j.Rf, android.widget.TextView.class);
            kotlin.jvm.internal.K.o(textView, "<get-reviewStateTextView>(...)");
            textView.setVisibility(z2 ? 0 : 8);
            return;
        }
        if (com.mihoyo.hyperion.manager.AppConfig.get().getPublishShowReviewStatus()) {
            androidx.appcompat.widget.AppCompatImageView appCompatImageViewA2 = cu.l.a(this, Lj.b.j.Qf, androidx.appcompat.widget.AppCompatImageView.class);
            kotlin.jvm.internal.K.o(appCompatImageViewA2, "<get-reviewStateImageView>(...)");
            appCompatImageViewA2.setVisibility(z2 ? 0 : 8);
            android.widget.TextView textView2 = (android.widget.TextView) cu.l.a(this, Lj.b.j.Rf, android.widget.TextView.class);
            kotlin.jvm.internal.K.o(textView2, "<get-reviewStateTextView>(...)");
            textView2.setVisibility(z2 ? 0 : 8);
            return;
        }
        androidx.appcompat.widget.AppCompatImageView appCompatImageViewA3 = cu.l.a(this, Lj.b.j.Qf, androidx.appcompat.widget.AppCompatImageView.class);
        kotlin.jvm.internal.K.o(appCompatImageViewA3, "<get-reviewStateImageView>(...)");
        appCompatImageViewA3.setVisibility(8);
        android.widget.TextView textView3 = (android.widget.TextView) cu.l.a(this, Lj.b.j.Rf, android.widget.TextView.class);
        kotlin.jvm.internal.K.o(textView3, "<get-reviewStateTextView>(...)");
        textView3.setVisibility(8);
    }

    public /* synthetic */ SandBoxLabel(android.content.Context context, android.util.AttributeSet attributeSet, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public SandBoxLabel(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        android.view.View.inflate(context, Lj.b.m.C3, this);
    }
}
