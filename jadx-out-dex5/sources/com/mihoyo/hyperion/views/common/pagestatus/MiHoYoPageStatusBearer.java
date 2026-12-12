package com.mihoyo.hyperion.views.common.pagestatus;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nPageStatusBearer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageStatusBearer.kt\ncom/mihoyo/hyperion/views/common/pagestatus/MiHoYoPageStatusBearer\n+ 2 ViewCommonPageStatus.kt\nkotlinx/android/synthetic/main/view_common_page_status/view/ViewCommonPageStatusKt\n*L\n1#1,103:1\n14#2:104\n14#2:105\n17#2:106\n14#2:107\n14#2:108\n14#2:109\n17#2:110\n11#2:111\n8#2:112\n*S KotlinDebug\n*F\n+ 1 PageStatusBearer.kt\ncom/mihoyo/hyperion/views/common/pagestatus/MiHoYoPageStatusBearer\n*L\n40#1:104\n60#1:105\n62#1:106\n63#1:107\n65#1:108\n70#1:109\n71#1:110\n73#1:111\n76#1:112\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class MiHoYoPageStatusBearer extends androidx.constraintlayout.widget.ConstraintLayout implements fs.InterfaceC0942D {
    public static final int a = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public MiHoYoPageStatusBearer(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 C(com.mihoyo.hyperion.views.common.pagestatus.h hVar) {
        kotlin.jvm.functions.Function0<Ky.N0> function0F = hVar.a().f();
        if (function0F != null) {
            function0F.invoke();
        }
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fs.InterfaceC0942D
    public void h(@D60.m android.view.View view, @D60.m com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar, @D60.m com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar2) {
        if ((hVar2 instanceof com.mihoyo.hyperion.views.common.pagestatus.h.d) && (hVar instanceof com.mihoyo.hyperion.views.common.pagestatus.h.a) && (((com.mihoyo.hyperion.views.common.pagestatus.h.d) hVar2).a().g() instanceof com.mihoyo.hyperion.views.common.pagestatus.g.a)) {
            Re.P.h0(this);
            return;
        }
        Re.P.C0(this);
        if ((view instanceof fs.InterfaceC0942D) || view == null) {
            return;
        }
        Re.P.h0(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fs.InterfaceC0942D
    public void u(@D60.l final com.mihoyo.hyperion.views.common.pagestatus.h<?> hVar, @D60.l android.view.ViewGroup viewGroup, @D60.m android.view.ViewGroup.LayoutParams layoutParams) {
        kotlin.jvm.internal.K.p(hVar, "status");
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        if (getParent() == null) {
            if (layoutParams == null) {
                layoutParams = new androidx.constraintlayout.widget.ConstraintLayout.b(-1, -1);
            }
            viewGroup.addView((android.view.View) this, layoutParams);
        }
        if (hVar instanceof com.mihoyo.hyperion.views.common.pagestatus.h.d) {
            com.mihoyo.hyperion.views.common.pagestatus.h.d dVar = (com.mihoyo.hyperion.views.common.pagestatus.h.d) hVar;
            if (kotlin.jvm.internal.K.g(dVar.a().g(), com.mihoyo.hyperion.views.common.pagestatus.g.a.b)) {
                com.mihoyo.commlib.views.GlobalLoadingView globalLoadingViewA = cu.l.a(this, Lj.b.j.Sa, com.mihoyo.commlib.views.GlobalLoadingView.class);
                kotlin.jvm.internal.K.o(globalLoadingViewA, "<get-mCommonPageStatusViewLoading>(...)");
                Re.P.h0(globalLoadingViewA);
            } else {
                androidx.constraintlayout.widget.Group groupA = cu.l.a(this, Lj.b.j.ae, androidx.constraintlayout.widget.Group.class);
                kotlin.jvm.internal.K.o(groupA, "<get-pageStatusGroup>(...)");
                Re.P.h0(groupA);
                cu.l.a(this, Lj.b.j.Sa, com.mihoyo.commlib.views.GlobalLoadingView.class).g();
                com.mihoyo.hyperion.views.common.pagestatus.f fVarE = dVar.a().e();
                if (fVarE != null) {
                    fVarE.c(cu.l.a(this, Lj.b.j.Sa, com.mihoyo.commlib.views.GlobalLoadingView.class).getLoadTextView());
                }
            }
        } else {
            com.mihoyo.commlib.views.GlobalLoadingView globalLoadingViewA2 = cu.l.a(this, Lj.b.j.Sa, com.mihoyo.commlib.views.GlobalLoadingView.class);
            kotlin.jvm.internal.K.o(globalLoadingViewA2, "<get-mCommonPageStatusViewLoading>(...)");
            Re.P.h0(globalLoadingViewA2);
            androidx.constraintlayout.widget.Group groupA2 = cu.l.a(this, Lj.b.j.ae, androidx.constraintlayout.widget.Group.class);
            kotlin.jvm.internal.K.o(groupA2, "<get-pageStatusGroup>(...)");
            Re.P.C0(groupA2);
            com.mihoyo.hyperion.views.common.pagestatus.f fVarE2 = hVar.a().e();
            if (fVarE2 != null) {
                android.widget.TextView textView = (android.widget.TextView) cu.l.a(this, Lj.b.j.Ta, android.widget.TextView.class);
                kotlin.jvm.internal.K.o(textView, "<get-mCommonPageStatusViewTvEmpty>(...)");
                fVarE2.c(textView);
            }
            com.mihoyo.hyperion.views.common.pagestatus.e eVarD = hVar.a().d();
            if (eVarD != null) {
                android.widget.ImageView imageView = (android.widget.ImageView) cu.l.a(this, Lj.b.j.Ra, android.widget.ImageView.class);
                kotlin.jvm.internal.K.o(imageView, "<get-mCommonPageStatusViewIvImage>(...)");
                eVarD.e(imageView);
            }
        }
        Re.P.o0(this, new kotlin.jvm.functions.Function0() { // from class: fs.C
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.common.pagestatus.MiHoYoPageStatusBearer.C(hVar);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public MiHoYoPageStatusBearer(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ MiHoYoPageStatusBearer(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @kz.j
    public MiHoYoPageStatusBearer(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        android.view.LayoutInflater.from(context).inflate(Lj.b.m.B4, (android.view.ViewGroup) this);
        cu.l.a(this, Lj.b.j.Sa, com.mihoyo.commlib.views.GlobalLoadingView.class).setAutoAttachHost(false);
    }
}
