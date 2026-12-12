package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b implements q5.b {

    @i.O
    public final android.widget.LinearLayout a;

    @i.O
    public final android.widget.LinearLayout b;

    @i.O
    public final androidx.recyclerview.widget.RecyclerView c;

    public b(@i.O android.widget.LinearLayout rootView, @i.O android.widget.LinearLayout contentLayout, @i.O androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.a = rootView;
        this.b = contentLayout;
        this.c = recyclerView;
    }

    @i.O
    public static Lr.b b(@i.O android.view.LayoutInflater inflater, @i.Q android.view.ViewGroup parent, boolean attachToParent) {
        android.view.View viewInflate = inflater.inflate(Jr.k.m.b0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @i.O
    public static Lr.b bind(@i.O android.view.View rootView) {
        android.widget.LinearLayout linearLayout = (android.widget.LinearLayout) rootView;
        int i = Jr.k.j.kc;
        androidx.recyclerview.widget.RecyclerView recyclerViewA = q5.c.a(rootView, i);
        if (recyclerViewA != null) {
            return new Lr.b(linearLayout, linearLayout, recyclerViewA);
        }
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @i.O
    public static Lr.b inflate(@i.O android.view.LayoutInflater inflater) {
        return b(inflater, null, false);
    }

    @i.O
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public android.widget.LinearLayout getRoot() {
        return this.a;
    }
}
