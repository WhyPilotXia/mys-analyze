package ks;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g extends androidx.recyclerview.widget.RecyclerView.o {
    public static final int e = 0;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public g(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int f() {
        return this.d;
    }

    public final int g() {
        return this.a;
    }

    public void getItemOffsets(@D60.l android.graphics.Rect rect, @D60.l android.view.View view, @D60.l androidx.recyclerview.widget.RecyclerView recyclerView, @D60.l androidx.recyclerview.widget.RecyclerView.B b) {
        kotlin.jvm.internal.K.p(rect, "outRect");
        kotlin.jvm.internal.K.p(view, "view");
        kotlin.jvm.internal.K.p(recyclerView, "parent");
        kotlin.jvm.internal.K.p(b, "state");
        rect.set(this.a, this.b, this.c, this.d);
    }

    public final int h() {
        return this.c;
    }

    public final int i() {
        return this.b;
    }
}
