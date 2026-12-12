package ws;

/* renamed from: ws.F, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1797F extends xs.AbstractC1873a {

    @D60.l
    public static final ws.C1797F.a g = new ws.C1797F.a(null);
    public final boolean e;

    @D60.l
    public final java.lang.String[] f;

    /* renamed from: ws.F$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(ws.C1797F.a aVar, boolean z, yu.h hVar, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
            if ((i & 4) != 0) {
                function1 = null;
            }
            aVar.a(z, hVar, function1);
        }

        public final void a(boolean z, @D60.l yu.h hVar, @D60.m kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.web2.bean.JSParams, Ky.N0> function1) {
            kotlin.jvm.internal.K.p(hVar, "host");
            com.mihoyo.hyperion.web2.bean.JSParams jSParams = new com.mihoyo.hyperion.web2.bean.JSParams();
            jSParams.setMethod(rs.C1539a.h);
            if (function1 != null) {
                function1.invoke(jSParams);
            }
            xs.AbstractC1873a.c.a(new ws.C1797F(z), hVar, jSParams);
        }

        public a() {
        }
    }

    public C1797F(boolean z) {
        this.e = z;
        this.f = new java.lang.String[]{rs.C1539a.h, rs.C1539a.p, rs.C1539a.k0};
    }

    public static final void C(yu.f fVar) {
        fVar.reload();
    }

    public static final Ky.N0 E(kotlin.jvm.functions.Function0 function0, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        function0.invoke();
        return Ky.N0.a;
    }

    public static final boolean F(int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        return false;
    }

    public static final Ky.N0 x(final yu.h hVar, final ws.C1797F c1797f, final com.mihoyo.hyperion.web2.bean.JSParams jSParams, final yu.f fVar) {
        androidx.lifecycle.K kHostLifecycleOwner = hVar.hostLifecycleOwner();
        if (kHostLifecycleOwner != null) {
            c1797f.D(kHostLifecycleOwner, new kotlin.jvm.functions.Function0() { // from class: ws.E
                public final java.lang.Object invoke() {
                    return ws.C1797F.z(jSParams, c1797f, fVar, hVar);
                }
            });
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 z(com.mihoyo.hyperion.web2.bean.JSParams jSParams, ws.C1797F c1797f, yu.f fVar, yu.h hVar) {
        if (jSParams.getOptPayload().getRedirectUrl().length() != 0 && JA.K.J2(jSParams.getOptPayload().getRedirectUrl(), "http", false, 2, (java.lang.Object) null)) {
            android.app.Activity activityHostActivity = hVar.hostActivity();
            if (activityHostActivity != null) {
                com.mihoyo.hyperion.web2.b.p(com.mihoyo.hyperion.web2.b.a, activityHostActivity, jSParams.getOptPayload().getRedirectUrl(), null, false, 12, null);
                activityHostActivity.finish();
            }
        } else {
            c1797f.B(fVar);
        }
        return Ky.N0.a;
    }

    public final boolean A() {
        return this.e;
    }

    public final void B(final yu.f fVar) {
        java.lang.String url = fVar.getUrl();
        if (url != null) {
            if (JA.P.n3(url, ".mihayo.com", false, 2, (java.lang.Object) null) || JA.P.n3(url, ".mihoyo.com", false, 2, (java.lang.Object) null) || JA.P.n3(url, ".miyoushe.com", false, 2, (java.lang.Object) null)) {
                bg.c.a.t();
                fVar.getHost().post(new java.lang.Runnable() { // from class: ws.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        ws.C1797F.C(fVar);
                    }
                });
            }
        }
    }

    public final void D(androidx.lifecycle.K k, final kotlin.jvm.functions.Function0<Ky.N0> function0) {
        bg.c.a aVar = bg.c.a;
        if (JA.P.O3(aVar.f())) {
            aVar.p(new kotlin.jvm.functions.Function1() { // from class: ws.A
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.C1797F.E(function0, (java.lang.String) obj);
                }
            }, new kotlin.jvm.functions.Function2() { // from class: ws.B
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(ws.C1797F.F(((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
                }
            }, k);
        } else {
            function0.invoke();
        }
    }

    @D60.l
    public java.lang.String[] b() {
        return this.f;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l final yu.f fVar, @D60.l final yu.h hVar, @D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        java.lang.String method = jSParams.getMethod();
        int iHashCode = method.hashCode();
        if (iHashCode != -1628349928) {
            if (iHashCode == 103149417) {
                if (method.equals(rs.C1539a.h)) {
                    com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE.doOperationNeedLogin(this.e, new kotlin.jvm.functions.Function0() { // from class: ws.C
                        public final java.lang.Object invoke() {
                            return ws.C1797F.x(hVar, this, jSParams, fVar);
                        }
                    });
                    return;
                }
                return;
            } else {
                if (iHashCode == 2088247922 && method.equals(rs.C1539a.k0)) {
                    com.mihoyo.hyperion.biz.login.account.AccountManager.INSTANCE.logOut();
                    com.mihoyo.hyperion.home.BaseHomeActivity.e.j();
                    return;
                }
                return;
            }
        }
        if (method.equals(rs.C1539a.p)) {
            try {
                xe.c.a.h(com.mihoyo.commlib.bean.KibanaAction.WEB_VIEW, "saveLoginTicket bridge called, url -> " + fVar.getUrl());
            } catch (java.lang.Throwable unused) {
            }
            Qq.e.a.Y(jSParams.getOptPayload().getLogin_ticket());
        }
    }

    public C1797F() {
        this(false);
    }
}
