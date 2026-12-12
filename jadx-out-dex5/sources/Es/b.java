package Es;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class b<T> extends Es.c<T> {
    public static final int h = 8;

    @D60.l
    public final java.util.HashMap<java.lang.Integer, java.lang.Integer> g;

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        java.util.List list = null;
        this(list, 1, list);
    }

    public final int D(int i) {
        java.lang.Integer num = this.g.get(java.lang.Integer.valueOf(i));
        return i - (num != null ? num.intValue() : 0);
    }

    public abstract boolean E(T t);

    @Override // Es.c
    public void onBindViewHolder(@D60.l androidx.recyclerview.widget.RecyclerView.F f, int i) {
        kotlin.jvm.internal.K.p(f, "holder");
        int i2 = 0;
        if (i >= 0) {
            int i3 = 0;
            while (true) {
                if (!E(z().get(i2))) {
                    i3++;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
            i2 = i3;
        }
        this.g.put(java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(i2));
        super.onBindViewHolder(f, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@D60.l java.util.List<T> list) {
        super(list);
        kotlin.jvm.internal.K.p(list, "data");
        this.g = new java.util.HashMap<>();
    }

    public /* synthetic */ b(java.util.List list, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new java.util.ArrayList() : list);
    }
}
