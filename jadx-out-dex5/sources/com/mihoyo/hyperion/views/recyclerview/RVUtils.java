package com.mihoyo.hyperion.views.recyclerview;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RVUtils {

    @D60.l
    public static final com.mihoyo.hyperion.views.recyclerview.RVUtils a = new com.mihoyo.hyperion.views.recyclerview.RVUtils();
    public static final int b = 0;

    @kz.n
    public static final void a(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, int i, int i2, int i3) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        com.google.android.flexbox.FlexboxLayoutManager flexboxLayoutManager = new com.google.android.flexbox.FlexboxLayoutManager(recyclerView.getContext());
        flexboxLayoutManager.setFlexDirection(i);
        flexboxLayoutManager.setJustifyContent(i2);
        flexboxLayoutManager.setAlignItems(i3);
        recyclerView.setLayoutManager(flexboxLayoutManager);
    }

    public static /* synthetic */ void b(androidx.recyclerview.widget.RecyclerView recyclerView, int i, int i2, int i3, int i4, java.lang.Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = 4;
        }
        a(recyclerView, i, i2, i3);
    }

    @kz.n
    public static final void c(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, final int i) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        final android.content.Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(i, context) { // from class: com.mihoyo.hyperion.views.recyclerview.RVUtils$setGridLayout$gridLayoutManager$1
            public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.w wVar, androidx.recyclerview.widget.RecyclerView.B b2) {
                kotlin.jvm.internal.K.p(wVar, "recycler");
                kotlin.jvm.internal.K.p(b2, "state");
                try {
                    super.onLayoutChildren(wVar, b2);
                } catch (java.lang.IndexOutOfBoundsException unused) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("probe", "meet a IOOBE in RecyclerView");
                }
            }
        });
    }

    @kz.n
    public static final void d(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        final android.content.Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(context) { // from class: com.mihoyo.hyperion.views.recyclerview.RVUtils$setHorizontalLinearLayout$layoutManager$1
            public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.w wVar, androidx.recyclerview.widget.RecyclerView.B b2) {
                kotlin.jvm.internal.K.p(wVar, "recycler");
                kotlin.jvm.internal.K.p(b2, "state");
                try {
                    super.onLayoutChildren(wVar, b2);
                } catch (java.lang.IndexOutOfBoundsException unused) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("probe", "meet a IOOBE in RecyclerView");
                }
            }
        });
    }

    @kz.n
    public static final void e(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, @D60.l final android.content.Context context) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        kotlin.jvm.internal.K.p(context, "context");
        recyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(context) { // from class: com.mihoyo.hyperion.views.recyclerview.RVUtils$setHorizontalLinearLayout$layoutManager$2
            public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.w wVar, androidx.recyclerview.widget.RecyclerView.B b2) {
                kotlin.jvm.internal.K.p(wVar, "recycler");
                kotlin.jvm.internal.K.p(b2, "state");
                try {
                    super.onLayoutChildren(wVar, b2);
                } catch (java.lang.IndexOutOfBoundsException unused) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("probe", "meet a IOOBE in RecyclerView");
                }
            }
        });
    }

    @kz.n
    public static final void f(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, final int i) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        recyclerView.setLayoutManager(new androidx.recyclerview.widget.StaggeredGridLayoutManager(i) { // from class: com.mihoyo.hyperion.views.recyclerview.RVUtils$setStaggeredGridLayoutManager$staggeredGridLayoutManager$1
            public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.w wVar, androidx.recyclerview.widget.RecyclerView.B b2) {
                kotlin.jvm.internal.K.p(wVar, "recycler");
                kotlin.jvm.internal.K.p(b2, "state");
                try {
                    super.onLayoutChildren(wVar, b2);
                } catch (java.lang.IndexOutOfBoundsException unused) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("probe", "meet a IOOBE in RecyclerView");
                }
            }

            public void onScrollStateChanged(int i2) {
                try {
                    super.onScrollStateChanged(i2);
                } catch (java.lang.Exception unused) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("probe", "meet a IOOBE in RecyclerView");
                }
            }
        });
    }

    @kz.n
    public static final void g(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView, final boolean z) {
        kotlin.jvm.internal.K.p(recyclerView, "rv");
        final android.content.Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(context) { // from class: com.mihoyo.hyperion.views.recyclerview.RVUtils$setVerticalLinearLayout$layoutManager$1
            public boolean canScrollVertically() {
                return z;
            }

            public void onLayoutChildren(androidx.recyclerview.widget.RecyclerView.w wVar, androidx.recyclerview.widget.RecyclerView.B b2) {
                kotlin.jvm.internal.K.p(wVar, "recycler");
                kotlin.jvm.internal.K.p(b2, "state");
                try {
                    super.onLayoutChildren(wVar, b2);
                } catch (java.lang.IndexOutOfBoundsException unused) {
                    com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("probe", "meet a IOOBE in RecyclerView");
                }
            }
        });
    }

    public static /* synthetic */ void h(androidx.recyclerview.widget.RecyclerView recyclerView, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        g(recyclerView, z);
    }
}
