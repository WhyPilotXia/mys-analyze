package com.mihoyo.platform.account.sdk.login.bind;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class BindManager {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.login.bind.BindManager INSTANCE = new com.mihoyo.platform.account.sdk.login.bind.BindManager();

    /* renamed from: com.mihoyo.platform.account.sdk.login.bind.BindManager$getActionTicketBeforeBind$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<org.json.JSONObject, Ky.N0> {
        final /* synthetic */ java.lang.String $actionType;
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IBindCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(android.app.Activity activity, java.lang.String str, com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback) {
            super(1);
            this.$activity = activity;
            this.$actionType = str;
            this.$callback = iBindCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((org.json.JSONObject) obj);
            return Ky.N0.a;
        }

        public final void invoke(@D60.l org.json.JSONObject jSONObject) {
            kotlin.jvm.internal.K.p(jSONObject, "data");
            com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
            if (listener$passport_sdk_release != null) {
                listener$passport_sdk_release.onNetworkStop();
            }
            java.lang.String strOptString = jSONObject.optString("action_ticket");
            org.json.JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("verify_info");
            com.mihoyo.platform.account.sdk.login.bind.BindWebHelper.INSTANCE.processBind(this.$activity, this.$actionType, strOptString, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("status") : null, this.$callback);
        }
    }

    /* renamed from: com.mihoyo.platform.account.sdk.login.bind.BindManager$getActionTicketBeforeBind$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IBindCallback $callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback) {
            super(2);
            this.$callback = iBindCallback;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
            return Ky.N0.a;
        }

        public final void invoke(int i, @D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
            com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
            if (listener$passport_sdk_release != null) {
                listener$passport_sdk_release.onNetworkStop();
            }
            this.$callback.onFailed(i, str);
        }
    }

    private BindManager() {
    }

    public final void bindPhoneCoverPage(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.callback.IBindCoverPageCallback iBindCoverPageCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iBindCoverPageCallback, Mt.a.b);
        com.mihoyo.platform.account.sdk.login.bind.BindWebHelper.INSTANCE.processBindPhoneCoverPage(activity, iBindCoverPageCallback);
    }

    public final void getActionTicketBeforeBind(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.account.sdk.callback.IBindCallback iBindCallback, @D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(iBindCallback, Mt.a.b);
        kotlin.jvm.internal.K.p(str, "actionType");
        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
            com.mihoyo.platform.account.sdk.login.bind.BindWebHelper.INSTANCE.processBind(activity, str, str2, str3, iBindCallback);
            return;
        }
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
        if (listener$passport_sdk_release != null) {
            listener$passport_sdk_release.onNetworkStart(com.mihoyo.platform.account.sdk.network.RequestStage.VERIFY.getValue());
        }
        com.mihoyo.platform.account.sdk.login.LoginManager.INSTANCE.actionTicket(str, null, new com.mihoyo.platform.account.sdk.login.bind.BindManager.AnonymousClass1(activity, str, iBindCallback), new com.mihoyo.platform.account.sdk.login.bind.BindManager.AnonymousClass2(iBindCallback));
    }
}
