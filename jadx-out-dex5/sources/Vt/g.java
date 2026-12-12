package Vt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g extends Vt.a {

    @D60.l
    public static final Vt.g.a h = new Vt.g.a(null);

    @D60.l
    public static java.lang.String i = "";

    @D60.m
    @android.annotation.SuppressLint({"StaticFieldLeak"})
    public static Vt.g j;

    @D60.m
    public com.tencent.mm.opensdk.openapi.IWXAPI d;

    @D60.l
    public java.lang.String e;

    @D60.m
    public android.content.Context f;

    @D60.m
    public Rt.d g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @D60.l
        public final java.lang.String a() {
            return Vt.g.i;
        }

        @D60.m
        public final Vt.g b() {
            return Vt.g.j;
        }

        public a() {
        }
    }

    public g() {
        super(Ut.a.WECHAT_APP_PAY);
        this.e = "";
    }

    @Override // Vt.a
    public boolean d(@D60.l com.mihoyo.sdk.thirdpay.bean.PayChannelBean payChannelBean) {
        kotlin.jvm.internal.K.p(payChannelBean, ht.c.e);
        if (!super.d(payChannelBean)) {
            return false;
        }
        java.lang.String payInitInfo = payChannelBean.getPayInitInfo();
        if (payInitInfo == null) {
            payInitInfo = "";
        }
        return new org.json.JSONObject(payInitInfo).has("appId");
    }

    @Override // Vt.a
    public void e(int i2, @D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l Rt.d dVar) {
        Rt.a logger;
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "payInfo");
        kotlin.jvm.internal.K.p(dVar, "payResultCallback");
        if (this.f == null) {
            St.a aVarF = f();
            if (aVarF != null && (logger = aVarF.getLogger()) != null) {
                logger.f("wx pay failed activity null");
            }
            dVar.a(Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7600", "wx pay failed activity null", null);
            return;
        }
        if (str.length() == 0) {
            dVar.a(Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7800", "wx pay failed payRequestInfo null", null);
            return;
        }
        java.lang.String str2 = this.e;
        i = str2;
        com.tencent.mm.opensdk.openapi.IWXAPI iwxapiCreateWXAPI = this.d;
        if (iwxapiCreateWXAPI == null) {
            iwxapiCreateWXAPI = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(this.f, str2, true);
            iwxapiCreateWXAPI.registerApp(this.e);
        } else {
            iwxapiCreateWXAPI.registerApp(str2);
        }
        if (!iwxapiCreateWXAPI.isWXAppInstalled()) {
            dVar.a(Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7905", kotlin.jvm.internal.K.C("wx not install:", str), null);
            return;
        }
        this.g = dVar;
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            com.tencent.mm.opensdk.modelpay.PayReq payReq = new com.tencent.mm.opensdk.modelpay.PayReq();
            payReq.appId = jSONObject.optString("appId");
            payReq.partnerId = jSONObject.optString("partnerId");
            payReq.prepayId = jSONObject.optString("prepayId");
            payReq.nonceStr = jSONObject.optString("nonceStr");
            payReq.timeStamp = jSONObject.optString("timeStamp");
            payReq.packageValue = jSONObject.optString("package");
            payReq.sign = jSONObject.optString("sign");
            i();
            if (!iwxapiCreateWXAPI.sendReq(payReq)) {
                dVar.a(Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7801", "wx pay failed not send pay request success", null);
            }
            j();
        } catch (org.json.JSONException unused) {
            dVar.a(Tt.a.CUSTOM_DEFINED_TYPE.getValue(), "7800", kotlin.jvm.internal.K.C("wx pay failed  parse json error:", str), null);
        }
    }

    @Override // Vt.a
    public void g(@D60.l android.content.Context context, @D60.l com.mihoyo.sdk.thirdpay.bean.PayChannelBean payChannelBean) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(payChannelBean, "payChannelBean");
        java.lang.String payInitInfo = payChannelBean.getPayInitInfo();
        if (payInitInfo == null) {
            payInitInfo = "";
        }
        java.lang.String strOptString = new org.json.JSONObject(payInitInfo).optString("appId");
        kotlin.jvm.internal.K.o(strOptString, "json.optString(\"appId\")");
        this.e = strOptString;
        this.d = com.tencent.mm.opensdk.openapi.WXAPIFactory.createWXAPI(context, strOptString);
        this.f = context;
    }

    public final void n(@D60.m com.tencent.mm.opensdk.modelbase.BaseResp baseResp) {
        if (this.g == null) {
            h().f("wx pay activity onResp,wxCallBack null");
            return;
        }
        if (baseResp != null && baseResp.getType() == 5) {
            h().b("wx pay activity onResp,errCode=" + baseResp.errCode + "|msg=" + ((java.lang.Object) baseResp.errStr));
            int i2 = baseResp.errCode;
            if (i2 == -2) {
                Rt.d dVar = this.g;
                if (dVar != null) {
                    dVar.onCancel("wx pay cancel,wx code=" + baseResp.errCode + "|wx message=" + ((java.lang.Object) baseResp.errStr), null);
                }
            } else if (i2 != 0) {
                Rt.d dVar2 = this.g;
                if (dVar2 != null) {
                    dVar2.a(Tt.a.THIRD_DEFINED_TYPE.getValue(), java.lang.String.valueOf(baseResp.errCode), baseResp.errStr, null);
                }
                com.tencent.mm.opensdk.openapi.IWXAPI iwxapi = this.d;
                if (iwxapi != null) {
                    iwxapi.registerApp(this.e);
                }
            } else {
                Rt.d dVar3 = this.g;
                if (dVar3 != null) {
                    dVar3.onSuccess("wx pay success,wx code=" + baseResp.errCode + "|wx message=" + ((java.lang.Object) baseResp.errStr), null);
                }
            }
        } else {
            h().f("wx pay activity onResp not pay callback");
        }
        i = "";
        j = null;
    }
}
