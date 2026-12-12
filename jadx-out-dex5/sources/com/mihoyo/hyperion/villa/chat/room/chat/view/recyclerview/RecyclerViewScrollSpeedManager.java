package com.mihoyo.hyperion.villa.chat.room.chat.view.recyclerview;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RecyclerViewScrollSpeedManager extends androidx.recyclerview.widget.LinearLayoutManager {

    @D60.l
    public static final com.mihoyo.hyperion.villa.chat.room.chat.view.recyclerview.RecyclerViewScrollSpeedManager.a a = new com.mihoyo.hyperion.villa.chat.room.chat.view.recyclerview.RecyclerViewScrollSpeedManager.a(null);
    public static final int b = 0;
    public static final float c = 5.0f;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public static final class b extends androidx.recyclerview.widget.s {
        public b(android.content.Context context) {
            super(context);
        }

        public float calculateSpeedPerPixel(android.util.DisplayMetrics displayMetrics) {
            kotlin.jvm.internal.K.p(displayMetrics, "displayMetrics");
            return 5.0f / displayMetrics.densityDpi;
        }

        public android.graphics.PointF computeScrollVectorForPosition(int i) {
            return super/*androidx.recyclerview.widget.RecyclerView.A*/.computeScrollVectorForPosition(i);
        }
    }

    public RecyclerViewScrollSpeedManager(@D60.m android.content.Context context) {
        super(context);
    }

    public void smoothScrollToPosition(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, @D60.l androidx.recyclerview.widget.RecyclerView.B b2, int i) {
        kotlin.jvm.internal.K.p(recyclerView, "recyclerView");
        kotlin.jvm.internal.K.p(b2, "state");
        com.mihoyo.hyperion.villa.chat.room.chat.view.recyclerview.RecyclerViewScrollSpeedManager.b bVar = new com.mihoyo.hyperion.villa.chat.room.chat.view.recyclerview.RecyclerViewScrollSpeedManager.b(recyclerView.getContext());
        bVar.setTargetPosition(i);
        startSmoothScroll(bVar);
    }

    public RecyclerViewScrollSpeedManager(@D60.m android.content.Context context, int i, boolean z) {
        super(context, i, z);
    }

    public RecyclerViewScrollSpeedManager(@D60.m android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
