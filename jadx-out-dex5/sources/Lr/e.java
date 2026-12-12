package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e implements q5.b {

    @i.O
    public final android.view.View a;

    @i.O
    public final android.widget.ImageView b;

    @i.O
    public final android.widget.TextView c;

    @i.O
    public final android.widget.ImageView d;

    @i.O
    public final android.widget.TextView e;

    @i.O
    public final android.widget.ImageView f;

    @i.O
    public final android.widget.TextView g;

    public e(@i.O android.view.View rootView, @i.O android.widget.ImageView gestureBrightnessIv, @i.O android.widget.TextView gestureBrightnessTv, @i.O android.widget.ImageView gestureProgressIv, @i.O android.widget.TextView gestureProgressTv, @i.O android.widget.ImageView gestureVolumeIv, @i.O android.widget.TextView gestureVolumeTv) {
        this.a = rootView;
        this.b = gestureBrightnessIv;
        this.c = gestureBrightnessTv;
        this.d = gestureProgressIv;
        this.e = gestureProgressTv;
        this.f = gestureVolumeIv;
        this.g = gestureVolumeTv;
    }

    @i.O
    public static Lr.e a(@i.O android.view.LayoutInflater inflater, @i.O android.view.ViewGroup parent) {
        if (parent == null) {
            throw new java.lang.NullPointerException("parent");
        }
        inflater.inflate(Jr.k.m.U1, parent);
        return bind(parent);
    }

    @i.O
    public static Lr.e bind(@i.O android.view.View rootView) {
        int i = Jr.k.j.D6;
        android.widget.ImageView imageView = (android.widget.ImageView) q5.c.a(rootView, i);
        if (imageView != null) {
            i = Jr.k.j.E6;
            android.widget.TextView textView = (android.widget.TextView) q5.c.a(rootView, i);
            if (textView != null) {
                i = Jr.k.j.G6;
                android.widget.ImageView imageView2 = (android.widget.ImageView) q5.c.a(rootView, i);
                if (imageView2 != null) {
                    i = Jr.k.j.H6;
                    android.widget.TextView textView2 = (android.widget.TextView) q5.c.a(rootView, i);
                    if (textView2 != null) {
                        i = Jr.k.j.I6;
                        android.widget.ImageView imageView3 = (android.widget.ImageView) q5.c.a(rootView, i);
                        if (imageView3 != null) {
                            i = Jr.k.j.J6;
                            android.widget.TextView textView3 = (android.widget.TextView) q5.c.a(rootView, i);
                            if (textView3 != null) {
                                return new Lr.e(rootView, imageView, textView, imageView2, textView2, imageView3, textView3);
                            }
                        }
                    }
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
