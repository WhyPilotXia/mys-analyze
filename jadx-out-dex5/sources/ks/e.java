package ks;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {
    public static final int e = 8;
    public boolean a;
    public float b;

    @D60.m
    public android.view.View.OnLayoutChangeListener c;
    public int d = 3;

    public static final class a extends androidx.recyclerview.widget.RecyclerView.t {
        public final /* synthetic */ com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView b;

        public a(com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView loadMoreRecyclerView) {
            this.b = loadMoreRecyclerView;
        }

        public void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView recyclerView, int i) {
            kotlin.jvm.internal.K.p(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            androidx.recyclerview.widget.RecyclerView.h adapter = recyclerView.getAdapter();
            if (adapter != null) {
                androidx.recyclerview.widget.GridLayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof androidx.recyclerview.widget.GridLayoutManager) {
                    androidx.recyclerview.widget.GridLayoutManager gridLayoutManager = layoutManager;
                    int iFindLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("rv_fix", "lastVisiblePosition: " + iFindLastVisibleItemPosition + ", adapter.itemCount: " + adapter.getItemCount() + ", layoutManager.spanCount: " + gridLayoutManager.I());
                    if (iFindLastVisibleItemPosition >= adapter.getItemCount() - (ks.e.this.c() * (gridLayoutManager.I() > 0 ? gridLayoutManager.I() : 1))) {
                        this.b.W();
                        return;
                    }
                    return;
                }
                if (layoutManager instanceof androidx.recyclerview.widget.LinearLayoutManager) {
                    if (((androidx.recyclerview.widget.LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= adapter.getItemCount() - ks.e.this.c()) {
                        this.b.W();
                    }
                } else if (layoutManager instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager) {
                    androidx.recyclerview.widget.StaggeredGridLayoutManager staggeredGridLayoutManager = (androidx.recyclerview.widget.StaggeredGridLayoutManager) layoutManager;
                    int iK = staggeredGridLayoutManager.K();
                    int[] iArr = new int[iK];
                    staggeredGridLayoutManager.z(iArr);
                    for (int i2 = 0; i2 < iK; i2++) {
                        if (iArr[i2] >= adapter.getItemCount() - ks.e.this.c()) {
                            this.b.W();
                            return;
                        }
                    }
                }
            }
        }
    }

    public static final class b implements android.view.View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
            kotlin.jvm.internal.K.p(motionEvent, "event");
            int action = motionEvent.getAction();
            if (action == 0) {
                ks.e.this.j(motionEvent.getY());
            } else if (action == 2) {
                ks.e.this.i(motionEvent.getY() - ks.e.this.a() < 0.0f);
                ks.e.this.j(motionEvent.getY());
            }
            return false;
        }
    }

    public static final class c implements android.view.View.OnLayoutChangeListener {
        public int a = -1;
        public final int b;
        public final /* synthetic */ com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView c;
        public final /* synthetic */ ks.e d;

        public c(com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView loadMoreRecyclerView, ks.e eVar) {
            this.c = loadMoreRecyclerView;
            this.d = eVar;
            android.util.DisplayMetrics displayMetrics = android.content.res.Resources.getSystem().getDisplayMetrics();
            this.b = displayMetrics != null ? displayMetrics.heightPixels : 0;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final void c(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(android.view.View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (!(this.c.getLayoutManager() instanceof androidx.recyclerview.widget.LinearLayoutManager)) {
                this.c.removeOnLayoutChangeListener(this);
                return;
            }
            ks.e eVar = this.d;
            androidx.recyclerview.widget.RecyclerView recyclerView = this.c;
            int iG = eVar.g(recyclerView, recyclerView.getChildCount());
            if (iG < this.b && this.a != iG) {
                this.a = iG;
                this.c.removeOnLayoutChangeListener(this);
                this.c.W();
            }
            if (iG > this.b) {
                this.c.removeOnLayoutChangeListener(this);
            }
        }
    }

    public final float a() {
        return this.b;
    }

    @D60.m
    public final android.view.View.OnLayoutChangeListener b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final boolean d() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(@D60.l com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView loadMoreRecyclerView) {
        kotlin.jvm.internal.K.p(loadMoreRecyclerView, "loadMoreRecyclerView");
        loadMoreRecyclerView.addOnScrollListener(new ks.e.a(loadMoreRecyclerView));
        loadMoreRecyclerView.setOnTouchListener(new ks.e.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(@D60.l com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView loadMoreRecyclerView) {
        kotlin.jvm.internal.K.p(loadMoreRecyclerView, "rv");
        ks.e.c cVar = new ks.e.c(loadMoreRecyclerView, this);
        this.c = cVar;
        loadMoreRecyclerView.addOnLayoutChangeListener(cVar);
    }

    public final int g(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, int i) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        int iMakeMeasureSpec = android.view.View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), Integer.MIN_VALUE);
        int measuredHeight = 0;
        for (int i2 = 0; i2 < i; i2++) {
            androidx.recyclerview.widget.RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            android.view.View childAt = layoutManager != null ? layoutManager.getChildAt(i2) : null;
            if ((childAt != null ? childAt.getLayoutParams() : null) == null && childAt != null) {
                childAt.setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, -2));
            }
            if (childAt != null) {
                childAt.measure(iMakeMeasureSpec, 0);
            }
            measuredHeight += childAt != null ? childAt.getMeasuredHeight() : 0;
        }
        return measuredHeight;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(@D60.l com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView loadMoreRecyclerView) {
        kotlin.jvm.internal.K.p(loadMoreRecyclerView, "rv");
        android.view.View.OnLayoutChangeListener onLayoutChangeListener = this.c;
        if (onLayoutChangeListener != null) {
            loadMoreRecyclerView.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    public final void i(boolean z) {
        this.a = z;
    }

    public final void j(float f) {
        this.b = f;
    }

    public final void k(@D60.m android.view.View.OnLayoutChangeListener onLayoutChangeListener) {
        this.c = onLayoutChangeListener;
    }

    public final void l(int i) {
        this.d = i;
    }
}
