package os;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nRecyclerViewSelectTouchListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclerViewSelectTouchListener.kt\ncom/mihoyo/hyperion/villa/chat/room/chat/view/recyclerview/RecyclerViewSelectTouchListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1869#2,2:68\n*S KotlinDebug\n*F\n+ 1 RecyclerViewSelectTouchListener.kt\ncom/mihoyo/hyperion/villa/chat/room/chat/view/recyclerview/RecyclerViewSelectTouchListener\n*L\n54#1:68,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b extends androidx.recyclerview.widget.RecyclerView.z {
    public static final int h = 8;

    @D60.l
    public final android.content.Context a;

    @D60.l
    public final java.util.List<java.lang.Integer> b;

    @D60.l
    public final kotlin.jvm.functions.Function0<java.lang.Boolean> c;

    @D60.l
    public final kotlin.jvm.functions.Function1<androidx.recyclerview.widget.RecyclerView.F, Ky.N0> d;
    public float e;
    public float f;
    public final int g;

    public b(@D60.l android.content.Context context, @D60.l java.util.List<java.lang.Integer> list, @D60.l kotlin.jvm.functions.Function0<java.lang.Boolean> function0, @D60.l kotlin.jvm.functions.Function1<? super androidx.recyclerview.widget.RecyclerView.F, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(list, "touchBlockWhitelist");
        kotlin.jvm.internal.K.p(function0, "isSelectable");
        kotlin.jvm.internal.K.p(function1, "onSelect");
        this.a = context;
        this.b = list;
        this.c = function0;
        this.d = function1;
        this.g = android.view.ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @D60.l
    public final android.content.Context b() {
        return this.a;
    }

    public boolean c(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, @D60.l android.view.MotionEvent motionEvent) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        kotlin.jvm.internal.K.p(motionEvent, "e");
        if (((java.lang.Boolean) this.c.invoke()).booleanValue()) {
            if (motionEvent.getAction() == 0) {
                this.e = motionEvent.getX();
                this.f = motionEvent.getY();
            } else if (motionEvent.getAction() == 1 && java.lang.Math.abs(motionEvent.getX() - this.e) < this.g && java.lang.Math.abs(motionEvent.getY() - this.f) < this.g) {
                android.view.View viewFindChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
                if (viewFindChildViewUnder == null) {
                    return super.c(recyclerView, motionEvent);
                }
                java.util.Iterator<T> it = this.b.iterator();
                while (it.hasNext()) {
                    if (Re.S0.a.h(viewFindChildViewUnder.findViewById(((java.lang.Number) it.next()).intValue()), motionEvent)) {
                        return super.c(recyclerView, motionEvent);
                    }
                }
                androidx.recyclerview.widget.RecyclerView.F childViewHolder = recyclerView.getChildViewHolder(viewFindChildViewUnder);
                if (childViewHolder == null) {
                    return super.c(recyclerView, motionEvent);
                }
                this.d.invoke(childViewHolder);
                return true;
            }
        }
        return super.c(recyclerView, motionEvent);
    }

    @D60.l
    public final kotlin.jvm.functions.Function1<androidx.recyclerview.widget.RecyclerView.F, Ky.N0> d() {
        return this.d;
    }

    @D60.l
    public final kotlin.jvm.functions.Function0<java.lang.Boolean> f() {
        return this.c;
    }
}
