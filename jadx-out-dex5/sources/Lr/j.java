package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j implements q5.b {

    @i.O
    public final android.widget.ImageView a;

    @i.O
    public final android.widget.ImageView b;

    public j(@i.O android.widget.ImageView rootView, @i.O android.widget.ImageView start) {
        this.a = rootView;
        this.b = start;
    }

    @i.O
    public static Lr.j b(@i.O android.view.LayoutInflater inflater, @i.Q android.view.ViewGroup parent, boolean attachToParent) {
        android.view.View viewInflate = inflater.inflate(Jr.k.m.Z1, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @i.O
    public static Lr.j bind(@i.O android.view.View rootView) {
        if (rootView == null) {
            throw new java.lang.NullPointerException("rootView");
        }
        android.widget.ImageView imageView = (android.widget.ImageView) rootView;
        return new Lr.j(imageView, imageView);
    }

    @i.O
    public static Lr.j inflate(@i.O android.view.LayoutInflater inflater) {
        return b(inflater, null, false);
    }

    @i.O
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public android.widget.ImageView getRoot() {
        return this.a;
    }
}
