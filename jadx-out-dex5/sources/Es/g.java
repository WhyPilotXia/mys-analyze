package Es;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g<T> extends androidx.recyclerview.widget.RecyclerView.h<Es.g.a<T>> {
    public static final int j = 8;
    public final int e;

    @D60.l
    public final android.content.Context f;

    @D60.l
    public final java.util.List<T> g;

    @D60.l
    public final kotlin.jvm.functions.Function1<android.view.View, Ky.N0> h;

    @D60.l
    public final lz.n<T, java.lang.Integer, android.view.View, Ky.N0> i;

    @x0.v(parameters = 2)
    public static final class a<T> extends androidx.recyclerview.widget.RecyclerView.F {
        public static final int b = 0;

        @D60.l
        public final lz.n<T, java.lang.Integer, android.view.View, Ky.N0> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@D60.l android.content.Context context, int i, @D60.l android.view.ViewGroup viewGroup, @D60.l kotlin.jvm.functions.Function1<? super android.view.View, Ky.N0> function1, @D60.l lz.n<? super T, ? super java.lang.Integer, ? super android.view.View, Ky.N0> nVar) {
            super(android.view.LayoutInflater.from(context).inflate(i, viewGroup, false));
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(viewGroup, "parent");
            kotlin.jvm.internal.K.p(function1, "onInit");
            kotlin.jvm.internal.K.p(nVar, "onBind");
            this.a = nVar;
            android.view.View view = ((androidx.recyclerview.widget.RecyclerView.F) this).itemView;
            kotlin.jvm.internal.K.o(view, "itemView");
            function1.invoke(view);
        }

        public final void o(T t, int i) {
            lz.n<T, java.lang.Integer, android.view.View, Ky.N0> nVar = this.a;
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(i);
            android.view.View view = ((androidx.recyclerview.widget.RecyclerView.F) this).itemView;
            kotlin.jvm.internal.K.o(view, "itemView");
            nVar.invoke(t, numValueOf, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(int i, @D60.l android.content.Context context, @D60.l java.util.List<T> list, @D60.l kotlin.jvm.functions.Function1<? super android.view.View, Ky.N0> function1, @D60.l lz.n<? super T, ? super java.lang.Integer, ? super android.view.View, Ky.N0> nVar) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(list, "list");
        kotlin.jvm.internal.K.p(function1, "onInit");
        kotlin.jvm.internal.K.p(nVar, "onBind");
        this.e = i;
        this.f = context;
        this.g = list;
        this.h = function1;
        this.i = nVar;
    }

    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@D60.l Es.g.a<T> aVar, int i) {
        kotlin.jvm.internal.K.p(aVar, "holder");
        aVar.o(this.g.get(i), i);
    }

    @D60.l
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public Es.g.a<T> onCreateViewHolder(@D60.l android.view.ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        return new Es.g.a<>(this.f, this.e, viewGroup, this.h, this.i);
    }

    public int getItemCount() {
        return this.g.size();
    }

    @D60.l
    public final java.util.List<T> z() {
        return this.g;
    }
}
