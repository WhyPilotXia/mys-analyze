package ds;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class P0 extends androidx.recyclerview.widget.RecyclerView.h<ds.P0.a> {
    public static final int g = 8;

    @D60.l
    public final java.util.List<java.lang.String> e;
    public int f;

    @x0.v(parameters = 0)
    public static final class a extends androidx.recyclerview.widget.RecyclerView.F {
        public static final int b = 8;

        @D60.l
        public final androidx.appcompat.widget.AppCompatTextView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@D60.l android.view.View view) {
            super(view);
            kotlin.jvm.internal.K.p(view, "itemView");
            androidx.appcompat.widget.AppCompatTextView appCompatTextViewFindViewById = view.findViewById(al.f1.j.Lh0);
            kotlin.jvm.internal.K.o(appCompatTextViewFindViewById, "findViewById(...)");
            this.a = appCompatTextViewFindViewById;
        }

        public final void o(@D60.l java.lang.String str, boolean z) {
            kotlin.jvm.internal.K.p(str, "text");
            this.a.setText(str);
            if (z) {
                this.a.setTextSize(16.0f);
                androidx.appcompat.widget.AppCompatTextView appCompatTextView = this.a;
                appCompatTextView.setTextColor(d2.d.getColor(appCompatTextView.getContext(), al.f1.f.Al));
                this.a.getPaint().setFakeBoldText(true);
                return;
            }
            this.a.setTextSize(14.0f);
            androidx.appcompat.widget.AppCompatTextView appCompatTextView2 = this.a;
            appCompatTextView2.setTextColor(d2.d.getColor(appCompatTextView2.getContext(), al.f1.f.qn));
            this.a.getPaint().setFakeBoldText(false);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public P0() {
        java.util.List list = null;
        this(list, 1, list);
    }

    public final int A() {
        return this.f;
    }

    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@D60.l ds.P0.a aVar, int i) {
        kotlin.jvm.internal.K.p(aVar, "holder");
        aVar.o(this.e.get(i), i == this.f);
    }

    @D60.l
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public ds.P0.a onCreateViewHolder(@D60.l android.view.ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        android.view.View viewInflate = android.view.LayoutInflater.from(viewGroup.getContext()).inflate(al.f1.m.N8, viewGroup, false);
        kotlin.jvm.internal.K.m(viewInflate);
        return new ds.P0.a(viewInflate);
    }

    public final void D(int i) {
        int I = uz.u.I(i, 0, uz.u.u(this.e.size() - 1, 0));
        int i2 = this.f;
        if (I == i2) {
            return;
        }
        this.f = I;
        if (i2 >= 0 && i2 < this.e.size()) {
            notifyItemChanged(i2);
        }
        if (I < 0 || I >= this.e.size()) {
            return;
        }
        notifyItemChanged(I);
    }

    public final void E(@D60.l java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(list, "newItems");
        this.e.clear();
        this.e.addAll(list);
        int size = this.e.size();
        int i = this.f;
        if (i < 0 || i >= size) {
            this.f = 0;
        }
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.e.size();
    }

    @D60.m
    public final java.lang.String z(int i) {
        return (java.lang.String) Ny.S.Z2(this.e, i);
    }

    public /* synthetic */ P0(java.util.List list, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new java.util.ArrayList() : list);
    }

    public P0(@D60.l java.util.List<java.lang.String> list) {
        kotlin.jvm.internal.K.p(list, "items");
        this.e = list;
    }
}
