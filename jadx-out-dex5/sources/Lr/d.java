package Lr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d implements q5.b {

    @i.O
    public final android.view.View a;

    @i.O
    public final android.widget.TextView b;

    @i.O
    public final com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.FullScreenPlayerWidget c;

    @i.O
    public final com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.StartBtnPlayerWidget d;

    @i.O
    public final android.widget.TextView e;

    @i.O
    public final android.widget.TextView f;

    public d(@i.O android.view.View rootView, @i.O android.widget.TextView btnSelectResolution, @i.O com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.FullScreenPlayerWidget btnVideoRotate, @i.O com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.StartBtnPlayerWidget start, @i.O android.widget.TextView tvSpeed, @i.O android.widget.TextView tvVideoProcess) {
        this.a = rootView;
        this.b = btnSelectResolution;
        this.c = btnVideoRotate;
        this.d = start;
        this.e = tvSpeed;
        this.f = tvVideoProcess;
    }

    @i.O
    public static Lr.d a(@i.O android.view.LayoutInflater inflater, @i.O android.view.ViewGroup parent) {
        if (parent == null) {
            throw new java.lang.NullPointerException("parent");
        }
        inflater.inflate(Jr.k.m.T1, parent);
        return bind(parent);
    }

    @i.O
    public static Lr.d bind(@i.O android.view.View rootView) {
        int i = Jr.k.j.B2;
        android.widget.TextView textView = (android.widget.TextView) q5.c.a(rootView, i);
        if (textView != null) {
            i = Jr.k.j.D2;
            com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.FullScreenPlayerWidget fullScreenPlayerWidget = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.FullScreenPlayerWidget) q5.c.a(rootView, i);
            if (fullScreenPlayerWidget != null) {
                i = Jr.k.j.Fd;
                com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.StartBtnPlayerWidget startBtnPlayerWidget = (com.mihoyo.hyperion.video.plugin.widget.newplayerwidget.StartBtnPlayerWidget) q5.c.a(rootView, i);
                if (startBtnPlayerWidget != null) {
                    i = Jr.k.j.ff;
                    android.widget.TextView textView2 = (android.widget.TextView) q5.c.a(rootView, i);
                    if (textView2 != null) {
                        i = Jr.k.j.hf;
                        android.widget.TextView textView3 = (android.widget.TextView) q5.c.a(rootView, i);
                        if (textView3 != null) {
                            return new Lr.d(rootView, textView, fullScreenPlayerWidget, startBtnPlayerWidget, textView2, textView3);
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
