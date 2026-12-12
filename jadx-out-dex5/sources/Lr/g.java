package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g implements q5.b {

    @i.O
    public final android.view.View a;

    @i.O
    public final android.widget.ImageView b;

    @i.O
    public final android.widget.TextView c;

    public g(@i.O android.view.View rootView, @i.O android.widget.ImageView playIv, @i.O android.widget.TextView playTv) {
        this.a = rootView;
        this.b = playIv;
        this.c = playTv;
    }

    @i.O
    public static Lr.g a(@i.O android.view.LayoutInflater inflater, @i.O android.view.ViewGroup parent) {
        if (parent == null) {
            throw new java.lang.NullPointerException("parent");
        }
        inflater.inflate(Jr.k.m.W1, parent);
        return bind(parent);
    }

    @i.O
    public static Lr.g bind(@i.O android.view.View rootView) {
        int i = Jr.k.j.xb;
        android.widget.ImageView imageView = (android.widget.ImageView) q5.c.a(rootView, i);
        if (imageView != null) {
            i = Jr.k.j.zb;
            android.widget.TextView textView = (android.widget.TextView) q5.c.a(rootView, i);
            if (textView != null) {
                return new Lr.g(rootView, imageView, textView);
            }
        }
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @i.O
    public android.view.View getRoot() {
        return this.a;
    }
}
