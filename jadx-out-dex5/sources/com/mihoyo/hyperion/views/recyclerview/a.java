package com.mihoyo.hyperion.views.recyclerview;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a<T extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F>> extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F> {

    @D60.l
    public static final com.mihoyo.hyperion.views.recyclerview.a.C0095a t = new com.mihoyo.hyperion.views.recyclerview.a.C0095a(null);
    public static final int u = 8;
    public static final int v = 9527;

    @D60.l
    public final android.content.Context e;

    @D60.l
    public final T f;

    @D60.l
    public final androidx.recyclerview.widget.RecyclerView g;

    @D60.l
    public final java.lang.String h;

    @D60.l
    public T i;

    @D60.l
    public java.lang.String j;

    @D60.l
    public java.lang.String k;

    @D60.l
    public java.lang.String l;
    public boolean m;
    public boolean n;

    @D60.l
    public final com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a o;

    @D60.l
    public com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a p;

    @D60.l
    public com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a q;
    public boolean r;

    @D60.m
    public com.mihoyo.hyperion.views.recyclerview.a.b s;

    /* renamed from: com.mihoyo.hyperion.views.recyclerview.a$a, reason: collision with other inner class name */
    public static final class C0095a {
        public /* synthetic */ C0095a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0095a() {
        }
    }

    public interface b {
        void footViewRenderComplete(@D60.l java.lang.String str);
    }

    public final class c extends androidx.recyclerview.widget.RecyclerView.F {

        @D60.m
        public android.view.View a;

        @D60.m
        public android.widget.TextView b;

        @D60.m
        public android.widget.TextView c;

        @D60.m
        public android.widget.Space d;
        public final /* synthetic */ com.mihoyo.hyperion.views.recyclerview.a<T> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@D60.l com.mihoyo.hyperion.views.recyclerview.a aVar, android.view.ViewGroup viewGroup) {
            super(android.view.LayoutInflater.from(aVar.H()).inflate(Lj.b.m.Z0, viewGroup, false));
            kotlin.jvm.internal.K.p(viewGroup, "parent");
            this.e = aVar;
            this.a = ((androidx.recyclerview.widget.RecyclerView.F) this).itemView.findViewById(Lj.b.j.M2);
            this.b = (android.widget.TextView) ((androidx.recyclerview.widget.RecyclerView.F) this).itemView.findViewById(Lj.b.j.V5);
            this.c = (android.widget.TextView) ((androidx.recyclerview.widget.RecyclerView.F) this).itemView.findViewById(Lj.b.j.xa);
            this.d = (android.widget.Space) ((androidx.recyclerview.widget.RecyclerView.F) this).itemView.findViewById(Lj.b.j.nh);
        }

        public static /* synthetic */ void t(com.mihoyo.hyperion.views.recyclerview.a.c cVar, com.mihoyo.hyperion.views.recyclerview.a.b bVar, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                bVar = null;
            }
            cVar.p(bVar);
        }

        public final void o() {
            if (kotlin.jvm.internal.K.g(this.e.p, this.e.q)) {
                return;
            }
            android.view.View view = this.a;
            if (view != null) {
                view.setBackgroundColor(this.e.p.h());
            }
            android.widget.TextView textView = this.b;
            if (textView != null) {
                java.lang.Integer numJ = this.e.p.j();
                textView.setTextColor(numJ != null ? numJ.intValue() : yi.j.A(textView.getContext(), Lj.b.f.Lk));
            }
            android.widget.TextView textView2 = this.c;
            if (textView2 != null) {
                java.lang.Integer numL = this.e.p.l();
                textView2.setTextColor(numL != null ? numL.intValue() : yi.j.A(textView2.getContext(), Lj.b.f.Lk));
            }
            com.mihoyo.hyperion.views.recyclerview.a<T> aVar = this.e;
            aVar.q = aVar.p;
        }

        public final void p(@D60.m com.mihoyo.hyperion.views.recyclerview.a.b bVar) {
            com.mihoyo.hyperion.views.recyclerview.FootView footView = (com.mihoyo.hyperion.views.recyclerview.FootView) ((androidx.recyclerview.widget.RecyclerView.F) this).itemView;
            if (footView != null) {
                com.mihoyo.hyperion.views.recyclerview.a<T> aVar = this.e;
                footView.setDefaultLoadMore(aVar.m);
                o();
                if (aVar.N()) {
                    android.widget.Space space = this.d;
                    if (space != null) {
                        space.getLayoutParams().height = Re.P.Z(48);
                    }
                } else {
                    android.widget.Space space2 = this.d;
                    if (space2 != null) {
                        space2.getLayoutParams().height = -2;
                    }
                }
                footView.d(aVar.j, aVar.k, aVar.n, bVar);
            }
        }
    }

    public a(@D60.l android.content.Context context, @D60.l T t2, @D60.l androidx.recyclerview.widget.RecyclerView recyclerView) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(t2, "adapter");
        kotlin.jvm.internal.K.p(recyclerView, "recyclerView");
        this.e = context;
        this.f = t2;
        this.g = recyclerView;
        this.h = "LoadMoreAdapter";
        this.i = t2;
        this.j = ks.d.a.d();
        this.k = "";
        this.l = "";
        this.m = true;
        this.n = true;
        com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a aVar = new com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a(0, 0, 0, null, null, 31, null);
        this.o = aVar;
        this.p = aVar;
        this.q = aVar;
    }

    public static /* synthetic */ void U(com.mihoyo.hyperion.views.recyclerview.a aVar, java.lang.String str, java.lang.String str2, boolean z, com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a aVar2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            aVar2 = null;
        }
        aVar.T(str, str2, z, aVar2);
    }

    @D60.l
    public final T G() {
        return this.f;
    }

    @D60.l
    public final android.content.Context H() {
        return this.e;
    }

    @D60.m
    public final com.mihoyo.hyperion.views.recyclerview.a.b I() {
        return this.s;
    }

    @D60.l
    public final androidx.recyclerview.widget.RecyclerView J() {
        return this.g;
    }

    public final void K(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "type");
        if (kotlin.jvm.internal.K.g(this.j, str)) {
            this.j = ks.d.a.d();
            notifyItemChanged(getItemCount() - 1);
        }
    }

    public final boolean L() {
        return kotlin.jvm.internal.K.g(this.j, ks.d.a.a());
    }

    public final boolean M() {
        return kotlin.jvm.internal.K.g(this.j, ks.d.a.b());
    }

    public final boolean N() {
        return this.r;
    }

    public final boolean O(int i) {
        return getItemViewType(i) == 9527;
    }

    public final boolean P() {
        return kotlin.jvm.internal.K.g(this.j, ks.d.a.c());
    }

    public final void Q(boolean z) {
        this.m = z;
    }

    public final void R(boolean z) {
        this.r = z;
    }

    public final void S(@D60.m com.mihoyo.hyperion.views.recyclerview.a.b bVar) {
        this.s = bVar;
    }

    public final void T(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, @D60.m com.mihoyo.hyperion.views.recyclerview.LoadMoreRecyclerView.a aVar) {
        kotlin.jvm.internal.K.p(str, "type");
        kotlin.jvm.internal.K.p(str2, "desc");
        this.n = z;
        this.j = str;
        this.k = str2;
        if (aVar == null) {
            aVar = this.o;
        }
        this.p = aVar;
        notifyItemChanged(getItemCount() - 1);
    }

    public int getItemCount() {
        return this.i.getItemCount() + 1;
    }

    public int getItemViewType(int i) {
        return i == this.i.getItemCount() ? v : this.i.getItemViewType(i);
    }

    public void onAttachedToRecyclerView(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView) {
        kotlin.jvm.internal.K.p(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.i.onAttachedToRecyclerView(recyclerView);
    }

    public void onBindViewHolder(@D60.l androidx.recyclerview.widget.RecyclerView.F f, int i) {
        kotlin.jvm.internal.K.p(f, "holder");
        if (i < this.i.getItemCount()) {
            this.i.onBindViewHolder(f, i);
        }
        if (i == this.i.getItemCount() && (f instanceof com.mihoyo.hyperion.views.recyclerview.a.c)) {
            if (this.g.getLayoutManager() instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager) {
                androidx.recyclerview.widget.StaggeredGridLayoutManager layoutManager = this.g.getLayoutManager();
                kotlin.jvm.internal.K.n(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                android.view.ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = layoutManager.generateDefaultLayoutParams();
                kotlin.jvm.internal.K.n(layoutParamsGenerateDefaultLayoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                android.view.ViewGroup.LayoutParams layoutParams = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) layoutParamsGenerateDefaultLayoutParams;
                layoutParams.c(true);
                f.itemView.setLayoutParams(layoutParams);
            }
            ((com.mihoyo.hyperion.views.recyclerview.a.c) f).p(this.s);
        }
    }

    @D60.l
    public androidx.recyclerview.widget.RecyclerView.F onCreateViewHolder(@D60.l android.view.ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        if (i == 9527) {
            return new com.mihoyo.hyperion.views.recyclerview.a.c(this, viewGroup);
        }
        androidx.recyclerview.widget.RecyclerView.F fOnCreateViewHolder = this.i.onCreateViewHolder(viewGroup, i);
        kotlin.jvm.internal.K.m(fOnCreateViewHolder);
        return fOnCreateViewHolder;
    }

    public void onDetachedFromRecyclerView(@D60.l androidx.recyclerview.widget.RecyclerView recyclerView) {
        kotlin.jvm.internal.K.p(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.i.onDetachedFromRecyclerView(recyclerView);
    }

    public boolean onFailedToRecycleView(@D60.l androidx.recyclerview.widget.RecyclerView.F f) {
        kotlin.jvm.internal.K.p(f, "holder");
        return this.i.onFailedToRecycleView(f);
    }

    public void onViewAttachedToWindow(@D60.l androidx.recyclerview.widget.RecyclerView.F f) {
        kotlin.jvm.internal.K.p(f, "holder");
        super.onViewAttachedToWindow(f);
        this.i.onViewAttachedToWindow(f);
    }

    public void onViewDetachedFromWindow(@D60.l androidx.recyclerview.widget.RecyclerView.F f) {
        kotlin.jvm.internal.K.p(f, "holder");
        super.onViewDetachedFromWindow(f);
        this.i.onViewDetachedFromWindow(f);
    }

    public void onViewRecycled(@D60.l androidx.recyclerview.widget.RecyclerView.F f) {
        kotlin.jvm.internal.K.p(f, "holder");
        super.onViewRecycled(f);
        this.i.onViewRecycled(f);
    }

    public void registerAdapterDataObserver(@D60.l androidx.recyclerview.widget.RecyclerView.j jVar) {
        kotlin.jvm.internal.K.p(jVar, "observer");
        super.registerAdapterDataObserver(jVar);
        try {
            this.i.registerAdapterDataObserver(jVar);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    public void unregisterAdapterDataObserver(@D60.l androidx.recyclerview.widget.RecyclerView.j jVar) {
        kotlin.jvm.internal.K.p(jVar, "observer");
        super.unregisterAdapterDataObserver(jVar);
        this.i.unregisterAdapterDataObserver(jVar);
    }

    public void onBindViewHolder(@D60.l androidx.recyclerview.widget.RecyclerView.F f, int i, @D60.l java.util.List<java.lang.Object> list) {
        kotlin.jvm.internal.K.p(f, "holder");
        kotlin.jvm.internal.K.p(list, "payloads");
        if (i < this.i.getItemCount()) {
            this.i.onBindViewHolder(f, i, list);
        }
        if (i == this.i.getItemCount() && (f instanceof com.mihoyo.hyperion.views.recyclerview.a.c)) {
            if (this.g.getLayoutManager() instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager) {
                androidx.recyclerview.widget.StaggeredGridLayoutManager layoutManager = this.g.getLayoutManager();
                kotlin.jvm.internal.K.n(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
                android.view.ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = layoutManager.generateDefaultLayoutParams();
                kotlin.jvm.internal.K.n(layoutParamsGenerateDefaultLayoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
                android.view.ViewGroup.LayoutParams layoutParams = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) layoutParamsGenerateDefaultLayoutParams;
                layoutParams.c(true);
                f.itemView.setLayoutParams(layoutParams);
            }
            ((com.mihoyo.hyperion.views.recyclerview.a.c) f).p(this.s);
        }
    }
}
