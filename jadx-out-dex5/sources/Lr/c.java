package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class c implements q5.b {

    @i.O
    public final android.widget.LinearLayout a;

    @i.O
    public final android.widget.ImageView b;

    @i.O
    public final android.widget.ProgressBar c;

    public c(@i.O android.widget.LinearLayout rootView, @i.O android.widget.ImageView iconIv, @i.O android.widget.ProgressBar progressBar) {
        this.a = rootView;
        this.b = iconIv;
        this.c = progressBar;
    }

    @i.O
    public static Lr.c b(@i.O android.view.LayoutInflater inflater, @i.Q android.view.ViewGroup parent, boolean attachToParent) {
        android.view.View viewInflate = inflater.inflate(Jr.k.m.d0, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @i.O
    public static Lr.c bind(@i.O android.view.View rootView) {
        int i = Jr.k.j.x7;
        android.widget.ImageView imageView = (android.widget.ImageView) q5.c.a(rootView, i);
        if (imageView != null) {
            i = Jr.k.j.Qb;
            android.widget.ProgressBar progressBar = (android.widget.ProgressBar) q5.c.a(rootView, i);
            if (progressBar != null) {
                return new Lr.c((android.widget.LinearLayout) rootView, imageView, progressBar);
            }
        }
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @i.O
    public static Lr.c inflate(@i.O android.view.LayoutInflater inflater) {
        return b(inflater, null, false);
    }

    @i.O
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public android.widget.LinearLayout getRoot() {
        return this.a;
    }
}
