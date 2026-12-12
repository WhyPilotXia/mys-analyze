package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class m implements q5.b {

    @i.O
    public final android.widget.FrameLayout a;

    @i.O
    public final android.widget.TextView b;

    @i.O
    public final android.widget.TextView c;

    @i.O
    public final android.widget.ImageView d;

    public m(@i.O android.widget.FrameLayout rootView, @i.O android.widget.TextView tvVideoProgressDialogCurrent, @i.O android.widget.TextView tvVideoProgressDialogTotal, @i.O android.widget.ImageView videoProgressDialogIcon) {
        this.a = rootView;
        this.b = tvVideoProgressDialogCurrent;
        this.c = tvVideoProgressDialogTotal;
        this.d = videoProgressDialogIcon;
    }

    @i.O
    public static Lr.m b(@i.O android.view.LayoutInflater inflater, @i.Q android.view.ViewGroup parent, boolean attachToParent) {
        android.view.View viewInflate = inflater.inflate(Jr.k.m.G3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @i.O
    public static Lr.m bind(@i.O android.view.View rootView) {
        int i = Jr.k.j.rf;
        android.widget.TextView textView = (android.widget.TextView) q5.c.a(rootView, i);
        if (textView != null) {
            i = Jr.k.j.sf;
            android.widget.TextView textView2 = (android.widget.TextView) q5.c.a(rootView, i);
            if (textView2 != null) {
                i = Jr.k.j.Ef;
                android.widget.ImageView imageView = (android.widget.ImageView) q5.c.a(rootView, i);
                if (imageView != null) {
                    return new Lr.m((android.widget.FrameLayout) rootView, textView, textView2, imageView);
                }
            }
        }
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @i.O
    public static Lr.m inflate(@i.O android.view.LayoutInflater inflater) {
        return b(inflater, null, false);
    }

    @i.O
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public android.widget.FrameLayout getRoot() {
        return this.a;
    }
}
