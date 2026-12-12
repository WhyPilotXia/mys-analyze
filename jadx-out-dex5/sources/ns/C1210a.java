package ns;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVillaListFooterAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VillaListFooterAdapter.kt\ncom/mihoyo/hyperion/villa/chat/base/VillaFooterViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,78:1\n256#2,2:79\n256#2,2:81\n256#2,2:83\n256#2,2:85\n256#2,2:87\n256#2,2:89\n*S KotlinDebug\n*F\n+ 1 VillaListFooterAdapter.kt\ncom/mihoyo/hyperion/villa/chat/base/VillaFooterViewHolder\n*L\n69#1:79,2\n70#1:81,2\n71#1:83,2\n73#1:85,2\n74#1:87,2\n75#1:89,2\n*E\n"})
/* renamed from: ns.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1210a extends androidx.recyclerview.widget.RecyclerView.F {
    public static final int b = 8;

    @D60.l
    public final dk.q0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1210a(@D60.l dk.q0 q0Var) {
        super(q0Var.a());
        kotlin.jvm.internal.K.p(q0Var, "binding");
        this.a = q0Var;
    }

    public final void o(boolean z) {
        if (z) {
            android.widget.TextView textView = this.a.d;
            kotlin.jvm.internal.K.o(textView, "tvMessage");
            textView.setVisibility(8);
            android.widget.ProgressBar progressBar = this.a.c;
            kotlin.jvm.internal.K.o(progressBar, "pbLoading");
            progressBar.setVisibility(8);
            android.widget.TextView textView2 = this.a.b;
            kotlin.jvm.internal.K.o(textView2, "endText");
            textView2.setVisibility(0);
            return;
        }
        android.widget.TextView textView3 = this.a.d;
        kotlin.jvm.internal.K.o(textView3, "tvMessage");
        textView3.setVisibility(0);
        android.widget.ProgressBar progressBar2 = this.a.c;
        kotlin.jvm.internal.K.o(progressBar2, "pbLoading");
        progressBar2.setVisibility(0);
        android.widget.TextView textView4 = this.a.b;
        kotlin.jvm.internal.K.o(textView4, "endText");
        textView4.setVisibility(8);
    }
}
