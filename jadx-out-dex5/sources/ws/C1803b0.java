package ws;

@kotlin.jvm.internal.r0({"SMAP\nOpenAppMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenAppMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/OpenAppMethodImpl\n+ 2 RetrofitClient.kt\ncom/mihoyo/hyperion/net/RetrofitClient\n*L\n1#1,175:1\n161#2:176\n*S KotlinDebug\n*F\n+ 1 OpenAppMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/OpenAppMethodImpl\n*L\n81#1:176\n*E\n"})
/* renamed from: ws.b0, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1803b0 extends xs.AbstractC1873a implements Ni.a {

    @D60.m
    public Ve.n g;

    @D60.m
    public yu.f i;

    @D60.m
    public com.mihoyo.hyperion.web2.bean.JSParams j;

    @D60.m
    public yu.h k;
    public boolean l;
    public final boolean e = true;

    @D60.l
    public final java.lang.String[] f = {rs.C1539a.T};

    @D60.l
    public final kotlin.Lazy h = Ky.G.c(new kotlin.jvm.functions.Function0() { // from class: ws.a0
        public final java.lang.Object invoke() {
            return ws.C1803b0.x(this.a);
        }
    });

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: ws.b0$a */
    public static final class a {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ ws.C1803b0.a[] $VALUES;
        private final int code;
        public static final ws.C1803b0.a SUCCESS = new ws.C1803b0.a("SUCCESS", 0, 0);
        public static final ws.C1803b0.a ERROR_DEFAULT = new ws.C1803b0.a("ERROR_DEFAULT", 1, -1);
        public static final ws.C1803b0.a ERROR_APP_STORE = new ws.C1803b0.a("ERROR_APP_STORE", 2, -2);
        public static final ws.C1803b0.a ERROR_NET = new ws.C1803b0.a("ERROR_NET", 3, -3);

        private static final /* synthetic */ ws.C1803b0.a[] $values() {
            return new ws.C1803b0.a[]{SUCCESS, ERROR_DEFAULT, ERROR_APP_STORE, ERROR_NET};
        }

        static {
            ws.C1803b0.a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = az.b.c(aVarArr$values);
        }

        private a(java.lang.String str, int i, int i2) {
            this.code = i2;
        }

        @D60.l
        public static kotlin.enums.EnumEntries<ws.C1803b0.a> getEntries() {
            return $ENTRIES;
        }

        public static ws.C1803b0.a valueOf(java.lang.String str) {
            return (ws.C1803b0.a) java.lang.Enum.valueOf(ws.C1803b0.a.class, str);
        }

        public static ws.C1803b0.a[] values() {
            return (ws.C1803b0.a[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }
    }

    /* renamed from: ws.b0$b */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.mihoyo.hyperion.game.center.bean.GameCenterStatus.values().length];
            try {
                iArr[com.mihoyo.hyperion.game.center.bean.GameCenterStatus.OPEN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.hyperion.game.center.bean.GameCenterStatus.UPDATE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.hyperion.game.center.bean.GameCenterStatus.IN_PROGRESS.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.hyperion.game.center.bean.GameCenterStatus.PAUSE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.mihoyo.hyperion.game.center.bean.GameCenterStatus.INSTALL.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.mihoyo.hyperion.game.center.bean.GameCenterStatus.DOWNLOAD.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    public static /* synthetic */ void B(ws.C1803b0 c1803b0, boolean z, ws.C1803b0.a aVar, boolean z2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            aVar = ws.C1803b0.a.ERROR_DEFAULT;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        c1803b0.A(z, aVar, z2);
    }

    public static final Ky.N0 D(ws.C1803b0 c1803b0, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        ((com.mihoyo.hyperion.game.center.bean.GameOrderDetailBean) commonResponseInfo.getData()).getItem().setOrderStatus(c1803b0.z().n0(((com.mihoyo.hyperion.game.center.bean.GameOrderDetailBean) commonResponseInfo.getData()).getItem()));
        return Ky.N0.a;
    }

    public static final void E(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        function1.invoke(obj);
    }

    public static final Ky.N0 F(ws.C1803b0 c1803b0, com.mihoyo.hyperion.net.model.bean.CommonResponseInfo commonResponseInfo) {
        Ve.n nVar = c1803b0.g;
        if (nVar != null) {
            nVar.dismiss();
        }
        c1803b0.setGameOrderDetail(((com.mihoyo.hyperion.game.center.bean.GameOrderDetailBean) commonResponseInfo.getData()).getItem());
        return Ky.N0.a;
    }

    public static final boolean G(ws.C1803b0 c1803b0, int i, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        Ve.n nVar = c1803b0.g;
        if (nVar != null) {
            nVar.dismiss();
        }
        if (i == -999) {
            B(c1803b0, false, ws.C1803b0.a.ERROR_NET, false, 4, null);
            return false;
        }
        B(c1803b0, false, null, false, 6, null);
        return true;
    }

    public static final Mi.O x(ws.C1803b0 c1803b0) {
        return new Mi.O(c1803b0);
    }

    public final void A(boolean z, ws.C1803b0.a aVar, boolean z2) {
        if (this.l) {
            return;
        }
        this.l = true;
        if (!z && aVar != ws.C1803b0.a.ERROR_NET) {
            au.o.x("该应用不存在" + (z2 ? "（仅支持打开官网版本）" : ""), false, false, 6, (java.lang.Object) null);
        }
        yu.f fVar = this.i;
        if (fVar == null || this.j == null) {
            return;
        }
        kotlin.jvm.internal.K.m(fVar);
        com.mihoyo.hyperion.web2.bean.JSParams jSParams = this.j;
        kotlin.jvm.internal.K.m(jSParams);
        java.lang.String callback = jSParams.getCallback();
        if (z) {
            aVar = ws.C1803b0.a.SUCCESS;
        }
        g(fVar, callback, new com.mihoyo.hyperion.web2.bean.JsCallbackBean(aVar.getCode(), null, null, 6, null));
    }

    public final void C() {
        com.mihoyo.hyperion.web2.bean.Payload payload;
        android.app.Activity activityHostActivity;
        com.mihoyo.hyperion.web2.bean.JSParams jSParams = this.j;
        if (jSParams == null || (payload = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload()) == null) {
            B(this, false, ws.C1803b0.a.ERROR_DEFAULT, false, 4, null);
            return;
        }
        yu.h hVar = this.k;
        if (hVar == null || (activityHostActivity = hVar.hostActivity()) == null || !Re.U0.r(activityHostActivity)) {
            return;
        }
        Ve.n nVar = this.g;
        if (nVar != null) {
            nVar.show();
        }
        Wx.B bA = bn.c.a.a((bn.c) bn.A.a.n(bn.c.class), payload.getGameCenterId(), (java.lang.String) null, (java.lang.String) null, 6, (java.lang.Object) null);
        final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: ws.W
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1803b0.D(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        };
        Wx.B bY1 = bA.Y1(new fy.g() { // from class: ws.X
            public final void accept(java.lang.Object obj) {
                ws.C1803b0.E(function1, obj);
            }
        });
        kotlin.jvm.internal.K.o(bY1, "doOnNext(...)");
        cy.c cVarJ = bn.r.j(bY1, new kotlin.jvm.functions.Function1() { // from class: ws.Y
            public final java.lang.Object invoke(java.lang.Object obj) {
                return ws.C1803b0.F(this.a, (com.mihoyo.hyperion.net.model.bean.CommonResponseInfo) obj);
            }
        }, new kotlin.jvm.functions.Function2() { // from class: ws.Z
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(ws.C1803b0.G(this.a, ((java.lang.Integer) obj).intValue(), (java.lang.String) obj2));
            }
        }, (kotlin.jvm.functions.Function0) null, 4, (java.lang.Object) null);
        yu.h hVar2 = this.k;
        Fs.k.f(cVarJ, hVar2 != null ? hVar2.hostLifecycleOwner() : null);
    }

    public void D0(@D60.l java.util.List<com.mihoyo.hyperion.game.center.bean.GameOrderBean> list) {
        Ni.a.b.k(this, list);
    }

    public void O3(@D60.l com.huxq17.download.core.DownloadInfo downloadInfo) {
        Ni.a.b.c(this, downloadInfo);
    }

    @D60.l
    public java.lang.String[] b() {
        return this.f;
    }

    public void c1() {
        Ni.a.b.b(this);
    }

    public void d0(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        Ni.a.b.f(this, str, str2);
    }

    public void f0(long j, @D60.l com.mihoyo.hyperion.game.center.bean.GameCenterStatus gameCenterStatus) {
        Ni.a.b.h(this, j, gameCenterStatus);
    }

    public void f2(@D60.l com.huxq17.download.core.DownloadInfo downloadInfo, int i) {
        Ni.a.b.e(this, downloadInfo, i);
    }

    public void hideLoadingView() {
        B(this, false, null, false, 6, null);
        Ve.n nVar = this.g;
        if (nVar != null) {
            nVar.dismiss();
        }
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return this.e;
    }

    public void o1(@D60.l com.mihoyo.hyperion.game.center.bean.GameOrderBean gameOrderBean, @D60.l com.mihoyo.hyperion.game.center.bean.req.GameOrderReqBean gameOrderReqBean, boolean z) {
        Ni.a.b.g(this, gameOrderBean, gameOrderReqBean, z);
    }

    public void q0(@D60.l com.huxq17.download.core.DownloadInfo downloadInfo) {
        Ni.a.b.d(this, downloadInfo);
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        android.app.Activity activityHostActivity;
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        if (kotlin.jvm.internal.K.g(jSParams.getMethod(), rs.C1539a.T)) {
            this.l = false;
            this.i = fVar;
            this.j = jSParams;
            this.k = hVar;
            androidx.lifecycle.K kHostLifecycleOwner = hVar.hostLifecycleOwner();
            if (kHostLifecycleOwner != null) {
                z().injectLifeOwner(kHostLifecycleOwner);
            }
            if (kHostLifecycleOwner == null && (activityHostActivity = hVar.hostActivity()) != null) {
                z().injectContext(activityHostActivity);
            }
            if (this.g == null && (hVar.hostActivity() instanceof androidx.appcompat.app.AppCompatActivity)) {
                androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
                kotlin.jvm.internal.K.n(appCompatActivityHostActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                Ve.n nVar = new Ve.n(appCompatActivityHostActivity);
                nVar.setCancelable(false);
                nVar.setCanceledOnTouchOutside(false);
                this.g = nVar;
            }
            C();
        }
    }

    public void refreshPageStatus(@D60.l java.lang.String str, @D60.l java.lang.Object obj) {
        kotlin.jvm.internal.K.p(str, "status");
        kotlin.jvm.internal.K.p(obj, "extra");
    }

    public void setAccountInfo(@D60.l com.mihoyo.hyperion.model.bean.UserAccountInfoBean userAccountInfoBean) {
        Ni.a.b.l(this, userAccountInfoBean);
    }

    public void setGameOrderDetail(@D60.l com.mihoyo.hyperion.game.center.bean.GameOrderBean gameOrderBean) {
        android.app.Activity activityHostActivity;
        android.content.pm.PackageManager packageManager;
        android.content.Intent launchIntentForPackage;
        android.app.Activity activityHostActivity2;
        kotlin.jvm.internal.K.p(gameOrderBean, "data");
        if (gameOrderBean.getUserStatus().getOpType() != com.mihoyo.hyperion.game.center.bean.GameOrderBean.OpType.ALL) {
            B(this, false, null, false, 6, null);
        }
        switch (ws.C1803b0.b.a[gameOrderBean.getOrderStatus().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                yu.h hVar = this.k;
                if (hVar == null || (activityHostActivity = hVar.hostActivity()) == null || (packageManager = activityHostActivity.getPackageManager()) == null || (launchIntentForPackage = packageManager.getLaunchIntentForPackage(gameOrderBean.getConfig().getPackageInfo().getPackageName())) == null) {
                    B(this, false, null, true, 2, null);
                    break;
                } else {
                    try {
                        yu.h hVar2 = this.k;
                        if (hVar2 != null && (activityHostActivity2 = hVar2.hostActivity()) != null) {
                            activityHostActivity2.startActivity(launchIntentForPackage);
                        }
                        B(this, true, null, false, 6, null);
                        break;
                    } catch (java.lang.Exception e) {
                        e.printStackTrace();
                        B(this, false, null, false, 6, null);
                        return;
                    }
                }
                break;
            case 6:
                B(this, false, null, true, 2, null);
                break;
            default:
                B(this, false, null, false, 6, null);
                break;
        }
    }

    public void showLoadingView() {
        Ni.a.b.n(this);
    }

    public void u1(long j, @D60.m com.mihoyo.hyperion.game.center.bean.GameOrderBean gameOrderBean) {
        Ni.a.b.i(this, j, gameOrderBean);
    }

    public final Mi.O z() {
        return (Mi.O) this.h.getValue();
    }
}
