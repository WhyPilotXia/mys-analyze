package Es;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class c<T> extends androidx.recyclerview.widget.RecyclerView.h<androidx.recyclerview.widget.RecyclerView.F> implements Cs.a, Es.a<T> {
    public static final int f = 8;

    @D60.l
    public java.util.List<T> e;

    @x0.v(parameters = 0)
    public static final class a<T> extends androidx.recyclerview.widget.RecyclerView.F {
        public static final int b = 8;

        @D60.l
        public final com.mihoyo.lifeclean.common.recyclerview.a<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@D60.l com.mihoyo.lifeclean.common.recyclerview.a<T> aVar) {
            super((android.view.View) aVar);
            kotlin.jvm.internal.K.p(aVar, "item");
            if (!(aVar instanceof android.view.View)) {
                throw new java.lang.RuntimeException("item view must is view");
            }
            this.a = aVar;
        }

        @D60.l
        public final com.mihoyo.lifeclean.common.recyclerview.a<T> o() {
            return this.a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c() {
        java.util.List list = null;
        this(list, 1, list);
    }

    @D60.m
    public final T A(int i) {
        return (T) Ny.S.Z2(this.e, i);
    }

    public final void B(@D60.l java.util.List<T> list) {
        kotlin.jvm.internal.K.p(list, "<set-?>");
        this.e = list;
    }

    public final void C(@D60.l java.util.List<? extends T> list) {
        kotlin.jvm.internal.K.p(list, "list");
        this.e.clear();
        this.e.addAll(list);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.e.size();
    }

    public int getItemViewType(int i) {
        return i(this.e.get(i));
    }

    public void onBindViewHolder(@D60.l androidx.recyclerview.widget.RecyclerView.F f2, int i) {
        kotlin.jvm.internal.K.p(f2, "holder");
        ((Es.c.a) f2).o().d(this.e.get(i), i);
    }

    @D60.l
    public androidx.recyclerview.widget.RecyclerView.F onCreateViewHolder(@D60.l android.view.ViewGroup viewGroup, int i) {
        kotlin.jvm.internal.K.p(viewGroup, "parent");
        com.mihoyo.lifeclean.common.recyclerview.a<?> aVarF = f(i);
        if (aVarF == null) {
            throw new java.lang.RuntimeException("AdapterUIMappingProtocol.createItem cannot return null");
        }
        Es.c.a aVar = new Es.c.a(aVarF);
        if (aVarF instanceof com.mihoyo.lifeclean.common.recyclerview.b) {
            ((com.mihoyo.lifeclean.common.recyclerview.b) aVarF).o(aVar);
        }
        return aVar;
    }

    @Override // Cs.a
    @D60.m
    public java.lang.Object y(int i) {
        return Ny.S.Z2(this.e, i);
    }

    @D60.l
    public final java.util.List<T> z() {
        return this.e;
    }

    public /* synthetic */ c(java.util.List list, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new java.util.ArrayList() : list);
    }

    public c(@D60.l java.util.List<T> list) {
        kotlin.jvm.internal.K.p(list, "data");
        this.e = list;
        this.e = java.util.Collections.synchronizedList(list);
    }
}
