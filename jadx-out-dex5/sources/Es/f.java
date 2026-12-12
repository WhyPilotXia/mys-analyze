package Es;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class f<T> extends Es.c<T> implements Es.a<T> {
    public static final int l = 8;

    @D60.l
    public final android.content.Context g;

    @D60.m
    public final android.view.View.OnClickListener h;

    @D60.m
    public final android.view.View.OnLongClickListener i;

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.Integer> j;

    @D60.l
    @android.annotation.SuppressLint({"UseSparseArrays"})
    public final java.util.HashMap<java.lang.Integer, java.lang.Class<? extends com.mihoyo.lifeclean.common.recyclerview.a<?>>> k;

    public /* synthetic */ f(android.content.Context context, java.util.List list, android.view.View.OnClickListener onClickListener, android.view.View.OnLongClickListener onLongClickListener, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new java.util.ArrayList() : list, (i & 4) != 0 ? null : onClickListener, (i & 8) != 0 ? null : onLongClickListener);
    }

    public static /* synthetic */ void H(Es.f fVar, java.util.List list, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        fVar.G(list, z);
    }

    @D60.l
    public final android.content.Context D() {
        return this.g;
    }

    public final int E(java.lang.Class<?> cls, java.lang.Class<? extends com.mihoyo.lifeclean.common.recyclerview.a<?>> cls2) {
        return (cls.hashCode() * 31) + cls2.hashCode();
    }

    public final void F(@D60.l java.lang.Class<?> cls, @D60.l java.lang.Class<? extends com.mihoyo.lifeclean.common.recyclerview.a<?>> cls2) {
        kotlin.jvm.internal.K.p(cls, "dataClass");
        kotlin.jvm.internal.K.p(cls2, "viewClass");
        int iE = E(cls, cls2);
        this.j.put(cls.getName(), java.lang.Integer.valueOf(iE));
        this.k.put(java.lang.Integer.valueOf(iE), cls2);
    }

    public final void G(@D60.l java.util.List<? extends T> list, boolean z) {
        kotlin.jvm.internal.K.p(list, "datas");
        if (z) {
            z().clear();
            z().addAll(list);
            notifyDataSetChanged();
        } else {
            int size = z().size();
            z().addAll(list);
            notifyItemRangeInserted(size, list.size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Es.a
    @D60.m
    public com.mihoyo.lifeclean.common.recyclerview.a<?> f(int i) {
        android.view.View.OnLongClickListener onLongClickListener;
        android.view.View.OnClickListener onClickListener;
        java.lang.Class<? extends com.mihoyo.lifeclean.common.recyclerview.a<?>> cls = this.k.get(java.lang.Integer.valueOf(i));
        if (cls == null) {
            return null;
        }
        com.mihoyo.lifeclean.common.recyclerview.a<?> aVar = (com.mihoyo.lifeclean.common.recyclerview.a) cls.getDeclaredConstructor(android.content.Context.class).newInstance(this.g);
        boolean z = aVar instanceof android.view.View;
        if (z && (onClickListener = this.h) != null) {
            ((android.view.View) aVar).setOnClickListener(onClickListener);
        }
        if (z && (onLongClickListener = this.i) != null) {
            ((android.view.View) aVar).setOnLongClickListener(onLongClickListener);
        }
        return aVar;
    }

    @Override // Es.a
    public int i(@D60.l T t) {
        kotlin.jvm.internal.K.p(t, "data");
        java.lang.Integer num = this.j.get(t.getClass().getName());
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@D60.l android.content.Context context, @D60.l java.util.List<T> list, @D60.m android.view.View.OnClickListener onClickListener, @D60.m android.view.View.OnLongClickListener onLongClickListener) {
        super(list);
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(list, "dataList");
        this.g = context;
        this.h = onClickListener;
        this.i = onLongClickListener;
        this.j = new java.util.HashMap<>();
        this.k = new java.util.HashMap<>();
    }
}
