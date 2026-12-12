package com.mihoyo.hyperion.views.recyclerview;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class LoadMoreRecyclerView extends com.mihoyo.commlib.views.recyclerview.MaxHeightRecyclerView {
    public static final int j = 8;

    @D60.l
    public final java.lang.String c;

    @D60.m
    public com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> d;

    @D60.l
    public final ks.e e;

    @D60.m
    public ks.f f;
    public boolean g;
    public boolean h;
    public boolean i;

    @x0.v(parameters = 1)
    public static final class a {
        public static final int f = 0;
        public final int a;
        public final int b;
        public final int c;

        @D60.m
        public final java.lang.Integer d;

        @D60.m
        public final java.lang.Integer e;

        public a() {
            this(0, 0, 0, null, null, 31, null);
        }

        public static /* synthetic */ com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a g(com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a aVar, int i, int i2, int i3, java.lang.Integer num, java.lang.Integer num2, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                i = aVar.a;
            }
            if ((i4 & 2) != 0) {
                i2 = aVar.b;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                i3 = aVar.c;
            }
            int i6 = i3;
            if ((i4 & 8) != 0) {
                num = aVar.d;
            }
            java.lang.Integer num3 = num;
            if ((i4 & 16) != 0) {
                num2 = aVar.e;
            }
            return aVar.f(i, i5, i6, num3, num2);
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        @D60.m
        public final java.lang.Integer d() {
            return this.d;
        }

        @D60.m
        public final java.lang.Integer e() {
            return this.e;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a)) {
                return false;
            }
            com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a aVar = (com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && kotlin.jvm.internal.K.g(this.d, aVar.d) && kotlin.jvm.internal.K.g(this.e, aVar.e);
        }

        @D60.l
        public final com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a f(int i, int i2, int i3, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2) {
            return new com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a(i, i2, i3, num, num2);
        }

        public final int h() {
            return this.c;
        }

        public int hashCode() {
            int iHashCode = ((((java.lang.Integer.hashCode(this.a) * 31) + java.lang.Integer.hashCode(this.b)) * 31) + java.lang.Integer.hashCode(this.c)) * 31;
            java.lang.Integer num = this.d;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            java.lang.Integer num2 = this.e;
            return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        }

        public final int i() {
            return this.b;
        }

        @D60.m
        public final java.lang.Integer j() {
            return this.d;
        }

        public final int k() {
            return this.a;
        }

        @D60.m
        public final java.lang.Integer l() {
            return this.e;
        }

        @D60.l
        public java.lang.String toString() {
            return "ExtraFooterConfig(endTopMarginDp=" + this.a + ", endBottomMarginDp=" + this.b + ", endBgColor=" + this.c + ", endTextColor=" + this.d + ", loadingTextColor=" + this.e + ")";
        }

        public a(int i, int i2, int i3, @D60.m java.lang.Integer num, @D60.m java.lang.Integer num2) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = num;
            this.e = num2;
        }

        public /* synthetic */ a(int i, int i2, int i3, java.lang.Integer num, java.lang.Integer num2, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 20 : i, (i4 & 2) != 0 ? 50 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : num, (i4 & 16) != 0 ? null : num2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadMoreRecyclerView(@D60.l android.content.Context context) {
        super(context);
        kotlin.jvm.internal.K.p(context, "context");
        this.c = "LoadMoreRecycleView";
        this.e = new ks.e();
        Z(null);
    }

    public static /* synthetic */ void e0(com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView loadMoreRecyclerView, java.lang.String str, java.lang.String str2, boolean z, com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a aVar, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showFootView");
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            aVar = null;
        }
        loadMoreRecyclerView.d0(str, str2, z, aVar);
    }

    public final void U(boolean z) {
        this.h = z;
    }

    public final void V(int i) {
        this.e.l(i);
    }

    public final void W() {
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar;
        if (this.i) {
            return;
        }
        if (this.h && (aVar = this.d) != null) {
            com.mihoyo.hyperion.views.recyclerview.a.U(aVar, ks.d.a.c(), null, true, null, 10, null);
        }
        ks.f fVar = this.f;
        if (fVar != null) {
            fVar.a();
        }
    }

    public final void X(boolean z) {
        this.g = z;
        if (z) {
            this.e.f(this);
        } else {
            this.e.h(this);
        }
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = this.d;
        if (aVar != null) {
            aVar.Q(z);
        }
    }

    public final void Y(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "type");
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = this.d;
        if (aVar != null) {
            aVar.K(str);
        }
        this.i = false;
    }

    public final void Z(android.util.AttributeSet attributeSet) {
    }

    public final boolean a0() {
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = this.d;
        if (aVar != null) {
            return aVar.L();
        }
        return false;
    }

    public final boolean b0() {
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = this.d;
        if (aVar != null) {
            return aVar.M();
        }
        return false;
    }

    public final boolean c0() {
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = this.d;
        if (aVar != null) {
            return aVar.P();
        }
        return false;
    }

    public final void d0(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, @D60.m com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a aVar) {
        kotlin.jvm.internal.K.p(str, "type");
        kotlin.jvm.internal.K.p(str2, "desc");
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar2 = this.d;
        if (aVar2 != null) {
            aVar2.T(str, str2, z, aVar);
        }
        this.i = kotlin.jvm.internal.K.g(str, ks.d.a.c());
    }

    @D60.m
    public final androidx.recyclerview.widget.RecyclerView.h<?> getRealAdapter() {
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = this.d;
        if (aVar != null) {
            return aVar.G();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onInterceptTouchEvent(@D60.m android.view.MotionEvent motionEvent) {
        boolean z = getScrollState() == 2;
        boolean zOnInterceptTouchEvent = super/*androidx.recyclerview.widget.RecyclerView*/.onInterceptTouchEvent(motionEvent);
        if (motionEvent != null && motionEvent.getActionMasked() == 0 && z) {
            getParent().requestDisallowInterceptTouchEvent(false);
            if (!canScrollVertically(1) || !canScrollVertically(-1)) {
                stopScroll();
                return false;
            }
        }
        return zOnInterceptTouchEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdapter(@D60.m androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F> hVar) {
        if (hVar == null) {
            return;
        }
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = new com.mihoyo.hyperion.views.recyclerview.a<>(context, hVar, this);
        this.d = aVar;
        super/*androidx.recyclerview.widget.RecyclerView*/.setAdapter(aVar);
    }

    public final void setFootHeightOpenWhenEmpty(boolean z) {
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = this.d;
        if (aVar != null) {
            aVar.R(z);
        }
    }

    public final void setLoadMoreAdapterFootViewRenderCallBack(@D60.l com.mihoyo.hyperion.views.recyclerview.a.b bVar) {
        kotlin.jvm.internal.K.p(bVar, Mt.a.b);
        com.mihoyo.hyperion.views.recyclerview.a<? extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> aVar = this.d;
        if (aVar != null) {
            aVar.S(bVar);
        }
    }

    public final void setOnLastItemVisibleListener(@D60.l ks.f fVar) {
        kotlin.jvm.internal.K.p(fVar, "loadMoreListener");
        this.f = fVar;
        this.e.e(this);
        if (this.g) {
            this.e.f(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadMoreRecyclerView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.K.p(context, "context");
        this.c = "LoadMoreRecycleView";
        this.e = new ks.e();
        Z(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadMoreRecyclerView(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.c = "LoadMoreRecycleView";
        this.e = new ks.e();
        Z(attributeSet);
    }
}
