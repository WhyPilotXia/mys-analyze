package ws;

@kotlin.jvm.internal.r0({"SMAP\nSendMessageToAppMethodImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendMessageToAppMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/SendMessageToAppMethodImpl\n+ 2 GsonExtensions.kt\ncom/mihoyo/commlib/net/converter/GsonExtensionsKt\n*L\n1#1,49:1\n64#2:50\n*S KotlinDebug\n*F\n+ 1 SendMessageToAppMethodImpl.kt\ncom/mihoyo/hyperion/web2/jsBridge/SendMessageToAppMethodImpl\n*L\n40#1:50\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class A0 extends xs.AbstractC1873a {

    @D60.l
    public final java.lang.String[] e = {rs.C1539a.S};

    public static final class a extends com.google.gson.reflect.TypeToken<com.mihoyo.hyperion.model.bean.RecommendBody> {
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
    public void r(@D60.l yu.f fVar, @D60.l yu.h hVar, @D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        java.lang.String personalizationStatus;
        kotlin.jvm.internal.K.p(fVar, "webView");
        kotlin.jvm.internal.K.p(hVar, "host");
        kotlin.jvm.internal.K.p(jSParams, ht.c.e);
        com.mihoyo.hyperion.web2.bean.Payload payload = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
        if (payload != null) {
            if (kotlin.jvm.internal.K.g(payload.getName(), com.mihoyo.hyperion.web2.MiHoYoWebActivity.V0)) {
                android.content.SharedPreferences instance$default = com.mihoyo.commlib.utils.SPUtils.getInstance$default(com.mihoyo.commlib.utils.SPUtils.INSTANCE, (com.mihoyo.commlib.utils.SPUtils.a) null, 1, (java.lang.Object) null);
                com.mihoyo.hyperion.model.bean.RecommendBody recommendBody = (com.mihoyo.hyperion.model.bean.RecommendBody) Me.e.b().fromJson(payload.getBody(), new ws.A0.a().getType());
                if (recommendBody == null || (personalizationStatus = recommendBody.getStatus()) == null) {
                    personalizationStatus = com.mihoyo.hyperion.discuss.bean.PersonalizationStatus.OPEN.getPersonalizationStatus();
                }
                Re.E0.w(instance$default, "personalization_status", personalizationStatus);
            }
            android.app.Activity activityHostActivity = hVar.hostActivity();
            if (activityHostActivity != null) {
                activityHostActivity.setResult(-1, new android.content.Intent().putExtra(com.mihoyo.hyperion.web2.MiHoYoWebActivity.P0, payload.getName()).putExtra(com.mihoyo.hyperion.web2.MiHoYoWebActivity.S0, payload.getBody()));
            }
        }
    }
}
