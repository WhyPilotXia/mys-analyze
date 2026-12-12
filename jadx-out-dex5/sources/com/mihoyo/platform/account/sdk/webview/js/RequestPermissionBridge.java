package com.mihoyo.platform.account.sdk.webview.js;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RequestPermissionBridge extends com.mihoyo.platform.account.sdk.webview.js.BaseCallbackBridge {

    @D60.l
    private final android.app.Activity activity;

    public RequestPermissionBridge(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        this.activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(final com.mihoyo.platform.account.sdk.webview.js.RequestPermissionBridge requestPermissionBridge, final android.webkit.WebView webView, final java.lang.String str) {
        kotlin.jvm.internal.K.p(requestPermissionBridge, "this$0");
        com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonCallPermission();
        com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.requestPermission(requestPermissionBridge.activity, new com.mihoyo.platform.utilities.permissions.RequestPermissionParam(com.mihoyo.platform.account.sdk.login.realperson.RealPersonManager.INSTANCE.getCAMERA_REQUEST_CODE(), "android.permission.CAMERA", new com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback() { // from class: com.mihoyo.platform.account.sdk.webview.js.RequestPermissionBridge$invoke$1$1
            @Override // com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback
            public void onFailure() throws org.json.JSONException {
                com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonCallPermissionFailed();
                this.this$0.callback(webView, str, -1, "", null);
            }

            @Override // com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback
            public void onSuccess() throws org.json.JSONException {
                com.mihoyo.platform.account.sdk.login.realperson.RealPersonTracking.INSTANCE.realPersonCallPermissionSucceed();
                this.this$0.callback(webView, str, 0, "", null);
            }
        }, new com.mihoyo.platform.utilities.permissions.TipsUIParam(com.mihoyo.platform.account.sdk.constant.Tips.CAMERA_TITLE, com.mihoyo.platform.account.sdk.constant.Tips.REAL_PERSON_CAMERA_TIP, "取消", com.mihoyo.platform.account.sdk.constant.Tips.AGREE, true), new com.mihoyo.platform.utilities.permissions.GotoSettingUIParam(com.mihoyo.platform.account.sdk.constant.Tips.CAMERA_TITLE, com.mihoyo.platform.account.sdk.constant.Tips.REAL_PERSON_CAMERA_SETTING_TIP, "取消", com.mihoyo.platform.account.sdk.constant.Tips.GO_SETTING)));
    }

    @Override // com.mihoyo.platform.account.sdk.webview.js.BaseBridge
    public void invoke(@D60.m final android.webkit.WebView webView, @D60.m org.json.JSONObject jSONObject, @D60.m final java.lang.String str) throws org.json.JSONException {
        java.lang.String strOptString = jSONObject != null ? jSONObject.optString("type") : null;
        java.lang.String strOptString2 = jSONObject != null ? jSONObject.optString("case") : null;
        if (kotlin.jvm.internal.K.g(strOptString, "camera") && kotlin.jvm.internal.K.g(strOptString2, "realPerson")) {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.webview.js.f
                @Override // java.lang.Runnable
                public final void run() {
                    com.mihoyo.platform.account.sdk.webview.js.RequestPermissionBridge.invoke$lambda$0(this.a, webView, str);
                }
            });
        } else {
            callback(webView, str, -1, "", null);
        }
    }
}
