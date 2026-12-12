package ds;

@x0.v(parameters = 1)
/* renamed from: ds.e, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class C0707e extends com.google.android.material.bottomsheet.BottomSheetDialog implements cu.a {
    public static final int b = 0;

    @D60.l
    public cu.j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0707e(@D60.l android.content.Context context, int i) {
        super(context, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.a = new cu.j();
    }

    @D60.m
    public final <T extends android.view.View> T findViewByIdCached(@D60.l cu.c cVar, int i, @D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cVar, "owner");
        kotlin.jvm.internal.K.p(cls, "viewClass");
        return (T) this.a.findViewByIdCached(cVar, i, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStart() {
        super.onStart();
        com.google.android.material.bottomsheet.BottomSheetBehavior behavior = getBehavior();
        kotlin.jvm.internal.K.o(behavior, "getBehavior(...)");
        behavior.setState(3);
        Ve.x.a.b(this);
    }
}
