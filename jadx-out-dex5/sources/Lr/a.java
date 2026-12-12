package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a implements q5.b {

    @i.O
    public final com.mihoyo.sora.widget.vector.ClipLayout a;

    @i.O
    public final androidx.appcompat.widget.AppCompatImageView b;

    @i.O
    public final android.widget.ImageView c;

    @i.O
    public final com.mihoyo.sora.widget.vector.ClipLayout d;

    @i.O
    public final androidx.constraintlayout.widget.ConstraintLayout e;

    @i.O
    public final com.mihoyo.sora.widget.vector.ClipLayout f;

    @i.O
    public final android.widget.TextView g;

    @i.O
    public final android.widget.TextView h;

    public a(@i.O com.mihoyo.sora.widget.vector.ClipLayout rootView, @i.O androidx.appcompat.widget.AppCompatImageView arrow, @i.O android.widget.ImageView avatar, @i.O com.mihoyo.sora.widget.vector.ClipLayout avatarContainer, @i.O androidx.constraintlayout.widget.ConstraintLayout contentRoot, @i.O com.mihoyo.sora.widget.vector.ClipLayout separator, @i.O android.widget.TextView status, @i.O android.widget.TextView title) {
        this.a = rootView;
        this.b = arrow;
        this.c = avatar;
        this.d = avatarContainer;
        this.e = contentRoot;
        this.f = separator;
        this.g = status;
        this.h = title;
    }

    @i.O
    public static Lr.a b(@i.O android.view.LayoutInflater inflater, @i.Q android.view.ViewGroup parent, boolean attachToParent) {
        android.view.View viewInflate = inflater.inflate(Jr.k.m.C, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @i.O
    public static Lr.a bind(@i.O android.view.View rootView) {
        com.mihoyo.sora.widget.vector.ClipLayout clipLayoutA;
        androidx.constraintlayout.widget.ConstraintLayout constraintLayoutA;
        com.mihoyo.sora.widget.vector.ClipLayout clipLayoutA2;
        int i = Jr.k.j.W1;
        androidx.appcompat.widget.AppCompatImageView appCompatImageViewA = q5.c.a(rootView, i);
        if (appCompatImageViewA != null) {
            i = Jr.k.j.p2;
            android.widget.ImageView imageView = (android.widget.ImageView) q5.c.a(rootView, i);
            if (imageView != null && (clipLayoutA = q5.c.a(rootView, (i = Jr.k.j.q2))) != null && (constraintLayoutA = q5.c.a(rootView, (i = Jr.k.j.Q3))) != null && (clipLayoutA2 = q5.c.a(rootView, (i = Jr.k.j.Zc))) != null) {
                i = Jr.k.j.Ld;
                android.widget.TextView textView = (android.widget.TextView) q5.c.a(rootView, i);
                if (textView != null) {
                    i = Jr.k.j.Ge;
                    android.widget.TextView textView2 = (android.widget.TextView) q5.c.a(rootView, i);
                    if (textView2 != null) {
                        return new Lr.a((com.mihoyo.sora.widget.vector.ClipLayout) rootView, appCompatImageViewA, imageView, clipLayoutA, constraintLayoutA, clipLayoutA2, textView, textView2);
                    }
                }
            }
        }
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @i.O
    public static Lr.a inflate(@i.O android.view.LayoutInflater inflater) {
        return b(inflater, null, false);
    }

    @i.O
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.mihoyo.sora.widget.vector.ClipLayout getRoot() {
        return this.a;
    }
}
