package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i implements q5.b {

    @i.O
    public final android.view.View a;

    @i.O
    public final android.view.View b;

    @i.O
    public final android.widget.FrameLayout c;

    @i.O
    public final org.libpag.PAGView d;

    @i.O
    public final com.mihoyo.sora.widget.vector.ClipLayout e;

    public i(@i.O android.view.View rootView, @i.O android.view.View guideBgView, @i.O android.widget.FrameLayout guideView, @i.O org.libpag.PAGView pagView, @i.O com.mihoyo.sora.widget.vector.ClipLayout speedView) {
        this.a = rootView;
        this.b = guideBgView;
        this.c = guideView;
        this.d = pagView;
        this.e = speedView;
    }

    @i.O
    public static Lr.i a(@i.O android.view.LayoutInflater inflater, @i.O android.view.ViewGroup parent) {
        if (parent == null) {
            throw new java.lang.NullPointerException("parent");
        }
        inflater.inflate(Jr.k.m.Y1, parent);
        return bind(parent);
    }

    @i.O
    public static Lr.i bind(@i.O android.view.View rootView) {
        com.mihoyo.sora.widget.vector.ClipLayout clipLayoutA;
        int i = Jr.k.j.e7;
        android.view.View viewA = q5.c.a(rootView, i);
        if (viewA != null) {
            i = Jr.k.j.f7;
            android.widget.FrameLayout frameLayout = (android.widget.FrameLayout) q5.c.a(rootView, i);
            if (frameLayout != null) {
                i = Jr.k.j.Ra;
                org.libpag.PAGView pAGView = (org.libpag.PAGView) q5.c.a(rootView, i);
                if (pAGView != null && (clipLayoutA = q5.c.a(rootView, (i = Jr.k.j.ud))) != null) {
                    return new Lr.i(rootView, viewA, frameLayout, pAGView, clipLayoutA);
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
