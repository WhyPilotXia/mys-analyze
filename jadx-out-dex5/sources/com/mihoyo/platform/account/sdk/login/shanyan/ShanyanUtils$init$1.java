package com.mihoyo.platform.account.sdk.login.shanyan;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ShanyanUtils$init$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
    final /* synthetic */ java.lang.String $appId;
    final /* synthetic */ com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback $callback;
    final /* synthetic */ int $timeout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShanyanUtils$init$1(com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback, int i, java.lang.String str) {
        super(0);
        this.$callback = iOneKeyLoginGetPhoneCallback;
        this.$timeout = i;
        this.$appId = str;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m32invoke();
        return Ky.N0.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m32invoke() {
        java.lang.String operatorType = com.chuanglan.shanyan_sdk.OneKeyLoginManager.getInstance().getOperatorType(com.mihoyo.platform.account.sdk.PorteInfo.INSTANCE.getApplicationContext());
        com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils shanyanUtils = com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.INSTANCE;
        if (shanyanUtils.isDowngradeOperator(operatorType)) {
            shanyanUtils.setOneKeyLoginInfo(null);
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("shanyan", "init", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "downgrade"), Ky.r0.a("operator", operatorType)}));
            com.mihoyo.platform.account.sdk.callback.IOneKeyLoginGetPhoneCallback iOneKeyLoginGetPhoneCallback = this.$callback;
            if (iOneKeyLoginGetPhoneCallback != null) {
                iOneKeyLoginGetPhoneCallback.onFailed(com.mihoyo.platform.account.sdk.constant.ErrorCode.ONEKEY_LOGIN_OPERATE_DOWNGRADE, "");
                return;
            }
            return;
        }
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("shanyan", "init", Ny.o0.M(new Ky.V[]{Ky.r0.a("stage", "call"), Ky.r0.a(org.eclipse.jgit.transport.W0.u, java.lang.Integer.valueOf(this.$timeout))}));
        shanyanUtils.setTimeOutForPreLogin(this.$timeout);
        if (com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.mOneKeyStage.compareTo(com.mihoyo.platform.account.sdk.login.shanyan.ShanyanUtils.OneKeyStage.INIT_SUCCEED) >= 0) {
            shanyanUtils.getPhoneInfo(this.$callback);
        } else {
            shanyanUtils.initAndGetPhone(this.$appId, this.$callback);
        }
    }
}
