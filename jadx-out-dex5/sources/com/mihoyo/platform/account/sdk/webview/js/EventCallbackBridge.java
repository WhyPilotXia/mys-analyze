package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class EventCallbackBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    @D60.m
    private com.mihoyo.platform.account.sdk.webview.js.IEventCallback eventListener;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge eventCallbackBridge, com.mihoyo.platform.account.sdk.webview.js.WebEventData webEventData) {
        kotlin.jvm.internal.K.p(eventCallbackBridge, "this$0");
        kotlin.jvm.internal.K.p(webEventData, "$eventData");
        com.mihoyo.platform.account.sdk.webview.js.IEventCallback iEventCallback = eventCallbackBridge.eventListener;
        if (iEventCallback != null) {
            iEventCallback.onEvent(webEventData);
        }
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m java.lang.String str) {
        java.lang.Integer numP1;
        com.mihoyo.platform.account.sdk.login.realname.RealNameEntity realNameEntity;
        com.mihoyo.platform.account.sdk.PorteAccountManager porteAccountManager;
        com.mihoyo.platform.account.sdk.bean.Account currentAccount;
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("type") : null;
        java.lang.String strOptString2 = jSONObject != null ? jSONObject.optString("retcode") : null;
        java.lang.String strOptString3 = jSONObject != null ? jSONObject.optString("data") : null;
        if (kotlin.jvm.internal.K.g(strOptString2, "0") && kotlin.jvm.internal.K.g(strOptString, "realName") && (realNameEntity = (com.mihoyo.platform.account.sdk.login.realname.RealNameEntity) com.mihoyo.platform.utilities.JsonHelper.INSTANCE.fromJSON(strOptString3, com.mihoyo.platform.account.sdk.login.realname.RealNameEntity.class)) != null && (currentAccount = (porteAccountManager = com.mihoyo.platform.account.sdk.PorteAccountManager.INSTANCE).getCurrentAccount()) != null) {
            java.lang.String mid = currentAccount.getMid();
            com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = realNameEntity.getUserInfoEntity();
            if (kotlin.jvm.internal.K.g(mid, userInfoEntity != null ? userInfoEntity.getMid() : null)) {
                com.mihoyo.platform.account.sdk.bean.Account.update$default(currentAccount, realNameEntity.getNeedRealPerson(), null, realNameEntity.getTokenEntity(), realNameEntity.getUserInfoEntity(), 2, null);
                porteAccountManager.saveAccount$passport_sdk_release(currentAccount);
            }
        }
        int iIntValue = -1;
        if (strOptString2 != null && strOptString2.length() != 0 && (numP1 = JA.J.p1(strOptString2)) != null) {
            iIntValue = numP1.intValue();
        }
        final com.mihoyo.platform.account.sdk.webview.js.WebEventData webEventData = new com.mihoyo.platform.account.sdk.webview.js.WebEventData(strOptString, iIntValue, strOptString3);
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.d
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.webview.js.EventCallbackBridge.invoke$lambda$1(this.a, webEventData);
            }
        });
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("webview", "js_call_event_callback", Ny.o0.M(new Ky.V[]{Ky.r0.a("data", webEventData.toString())}));
    }

    public final void setOnEventListener(@D60.m com.mihoyo.platform.account.sdk.webview.js.IEventCallback iEventCallback) {
        this.eventListener = iEventCallback;
    }
}
