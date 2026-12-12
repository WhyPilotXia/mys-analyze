package os;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nRecyclerViewOutsideTouchListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclerViewOutsideTouchListener.kt\ncom/mihoyo/hyperion/villa/chat/room/chat/view/recyclerview/RecyclerViewOutsideTouchListener\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1869#2,2:47\n*S KotlinDebug\n*F\n+ 1 RecyclerViewOutsideTouchListener.kt\ncom/mihoyo/hyperion/villa/chat/room/chat/view/recyclerview/RecyclerViewOutsideTouchListener\n*L\n32#1:47,2\n*E\n"})
/* renamed from: os.a, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1415a extends androidx.recyclerview.widget.RecyclerView.z {
    public static final int d = 8;

    @D60.l
    public final java.util.List<java.lang.Integer> a;

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> b;
    public final int c;

    public C1415a(@D60.l java.util.List<java.lang.Integer> list, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(list, "touchBlockWhitelist");
        kotlin.jvm.internal.K.p(function0, "onOutsideTouchEvent");
        this.a = list;
        this.b = function0;
        this.c = android.view.ViewConfiguration.getLongPressTimeout();
    }

    public boolean c(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, @D60.l android.view.MotionEvent motionEvent) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        kotlin.jvm.internal.K.p(motionEvent, "e");
        if (motionEvent.getAction() == 1) {
            android.view.View viewFindChildViewUnder = recyclerView.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            java.util.Iterator<T> it = this.a.iterator();
            while (it.hasNext()) {
                if (Re.S0.a.h(viewFindChildViewUnder != null ? viewFindChildViewUnder.findViewById(((java.lang.Number) it.next()).intValue()) : null, motionEvent)) {
                    return super.c(recyclerView, motionEvent);
                }
            }
            if (motionEvent.getEventTime() - motionEvent.getDownTime() <= this.c) {
                this.b.invoke();
            }
        }
        return super.c(recyclerView, motionEvent);
    }
}
