package ws;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class S0 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.e0};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ ws.S0.a[] $VALUES;
        private final int code;
        public static final ws.S0.a OK = new ws.S0.a("OK", 0, 0);
        public static final ws.S0.a ERROR_UNKNOWN = new ws.S0.a("ERROR_UNKNOWN", 1, -1);
        public static final ws.S0.a ERROR_NO_PERMISSION = new ws.S0.a("ERROR_NO_PERMISSION", 2, -2);
        public static final ws.S0.a ERROR_NOT_LOGIN = new ws.S0.a("ERROR_NOT_LOGIN", 3, -3);

        private static final /* synthetic */ ws.S0.a[] $values() {
            return new ws.S0.a[]{OK, ERROR_UNKNOWN, ERROR_NO_PERMISSION, ERROR_NOT_LOGIN};
        }

        static {
            ws.S0.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
        }

        private a(java.lang.String str, int i, int i2) {
            this.code = i2;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<ws.S0.a> getEntries() {
            return $ENTRIES;
        }

        public static ws.S0.a valueOf(java.lang.String str) {
            return (ws.S0.a) java.lang.Enum.valueOf(ws.S0.a.class, str);
        }

        public static ws.S0.a[] values() {
            return (ws.S0.a[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }
    }

    public static final class b implements androidx.lifecycle.J {
        public final /* synthetic */ kotlin.jvm.internal.k0.a a;
        public final /* synthetic */ ws.S0 b;
        public final /* synthetic */ androidx.appcompat.app.AppCompatActivity c;
        public final /* synthetic */ yu.f d;
        public final /* synthetic */ java.lang.String e;
        public final /* synthetic */ com.mihoyo.hyperion.web2.bean.JSParams f;

        public b(kotlin.jvm.internal.k0.a aVar, ws.S0 s0, androidx.appcompat.app.AppCompatActivity appCompatActivity, yu.f fVar, java.lang.String str, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
            this.a = aVar;
            this.b = s0;
            this.c = appCompatActivity;
            this.d = fVar;
            this.e = str;
            this.f = jSParams;
        }

        public static final void b(ws.S0 s0, yu.f fVar, java.lang.String str, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
            s0.G(fVar, str, jSParams.getOptPayload());
        }

        @androidx.lifecycle.a0(androidx.lifecycle.z.a.ON_RESUME)
        public final void onResume() {
            kotlin.jvm.internal.k0.a aVar = this.a;
            if (aVar.a) {
                aVar.a = false;
                return;
            }
            if (this.b.F()) {
                android.view.View decorView = this.c.getWindow().getDecorView();
                final ws.S0 s0 = this.b;
                final yu.f fVar = this.d;
                final java.lang.String str = this.e;
                final com.mihoyo.hyperion.web2.bean.JSParams jSParams = this.f;
                decorView.postDelayed(new java.lang.Runnable() { // from class: ws.T0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ws.S0.b.b(s0, fVar, str, jSParams);
                    }
                }, 100L);
            } else {
                this.b.A(this.d, this.e, ws.S0.a.ERROR_NO_PERMISSION);
            }
            this.c.getLifecycle().g(this);
        }
    }

    public static final Ky.N0 B(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$generateResult");
        return Ky.N0.a;
    }

    public static final Ky.N0 C(final ws.S0 s0, final yu.f fVar, final java.lang.String str, final com.mihoyo.hyperion.web2.bean.JSParams jSParams, final androidx.appcompat.app.AppCompatActivity appCompatActivity, boolean z) {
        if (!z) {
            s0.A(fVar, str, ws.S0.a.ERROR_NOT_LOGIN);
        } else if (s0.F()) {
            s0.G(fVar, str, jSParams.getOptPayload());
        } else {
            new qi.z(appCompatActivity, new kotlin.jvm.functions.Function0() { // from class: ws.Q0
                public final java.lang.Object invoke() {
                    return ws.S0.D(appCompatActivity, s0, fVar, str, jSParams);
                }
            }, new kotlin.jvm.functions.Function0() { // from class: ws.R0
                public final java.lang.Object invoke() {
                    return ws.S0.E(this.a, fVar, str);
                }
            }).show();
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 D(androidx.appcompat.app.AppCompatActivity appCompatActivity, ws.S0 s0, yu.f fVar, java.lang.String str, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        Ug.d.a.j(Re.p.b());
        kotlin.jvm.internal.k0.a aVar = new kotlin.jvm.internal.k0.a();
        aVar.a = true;
        appCompatActivity.getLifecycle().c(new ws.S0.b(aVar, s0, appCompatActivity, fVar, str, jSParams));
        s0.G(fVar, str, jSParams.getOptPayload());
        return Ky.N0.a;
    }

    public static final Ky.N0 E(ws.S0 s0, yu.f fVar, java.lang.String str) {
        s0.A(fVar, str, ws.S0.a.ERROR_NO_PERMISSION);
        return Ky.N0.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean F() {
        return Ug.d.a.d(Re.p.b());
    }

    public final void A(yu.f fVar, java.lang.String str, ws.S0.a aVar) {
        g(fVar, str, m(aVar.getCode(), new kotlin.jvm.functions.Function1() { // from class: ws.O0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.S0.B((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        }));
    }

    public final void G(yu.f fVar, java.lang.String str, com.mihoyo.hyperion.web2.bean.Payload payload) {
        try {
            qi.w wVar = qi.w.a;
            wVar.m(payload.getUrl());
            wVar.k(payload.getIconType());
            wVar.n();
            A(fVar, str, ws.S0.a.OK);
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            A(fVar, str, ws.S0.a.ERROR_UNKNOWN);
        }
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l final yu.f fVar, @D60.l yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
        androidx.appcompat.app.AppCompatActivity appCompatActivity = appCompatActivityHostActivity instanceof androidx.appcompat.app.AppCompatActivity ? appCompatActivityHostActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        final java.lang.String callback = jSParams.getCallback();
        if (kotlin.jvm.internal.K.g(jSParams.getMethod(), rs.C1539a.e0)) {
            final androidx.appcompat.app.AppCompatActivity appCompatActivity2 = appCompatActivity;
            com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE.doOperationNeedLogin(appCompatActivity, false, new kotlin.jvm.functions.Function1() { // from class: ws.P0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.S0.C(this.a, fVar, callback, jSParams, appCompatActivity2, ((java.lang.Boolean) obj).booleanValue());
                }
            });
        }
    }
}
