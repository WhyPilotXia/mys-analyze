package ws;

@x0.v(parameters = 0)
/* renamed from: ws.s0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1836s0 extends xs.AbstractC1873a {

    @D60.l
    public static final ws.C1836s0.a f = new ws.C1836s0.a(null);
    public static final int g = 8;

    @D60.l
    public static final java.lang.String h = "default";

    @D60.l
    public static final java.lang.String i = "no_header";

    @D60.l
    public static final java.lang.String j = "no_header_default_color";

    @D60.l
    public static final java.lang.String k = "fullscreen";

    @D60.l
    public static final java.lang.String l = "mhy_presentation_style";

    @D60.l
    public static final java.lang.String m = "bbs_presentation_style";

    @D60.l
    public static final java.lang.String n = "mhy_presentation_style_android";

    @D60.l
    public static final java.lang.String o = "bbs_presentation_style_android";

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.E};

    /* renamed from: ws.s0$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@D60.l com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar, @D60.l yu.h hVar) {
            kotlin.jvm.internal.K.p(navigationBar, "value");
            kotlin.jvm.internal.K.p(hVar, "host");
            xs.AbstractC1873a.C0189a c0189a = xs.AbstractC1873a.c;
            ws.C1836s0 c1836s0 = new ws.C1836s0();
            com.mihoyo.hyperion.web2.bean.JSParams jSParams = new com.mihoyo.hyperion.web2.bean.JSParams();
            jSParams.setPayload(new com.mihoyo.hyperion.web2.bean.Payload(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, false, null, navigationBar, null, 0, null, null, 0, null, null, null, null, null, null, 0, null, 0.0f, 0.0f, null, null, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, 0L, false, null, -4194305, 536870911, null));
            Ky.N0 n0 = Ky.N0.a;
            c0189a.a(c1836s0, hVar, jSParams);
        }

        public final void b(@D60.l com.mihoyo.hyperion.web2.bean.StatusBar statusBar, @D60.l yu.h hVar) {
            kotlin.jvm.internal.K.p(statusBar, "value");
            kotlin.jvm.internal.K.p(hVar, "host");
            xs.AbstractC1873a.C0189a c0189a = xs.AbstractC1873a.c;
            ws.C1836s0 c1836s0 = new ws.C1836s0();
            com.mihoyo.hyperion.web2.bean.JSParams jSParams = new com.mihoyo.hyperion.web2.bean.JSParams();
            jSParams.setPayload(new com.mihoyo.hyperion.web2.bean.Payload(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, false, null, null, statusBar, 0, null, null, 0, null, null, null, null, null, null, 0, null, 0.0f, 0.0f, null, null, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, 0L, false, null, -8388609, 536870911, null));
            Ky.N0 n0 = Ky.N0.a;
            c0189a.a(c1836s0, hVar, jSParams);
        }

        public final void c(@D60.l java.lang.String str, @D60.l yu.h hVar) {
            kotlin.jvm.internal.K.p(str, "style");
            kotlin.jvm.internal.K.p(hVar, "host");
            xs.AbstractC1873a.C0189a c0189a = xs.AbstractC1873a.c;
            ws.C1836s0 c1836s0 = new ws.C1836s0();
            com.mihoyo.hyperion.web2.bean.JSParams jSParams = new com.mihoyo.hyperion.web2.bean.JSParams();
            jSParams.setPayload(new com.mihoyo.hyperion.web2.bean.Payload(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, false, str, null, null, 0, null, null, 0, null, null, null, null, null, null, 0, null, 0.0f, 0.0f, null, null, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, 0L, false, null, E20.e.v, 536870911, null));
            Ky.N0 n0 = Ky.N0.a;
            c0189a.a(c1836s0, hVar, jSParams);
        }

        public a() {
        }
    }

    public static final void t(com.mihoyo.hyperion.web2.bean.JSParams jSParams, ws.C1836s0 c1836s0, As.d dVar) {
        com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar = jSParams.getOptPayload().getNavigationBar();
        if (navigationBar != null) {
            c1836s0.u(dVar, navigationBar);
        }
        com.mihoyo.hyperion.web2.bean.StatusBar statusBar = jSParams.getOptPayload().getStatusBar();
        if (statusBar != null) {
            c1836s0.w(dVar, statusBar);
        }
        java.lang.String style = jSParams.getOptPayload().getStyle();
        if (style != null) {
            c1836s0.v(dVar, style);
        }
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        android.app.Activity activityHostActivity = hVar.hostActivity();
        final As.d dVar = activityHostActivity instanceof As.d ? (As.d) activityHostActivity : null;
        if (dVar == null) {
            return;
        }
        activityHostActivity.runOnUiThread(new java.lang.Runnable() { // from class: ws.r0
            @Override // java.lang.Runnable
            public final void run() {
                ws.C1836s0.t(jSParams, this, dVar);
            }
        });
    }

    public final void u(As.d dVar, com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar) {
        java.lang.String backgroundColor = navigationBar.getBackgroundColor();
        if (backgroundColor != null) {
            try {
                int color = android.graphics.Color.parseColor(backgroundColor);
                android.view.View viewN0 = dVar.n0();
                if (viewN0 != null) {
                    viewN0.setBackgroundColor(color);
                }
                android.view.View viewN02 = dVar.n0();
                if (viewN02 != null) {
                    viewN02.invalidate();
                    Ky.N0 n0 = Ky.N0.a;
                }
            } catch (java.lang.Exception e) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.e(e.getMessage() + org.slf4j.helpers.c.f + backgroundColor);
                Ky.N0 n02 = Ky.N0.a;
            }
        }
        java.lang.Boolean showBorder = navigationBar.getShowBorder();
        if (showBorder != null) {
            boolean zBooleanValue = showBorder.booleanValue();
            android.view.View viewT0 = dVar.t0();
            if (viewT0 != null) {
                au.D.n(viewT0, zBooleanValue);
            }
        }
        java.lang.String tintColor = navigationBar.getTintColor();
        if (tintColor != null) {
            try {
                int color2 = android.graphics.Color.parseColor(tintColor);
                android.widget.TextView textViewI0 = dVar.I0();
                if (textViewI0 != null) {
                    textViewI0.setTextColor(color2);
                }
                android.widget.ImageView imageViewX2 = dVar.X2();
                x(imageViewX2 != null ? imageViewX2.getDrawable() : null, color2);
                android.widget.ImageView imageViewC = dVar.C();
                x(imageViewC != null ? imageViewC.getDrawable() : null, color2);
                android.widget.ImageView imageViewL3 = dVar.l3();
                x(imageViewL3 != null ? imageViewL3.getDrawable() : null, color2);
            } catch (java.lang.Exception e2) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.e(e2.getMessage() + org.slf4j.helpers.c.f + tintColor);
                Ky.N0 n03 = Ky.N0.a;
            }
        }
    }

    public final void v(As.d dVar, java.lang.String str) {
        switch (str.hashCode()) {
            case 110066619:
                if (str.equals(k)) {
                    android.view.View viewN0 = dVar.n0();
                    if (viewN0 != null) {
                        Re.P.h0(viewN0);
                    }
                    android.view.View viewT2 = dVar.t2();
                    if (viewT2 != null) {
                        Re.P.h0(viewT2);
                    }
                    dVar.k1();
                }
                return;
            case 414123723:
                if (!str.equals(i)) {
                    return;
                }
                break;
            case 1053527409:
                if (!str.equals(j)) {
                    return;
                }
                break;
            case 1544803905:
                if (str.equals("default")) {
                    android.view.View viewN02 = dVar.n0();
                    if (viewN02 != null) {
                        Re.P.C0(viewN02);
                    }
                    dVar.b1();
                    dVar.k1();
                }
                return;
            default:
                return;
        }
        android.view.View viewN03 = dVar.n0();
        if (viewN03 != null) {
            Re.P.h0(viewN03);
        }
        dVar.b1();
        dVar.k1();
    }

    public final void w(As.d dVar, com.mihoyo.hyperion.web2.bean.StatusBar statusBar) {
        if (statusBar.isDark()) {
            dVar.F2(false);
        } else if (statusBar.isLight()) {
            dVar.F2(true);
        }
    }

    public final android.graphics.drawable.Drawable x(android.graphics.drawable.Drawable drawable, @i.l int i2) {
        if (drawable == null) {
            return null;
        }
        android.graphics.drawable.Drawable drawableMutate = j2.c.r(drawable).mutate();
        kotlin.jvm.internal.K.o(drawableMutate, "mutate(...)");
        j2.c.n(drawableMutate, i2);
        return drawableMutate;
    }
}
