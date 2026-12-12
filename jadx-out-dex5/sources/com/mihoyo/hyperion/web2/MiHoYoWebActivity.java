package com.mihoyo.hyperion.web2;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nMiHoYoWebActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiHoYoWebActivity.kt\ncom/mihoyo/hyperion/web2/MiHoYoWebActivity\n+ 2 RxBus.kt\ncom/mihoyo/commlib/rx/bus/RxBus\n+ 3 MiHoYoWebActivity.kt\ncom/mihoyo/hyperion/web2/MiHoYoWebActivity$Companion\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 View.kt\nandroidx/core/view/ViewKt\n+ 7 LifeClean.kt\ncom/mihoyo/lifeclean/LifeClean$PresenterFactory\n*L\n1#1,1709:1\n24#2:1710\n24#2:1721\n24#2:1750\n167#3,5:1711\n167#3,5:1716\n167#3,5:1722\n167#3,5:1728\n167#3,5:1735\n167#3,5:1740\n167#3,5:1745\n167#3,5:1751\n167#3,5:1756\n167#3,5:1761\n167#3,5:1766\n167#3,5:1771\n167#3,5:1776\n167#3,5:1784\n167#3,5:1829\n167#3,5:1834\n167#3,5:1839\n167#3,5:1844\n167#3,5:1852\n167#3,5:1857\n167#3,5:1862\n1#4:1727\n1869#5,2:1733\n1761#5,3:1781\n1563#5:1825\n1634#5,3:1826\n310#6:1789\n326#6,4:1790\n311#6:1794\n326#6,4:1795\n326#6,4:1799\n326#6,4:1803\n310#6:1807\n326#6,4:1808\n311#6:1812\n326#6,4:1813\n326#6,4:1817\n326#6,4:1821\n180#7,3:1849\n*S KotlinDebug\n*F\n+ 1 MiHoYoWebActivity.kt\ncom/mihoyo/hyperion/web2/MiHoYoWebActivity\n*L\n400#1:1710\n458#1:1721\n1014#1:1750\n424#1:1711,5\n442#1:1716,5\n476#1:1722,5\n599#1:1728,5\n951#1:1735,5\n965#1:1740,5\n999#1:1745,5\n1155#1:1751,5\n1170#1:1756,5\n1290#1:1761,5\n1294#1:1766,5\n1302#1:1771,5\n1357#1:1776,5\n1373#1:1784,5\n1533#1:1829,5\n1635#1:1834,5\n1662#1:1839,5\n1667#1:1844,5\n968#1:1852,5\n971#1:1857,5\n1208#1:1862,5\n623#1:1733,2\n1363#1:1781,3\n1501#1:1825\n1501#1:1826,3\n1411#1:1789\n1411#1:1790,4\n1411#1:1794\n1414#1:1795,4\n1417#1:1799,4\n1420#1:1803,4\n1424#1:1807\n1424#1:1808,4\n1424#1:1812\n1427#1:1813,4\n1430#1:1817,4\n1433#1:1821,4\n307#1:1849,3\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public class MiHoYoWebActivity extends com.mihoyo.sora.web.core.CommWebActivity implements Ri.u, yu.h, As.d, As.c, As.g, ws.z1.a, com.mihoyo.hyperion.game.login.b, cu.a {
    public static final int K0 = 3;

    @D60.l
    public static final java.lang.String L0 = "MiHoYoSDKInvoke";

    @D60.l
    public static final java.lang.String P0 = "RESULT_PAYLOAD_NAME";

    @D60.l
    public static final java.lang.String S0 = "RESULT_PAYLOAD_BODY";

    @D60.l
    public static final com.mihoyo.hyperion.web2.MiHoYoWebActivity.b U = new com.mihoyo.hyperion.web2.MiHoYoWebActivity.b(null);
    public static final int V = 8;

    @D60.l
    public static final java.lang.String V0 = "personalizationSwitchStatus";
    public static final boolean W = true;

    @D60.l
    public static final java.lang.String X = "MiHoYoWebDebug";

    @D60.l
    public static final java.lang.String Y = "reverse_color";
    public static final int Z = 1;
    public static final int k0 = 2;

    @D60.l
    public static final java.lang.String k1 = "is_web_access_album_allowed";
    public boolean B;

    @D60.m
    public Ve.q C;

    @D60.m
    public java.lang.Boolean E;
    public int F;
    public boolean G;
    public long M;

    @D60.m
    public android.webkit.ValueCallback<android.net.Uri> h;

    @D60.m
    public android.webkit.ValueCallback<android.net.Uri[]> i;

    @D60.m
    public java.lang.String j;

    @D60.m
    public java.lang.String k;
    public boolean m;
    public int n;
    public boolean p;
    public boolean v;
    public boolean w;
    public int y;

    @D60.m
    public com.mihoyo.hyperion.utils.WindowInsetsHelper z;

    @D60.l
    public final kotlin.Lazy l = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.B
        public final java.lang.Object invoke() {
            return java.lang.Integer.valueOf(com.mihoyo.hyperion.web2.MiHoYoWebActivity.h6(this.a));
        }
    });

    @D60.l
    public java.lang.String o = "";

    @D60.l
    public final kotlin.Lazy q = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.G
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.M7();
        }
    });

    @D60.l
    public final kotlin.Lazy r = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.H
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.S6();
        }
    });

    @D60.l
    public final kotlin.Lazy s = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.I
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.K7(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy t = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.J
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.k6(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy u = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.K
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.P6(this.a);
        }
    });
    public boolean x = true;

    @D60.l
    public final kotlin.Lazy A = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.M
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.b8(this.a);
        }
    });
    public boolean D = true;

    @D60.l
    public final yi.j.a H = new com.mihoyo.hyperion.web2.MiHoYoWebActivity.h();

    @D60.l
    public final kotlin.Lazy I = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.N
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.n7(this.a);
        }
    });

    @D60.l
    public java.lang.String J = "";

    @D60.l
    public java.lang.String K = "";

    @D60.l
    public final androidx.lifecycle.Z<yp.j> L = new androidx.lifecycle.Z() { // from class: qs.O
        public final void onChanged(java.lang.Object obj) {
            com.mihoyo.hyperion.web2.MiHoYoWebActivity.o7(this.a, (yp.j) obj);
        }
    };

    @D60.l
    public final kotlin.Lazy N = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.P
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.i6();
        }
    });

    @D60.l
    public final kotlin.Lazy O = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.C
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.j6();
        }
    });

    @D60.l
    public final kotlin.Lazy P = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.D
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.Y7(this.a);
        }
    });

    @D60.l
    public final kotlin.Lazy Q = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.E
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.X7(this.a);
        }
    });

    @D60.l
    public final java.util.List<java.lang.String> R = Ny.H.O(new java.lang.String[]{".event-tool.mihoyo.com", ".event-tool.miyoushe.com"});

    @D60.l
    public final kotlin.Lazy S = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: qs.F
        public final java.lang.Object invoke() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.Q6(this.a);
        }
    });

    @D60.l
    public cu.j T = new cu.j();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ com.mihoyo.hyperion.web2.MiHoYoWebActivity.a[] $VALUES;

        @D60.l
        public static final com.mihoyo.hyperion.web2.MiHoYoWebActivity.a.C0097a Companion;
        public static final com.mihoyo.hyperion.web2.MiHoYoWebActivity.a DARK = new com.mihoyo.hyperion.web2.MiHoYoWebActivity.a("DARK", 0, "dark", yi.o.e.K2);
        public static final com.mihoyo.hyperion.web2.MiHoYoWebActivity.a LIGHT = new com.mihoyo.hyperion.web2.MiHoYoWebActivity.a("LIGHT", 1, "light", yi.o.e.Z2);
        private final int colorRes;

        @D60.l
        private final java.lang.String key;

        @kotlin.jvm.internal.r0({"SMAP\nMiHoYoWebActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiHoYoWebActivity.kt\ncom/mihoyo/hyperion/web2/MiHoYoWebActivity$BgStyle$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1709:1\n1310#2,2:1710\n*S KotlinDebug\n*F\n+ 1 MiHoYoWebActivity.kt\ncom/mihoyo/hyperion/web2/MiHoYoWebActivity$BgStyle$Companion\n*L\n1704#1:1710,2\n*E\n"})
        /* renamed from: com.mihoyo.hyperion.web2.MiHoYoWebActivity$a$a, reason: collision with other inner class name */
        public static final class C0097a {
            public /* synthetic */ C0097a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @D60.l
            public final com.mihoyo.hyperion.web2.MiHoYoWebActivity.a a(@D60.l java.lang.String str) {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.a aVar;
                kotlin.jvm.internal.K.p(str, "key");
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.a[] aVarArrValues = com.mihoyo.hyperion.web2.MiHoYoWebActivity.a.values();
                int length = aVarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrValues[i];
                    if (kotlin.jvm.internal.K.g(aVar.getKey(), str)) {
                        break;
                    }
                    i++;
                }
                return aVar == null ? com.mihoyo.hyperion.web2.MiHoYoWebActivity.a.LIGHT : aVar;
            }

            public C0097a() {
            }
        }

        private static final /* synthetic */ com.mihoyo.hyperion.web2.MiHoYoWebActivity.a[] $values() {
            return new com.mihoyo.hyperion.web2.MiHoYoWebActivity.a[]{DARK, LIGHT};
        }

        static {
            com.mihoyo.hyperion.web2.MiHoYoWebActivity.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
            Companion = new com.mihoyo.hyperion.web2.MiHoYoWebActivity.a.C0097a(null);
        }

        private a(java.lang.String str, @i.n int i, java.lang.String str2, int i2) {
            this.key = str2;
            this.colorRes = i2;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<com.mihoyo.hyperion.web2.MiHoYoWebActivity.a> getEntries() {
            return $ENTRIES;
        }

        public static com.mihoyo.hyperion.web2.MiHoYoWebActivity.a valueOf(java.lang.String str) {
            return (com.mihoyo.hyperion.web2.MiHoYoWebActivity.a) java.lang.Enum.valueOf(com.mihoyo.hyperion.web2.MiHoYoWebActivity.a.class, str);
        }

        public static com.mihoyo.hyperion.web2.MiHoYoWebActivity.a[] values() {
            return (com.mihoyo.hyperion.web2.MiHoYoWebActivity.a[]) $VALUES.clone();
        }

        public final int getColorRes() {
            return this.colorRes;
        }

        @D60.l
        public final java.lang.String getKey() {
            return this.key;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void b(kotlin.jvm.functions.Function0<java.lang.String> function0) {
            try {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(com.mihoyo.hyperion.web2.MiHoYoWebActivity.X, (java.lang.String) function0.invoke());
            } catch (java.lang.Exception unused) {
            }
        }

        public final void c(@D60.l android.content.Context context, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(context, "context");
            kotlin.jvm.internal.K.p(str, "url");
            Dj.d dVarA = xp.f.a.a();
            if (dVarA != null) {
                dVarA.P();
            }
            eh.a.c.o(str);
            android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.mihoyo.hyperion.web2.MiHoYoWebActivity.class);
            com.mihoyo.sora.web.core.CommWebActivity.a.b(com.mihoyo.sora.web.core.CommWebActivity.e, intent, str, 0, 4, (java.lang.Object) null);
            if (!(context instanceof android.app.Activity)) {
                intent.addFlags(x60.c.C);
            }
            context.startActivity(intent);
        }

        public final java.lang.String d(java.lang.String str) {
            java.lang.String str2 = "";
            if (str == null || str.length() == 0) {
                return "";
            }
            try {
                android.net.Uri uri = android.net.Uri.parse(str);
                java.lang.String host = uri.getHost();
                if (host == null) {
                    host = "";
                }
                java.lang.String path = uri.getPath();
                if (path != null) {
                    str2 = path;
                }
                return host + str2;
            } catch (java.lang.Exception unused) {
                return str;
            }
        }

        public b() {
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mihoyo.hyperion.game.login.bean.UrlResultBean.Status.values().length];
            try {
                iArr[com.mihoyo.hyperion.game.login.bean.UrlResultBean.Status.DEFAULT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.hyperion.game.login.bean.UrlResultBean.Status.ALLOW.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.hyperion.game.login.bean.UrlResultBean.Status.BLOCK.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final class d implements We.i {
        public d() {
        }

        public static final Ky.N0 b(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackTo");
            jsCallbackBean.getData().put("height", java.lang.Integer.valueOf(Re.U0.w(We.h.b())));
            return Ky.N0.a;
        }

        public void onKeyboardHide() {
            As.q.p(As.q.a, com.mihoyo.hyperion.web2.MiHoYoWebActivity.this.t6(), "onKeyboardHide", null, 2, null);
        }

        public void onKeyboardShow() {
            As.q.a.o(com.mihoyo.hyperion.web2.MiHoYoWebActivity.this.t6(), "onKeyboardShow", new kotlin.jvm.functions.Function1() { // from class: qs.e0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.web2.MiHoYoWebActivity.d.b((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            });
        }
    }

    public static final class e implements Cg.c {
        public e() {
        }

        public java.lang.String a() {
            return com.mihoyo.hyperion.web2.MiHoYoWebActivity.this.K;
        }

        public boolean b() {
            Hu.t tVarF;
            Hu.i iVarE6 = com.mihoyo.hyperion.web2.MiHoYoWebActivity.this.E6();
            if (iVarE6 == null || (tVarF = iVarE6.f(com.mihoyo.hyperion.web2.MiHoYoWebActivity.this.K)) == null) {
                return false;
            }
            return tVarF.l();
        }
    }

    @kotlin.jvm.internal.r0({"SMAP\nMiHoYoWebActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiHoYoWebActivity.kt\ncom/mihoyo/hyperion/web2/MiHoYoWebActivity$webBlankDelegate$2$2\n+ 2 MiHoYoWebActivity.kt\ncom/mihoyo/hyperion/web2/MiHoYoWebActivity$Companion\n*L\n1#1,1709:1\n167#2,5:1710\n*S KotlinDebug\n*F\n+ 1 MiHoYoWebActivity.kt\ncom/mihoyo/hyperion/web2/MiHoYoWebActivity$webBlankDelegate$2$2\n*L\n1256#1:1710,5\n*E\n"})
    public static final class f implements Cg.b {
        public boolean isLogin() {
            return Qq.e.a.k0();
        }

        public void logD(java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.d(str);
        }

        public void report(java.lang.String str, java.util.HashMap<java.lang.String, java.lang.String> map, java.util.HashMap<java.lang.String, java.lang.Double> map2, org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.K.p(str, "name");
            kotlin.jvm.internal.K.p(map, "dimension");
            kotlin.jvm.internal.K.p(map2, "metrics");
            kotlin.jvm.internal.K.p(jSONObject, "extra");
            com.mihoyo.hyperion.web2.MiHoYoWebActivity.b bVar = com.mihoyo.hyperion.web2.MiHoYoWebActivity.U;
            try {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(com.mihoyo.hyperion.web2.MiHoYoWebActivity.X, "webBlankDelegate report: name=" + str + ", dimension=" + map + ", metrics=" + map2);
            } catch (java.lang.Exception unused) {
            }
            aq.a.f(str, map, map2, jSONObject);
        }
    }

    public static final class g implements Iu.a {
        public boolean a(java.lang.String str) {
            return vs.C1766b.a.b(str);
        }
    }

    public /* synthetic */ class h implements yi.j.a, kotlin.jvm.internal.C {
        public h() {
        }

        public final boolean equals(java.lang.Object obj) {
            if ((obj instanceof yi.j.a) && (obj instanceof kotlin.jvm.internal.C)) {
                return kotlin.jvm.internal.K.g(getFunctionDelegate(), ((kotlin.jvm.internal.C) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Ky.x<?> getFunctionDelegate() {
            return new kotlin.jvm.internal.G(1, com.mihoyo.hyperion.web2.MiHoYoWebActivity.this, com.mihoyo.hyperion.web2.MiHoYoWebActivity.class, "applyWebTheme", "applyWebTheme(Lcom/mihoyo/hyperion/framework/base/skin/ThemeSnapshot;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final void onThemeChanged(yi.y yVar) {
            kotlin.jvm.internal.K.p(yVar, "p0");
            com.mihoyo.hyperion.web2.MiHoYoWebActivity.this.Y5(yVar);
        }
    }

    public static final Ky.N0 A6(kotlin.jvm.functions.Function1 function1, android.view.WindowInsets windowInsets) {
        if (windowInsets == null) {
            function1.invoke(0);
        } else {
            function1.invoke(java.lang.Integer.valueOf(com.mihoyo.hyperion.utils.WindowInsetsHelper.Companion.getInsetsValue(windowInsets).getTop()));
        }
        return Ky.N0.a;
    }

    public static final void A7(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 D7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        miHoYoWebActivity.a7();
        return Ky.N0.a;
    }

    public static final Ky.N0 E7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        miHoYoWebActivity.finish();
        return Ky.N0.a;
    }

    private final void F7(java.lang.String str) {
        v6().t0(str);
        v6().show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I6() {
        We.g mKeyboardManager;
        this.n = getResources().getConfiguration().orientation;
        com.mihoyo.hyperion.web2.MiHoYoWebActivity.a aVarM6 = m6(this.J);
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH4 = H4();
        if (webViewContainerH4 != null) {
            webViewContainerH4.setBackgroundColor(d2.d.getColor(this, aVarM6.getColorRes()));
        }
        android.view.View viewT2 = t2();
        if (viewT2 != null) {
            au.D.p(viewT2);
            android.view.View viewN0 = n0();
            android.graphics.drawable.Drawable background = viewN0 != null ? viewN0.getBackground() : null;
            if (background instanceof android.graphics.drawable.ColorDrawable) {
                viewT2.setBackgroundColor(((android.graphics.drawable.ColorDrawable) background).getColor());
            }
            this.z = com.mihoyo.hyperion.utils.WindowInsetsHelperKt.fixInsetsByPadding(viewT2, new com.mihoyo.hyperion.utils.WindowInsetsHelper.OnWindowInsetsChangedListener() { // from class: qs.r
                public final android.view.WindowInsets onWindowInsetsChanged(android.view.View view, com.mihoyo.hyperion.utils.WindowInsetsHelper windowInsetsHelper, android.view.WindowInsets windowInsets) {
                    return com.mihoyo.hyperion.web2.MiHoYoWebActivity.J6(this.a, view, windowInsetsHelper, windowInsets);
                }
            });
        }
        com.mihoyo.commlib.views.keyboard.KeyboardLinearLayout keyboardLinearLayoutX6 = x6();
        if (keyboardLinearLayoutX6 != null) {
            com.mihoyo.hyperion.utils.WindowInsetsHelperKt.fixInsetsByPadding(keyboardLinearLayoutX6, com.mihoyo.hyperion.utils.WindowInsetsHelper.Edge.Companion.getCONTENT());
        }
        android.widget.ImageView imageViewL3 = l3();
        if (imageViewL3 != null) {
            imageViewL3.setImageResource(al.f1.h.EE);
        }
        android.widget.ImageView imageViewL32 = l3();
        if (imageViewL32 != null) {
            imageViewL32.setOnClickListener(new android.view.View.OnClickListener() { // from class: qs.s
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.mihoyo.hyperion.web2.MiHoYoWebActivity.K6(this.a, view);
                }
            });
        }
        if ((getApplicationInfo().flags & 2) != 0) {
            android.webkit.WebView.setWebContentsDebuggingEnabled(true);
        }
        com.mihoyo.commlib.views.keyboard.KeyboardLinearLayout keyboardLinearLayoutX62 = x6();
        if (keyboardLinearLayoutX62 == null || (mKeyboardManager = keyboardLinearLayoutX62.getMKeyboardManager()) == null) {
            return;
        }
        mKeyboardManager.g(new com.mihoyo.hyperion.web2.MiHoYoWebActivity.d());
    }

    public static final void I7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        miHoYoWebActivity.t6().reload();
    }

    public static final android.view.WindowInsets J6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, android.view.View view, com.mihoyo.hyperion.utils.WindowInsetsHelper windowInsetsHelper, android.view.WindowInsets windowInsets) {
        kotlin.jvm.internal.K.p(view, "view");
        kotlin.jvm.internal.K.p(windowInsetsHelper, "<unused var>");
        kotlin.jvm.internal.K.p(windowInsets, "insets");
        com.mihoyo.hyperion.utils.WindowInsetsHelper.InsetsValue insetsValue = com.mihoyo.hyperion.utils.WindowInsetsHelper.Companion.getInsetsValue(windowInsets);
        miHoYoWebActivity.y = insetsValue.getTop();
        android.view.ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new android.view.ViewGroup.LayoutParams(-1, -2);
        }
        layoutParams.height = insetsValue.getTop();
        view.setLayoutParams(layoutParams);
        return windowInsets;
    }

    public static final void K6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, android.view.View view) {
        As.q.p(As.q.a, miHoYoWebActivity.t6(), "onShare", null, 2, null);
    }

    public static final java.lang.Runnable K7(final com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        return new java.lang.Runnable() { // from class: qs.X
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.L7(this.a);
            }
        };
    }

    public static final void L7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        if (miHoYoWebActivity.m) {
            miHoYoWebActivity.J7();
        }
    }

    public static final com.mihoyo.hyperion.utils.ThrottleTime M7() {
        return com.mihoyo.hyperion.utils.ThrottleTime.Companion.local(Yr.P.n);
    }

    private final void N7() {
        nq.V v = nq.V.a;
        nq.V.Q(v, this, (java.lang.String) null, false, 6, (java.lang.Object) null);
        nq.V.Q(v, this, "native_identifier", false, 4, (java.lang.Object) null);
    }

    public static final Ky.N0 O6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        miHoYoWebActivity.P7();
        return Ky.N0.a;
    }

    public static final com.mihoyo.hyperion.game.login.a P6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        return new com.mihoyo.hyperion.game.login.a(miHoYoWebActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ve.q Q6(final com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        Ve.q qVar = new Ve.q(miHoYoWebActivity);
        qVar.setCancelable(false);
        qVar.setCanceledOnTouchOutside(false);
        qVar.i0("提示");
        qVar.t0("米游姬暂时失联，请稍后再试");
        qVar.g0(false);
        qVar.e0(new kotlin.jvm.functions.Function0() { // from class: qs.Z
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.R6(this.a);
            }
        });
        return qVar;
    }

    public static final Ky.N0 R6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        miHoYoWebActivity.finish();
        return Ky.N0.a;
    }

    public static final void R7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, android.content.DialogInterface dialogInterface) {
        android.webkit.ValueCallback<android.net.Uri> valueCallback = miHoYoWebActivity.h;
        if (valueCallback != null) {
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
            miHoYoWebActivity.h = null;
        }
        android.webkit.ValueCallback<android.net.Uri[]> valueCallback2 = miHoYoWebActivity.i;
        if (valueCallback2 != null) {
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(null);
            }
            miHoYoWebActivity.i = null;
        }
    }

    public static final android.os.Handler S6() {
        return new android.os.Handler(android.os.Looper.getMainLooper());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void S7(final com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, android.content.DialogInterface dialogInterface, int i) {
        final java.lang.String str = miHoYoWebActivity.k;
        if (str != null && str.length() > 0) {
            new java.lang.Thread(new java.lang.Runnable() { // from class: qs.a0
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.hyperion.web2.MiHoYoWebActivity.T7(str, miHoYoWebActivity);
                }
            }).start();
        } else if (!Re.A0.b(miHoYoWebActivity, "android.permission.CAMERA")) {
            new Re.y0(miHoYoWebActivity, 0L, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null).M(Re.y0.a.Camera, new kotlin.jvm.functions.Function1() { // from class: qs.b0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.web2.MiHoYoWebActivity.U7(this.a, (java.lang.String[]) obj);
                }
            });
        } else if (miHoYoWebActivity.m) {
            miHoYoWebActivity.w6().post(miHoYoWebActivity.B6());
        }
    }

    public static final void T7(java.lang.String str, com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        new java.io.File(str).delete();
        if (miHoYoWebActivity.m) {
            miHoYoWebActivity.w6().post(miHoYoWebActivity.B6());
        }
    }

    public static final Ky.N0 U6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, com.mihoyo.commlib.rx.bus.LoginSuccessEvent loginSuccessEvent) {
        miHoYoWebActivity.P7();
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ky.N0 U7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(strArr, "it");
        Re.A0.e(miHoYoWebActivity, new java.lang.String[]{"android.permission.CAMERA"}, 3);
        return Ky.N0.a;
    }

    public static final void V6(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final void V7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, android.content.DialogInterface dialogInterface, int i) {
        miHoYoWebActivity.g6();
    }

    public static final Ky.N0 W6(java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void X6(int i, com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        android.view.View viewT2;
        android.view.View viewN0;
        if (i != miHoYoWebActivity.F || miHoYoWebActivity.isDestroyed() || (viewT2 = miHoYoWebActivity.t2()) == null || !km.a.f(viewT2) || (viewN0 = miHoYoWebActivity.n0()) == null || km.a.f(viewN0) || !miHoYoWebActivity.D) {
            return;
        }
        android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(2, 2, android.graphics.Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.K.o(bitmapCreateBitmap, "createBitmap(...)");
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmapCreateBitmap);
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6 = miHoYoWebActivity.H6();
        if (webViewContainerH6 != null) {
            webViewContainerH6.draw(canvas);
        }
        int pixel = bitmapCreateBitmap.getPixel(1, 1);
        android.view.View viewT22 = miHoYoWebActivity.t2();
        if (viewT22 != null) {
            viewT22.setBackgroundColor(pixel);
        }
        miHoYoWebActivity.k1();
        bitmapCreateBitmap.recycle();
    }

    public static final Jg.c X7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        android.webkit.WebView webViewD = miHoYoWebActivity.t6().d();
        if (webViewD == null) {
            return null;
        }
        return new Jg.c(webViewD, miHoYoWebActivity.new e(), new com.mihoyo.hyperion.web2.MiHoYoWebActivity.f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Y6(android.webkit.PermissionRequest permissionRequest, com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        java.lang.String[] resources;
        if (permissionRequest == null || (resources = permissionRequest.getResources()) == null || !Ny.A.B8(resources, "android.webkit.resource.VIDEO_CAPTURE") || !Re.A0.b(miHoYoWebActivity, "android.permission.CAMERA")) {
            return;
        }
        permissionRequest.grant(new java.lang.String[]{"android.webkit.resource.VIDEO_CAPTURE"});
    }

    public static final Hu.i Y7(final com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        android.webkit.WebView webViewD = miHoYoWebActivity.t6().d();
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "webCacheDelegate lazy init, webView=" + (webViewD != null));
        } catch (java.lang.Exception unused) {
        }
        if (webViewD == null) {
            return null;
        }
        return new Hu.i(webViewD, new Hu.h(ys.b.a, new com.mihoyo.hyperion.web2.MiHoYoWebActivity.g(), new kotlin.jvm.functions.Function0() { // from class: qs.n
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.Z7(this.a);
            }
        }, new kotlin.jvm.functions.Function1() { // from class: qs.o
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.a8((java.lang.String) obj);
            }
        }, (kotlin.jvm.functions.Function1) null, 16, (kotlin.jvm.internal.DefaultConstructorMarker) null));
    }

    public static final Ky.N0 Z6(java.lang.String str, kotlin.jvm.internal.k0.a aVar, com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, long j) {
        qs.O0.a.a("webAc onRenderProcessGone crashTimes:" + j + ", url:" + str);
        if (j < 3) {
            aVar.a = true;
            mf.n.a.A("网页打开存在异常，请重试", false);
            miHoYoWebActivity.finish();
        } else {
            aVar.a = false;
        }
        return Ky.N0.a;
    }

    public static final java.lang.String Z7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        return miHoYoWebActivity.K;
    }

    public static final java.lang.String a8(java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "baseUrl");
        java.util.List listH = vs.C1767c.a(str) ? bg.c.a.h() : Ny.H.H();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator it = listH.iterator();
        while (it.hasNext()) {
            sb.append((java.lang.String) it.next());
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        return string;
    }

    public static final boolean b7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        miHoYoWebActivity.y6().t(str);
        miHoYoWebActivity.y6().show();
        return true;
    }

    public static final ys.i b8(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        return new ys.i(miHoYoWebActivity.hostWebView());
    }

    public static final Ky.N0 c7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, com.mihoyo.hyperion.biz.login.bean.event.LoginCloseEvent loginCloseEvent) {
        miHoYoWebActivity.finish();
        return Ky.N0.a;
    }

    public static final Ky.N0 d6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, Ve.q qVar) {
        Re.E0.z(com.mihoyo.commlib.utils.SPUtils.INSTANCE.getInstance(com.mihoyo.commlib.utils.SPUtils.a.SP_TABLE_COMMON), k1, true);
        miHoYoWebActivity.Q7();
        qVar.dismiss();
        return Ky.N0.a;
    }

    public static final void d7(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 e6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, Ve.q qVar) {
        android.webkit.ValueCallback<android.net.Uri> valueCallback = miHoYoWebActivity.h;
        if (valueCallback != null) {
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
            miHoYoWebActivity.h = null;
        }
        android.webkit.ValueCallback<android.net.Uri[]> valueCallback2 = miHoYoWebActivity.i;
        if (valueCallback2 != null) {
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(null);
            }
            miHoYoWebActivity.i = null;
        }
        qVar.dismiss();
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Ky.N0 e7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        Ve.q qVar = miHoYoWebActivity.C;
        if (qVar != null) {
            qVar.dismiss();
        }
        U.c(miHoYoWebActivity, com.mihoyo.hyperion.utils.AppUtils.INSTANCE.getBindGameRoleManageUrl());
        miHoYoWebActivity.v = true;
        return Ky.N0.a;
    }

    public static final Ky.N0 f7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        miHoYoWebActivity.finish();
        return Ky.N0.a;
    }

    public static final void g7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        android.view.View viewT2 = miHoYoWebActivity.t2();
        if (viewT2 == null) {
            return;
        }
        au.D.p(viewT2);
        android.view.View viewN0 = miHoYoWebActivity.n0();
        android.graphics.drawable.Drawable background = viewN0 != null ? viewN0.getBackground() : null;
        if (background instanceof android.graphics.drawable.ColorDrawable) {
            viewT2.setBackgroundColor(((android.graphics.drawable.ColorDrawable) background).getColor());
        }
        int iO = Re.U0.o();
        android.view.ViewGroup.LayoutParams layoutParams = viewT2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = iO;
        } else {
            layoutParams = new android.view.ViewGroup.LayoutParams(-1, iO);
        }
        viewT2.setLayoutParams(layoutParams);
        miHoYoWebActivity.k1();
    }

    public static final int h6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        return miHoYoWebActivity.hashCode();
    }

    public static final com.mihoyo.hyperion.web2.CustomServiceLogUploadJob i6() {
        return new com.mihoyo.hyperion.web2.CustomServiceLogUploadJob();
    }

    private final void i7() {
        P4(G4());
    }

    public static final java.util.List j6() {
        return Ny.H.O(new java.lang.String[]{"/android_asset/game_order_test.html", "/android_asset/JSBridgeUnitTest.html", "/android_asset/WebCacheTestPage.html"});
    }

    public static final Ri.t k6(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        Bs.b.C0009b c0009bA = Bs.b.a.a(miHoYoWebActivity);
        java.lang.Object objNewInstance = Ri.t.class.getConstructor(Ri.u.class).newInstance(miHoYoWebActivity);
        Ri.t tVar = (Fs.d) objNewInstance;
        kotlin.jvm.internal.K.m(tVar);
        c0009bA.e(tVar);
        kotlin.jvm.internal.K.o(objNewInstance, "apply(...)");
        return tVar;
    }

    public static final Ky.N0 k7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, boolean z, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "requestCookieAccountInfoBySToken() refreshCookieToken success");
        } catch (java.lang.Exception unused) {
        }
        miHoYoWebActivity.q7(z);
        return Ky.N0.a;
    }

    public static final boolean l7(int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "requestCookieAccountInfoBySToken() refreshCookieToken failed, code=" + i + ", msg=" + str);
        } catch (java.lang.Exception unused) {
        }
        com.mihoyo.hyperion.utils.AppUtils.INSTANCE.showToast("通行证获取失败，请重试");
        return true;
    }

    public static final Lq.o1 n7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity) {
        return new Lq.o1(miHoYoWebActivity);
    }

    public static final void o7(final com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, final yp.j jVar) {
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6;
        kotlin.jvm.internal.K.p(jVar, "it");
        miHoYoWebActivity.M6("ScreenShotManager Observer");
        if (jVar.f(miHoYoWebActivity.n6()) == null || (webViewContainerH6 = miHoYoWebActivity.H6()) == null) {
            return;
        }
        webViewContainerH6.postDelayed(new java.lang.Runnable() { // from class: qs.m
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.p7(this.a, jVar);
            }
        }, 100L);
    }

    public static final void p7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, yp.j jVar) {
        As.q qVar = As.q.a;
        qs.C1473d c1473dT6 = miHoYoWebActivity.t6();
        com.google.gson.JsonObject jsonObject = new com.google.gson.JsonObject();
        java.lang.String strZ6 = miHoYoWebActivity.z6(jVar.g());
        java.io.File file = new java.io.File(strZ6);
        android.graphics.BitmapFactory.Options options = new android.graphics.BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        android.graphics.BitmapFactory.decodeFile(strZ6, options);
        jsonObject.addProperty("imageBase64", Re.P.Q0(file));
        jsonObject.addProperty("width", java.lang.Integer.valueOf(options.outWidth));
        jsonObject.addProperty("height", java.lang.Integer.valueOf(options.outHeight));
        Ky.N0 n0 = Ky.N0.a;
        java.lang.String string = jsonObject.toString();
        kotlin.jvm.internal.K.o(string, "toString(...)");
        qVar.n(c1473dT6, "onScreenshot", string);
    }

    public static /* synthetic */ boolean u7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupGameRoleRequired");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return miHoYoWebActivity.t7(str, z);
    }

    private final Ve.q v6() {
        return (Ve.q) this.S.getValue();
    }

    public static final Ky.N0 v7(final com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, final java.lang.String str) {
        com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE.doOperationNeedLogin(true, new kotlin.jvm.functions.Function0() { // from class: qs.Y
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.w7(this.a, str);
            }
        });
        return Ky.N0.a;
    }

    public static final Ky.N0 w7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, java.lang.String str) {
        miHoYoWebActivity.s6().dispatch(new Ri.u.b(str, false));
        return Ky.N0.a;
    }

    public static /* synthetic */ void y7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupLoginStatus");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        miHoYoWebActivity.x7(str, z);
    }

    public static final Ky.N0 z7(com.mihoyo.hyperion.web2.MiHoYoWebActivity miHoYoWebActivity, Wf.c cVar) {
        miHoYoWebActivity.finish();
        return Ky.N0.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // As.g
    public void A1(boolean z, @D60.l final kotlin.jvm.functions.Function1<? super java.lang.Integer, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, Mt.a.b);
        if (z) {
            Re.O0.a.o(this);
        } else {
            com.mihoyo.hyperion.utils.WindowInsetsHelper.Companion.requestOnce(t2(), this.z, new kotlin.jvm.functions.Function1() { // from class: qs.L
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.web2.MiHoYoWebActivity.A6(function1, (android.view.WindowInsets) obj);
                }
            });
        }
    }

    public void A4() {
    }

    @D60.m
    public android.widget.ImageView B4() {
        return (android.widget.ImageView) findViewById(al.f1.j.S5);
    }

    public final java.lang.Runnable B6() {
        return (java.lang.Runnable) this.s.getValue();
    }

    public final void B7(java.lang.String str) {
        android.widget.ImageView imageViewC;
        u7(this, str, false, 2, null);
        S4(str);
        s7(str);
        if (!kotlin.jvm.internal.K.g(As.q.a.w(str, "mhy_show_back", "bbs_show_back"), "true") || (imageViewC = C()) == null) {
            return;
        }
        imageViewC.setImageResource(al.f1.h.Yv);
    }

    @Override // As.d
    @D60.m
    public android.widget.ImageView C() {
        return D4();
    }

    public final com.mihoyo.hyperion.utils.ThrottleTime C6() {
        return (com.mihoyo.hyperion.utils.ThrottleTime) this.q.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C7() {
        Ve.q qVar = new Ve.q(this);
        qVar.setCancelable(false);
        qVar.setCanceledOnTouchOutside(false);
        qVar.i0("确认访问该链接？");
        qVar.t0("即将进入第三方服务，该页面风险及责任均由第三方承担");
        qVar.e0(new kotlin.jvm.functions.Function0() { // from class: qs.k
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.D7(this.a);
            }
        });
        qVar.a0(new kotlin.jvm.functions.Function0() { // from class: qs.l
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.E7(this.a);
            }
        });
        qVar.show();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    public void D(@D60.l java.lang.String str, @D60.l com.mihoyo.hyperion.game.login.bean.UrlResultBean.Status status) throws Ky.J {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(status, "status");
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "onUrlCheckResult() status=" + status + ", url=" + U.d(str));
        } catch (java.lang.Exception unused) {
        }
        int i = com.mihoyo.hyperion.web2.MiHoYoWebActivity.c.a[status.ordinal()];
        if (i == 1) {
            C7();
        } else if (i == 2) {
            a7();
        } else {
            if (i != 3) {
                throw new Ky.J();
            }
            F7("不支持的链接");
        }
    }

    @D60.m
    public android.widget.ImageView D4() {
        return (android.widget.ImageView) findViewById(al.f1.j.Eb);
    }

    public final Jg.c D6() {
        return (Jg.c) this.Q.getValue();
    }

    public final Hu.i E6() {
        return (Hu.i) this.P.getValue();
    }

    @Override // As.d
    public void F2(boolean z) {
        this.E = java.lang.Boolean.valueOf(z);
        k1();
    }

    @D60.m
    public android.widget.TextView F4() {
        return (android.widget.TextView) findViewById(al.f1.j.ce0);
    }

    public final ys.i F6() {
        return (ys.i) this.A.getValue();
    }

    public final com.mihoyo.hyperion.web2.bean.JsCallbackBean G6(int i, int i2, int i3) {
        com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean = new com.mihoyo.hyperion.web2.bean.JsCallbackBean(0, null, null, 7, null);
        jsCallbackBean.setRetcode(0);
        jsCallbackBean.getData().put("orientation", java.lang.Integer.valueOf(i));
        jsCallbackBean.getData().put("width", java.lang.Integer.valueOf(i2));
        jsCallbackBean.getData().put("height", java.lang.Integer.valueOf(i3));
        return jsCallbackBean;
    }

    public final void G7(boolean z, boolean z2) {
        android.widget.ImageView imageViewX2 = X2();
        if (imageViewX2 != null) {
            km.a.j(imageViewX2, z);
        }
        android.widget.ImageView imageViewC = C();
        if (imageViewC != null) {
            km.a.j(imageViewC, z2);
        }
    }

    @D60.m
    public com.mihoyo.sora.web.core.WebViewContainer H4() {
        return findViewById(al.f1.j.Rn0);
    }

    public final com.mihoyo.sora.web.core.WebViewContainer H6() {
        return H4();
    }

    public final boolean H7() {
        if (bg.c.a.l() || !vs.C1767c.a(G4())) {
            return false;
        }
        Dj.d dVarA = xp.f.a.a();
        if (dVarA != null) {
            dVarA.L();
        }
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6 = H6();
        if (webViewContainerH6 == null) {
            return true;
        }
        webViewContainerH6.post(new java.lang.Runnable() { // from class: qs.q
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.I7(this.a);
            }
        });
        return true;
    }

    @Override // As.d
    @D60.m
    public android.widget.TextView I0() {
        return F4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J7() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        android.content.Intent intent = new android.content.Intent("android.media.action.IMAGE_CAPTURE");
        sb.append(java.util.UUID.randomUUID());
        sb.append("_upload.png");
        java.io.File file = new java.io.File(getApplicationContext().getExternalFilesDir(android.os.Environment.DIRECTORY_PICTURES), sb.toString());
        intent.setFlags(1);
        intent.putExtra("output", androidx.core.content.FileProvider.getUriForFile(getApplicationContext(), Re.p.b().getPackageName() + ".provider", file));
        this.j = file.getAbsolutePath();
        startActivityForResult(intent, 2);
    }

    public final boolean L6(android.webkit.WebView webView) {
        java.lang.Object tag;
        java.lang.String string;
        if (webView == null || (tag = webView.getTag()) == null || (string = tag.toString()) == null) {
            return false;
        }
        return JA.P.n3(string, qs.Q0.b, false, 2, (java.lang.Object) null);
    }

    public final void M6(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("SoraWebView", str);
    }

    public final void N6() {
        com.mihoyo.hyperion.biz.login.account.AccountManager.doOperationNeedLogin$default(com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE, false, new kotlin.jvm.functions.Function0() { // from class: qs.W
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.O6(this.a);
            }
        }, 1, (java.lang.Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void O4() {
        com.mihoyo.hyperion.utils.WindowInsetsHelper.Companion.initWindowFlag(this);
    }

    public final void O7() {
        nq.V v = nq.V.a;
        nq.l0 l0Var = new nq.l0("WebPage", this.J, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (java.util.HashMap) null, (java.lang.String) null, (java.lang.String) null, 0L, (java.lang.String) null, (java.lang.String) null, 2044, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        l0Var.c().put("web_sessionID", this.o);
        Ky.N0 n0 = Ky.N0.a;
        nq.V.Y(v, this, l0Var, "native_identifier", false, 8, (java.lang.Object) null);
    }

    public final void P7() {
        boolean zL = bg.c.a.l();
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "updateLoginCookie() isCookieValid=" + zL);
        } catch (java.lang.Exception unused) {
        }
        if (zL) {
            H7();
        } else {
            j7(true);
        }
    }

    @D60.m
    public java.util.Map<java.lang.String, java.lang.String> Q4(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        return mf.t.a.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q7() {
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(this);
        aVar.setTitle(com.mihoyo.platform.account.miyosummer.constant.Tips.IMAGE_CHOOSER_TITLE);
        aVar.setOnCancelListener(new android.content.DialogInterface.OnCancelListener() { // from class: qs.e
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(android.content.DialogInterface dialogInterface) {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.R7(this.a, dialogInterface);
            }
        });
        aVar.setPositiveButton(com.mihoyo.platform.account.miyosummer.constant.Tips.CAMERA, new android.content.DialogInterface.OnClickListener() { // from class: qs.p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.S7(this.a, dialogInterface, i);
            }
        });
        aVar.setNegativeButton(com.mihoyo.platform.account.miyosummer.constant.Tips.DOCUMENT, new android.content.DialogInterface.OnClickListener() { // from class: qs.A
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.V7(this.a, dialogInterface, i);
            }
        });
        aVar.create().show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void S4(@D60.m java.lang.String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        if (kotlin.jvm.internal.K.g(As.q.a.w(str, "mhy_landscape", "bbs_landscape"), "true")) {
            this.w = true;
            m7(true);
            android.view.View viewT2 = t2();
            if (viewT2 != null) {
                au.D.p(viewT2);
            }
        } else {
            this.w = false;
            m7(false);
            i = 1;
        }
        setRequestedOrientation(i);
    }

    public final boolean T6(java.lang.String str) {
        java.lang.String strR6 = r6(str);
        return (strR6 != null && strR6.length() > 0) || a6(str, "mhy_auth_required", "bbs_auth_required");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean W7() {
        android.graphics.drawable.Drawable background;
        java.lang.Boolean bool = this.E;
        if (bool != null) {
            return bool.booleanValue();
        }
        android.view.View viewT2 = t2();
        if (viewT2 == null) {
            background = null;
        } else {
            if (!km.a.f(viewT2)) {
                viewT2 = null;
            }
            if (viewT2 != null) {
                background = viewT2.getBackground();
            }
        }
        android.graphics.drawable.ColorDrawable colorDrawable = background instanceof android.graphics.drawable.ColorDrawable ? (android.graphics.drawable.ColorDrawable) background : null;
        if (colorDrawable != null) {
            return i2.h.n(colorDrawable.getColor()) > 0.5d;
        }
        java.lang.String str = this.K;
        if (JA.P.O3(str)) {
            str = this.J;
        }
        return m6(str) == com.mihoyo.hyperion.web2.MiHoYoWebActivity.a.LIGHT;
    }

    @Override // As.d
    @D60.m
    public android.widget.ImageView X2() {
        return B4();
    }

    public final void X5() {
        yi.j jVar = yi.j.a;
        if (jVar.E()) {
            Y5(jVar.s());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y5(yi.y yVar) {
        android.view.View viewN0;
        android.view.View viewT2;
        yu.f webViewImpl;
        android.view.View host;
        int color = d2.d.getColor(this, al.f1.f.xl);
        int color2 = d2.d.getColor(this, al.f1.f.Al);
        int color3 = d2.d.getColor(this, al.f1.f.Jl);
        android.view.View viewN02 = n0();
        if (viewN02 != null) {
            viewN02.setBackgroundColor(color);
        }
        android.widget.TextView textViewI0 = I0();
        if (textViewI0 != null) {
            textViewI0.setTextColor(color2);
        }
        android.view.View viewT0 = t0();
        if (viewT0 != null) {
            viewT0.setBackgroundColor(color3);
        }
        for (android.widget.ImageView imageView : Ny.H.O(new android.widget.ImageView[]{X2(), C(), l3()})) {
            if (imageView != null) {
                imageView.setImageTintList(android.content.res.ColorStateList.valueOf(color2));
            }
        }
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH4 = H4();
        if (webViewContainerH4 != null) {
            webViewContainerH4.setBackgroundColor(color);
        }
        int color4 = d2.d.getColor(this, m6(this.J).getColorRes());
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6 = H6();
        if (webViewContainerH6 != null && (webViewImpl = webViewContainerH6.getWebViewImpl()) != null && (host = webViewImpl.getHost()) != null) {
            host.setBackgroundColor(color4);
        }
        android.webkit.WebView webViewD = t6().d();
        if (webViewD != null) {
            webViewD.setBackgroundColor(color4);
        }
        android.view.View viewT22 = t2();
        if (viewT22 != null && km.a.f(viewT22) && (((viewN0 = n0()) == null || km.a.f(viewN0)) && this.D && (viewT2 = t2()) != null)) {
            viewT2.setBackgroundColor(color);
        }
        android.webkit.WebView webViewD2 = t6().d();
        if (webViewD2 != null) {
            Z5(webViewD2, yVar);
        }
        Qe.b bVar = Qe.b.a;
        android.view.Window window = getWindow();
        kotlin.jvm.internal.K.o(window, "getWindow(...)");
        bVar.a(window, yVar, new Qe.a((java.lang.Integer) null, java.lang.Integer.valueOf(color), java.lang.Boolean.valueOf(W7()), java.lang.Boolean.valueOf(!yVar.i()), 1, (kotlin.jvm.internal.DefaultConstructorMarker) null));
    }

    public final void Z5(android.webkit.WebView webView, yi.y yVar) {
        java.lang.Object objB;
        try {
            Ky.e0.a aVar = Ky.e0.b;
            java.lang.String str = this.K;
            if (JA.P.O3(str)) {
                str = this.J;
            }
            if (!java.lang.Boolean.parseBoolean(As.q.a.w(str, Y)) && u5.y.a("FORCE_DARK_STRATEGY")) {
                u5.r.i(webView.getSettings(), 1);
            }
            if (u5.y.a(z50.b.O)) {
                u5.r.h(webView.getSettings(), yVar.i() ? 2 : 0);
            }
            objB = Ky.e0.b(Ky.N0.a);
        } catch (java.lang.Throwable th) {
            Ky.e0.a aVar2 = Ky.e0.b;
            objB = Ky.e0.b(Ky.f0.a(th));
        }
        java.lang.Throwable thE = Ky.e0.e(objB);
        if (thE != null) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("MiHoYoWebTheme apply failed: " + thE.getMessage());
        }
    }

    public final boolean a6(java.lang.String str, java.lang.String... strArr) {
        return kotlin.jvm.internal.K.g(As.q.a.w(str, (java.lang.String[]) java.util.Arrays.copyOf(strArr, strArr.length)), "true");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a7() {
        android.webkit.WebView webViewImpl;
        yu.f webViewImpl2;
        android.view.View host;
        F6().r(G4());
        super.o4();
        android.webkit.WebView webViewD = t6().d();
        boolean zL6 = L6(webViewD);
        F6().q(G4(), C4(), zL6);
        B7(G4());
        if (T6(G4())) {
            try {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "performInit() needLogin=true, invoking login bridge");
            } catch (java.lang.Exception unused) {
            }
            Dj.d dVarA = xp.f.a.a();
            if (dVarA != null) {
                Dj.d.a.h(dVarA, true, this, (kotlin.jvm.functions.Function1) null, 4, (java.lang.Object) null);
            }
        }
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6 = H6();
        if (webViewContainerH6 != null && (webViewImpl2 = webViewContainerH6.getWebViewImpl()) != null && (host = webViewImpl2.getHost()) != null) {
            host.setOnLongClickListener(new As.a(new kotlin.jvm.functions.Function1() { // from class: qs.Q
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return java.lang.Boolean.valueOf(com.mihoyo.hyperion.web2.MiHoYoWebActivity.b7(this.a, (java.lang.String) obj));
                }
            }));
            host.setBackgroundColor(d2.d.getColor(this, m6(this.J).getColorRes()));
        }
        Wx.B observable = com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(com.mihoyo.hyperion.biz.login.bean.event.LoginCloseEvent.class);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: qs.S
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.c7(this.a, (com.mihoyo.hyperion.biz.login.bean.event.LoginCloseEvent) obj);
            }
        };
        cy.c cVarE5 = observable.E5(new fy.g() { // from class: qs.T
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.d7(function1, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarE5, "subscribe(...)");
        Fs.k.f(cVarE5, this);
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH62 = H6();
        if (webViewContainerH62 != null && (webViewImpl = webViewContainerH62.getWebViewImpl()) != null) {
            android.webkit.WebView webView = webViewImpl;
            webView.addJavascriptInterface(new Jt.d(webView, this), L0);
        }
        android.webkit.WebView webViewD2 = t6().d();
        if (webViewD2 != null) {
            webViewD2.getSettings().setMediaPlaybackRequiresUserGesture(false);
            webViewD2.setBackgroundColor(d2.d.getColor(this, m6(this.J).getColorRes()));
        }
        Hu.i iVarE6 = E6();
        if (iVarE6 != null) {
            iVarE6.e(this.K);
        }
        Jg.c cVarD6 = D6();
        if (cVarD6 != null) {
            Bg.c.q(cVarD6, (java.util.List) null, 1, (java.lang.Object) null);
        }
        X5();
        try {
            com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            boolean z = webViewD != null;
            logUtils.i(X, "performInit() done, webView=" + z + ", hitPoolCache=" + zL6 + " url=" + U.d(G4()));
        } catch (java.lang.Exception unused2) {
        }
    }

    @Override // As.d
    public void b1() {
        android.view.View viewT2 = t2();
        if (viewT2 != null) {
            viewT2.post(new java.lang.Runnable() { // from class: qs.c0
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.hyperion.web2.MiHoYoWebActivity.g7(this.a);
                }
            });
        }
    }

    public final boolean b6(java.lang.String str) {
        if (str.length() > 0) {
            android.net.Uri uri = android.net.Uri.parse(str);
            if (JA.K.c2(JA.P.b6(java.lang.String.valueOf(uri.getScheme())).toString(), "file", true)) {
                return Ny.S.Y1(q6(), uri.getPath());
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c6() {
        if (com.mihoyo.commlib.utils.SPUtils.INSTANCE.getInstance(com.mihoyo.commlib.utils.SPUtils.a.SP_TABLE_COMMON).getBoolean(k1, false)) {
            Q7();
            return;
        }
        final Ve.q qVar = new Ve.q(this);
        qVar.i0("提示");
        qVar.t0("上传图片可能会访问你的相册或相机");
        qVar.setCanceledOnTouchOutside(false);
        qVar.setCancelable(false);
        qVar.e0(new kotlin.jvm.functions.Function0() { // from class: qs.y
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.d6(this.a, qVar);
            }
        });
        qVar.a0(new kotlin.jvm.functions.Function0() { // from class: qs.z
            public final java.lang.Object invoke() {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.e6(this.a, qVar);
            }
        });
        qVar.show();
    }

    public final void c8(int i, int i2, int i3) {
        yu.f fVarH4 = H4();
        if (fVarH4 != null) {
            As.q.a.m(fVarH4, "onWebViewOrientationChanged", G6(i, i2, i3));
        }
    }

    public boolean d(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "jSJsonParamsBean");
        if (kotlin.jvm.internal.K.g(com.mihoyo.hyperion.web2.bean.JSParams.Companion.parse(str).getMethod(), rs.C1539a.f)) {
            this.B = true;
        }
        return super.d(str);
    }

    public final void d8() {
        As.q.p(As.q.a, t6(), "onWebViewWillAppear", null, 2, null);
    }

    public final void e8() {
        As.q.p(As.q.a, t6(), "onWebViewAppearForPush", null, 2, null);
    }

    public final boolean f6() {
        boolean zA = vs.C1767c.a(G4());
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "checkUrl() isMihoyoHost=" + zA + ", url=" + U.d(G4()));
        } catch (java.lang.Exception unused) {
        }
        if (!zA) {
            u6().dispatch(new com.mihoyo.hyperion.game.login.b.a(G4()));
        }
        return zA;
    }

    public final void f8() {
        As.q.p(As.q.a, t6(), "onWebViewWillDisappear", null, 2, null);
    }

    @D60.m
    public final <T extends android.view.View> T findViewByIdCached(@D60.l cu.c cVar, int i, @D60.l java.lang.Class<T> cls) {
        kotlin.jvm.internal.K.p(cVar, "owner");
        kotlin.jvm.internal.K.p(cls, "viewClass");
        return (T) this.T.findViewByIdCached(cVar, i, cls);
    }

    public final void g6() {
        android.content.Intent intent = new android.content.Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        android.content.Intent intentCreateChooser = android.content.Intent.createChooser(intent, "Image Chooser");
        kotlin.jvm.internal.K.o(intentCreateChooser, "createChooser(...)");
        startActivityForResult(intentCreateChooser, 1);
    }

    public int getLayoutId() {
        return al.f1.m.F1;
    }

    @Override // ws.z1.a
    @D60.l
    public java.lang.String getWebSessionID() {
        return this.o;
    }

    public final void h7() {
        yi.j jVar = yi.j.a;
        if (!jVar.E() || this.G) {
            return;
        }
        yi.j.k(jVar, this.H, false, 2, (java.lang.Object) null);
        this.G = true;
        X5();
    }

    public void j3() {
        com.mihoyo.hyperion.game.login.b.b.a(this);
    }

    public final void j7(final boolean z) {
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "requestCookieAccountInfoBySToken() needReload=" + z);
        } catch (java.lang.Exception unused) {
        }
        bg.c.a.p(new kotlin.jvm.functions.Function1() { // from class: qs.u
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.k7(this.a, z, (java.lang.String) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: qs.v
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(com.mihoyo.hyperion.web2.MiHoYoWebActivity.l7(((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // As.d
    public void k1() {
        boolean zW7 = W7();
        new androidx.core.view.L1(getWindow(), getWindow().getDecorView()).i(zW7);
        try {
            com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            java.lang.Boolean bool = this.E;
            android.view.View viewT2 = t2();
            boolean z = false;
            if (viewT2 != null && km.a.f(viewT2)) {
                z = true;
            }
            logUtils.i(X, "statusBar icons: dark=" + zW7 + ", explicit=" + bool + ", nativeBackgroundVisible=" + z);
        } catch (java.lang.Exception unused) {
        }
    }

    @Override // As.d
    @D60.m
    public android.widget.ImageView l3() {
        return (android.widget.ImageView) findViewById(al.f1.j.q80);
    }

    public final void l6() {
        this.o = java.util.UUID.randomUUID().toString();
    }

    public final com.mihoyo.hyperion.web2.MiHoYoWebActivity.a m6(java.lang.String str) {
        java.lang.String strW = As.q.a.w(str, "mhy_bg_style");
        if (strW == null) {
            strW = "";
        }
        return com.mihoyo.hyperion.web2.MiHoYoWebActivity.a.Companion.a(strW);
    }

    public final void m7(boolean z) {
        if (z) {
            android.view.View viewN0 = n0();
            if (viewN0 != null) {
                android.view.ViewGroup.LayoutParams layoutParams = viewN0.getLayoutParams();
                if (layoutParams == null) {
                    throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = Re.P.Z(30);
                viewN0.setLayoutParams(layoutParams);
            }
            android.widget.ImageView imageViewL3 = l3();
            if (imageViewL3 != null) {
                android.view.ViewGroup.LayoutParams layoutParams2 = imageViewL3.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams = (android.view.ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.setMarginEnd(Re.P.Z(35));
                imageViewL3.setLayoutParams(marginLayoutParams);
            }
            android.widget.ImageView imageViewX2 = X2();
            if (imageViewX2 != null) {
                android.view.ViewGroup.LayoutParams layoutParams3 = imageViewX2.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams2 = (android.view.ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams2.setMarginStart(Re.P.Z(35));
                imageViewX2.setLayoutParams(marginLayoutParams2);
            }
            android.widget.ImageView imageViewC = C();
            if (imageViewC != null) {
                android.view.ViewGroup.LayoutParams layoutParams4 = imageViewC.getLayoutParams();
                if (layoutParams4 == null) {
                    throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                android.view.ViewGroup.MarginLayoutParams marginLayoutParams3 = (android.view.ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams3.setMarginStart(Re.P.Z(35));
                imageViewC.setLayoutParams(marginLayoutParams3);
                return;
            }
            return;
        }
        android.view.View viewN02 = n0();
        if (viewN02 != null) {
            android.view.ViewGroup.LayoutParams layoutParams5 = viewN02.getLayoutParams();
            if (layoutParams5 == null) {
                throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams5.height = Re.P.Z(50);
            viewN02.setLayoutParams(layoutParams5);
        }
        android.widget.ImageView imageViewL32 = l3();
        if (imageViewL32 != null) {
            android.view.ViewGroup.LayoutParams layoutParams6 = imageViewL32.getLayoutParams();
            if (layoutParams6 == null) {
                throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            android.view.ViewGroup.MarginLayoutParams marginLayoutParams4 = (android.view.ViewGroup.MarginLayoutParams) layoutParams6;
            marginLayoutParams4.setMarginEnd(Re.P.Z(10));
            imageViewL32.setLayoutParams(marginLayoutParams4);
        }
        android.widget.ImageView imageViewX22 = X2();
        if (imageViewX22 != null) {
            android.view.ViewGroup.LayoutParams layoutParams7 = imageViewX22.getLayoutParams();
            if (layoutParams7 == null) {
                throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            android.view.ViewGroup.MarginLayoutParams marginLayoutParams5 = (android.view.ViewGroup.MarginLayoutParams) layoutParams7;
            marginLayoutParams5.setMarginStart(Re.P.Z(10));
            imageViewX22.setLayoutParams(marginLayoutParams5);
        }
        android.widget.ImageView imageViewC2 = C();
        if (imageViewC2 != null) {
            android.view.ViewGroup.LayoutParams layoutParams8 = imageViewC2.getLayoutParams();
            if (layoutParams8 == null) {
                throw new java.lang.NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            android.view.ViewGroup.MarginLayoutParams marginLayoutParams6 = (android.view.ViewGroup.MarginLayoutParams) layoutParams8;
            marginLayoutParams6.setMarginStart(Re.P.Z(10));
            imageViewC2.setLayoutParams(marginLayoutParams6);
        }
    }

    @Override // As.d
    @D60.m
    public android.view.View n0() {
        return findViewById(al.f1.j.h2);
    }

    public final int n6() {
        return ((java.lang.Number) this.l.getValue()).intValue();
    }

    public void o4() {
        if (!b6(G4())) {
            finish();
            return;
        }
        boolean zF6 = f6();
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "init() isMiHoYoUrl=" + zF6 + ", url=" + U.d(G4()));
        } catch (java.lang.Exception unused) {
        }
        if (zF6) {
            a7();
        }
    }

    public final long o6() {
        return this.M;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, @D60.m android.content.Intent intent) {
        android.net.Uri data;
        java.lang.String str;
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i == 1 || i == 2) {
            android.webkit.ValueCallback<android.net.Uri> valueCallback = this.h;
            if (valueCallback == null && this.i == null) {
                return;
            }
            if (i2 != -1) {
                if (valueCallback != null) {
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(null);
                    }
                    this.h = null;
                }
                android.webkit.ValueCallback<android.net.Uri[]> valueCallback2 = this.i;
                if (valueCallback2 != null) {
                    if (valueCallback2 != null) {
                        valueCallback2.onReceiveValue(null);
                    }
                    this.i = null;
                }
            }
            if (i2 == -1) {
                if (i != 1) {
                    if (i == 2 && (str = this.j) != null && str.length() > 0) {
                        java.io.File file = new java.io.File(str);
                        sendBroadcast(new android.content.Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", android.net.Uri.fromFile(file)));
                        data = android.net.Uri.fromFile(file);
                        this.k = str;
                    } else {
                        data = null;
                    }
                } else if (intent != null) {
                    data = intent.getData();
                }
                android.webkit.ValueCallback<android.net.Uri> valueCallback3 = this.h;
                if (valueCallback3 != null) {
                    if (valueCallback3 != null) {
                        valueCallback3.onReceiveValue(data);
                    }
                    this.h = null;
                }
                android.webkit.ValueCallback<android.net.Uri[]> valueCallback4 = this.i;
                if (valueCallback4 != null) {
                    if (valueCallback4 != null) {
                        kotlin.jvm.internal.K.m(data);
                        valueCallback4.onReceiveValue(new android.net.Uri[]{data});
                    }
                    this.i = null;
                }
            }
        }
    }

    public void onConfigurationChanged(@D60.l android.content.res.Configuration configuration) {
        kotlin.jvm.internal.K.p(configuration, "newConfig");
        super/*androidx.appcompat.app.AppCompatActivity*/.onConfigurationChanged(configuration);
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("onConfigurationChanged orientation: " + configuration.orientation + " widthdp:" + configuration.screenWidthDp + " heightdp:" + configuration.screenHeightDp);
        c8(configuration.orientation, configuration.screenWidthDp, configuration.screenHeightDp);
        int i = this.n;
        int i2 = configuration.orientation;
        if (i != i2) {
            this.n = i2;
            android.view.View viewFindViewById = findViewById(al.f1.j.S40);
            if (viewFindViewById != null) {
                android.view.ViewParent parent = viewFindViewById.getParent();
                if (parent instanceof android.view.ViewManager) {
                    android.view.ViewManager viewManager = (android.view.ViewManager) parent;
                    viewManager.removeView(viewFindViewById);
                    viewManager.addView(viewFindViewById, new android.view.ViewGroup.LayoutParams(-1, -1));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@D60.m android.os.Bundle bundle) {
        this.M = android.os.SystemClock.elapsedRealtime();
        java.lang.String stringExtra = getIntent().getStringExtra("activity_web_view_url");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.J = stringExtra;
        this.K = stringExtra;
        super.onCreate(bundle);
        l6();
        I6();
        h7();
        this.m = true;
        Wx.B observable = com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(com.mihoyo.commlib.rx.bus.LoginSuccessEvent.class);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: qs.U
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MiHoYoWebActivity.U6(this.a, (com.mihoyo.commlib.rx.bus.LoginSuccessEvent) obj);
            }
        };
        cy.c cVarE5 = observable.E5(new fy.g() { // from class: qs.V
            public final void accept(java.lang.Object obj) {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.V6(function1, obj);
            }
        });
        kotlin.jvm.internal.K.o(cVarE5, "subscribe(...)");
        Fs.k.f(cVarE5, this);
        yp.k.a.c(n6(), this, this.L);
        com.mihoyo.hyperion.web2.CustomServiceLogUploadJob.d.a(H6());
    }

    public void onDestroy() {
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "onDestroy() url=" + U.d(this.J) + ", elapsed=" + (android.os.SystemClock.elapsedRealtime() - this.M) + "ms");
        } catch (java.lang.Exception unused) {
        }
        if (this.G) {
            yi.j jVar = yi.j.a;
            if (jVar.E()) {
                jVar.R(this.H);
                this.G = false;
            }
        }
        super.onDestroy();
        this.m = false;
        Hu.i iVarE6 = E6();
        if (iVarE6 != null) {
            iVarE6.d();
        }
        Jg.c cVarD6 = D6();
        if (cVarD6 != null) {
            cVarD6.B();
        }
        F6().j();
        p6().i();
    }

    public void onError(int i, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "onError() code=" + i + ", msg=" + str + ", url=" + U.d(this.J));
        } catch (java.lang.Exception unused) {
        }
        C7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPageFinished(@D60.m java.lang.String str) {
        android.view.View viewN0;
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "onPageFinished() url=" + U.d(str) + ", elapsed=" + (android.os.SystemClock.elapsedRealtime() - this.M) + "ms");
        } catch (java.lang.Exception unused) {
        }
        super.onPageFinished(str);
        if (str != null) {
            aq.G.a.c(true, str, "", "");
            F6().k(str);
        }
        if (str != null && str.length() != 0 && !vs.C1767c.a(str)) {
            com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6 = H6();
            G7(true, webViewContainerH6 != null ? webViewContainerH6.canGoBack() : false);
        }
        if (com.mihoyo.commlib.utils.SPUtils.INSTANCE.getInstance(com.mihoyo.commlib.utils.SPUtils.a.SP_TABLE_COMMON).getBoolean("is_open_vconsole_key", false)) {
            java.lang.String strH = com.mihoyo.commlib.utils.b.a.h(getApplicationContext(), "vconsole_open.js");
            com.mihoyo.sora.web.core.WebViewContainer webViewContainerH62 = H6();
            if (webViewContainerH62 != null) {
                webViewContainerH62.evaluateJavascript(strH, new kotlin.jvm.functions.Function1() { // from class: qs.d0
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.mihoyo.hyperion.web2.MiHoYoWebActivity.W6((java.lang.String) obj);
                    }
                });
            }
        }
        android.view.View viewT2 = t2();
        if (viewT2 == null || !km.a.f(viewT2) || (viewN0 = n0()) == null || km.a.f(viewN0) || !this.D) {
            k1();
        } else {
            final int i = this.F;
            android.view.View viewT22 = t2();
            if (viewT22 != null) {
                viewT22.postDelayed(new java.lang.Runnable() { // from class: qs.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mihoyo.hyperion.web2.MiHoYoWebActivity.X6(i, this);
                    }
                }, 200L);
            }
        }
        p6().c(str, H6());
    }

    public void onPageStarted(@D60.m java.lang.String str) {
        Hu.t tVarF;
        super.onPageStarted(str);
        if (str != null) {
            this.E = null;
            this.F++;
            this.K = str;
            Hu.i iVarE6 = E6();
            if (iVarE6 != null && (tVarF = iVarE6.f(str)) != null) {
                tVarF.n();
            }
            ys.i iVarF6 = F6();
            Hu.i iVarE62 = E6();
            iVarF6.m(str, iVarE62 != null ? iVarE62.f(str) : null);
            B7(str);
            X5();
            aq.G.a.b(str);
        }
    }

    public void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        f8();
        yp.k kVar = yp.k.a;
        kVar.j();
        kVar.f(this.L);
        N7();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPermissionRequest(@D60.m final android.webkit.PermissionRequest permissionRequest) {
        runOnUiThread(new java.lang.Runnable() { // from class: qs.t
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.Y6(permissionRequest, this);
            }
        });
    }

    public void onReceivedError(@D60.m java.lang.String str) {
        try {
            com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            com.mihoyo.hyperion.web2.MiHoYoWebActivity.b bVar = U;
            java.lang.String strD = bVar.d(this.K);
            com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6 = H6();
            logUtils.i(X, "onReceivedError() msg=" + str + ", currentUrl=" + strD + ", webViewUrl=" + bVar.d(webViewContainerH6 != null ? webViewContainerH6.getUrl() : null));
        } catch (java.lang.Exception unused) {
        }
        super.onReceivedError(str);
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH62 = H6();
        java.lang.String url = webViewContainerH62 != null ? webViewContainerH62.getUrl() : null;
        if (url != null) {
            F6().p(url, "", str == null ? "" : str);
            aq.G g2 = aq.G.a;
            if (str == null) {
                str = "";
            }
            g2.c(false, url, str, "");
        }
    }

    public boolean onReceivedSslError(@D60.m android.webkit.WebView webView, @D60.m android.webkit.SslErrorHandler sslErrorHandler, @D60.m android.net.http.SslError sslError) {
        try {
            com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            java.lang.String strD = U.d(webView != null ? webView.getUrl() : null);
            java.lang.Integer numValueOf = sslError != null ? java.lang.Integer.valueOf(sslError.getPrimaryError()) : null;
            logUtils.i(X, "onReceivedSslError() url=" + strD + ", primaryError=" + numValueOf + ", isDebug=" + bn.e.a.e());
        } catch (java.lang.Exception unused) {
        }
        java.net.URI uri = new java.net.URI(webView != null ? webView.getUrl() : null);
        if (bn.e.a.e() && sslError != null && sslError.getPrimaryError() == 3) {
            java.util.List<java.lang.String> list = this.R;
            if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                for (java.lang.String str : list) {
                    java.lang.String host = uri.getHost();
                    kotlin.jvm.internal.K.o(host, "getHost(...)");
                    if (JA.K.b2(host, str, false, 2, (java.lang.Object) null)) {
                        if (sslErrorHandler != null) {
                            sslErrorHandler.proceed();
                        }
                        return true;
                    }
                }
            }
        }
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "onReceivedSslError() cancel by super, host=" + uri.getHost());
        } catch (java.lang.Exception unused2) {
        }
        return super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0012, B:9:0x0016, B:10:0x001a, B:13:0x004c, B:15:0x0052, B:17:0x0058, B:20:0x005d, B:22:0x006e, B:24:0x0081), top: B:28:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #0 {all -> 0x0086, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0012, B:9:0x0016, B:10:0x001a, B:13:0x004c, B:15:0x0052, B:17:0x0058, B:20:0x005d, B:22:0x006e, B:24:0x0081), top: B:28:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onRenderProcessGone(@D60.m android.webkit.WebView webView, @D60.m android.webkit.RenderProcessGoneDetail renderProcessGoneDetail) {
        final java.lang.String url;
        com.mihoyo.hyperion.web2.WebViewCrashManager webViewCrashManager;
        try {
            try {
                com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                java.lang.Boolean boolValueOf = renderProcessGoneDetail != null ? java.lang.Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null;
                com.mihoyo.hyperion.web2.MiHoYoWebActivity.b bVar = U;
                logUtils.i(X, "onRenderProcessGone() didCrash=" + boolValueOf + ", url=" + bVar.d(webView != null ? webView.getUrl() : null) + ", originalUrl=" + bVar.d(this.J));
            } catch (java.lang.Throwable unused) {
            }
        } catch (java.lang.Exception unused2) {
        }
        if (webView == null || (url = webView.getUrl()) == null) {
            url = "";
            F6().p(url, "", "onRenderProcessGone");
            webViewCrashManager = com.mihoyo.hyperion.web2.WebViewCrashManager.a;
            if (!webViewCrashManager.a(webView, renderProcessGoneDetail)) {
                final kotlin.jvm.internal.k0.a aVar = new kotlin.jvm.internal.k0.a();
                aVar.a = true;
                webViewCrashManager.e(url, renderProcessGoneDetail, new kotlin.jvm.functions.Function1() { // from class: qs.w
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.mihoyo.hyperion.web2.MiHoYoWebActivity.Z6(url, aVar, this, ((java.lang.Long) obj).longValue());
                    }
                });
                return aVar.a;
            }
            webViewCrashManager.g(url, renderProcessGoneDetail, 1L);
        } else {
            if (url.length() == 0) {
                url = this.J;
            }
            if (url == null) {
            }
            F6().p(url, "", "onRenderProcessGone");
            webViewCrashManager = com.mihoyo.hyperion.web2.WebViewCrashManager.a;
            if (!webViewCrashManager.a(webView, renderProcessGoneDetail)) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, @D60.l java.lang.String[] strArr, @D60.l int[] iArr) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(iArr, "grantResults");
        super/*androidx.fragment.app.FragmentActivity*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 3) {
            if (Re.A0.b(this, "android.permission.CAMERA")) {
                J7();
                return;
            }
            android.webkit.ValueCallback<android.net.Uri> valueCallback = this.h;
            if (valueCallback != null) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(null);
                }
                this.h = null;
            }
            android.webkit.ValueCallback<android.net.Uri[]> valueCallback2 = this.i;
            if (valueCallback2 != null) {
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(null);
                }
                this.i = null;
            }
            Re.y0.J(new Re.y0(this, 0L, 2, (kotlin.jvm.internal.DefaultConstructorMarker) null), Re.y0.a.Camera, (kotlin.jvm.functions.Function0) null, 2, (java.lang.Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() throws org.json.JSONException {
        java.lang.String strR6;
        yu.f webViewImpl;
        android.view.View host;
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6 = H6();
        if (webViewContainerH6 != null && (webViewImpl = webViewContainerH6.getWebViewImpl()) != null && (host = webViewImpl.getHost()) != null && (host instanceof android.webkit.WebView)) {
            It.c.d().a((android.webkit.WebView) host, this);
        }
        if (!this.x) {
            d8();
        }
        if (this.B) {
            this.B = false;
            e8();
        }
        if (this.v && (strR6 = r6(G4())) != null) {
            s6().dispatch(new Ri.u.b(strR6, true));
        }
        this.x = false;
        yp.k.a.g();
        O7();
    }

    public boolean onShowFileChooser(@D60.m android.webkit.ValueCallback<android.net.Uri[]> valueCallback) {
        this.i = valueCallback;
        c6();
        return true;
    }

    public void onStop() {
        super/*androidx.appcompat.app.AppCompatActivity*/.onStop();
    }

    public void p1() {
        com.mihoyo.hyperion.game.login.b.b.b(this);
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.CustomServiceLogUploadJob p6() {
        return (com.mihoyo.hyperion.web2.CustomServiceLogUploadJob) this.N.getValue();
    }

    public final java.util.List<java.lang.String> q6() {
        return (java.util.List) this.O.getValue();
    }

    public final void q7(boolean z) {
        com.mihoyo.sora.web.core.WebViewContainer webViewContainerH6;
        if ((z && H7()) || (webViewContainerH6 = H6()) == null) {
            return;
        }
        webViewContainerH6.reload();
    }

    public final java.lang.String r6(java.lang.String str) {
        return As.q.a.w(str, "mhy_game_role_required", "bbs_game_role_required");
    }

    public final void r7(long j) {
        this.M = j;
    }

    public final Ri.t s6() {
        return (Ri.t) this.t.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s7(java.lang.String str) {
        getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        Re.O0.a.J(this, true);
        java.lang.String strW = As.q.a.w(str, ws.C1836s0.n, ws.C1836s0.o, ws.C1836s0.l, ws.C1836s0.m);
        if (strW == null || JA.P.O3(strW)) {
            strW = "default";
        }
        this.D = !kotlin.jvm.internal.K.g(strW, ws.C1836s0.j);
        boolean zG = kotlin.jvm.internal.K.g(com.mihoyo.commlib.utils.b.a.t(str, "mhy_hide_status_bar"), "true");
        if (zG) {
            getWindow().addFlags(1024);
        } else {
            getWindow().clearFlags(1024);
        }
        android.view.View viewT2 = t2();
        if (viewT2 != null) {
            km.a.j(viewT2, !zG);
        }
        ws.C1836s0.f.c(strW, this);
    }

    @D60.m
    public android.webkit.WebResourceResponse shouldInterceptRequest(@D60.m android.webkit.WebView webView, @D60.m java.lang.String str) {
        return super.shouldInterceptRequest(webView, str);
    }

    public boolean shouldOverrideCallSuper() {
        return com.mihoyo.hyperion.manager.AppConfig.get().isSoraWebShouldOverrideCallSuper();
    }

    public boolean shouldOverrideUrlLoading(@D60.m java.lang.String str) {
        Hu.t tVarF;
        if (str != null && JA.K.J2(str, "http", false, 2, (java.lang.Object) null)) {
            y7(this, str, false, 2, null);
        }
        if (vs.C1767c.a(str) && Qq.e.a.k0()) {
            P7();
        }
        boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(str);
        try {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i(X, "shouldOverrideUrlLoading() superResult=" + zShouldOverrideUrlLoading + ", url=" + U.d(str));
        } catch (java.lang.Exception unused) {
        }
        if (!zShouldOverrideUrlLoading && str != null && !JA.P.O3(str)) {
            Hu.i iVarE6 = E6();
            if (iVarE6 != null && (tVarF = iVarE6.f(str)) != null) {
                tVarF.q(str);
            }
            F6().t(str);
        }
        return zShouldOverrideUrlLoading;
    }

    @Override // As.d
    @D60.m
    public android.view.View t0() {
        return findViewById(al.f1.j.l2);
    }

    @Override // As.d
    @D60.m
    public android.view.View t2() {
        return findViewById(al.f1.j.ta0);
    }

    public final qs.C1473d t6() {
        return new qs.C1473d(H6());
    }

    public final boolean t7(java.lang.String str, boolean z) {
        final java.lang.String strR6 = r6(str);
        if (strR6 == null) {
            return false;
        }
        if (!z) {
            C6().run(new kotlin.jvm.functions.Function0() { // from class: qs.x
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.web2.MiHoYoWebActivity.v7(this.a, strR6);
                }
            });
        }
        return true;
    }

    @Override // As.c
    public void u(@D60.l As.c.a aVar, @D60.l com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, @D60.l com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, @D60.l com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo) {
        kotlin.jvm.internal.K.p(aVar, "type");
        kotlin.jvm.internal.K.p(pageInfo, "pageInfo");
        kotlin.jvm.internal.K.p(eventInfo, "eventInfo");
        kotlin.jvm.internal.K.p(commonInfo, "commonInfo");
        if (aVar == As.c.a.PAGE_VIEW) {
            this.p = true;
        }
    }

    public final com.mihoyo.hyperion.game.login.a u6() {
        return (com.mihoyo.hyperion.game.login.a) this.u.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void v2(@D60.l java.util.List<com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean> list, @D60.l java.lang.String str, boolean z) {
        kotlin.jvm.internal.K.p(list, "list");
        kotlin.jvm.internal.K.p(str, "bindGameRole");
        java.util.List<com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean> list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(Ny.I.b0(list2, 10));
        java.util.Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean) it.next()).getGameBiz());
        }
        if (arrayList.indexOf(str) != -1) {
            if (z) {
                i7();
            }
        } else {
            if (z) {
                finish();
                return;
            }
            Ve.q qVar = new Ve.q(this);
            qVar.setCanceledOnTouchOutside(false);
            qVar.setCancelable(false);
            qVar.i0("尚未绑定游戏角色");
            qVar.t0("绑定游戏角色后才能使用哦");
            qVar.W("去绑定");
            qVar.e0(new kotlin.jvm.functions.Function0() { // from class: qs.i
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.web2.MiHoYoWebActivity.e7(this.a);
                }
            });
            qVar.a0(new kotlin.jvm.functions.Function0() { // from class: qs.j
                public final java.lang.Object invoke() {
                    return com.mihoyo.hyperion.web2.MiHoYoWebActivity.f7(this.a);
                }
            });
            this.C = qVar;
            qVar.show();
        }
    }

    public final android.os.Handler w6() {
        return (android.os.Handler) this.r.getValue();
    }

    public final com.mihoyo.commlib.views.keyboard.KeyboardLinearLayout x6() {
        return findViewById(al.f1.j.S40);
    }

    public final void x7(java.lang.String str, boolean z) {
        if (t7(str, true)) {
            return;
        }
        if (T6(str) || z) {
            if (!JA.P.O3(bg.c.a.f())) {
                Dj.d dVarA = xp.f.a.a();
                if (dVarA != null) {
                    dVarA.L();
                    return;
                }
                return;
            }
            Wx.B observable = com.mihoyo.commlib.rx.bus.RxBus.INSTANCE.toObservable(Wf.c.class);
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: qs.g
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.web2.MiHoYoWebActivity.z7(this.a, (Wf.c) obj);
                }
            };
            cy.c cVarE5 = observable.E5(new fy.g() { // from class: qs.h
                public final void accept(java.lang.Object obj) {
                    com.mihoyo.hyperion.web2.MiHoYoWebActivity.A7(function1, obj);
                }
            });
            kotlin.jvm.internal.K.o(cVarE5, "subscribe(...)");
            Fs.k.f(cVarE5, this);
            N6();
        }
    }

    public final Lq.o1 y6() {
        return (Lq.o1) this.I.getValue();
    }

    public void z4(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        super.z4(str);
        if (vs.C1767c.a(str) && Qq.e.a.k0()) {
            P7();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final java.lang.String z6(android.net.Uri uri) {
        java.lang.String string;
        android.database.Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = getContentResolver().query(uri, new java.lang.String[]{"_data"}, null, null, null);
                kotlin.jvm.internal.K.m(cursorQuery);
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                cursorQuery.moveToFirst();
                string = cursorQuery.getString(columnIndexOrThrow);
                kotlin.jvm.internal.K.m(string);
            } catch (java.lang.Exception e2) {
                e2.printStackTrace();
                string = "";
                if (cursorQuery != null) {
                }
            }
            cursorQuery.close();
            return string;
        } catch (java.lang.Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    @D60.m
    public android.webkit.WebResourceResponse shouldInterceptRequest(@D60.m android.webkit.WebView webView, @D60.m android.webkit.WebResourceRequest webResourceRequest) {
        Hu.t tVarF;
        if (webResourceRequest != null) {
            com.mihoyo.commlib.utils.LogUtils logUtils = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
            logUtils.d("shouldInterceptRequest baseUrl , " + webResourceRequest.getUrl() + ", method : " + webResourceRequest.getMethod() + ", header: " + webResourceRequest.getRequestHeaders());
            long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
            try {
                try {
                    Hu.i iVarE6 = E6();
                    android.webkit.WebResourceResponse webResourceResponseK = (iVarE6 == null || (tVarF = iVarE6.f(this.K)) == null) ? null : tVarF.k(webResourceRequest);
                    long jCurrentTimeMillis2 = java.lang.System.currentTimeMillis() - jCurrentTimeMillis;
                    if (webResourceResponseK != null) {
                        M6("shouldInterceptRequest StaticResourceDelegate url " + webResourceRequest.getUrl() + " from intercept ,费时 " + jCurrentTimeMillis2 + " ms");
                        return webResourceResponseK;
                    }
                    if (jCurrentTimeMillis2 > 200) {
                        com.mihoyo.hyperion.web2.MiHoYoWebActivity.b bVar = U;
                        android.net.Uri url = webResourceRequest.getUrl();
                        logUtils.i(X, "shouldInterceptRequest() slow! cost=" + jCurrentTimeMillis2 + "ms, requestUrl=" + bVar.d(url != null ? url.toString() : null));
                    }
                } catch (java.lang.Exception e2) {
                    com.mihoyo.commlib.utils.LogUtils logUtils2 = com.mihoyo.commlib.utils.LogUtils.INSTANCE;
                    java.lang.String message = e2.getMessage();
                    com.mihoyo.hyperion.web2.MiHoYoWebActivity.b bVar2 = U;
                    android.net.Uri url2 = webResourceRequest.getUrl();
                    logUtils2.i(X, "shouldInterceptRequest() cache intercept error: " + message + ", requestUrl=" + bVar2.d(url2 != null ? url2.toString() : null));
                }
            } catch (java.lang.Exception unused) {
            }
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }
}
