package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l implements q5.b {

    @i.O
    public final android.view.View a;

    @i.O
    public final android.widget.FrameLayout b;

    @i.O
    public final android.widget.TextView c;

    public l(@i.O android.view.View rootView, @i.O android.widget.FrameLayout btnTrafficPlay, @i.O android.widget.TextView tvTrafficTip) {
        this.a = rootView;
        this.b = btnTrafficPlay;
        this.c = tvTrafficTip;
    }

    @i.O
    public static Lr.l a(@i.O android.view.LayoutInflater inflater, @i.O android.view.ViewGroup parent) {
        if (parent == null) {
            throw new java.lang.NullPointerException("parent");
        }
        inflater.inflate(Jr.k.m.b2, parent);
        return bind(parent);
    }

    @i.O
    public static Lr.l bind(@i.O android.view.View rootView) {
        int i = Jr.k.j.C2;
        android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) q5.c.a(rootView, i);
        if (frameLayout != null) {
            i = Jr.k.j.gf;
            android.widget.TextView textView = (android.widget.TextView) q5.c.a(rootView, i);
            if (textView != null) {
                return new Lr.l(rootView, frameLayout, textView);
            }
        }
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @i.O
    public android.view.View getRoot() {
        return this.a;
    }
}
