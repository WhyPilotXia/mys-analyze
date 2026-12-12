package ws;

@x0.v(parameters = 0)
/* renamed from: ws.g0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1813g0 extends xs.AbstractC1873a {
    public static final int f = 8;

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.s};

    /* renamed from: ws.g0$a */
    public static final class a implements com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback {
        public final /* synthetic */ java.lang.String b;
        public final /* synthetic */ yu.h c;

        public a(java.lang.String str, yu.h hVar) {
            this.b = str;
            this.c = hVar;
        }

        public static final Ky.N0 d(ws.C1813g0 c1813g0, java.lang.String str, yu.h hVar) {
            c1813g0.x(true, true, str);
            c1813g0.v(hVar.hostActivity(), str);
            return Ky.N0.a;
        }

        public static final Ky.N0 e(ws.C1813g0 c1813g0, java.lang.String str, yu.h hVar) {
            c1813g0.x(true, false, str);
            c1813g0.v(hVar.hostActivity(), str);
            return Ky.N0.a;
        }

        public static final Ky.N0 f(java.lang.String str, android.app.Activity activity) {
            nq.r.F(new nq.g0(y40.C1889e.p, str, "popJumpOut", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4088, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
            ((androidx.appcompat.app.AppCompatActivity) activity).finish();
            return Ky.N0.a;
        }

        @Override // com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback
        public void onFailed(int i, java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("PORTE_LOGIN", "createCrossToken failed code: " + i + " msg: " + str);
            ws.C1813g0.this.x(false, false, this.b);
            ws.C1813g0.this.v(this.c.hostActivity(), this.b);
        }

        @Override // com.mihoyo.platform.account.sdk.callback.ICrossLoginCallback
        public void onSuccess(final java.lang.String str) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("PORTE_LOGIN", "createCrossToken success crossLoginUrl is empty: " + (str == null || str.length() == 0) + org.eclipse.jgit.transport.M.c);
            if (str == null || str.length() == 0) {
                ws.C1813g0.this.x(false, false, this.b);
                ws.C1813g0.this.v(this.c.hostActivity(), this.b);
                return;
            }
            if (!com.mihoyo.hyperion.manager.AppConfig.get().isBridgeShowConfirmDialog()) {
                ws.C1813g0.this.x(false, true, str);
                ws.C1813g0.this.v(this.c.hostActivity(), str);
                return;
            }
            final androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = this.c.hostActivity();
            if (appCompatActivityHostActivity == null) {
                ws.C1813g0.this.x(false, true, str);
                ws.C1813g0.this.v(this.c.hostActivity(), str);
                return;
            }
            Ve.q qVar = new Ve.q(appCompatActivityHostActivity);
            final ws.C1813g0 c1813g0 = ws.C1813g0.this;
            final yu.h hVar = this.c;
            final java.lang.String str2 = this.b;
            qVar.i0("即将离开米游社");
            qVar.h0(true);
            qVar.g0(true);
            qVar.t0("进入系统浏览器打开网页，是否同步当前登录的米游社账号？");
            qVar.W("同步");
            qVar.Q("不同步");
            qVar.setCanceledOnTouchOutside(false);
            qVar.e0(new kotlin.jvm.functions.Function0() { // from class: ws.d0
                public final java.lang.Object invoke() {
                    return ws.C1813g0.a.d(c1813g0, str, hVar);
                }
            });
            qVar.a0(new kotlin.jvm.functions.Function0() { // from class: ws.e0
                public final java.lang.Object invoke() {
                    return ws.C1813g0.a.e(c1813g0, str2, hVar);
                }
            });
            qVar.c0(new kotlin.jvm.functions.Function0() { // from class: ws.f0
                public final java.lang.Object invoke() {
                    return ws.C1813g0.a.f(str, appCompatActivityHostActivity);
                }
            });
            qVar.show();
            nq.r.F(new nq.g0("Show", str, "popJumpOut", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 4088, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
        }
    }

    public static final void w(android.app.Activity activity) {
        Re.P.I0(activity, "无法打开浏览器", false, false, 6, (java.lang.Object) null);
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        if (!jSParams.getOptPayload().is_need_take_cookie()) {
            if (JA.P.O3(jSParams.getOptPayload().getOpen_url())) {
                return;
            }
            try {
                v(hVar.hostActivity(), jSParams.getOptPayload().getOpen_url());
                return;
            } catch (java.lang.Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        java.lang.String open_url = jSParams.getOptPayload().getOpen_url();
        if (JA.P.O3(open_url)) {
            return;
        }
        try {
            com.mihoyo.platform.account.sdk.Porte.INSTANCE.createCrossToken(open_url, new ws.C1813g0.a(open_url, hVar));
        } catch (java.lang.Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void v(final android.app.Activity activity, java.lang.String str) {
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("PORTE_LOGIN", "gotoBrowser baseUrl " + str + org.eclipse.jgit.transport.M.c);
        android.content.Intent intent = new android.content.Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(android.net.Uri.parse(str));
        if (activity == null) {
            return;
        }
        try {
            activity.startActivity(intent);
        } catch (java.lang.SecurityException unused) {
            activity.runOnUiThread(new java.lang.Runnable() { // from class: ws.c0
                @Override // java.lang.Runnable
                public final void run() {
                    ws.C1813g0.w(activity);
                }
            });
        }
    }

    public final void x(boolean z, boolean z2, java.lang.String str) {
        if (z) {
            if (z2) {
                nq.r.F(new nq.g0("Login", str, "popJumpOut", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
                return;
            } else {
                nq.r.F(new nq.g0("Enter", str, "popJumpOut", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
                return;
            }
        }
        if (z2) {
            nq.r.F(new nq.g0("Login", str, "JumpOut", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
        } else {
            nq.r.F(new nq.g0("Enter", str, "JumpOut", (java.lang.Integer) null, (java.lang.String) null, (java.util.HashMap) null, (java.util.HashMap) null, (qq.a.a) null, str, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 3832, (kotlin.jvm.internal.DefaultConstructorMarker) null), (java.lang.Object) null, (java.lang.String) null, 3, (java.lang.Object) null);
        }
    }
}
