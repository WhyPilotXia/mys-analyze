package ws;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a1 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.s0};

    public static final class a implements com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback {
        public final /* synthetic */ yu.f b;
        public final /* synthetic */ com.mihoyo.hyperion.web2.bean.JSParams c;

        public a(yu.f fVar, com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
            this.b = fVar;
            this.c = jSParams;
        }

        public static final Ky.N0 d(int i, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.getData().put(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, 2);
            jsCallbackBean.getData().put("errorCode", java.lang.Integer.valueOf(i));
            jsCallbackBean.getData().put("errorMessage", "user cancel");
            return Ky.N0.a;
        }

        public static final Ky.N0 e(int i, java.lang.String str, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.getData().put(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, 1);
            jsCallbackBean.getData().put("errorCode", java.lang.Integer.valueOf(i));
            jsCallbackBean.getData().put("errorMessage", str);
            return Ky.N0.a;
        }

        public static final Ky.N0 f(com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
            kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackWebMethod");
            jsCallbackBean.setRetcode(0);
            jsCallbackBean.getData().put(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT, 0);
            return Ky.N0.a;
        }

        @Override // com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback
        public void onCancel(final int i) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartIdentityVerifyMethodImpl", "JS_BRIDGE_START_IDENTITY_VERIFY onCancel code: " + i);
            xs.AbstractC1873a.i(ws.a1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.Z0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.a1.a.d(i, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        }

        @Override // com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback
        public void onFailed(final int i, final java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartIdentityVerifyMethodImpl", "JS_BRIDGE_START_IDENTITY_VERIFY onFailed code: " + i + ", msg:" + str);
            xs.AbstractC1873a.i(ws.a1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.X0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.a1.a.e(i, str, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        }

        @Override // com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback
        public void onStageChange(com.mihoyo.platform.account.sdk.risk.RiskStage riskStage) {
            kotlin.jvm.internal.K.p(riskStage, "stage");
        }

        @Override // com.mihoyo.platform.account.sdk.risk.IRiskVerifyCallback
        public void onSuccess() {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartIdentityVerifyMethodImpl", "JS_BRIDGE_START_IDENTITY_VERIFY onSuccess");
            xs.AbstractC1873a.i(ws.a1.this, this.b, this.c, null, new kotlin.jvm.functions.Function1() { // from class: ws.Y0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return ws.a1.a.f((com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
                }
            }, 4, null);
        }
    }

    @D60.l
    public java.lang.String[] b() {
        return this.e;
    }

    @Override // xs.AbstractC1873a
    public boolean o() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public boolean q() {
        return true;
    }

    @Override // xs.AbstractC1873a
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        java.lang.String actionType;
        java.lang.String actionTicket;
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        androidx.appcompat.app.AppCompatActivity appCompatActivityHostActivity = hVar.hostActivity();
        androidx.appcompat.app.AppCompatActivity topActivity = appCompatActivityHostActivity instanceof androidx.appcompat.app.AppCompatActivity ? appCompatActivityHostActivity : null;
        if (topActivity == null) {
            topActivity = com.mihoyo.hyperion.utils.TopActivityHelper.INSTANCE.getTopActivity();
        }
        if (topActivity == null) {
            com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartIdentityVerifyMethodImpl", "activity is null return");
            return;
        }
        com.mihoyo.hyperion.web2.bean.Payload payload = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
        java.lang.String str = "";
        if (payload == null || (actionType = payload.getActionType()) == null) {
            actionType = "";
        }
        com.mihoyo.hyperion.web2.bean.Payload payload2 = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
        if (payload2 != null && (actionTicket = payload2.getActionTicket()) != null) {
            str = actionTicket;
        }
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.i("StartIdentityVerifyMethodImpl", "JS_BRIDGE_START_IDENTITY_VERIFY actionType: " + actionType + ", actionTicket: " + str);
        Of.o.a.j(topActivity, str, actionType, new ws.a1.a(fVar, jSParams));
    }
}
