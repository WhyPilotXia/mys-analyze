package ns;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVillaListFooterAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VillaListFooterAdapter.kt\ncom/mihoyo/hyperion/villa/chat/base/VillaListFooterAdapter\n+ 2 ViewBindingHelper.kt\ncom/mihoyo/hyperion/kit/villa/utils/ViewBindingHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n42#2,2:79\n54#2,24:81\n1#3:105\n*S KotlinDebug\n*F\n+ 1 VillaListFooterAdapter.kt\ncom/mihoyo/hyperion/villa/chat/base/VillaListFooterAdapter\n*L\n30#1:79,2\n30#1:81,24\n*E\n"})
/* renamed from: ns.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class AbstractC1211b<VH extends androidx.recyclerview.widget.RecyclerView.F> extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F> {

    @D60.l
    public static final ns.AbstractC1211b.a f = new ns.AbstractC1211b.a(null);
    public static final int g = 8;
    public static final int h = -100;
    public boolean e;

    /* renamed from: ns.b$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public abstract int A();

    public int B(int i) {
        return 0;
    }

    public abstract void C(@D60.l VH vh, int i);

    @D60.l
    public abstract VH D(@D60.l android.view.ViewGroup viewGroup, int i);

    public final void E(boolean z) {
        this.e = z;
        notifyItemChanged(z());
    }

    public int getItemCount() {
        return A() + 1;
    }

    public int getItemViewType(int i) {
        if (i == z()) {
            return -100;
        }
        return B(i);
    }

    public void onBindViewHolder(@D60.l androidx.recyclerview.widget.RecyclerView.F f2, int i) {
        kotlin.jvm.internal.K.p(f2, "holder");
        if (f2 instanceof ns.C1210a) {
            ((ns.C1210a) f2).o(this.e);
        } else if (f2 != null) {
            C(f2, i);
        }
    }

    @D60.l
    public androidx.recyclerview.widget.RecyclerView.F onCreateViewHolder(@D60.l android.view.ViewGroup viewGroup, int i) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        if (i != -100) {
            return D(viewGroup, i);
        }
        android.view.LayoutInflater layoutInflaterFrom = android.view.LayoutInflater.from(viewGroup.getContext());
        kotlin.jvm.internal.K.o(layoutInflaterFrom, "from(...)");
        java.lang.Object objInvoke = dk.q0.class.getMethod("b", android.view.LayoutInflater.class, android.view.ViewGroup.class, java.lang.Boolean.TYPE).invoke(null, layoutInflaterFrom, viewGroup, java.lang.Boolean.FALSE);
        if (objInvoke instanceof dk.q0) {
            return new ns.C1210a((q5.b) objInvoke);
        }
        throw new android.view.InflateException("Cant inflate ViewBinding " + dk.q0.class.getName());
    }

    public final int z() {
        return getItemCount() - 1;
    }
}
