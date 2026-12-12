package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k implements q5.b {

    @i.O
    public final android.view.View a;

    @i.O
    public final android.widget.TextView b;

    @i.O
    public final android.widget.SeekBar c;

    @i.O
    public final android.widget.TextView d;

    public k(@i.O android.view.View rootView, @i.O android.widget.TextView current, @i.O android.widget.SeekBar progress, @i.O android.widget.TextView total) {
        this.a = rootView;
        this.b = current;
        this.c = progress;
        this.d = total;
    }

    @i.O
    public static Lr.k a(@i.O android.view.LayoutInflater inflater, @i.O android.view.ViewGroup parent) {
        if (parent == null) {
            throw new java.lang.NullPointerException("parent");
        }
        inflater.inflate(Jr.k.m.a2, parent);
        return bind(parent);
    }

    @i.O
    public static Lr.k bind(@i.O android.view.View rootView) {
        int i = Jr.k.j.X3;
        android.widget.TextView textView = (android.widget.TextView) q5.c.a(rootView, i);
        if (textView != null) {
            i = Jr.k.j.Pb;
            android.widget.SeekBar seekBar = (android.widget.SeekBar) q5.c.a(rootView, i);
            if (seekBar != null) {
                i = Jr.k.j.Re;
                android.widget.TextView textView2 = (android.widget.TextView) q5.c.a(rootView, i);
                if (textView2 != null) {
                    return new Lr.k(rootView, textView, seekBar, textView2);
                }
            }
        }
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @i.O
    public android.view.View getRoot() {
        return this.a;
    }
}
