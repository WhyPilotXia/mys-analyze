package com.mihoyo.hyperion.views.recyclerview;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nFootView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FootView.kt\ncom/mihoyo/hyperion/views/recyclerview/FootView\n+ 2 ItemListFooter.kt\nkotlinx/android/synthetic/main/item_list_footer/view/ItemListFooterKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n23#2:89\n23#2:91\n1#3:90\n*S KotlinDebug\n*F\n+ 1 FootView.kt\ncom/mihoyo/hyperion/views/recyclerview/FootView\n*L\n53#1:89\n68#1:91\n*E\n"})
@android.annotation.SuppressLint({"ViewConstructor"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FootView extends android.widget.ViewFlipper {
    public static final int d = 8;

    @D60.l
    public final kotlin.Lazy a;

    @D60.l
    public final kotlin.Lazy b;

    @D60.l
    public java.lang.String c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FootView(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static /* synthetic */ void e(com.mihoyo.hyperion.views.recyclerview.FootView footView, java.lang.String str, java.lang.String str2, boolean z, com.mihoyo.hyperion.views.recyclerview.a.b bVar, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 8) != 0) {
            bVar = null;
        }
        footView.d(str, str2, z, bVar);
    }

    public static final void f(com.mihoyo.hyperion.views.recyclerview.FootView footView, boolean z, java.lang.String str, java.lang.String str2, com.mihoyo.hyperion.views.recyclerview.a.b bVar) {
        ((com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView) cu.l.a(footView, Lj.b.j.S5, com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.class)).setEnabled(z);
        footView.c = str;
        ks.d dVar = ks.d.a;
        if (kotlin.jvm.internal.K.g(str, dVar.c())) {
            footView.setDisplayedChild(0);
        } else if (kotlin.jvm.internal.K.g(str, dVar.b())) {
            footView.setDisplayedChild(1);
            java.lang.CharSequence defaultEndText = footView.getDefaultEndText();
            android.widget.TextView endTextView = footView.getEndTextView();
            int length = str2.length();
            java.lang.CharSequence charSequence = str2;
            if (length == 0) {
                charSequence = defaultEndText;
            }
            endTextView.setText(charSequence);
        } else if (kotlin.jvm.internal.K.g(str, dVar.a())) {
            footView.setDisplayedChild(2);
            ((com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView) cu.l.a(footView, Lj.b.j.S5, com.mihoyo.hyperion.views.common.pagestatus.CommonPageStatusView.class)).s(Ds.c.a.c(), str2, true);
        } else if (kotlin.jvm.internal.K.g(str, dVar.d())) {
            footView.setDisplayedChild(3);
        }
        if (bVar != null) {
            bVar.footViewRenderComplete(footView.c);
        }
    }

    public static final java.lang.CharSequence g(com.mihoyo.hyperion.views.recyclerview.FootView footView) {
        return footView.getEndTextView().getText();
    }

    private final java.lang.CharSequence getDefaultEndText() {
        return (java.lang.CharSequence) this.b.getValue();
    }

    private final android.widget.TextView getEndTextView() {
        return (android.widget.TextView) this.a.getValue();
    }

    public static final android.widget.TextView h(com.mihoyo.hyperion.views.recyclerview.FootView footView) {
        return (android.widget.TextView) footView.findViewById(Lj.b.j.V5);
    }

    public final void d(@D60.l final java.lang.String str, @D60.l final java.lang.String str2, final boolean z, @D60.m final com.mihoyo.hyperion.views.recyclerview.a.b bVar) {
        kotlin.jvm.internal.K.p(str, "type");
        kotlin.jvm.internal.K.p(str2, "desc");
        post(new java.lang.Runnable() { // from class: ks.c
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.views.recyclerview.FootView.f(this.a, z, str, str2, bVar);
            }
        });
    }

    @D60.l
    public final java.lang.String getFootType() {
        return this.c;
    }

    public final void i() {
        rq.H.z.e(this);
        Vm.k.o.b(this);
        setMeasureAllChildren(false);
        setLayoutParams(new android.widget.FrameLayout.LayoutParams(-1, -2, 17));
    }

    public final void setDefaultLoadMore(boolean z) {
        if (z) {
            this.c = ks.d.a.c();
        } else {
            this.c = ks.d.a.d();
            setDisplayedChild(3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FootView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ks.a
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.recyclerview.FootView.h(this.a);
            }
        });
        this.b = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ks.b
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.views.recyclerview.FootView.g(this.a);
            }
        });
        this.c = ks.d.a.d();
        i();
    }
}
