package com.mihoyo.hyperion.views;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VerticalWheelView extends android.widget.FrameLayout {
    public static final int h = 8;

    @D60.l
    public final androidx.recyclerview.widget.RecyclerView a;

    @D60.l
    public final androidx.recyclerview.widget.LinearLayoutManager b;

    @D60.l
    public final ds.P0 c;

    @D60.l
    public final androidx.recyclerview.widget.t d;

    @D60.m
    public kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> e;
    public int f;
    public boolean g;

    public static final class a extends androidx.recyclerview.widget.RecyclerView.t {
        public a() {
        }

        public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView recyclerView, int i) {
            android.view.View viewH;
            int childAdapterPosition;
            kotlin.jvm.internal.K.p(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0 || (viewH = com.mihoyo.hyperion.views.VerticalWheelView.this.d.h(com.mihoyo.hyperion.views.VerticalWheelView.this.b)) == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(viewH)) == -1) {
                return;
            }
            com.mihoyo.hyperion.views.VerticalWheelView.this.c.D(childAdapterPosition);
            java.lang.String strZ = com.mihoyo.hyperion.views.VerticalWheelView.this.c.z(childAdapterPosition);
            if (strZ == null) {
                strZ = "";
            }
            kotlin.jvm.functions.Function2 function2 = com.mihoyo.hyperion.views.VerticalWheelView.this.e;
            if (function2 != null) {
                function2.invoke(java.lang.Integer.valueOf(childAdapterPosition), strZ);
            }
        }
    }

    public static final class b extends androidx.recyclerview.widget.t {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public VerticalWheelView(@D60.l android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public static final void h(com.mihoyo.hyperion.views.VerticalWheelView verticalWheelView, int i) {
        int itemCount = verticalWheelView.c.getItemCount();
        if (itemCount <= 0) {
            return;
        }
        int I = uz.u.I(i, 0, itemCount - 1);
        verticalWheelView.b.scrollToPositionWithOffset(I, 0);
        verticalWheelView.c.D(I);
    }

    public final void f() {
        int i;
        android.view.View childAt = this.a.getChildAt(0);
        if (childAt == null) {
            return;
        }
        int height = childAt.getHeight();
        int height2 = getHeight();
        if (height <= 0 || height2 <= 0 || (i = (height2 - height) / 2) <= 0) {
            return;
        }
        this.a.setPadding(0, i, 0, i);
        this.a.setClipToPadding(false);
    }

    public final void g(final int i) {
        post(new java.lang.Runnable() { // from class: ds.O0
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.views.VerticalWheelView.h(this.a, i);
            }
        });
    }

    public final int getCurrentIndex() {
        return this.c.A();
    }

    public final void i(@D60.l java.util.List<java.lang.String> list, int i) {
        kotlin.jvm.internal.K.p(list, "items");
        this.c.E(list);
        this.g = true;
        this.f = i;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.g) {
            f();
            int i5 = this.f;
            int itemCount = this.c.getItemCount();
            if (i5 >= 0) {
                this.g = false;
                int I = uz.u.I(i5, 0, itemCount - 1);
                this.b.scrollToPositionWithOffset(I, 0);
                this.d.b(this.a);
                this.c.D(I);
            }
        }
    }

    public final void setCurrentIndex(int i) {
        g(i);
    }

    public final void setOnItemSelectedListener(@D60.m kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, Ky.N0> function2) {
        this.e = function2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @kz.j
    public VerticalWheelView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.K.p(context, "context");
    }

    public /* synthetic */ VerticalWheelView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @kz.j
    public VerticalWheelView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        ds.P0 p0 = new ds.P0(null, 1, null);
        this.c = p0;
        this.d = new com.mihoyo.hyperion.views.VerticalWheelView.b();
        this.f = -1;
        androidx.recyclerview.widget.RecyclerView recyclerView = new androidx.recyclerview.widget.RecyclerView(context);
        recyclerView.setLayoutParams(new android.widget.FrameLayout.LayoutParams(-1, -1));
        recyclerView.setOverScrollMode(2);
        recyclerView.setItemAnimator((androidx.recyclerview.widget.RecyclerView.m) null);
        this.a = recyclerView;
        androidx.recyclerview.widget.LinearLayoutManager linearLayoutManager = new androidx.recyclerview.widget.LinearLayoutManager(context, 1, false);
        this.b = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(p0);
        addView(recyclerView);
        recyclerView.addOnScrollListener(new com.mihoyo.hyperion.views.VerticalWheelView.a());
    }
}
