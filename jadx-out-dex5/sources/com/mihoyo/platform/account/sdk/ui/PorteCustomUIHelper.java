package com.mihoyo.platform.account.sdk.ui;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteCustomUIHelper {

    @D60.m
    private static lz.r<? super android.content.Context, ? super com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> confirmDialogHandler;

    @D60.m
    private static kotlin.jvm.functions.Function2<? super com.mihoyo.platform.account.sdk.constant.LogoutType, ? super com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> logoutHandler;

    @D60.m
    private static lz.r<? super android.app.Activity, ? super com.mihoyo.platform.account.sdk.constant.LoginType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteReactivateEventListener, Ky.N0> reactivateViewHandler;

    @D60.m
    private static lz.n<? super android.app.Activity, ? super com.mihoyo.platform.account.sdk.constant.LoginType, ? super com.mihoyo.platform.account.sdk.ui.IPorteRealNameEventListener, Ky.N0> realNameViewHandler;

    @D60.m
    private static com.mihoyo.platform.account.sdk.ui.IPorteRiskEventListener riskEventListener;

    @D60.m
    private static lz.r<? super android.content.Context, ? super com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener, Ky.N0> selectDialogHandler;

    @D60.m
    private static kotlin.jvm.functions.Function2<? super com.mihoyo.platform.account.sdk.bean.Account, ? super com.mihoyo.platform.account.sdk.ui.ISwitchAccountMysCallback, Ky.N0> switchAccountHandler;

    @D60.m
    private static kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, Ky.N0> toastHandler;

    @D60.m
    private static lz.q<? super android.content.Context, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> unlockAccountDialogHandler;

    @D60.m
    private static lz.o<? super android.content.Context, ? super java.lang.String, ? super java.lang.Boolean, ? super com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> webHandler;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper INSTANCE = new com.mihoyo.platform.account.sdk.ui.PorteCustomUIHelper();
    private static boolean isLoginRealNameEnable = true;

    private PorteCustomUIHelper() {
    }

    @D60.m
    public final lz.r<android.content.Context, com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> getConfirmDialogHandler$passport_sdk_release() {
        return confirmDialogHandler;
    }

    @D60.m
    public final kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.constant.LogoutType, com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> getLogoutHandler$passport_sdk_release() {
        return logoutHandler;
    }

    @D60.m
    public final lz.r<android.app.Activity, com.mihoyo.platform.account.sdk.constant.LoginType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteReactivateEventListener, Ky.N0> getReactivateViewHandler$passport_sdk_release() {
        return reactivateViewHandler;
    }

    @D60.m
    public final lz.n<android.app.Activity, com.mihoyo.platform.account.sdk.constant.LoginType, com.mihoyo.platform.account.sdk.ui.IPorteRealNameEventListener, Ky.N0> getRealNameViewHandler$passport_sdk_release() {
        return realNameViewHandler;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.ui.IPorteRiskEventListener getRiskEventListener$passport_sdk_release() {
        return riskEventListener;
    }

    @D60.m
    public final lz.r<android.content.Context, com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener, Ky.N0> getSelectDialogHandler$passport_sdk_release() {
        return selectDialogHandler;
    }

    @D60.m
    public final kotlin.jvm.functions.Function2<com.mihoyo.platform.account.sdk.bean.Account, com.mihoyo.platform.account.sdk.ui.ISwitchAccountMysCallback, Ky.N0> getSwitchAccountHandler$passport_sdk_release() {
        return switchAccountHandler;
    }

    @D60.m
    public final kotlin.jvm.functions.Function2<android.content.Context, java.lang.String, Ky.N0> getToastHandler$passport_sdk_release() {
        return toastHandler;
    }

    @D60.m
    public final lz.q<android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> getUnlockAccountDialogHandler$passport_sdk_release() {
        return unlockAccountDialogHandler;
    }

    @D60.m
    public final lz.o<android.content.Context, java.lang.String, java.lang.Boolean, com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> getWebHandler$passport_sdk_release() {
        return webHandler;
    }

    public final void initCustomModule$passport_sdk_release() {
        try {
            com.mihoyo.platform.account.sdk.utils.ReflectionUtils.invokeMethod(com.mihoyo.platform.account.sdk.utils.ReflectionUtils.newInstance("com.porte.ui.custom.PorteCustomModule"), "init", null, null);
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.report("info", "init_custom_module", Ny.o0.M(new Ky.V[]{Ky.r0.a("error", th.getMessage())}));
        }
    }

    public final boolean isLoginRealNameEnable$passport_sdk_release() {
        return isLoginRealNameEnable;
    }

    public final void registerConfirmDialogHandler(@D60.l lz.r<? super android.content.Context, ? super com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> rVar) {
        kotlin.jvm.internal.K.p(rVar, "dialogHandler");
        confirmDialogHandler = rVar;
    }

    public final void registerLogoutHandler(@D60.l kotlin.jvm.functions.Function2<? super com.mihoyo.platform.account.sdk.constant.LogoutType, ? super com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(function2, "handler");
        logoutHandler = function2;
    }

    public final void registerReactivateViewHandler(@D60.l lz.r<? super android.app.Activity, ? super com.mihoyo.platform.account.sdk.constant.LoginType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteReactivateEventListener, Ky.N0> rVar) {
        kotlin.jvm.internal.K.p(rVar, "reactivateViewHandler");
        reactivateViewHandler = rVar;
    }

    public final void registerRealNameViewHandler(@D60.l lz.n<? super android.app.Activity, ? super com.mihoyo.platform.account.sdk.constant.LoginType, ? super com.mihoyo.platform.account.sdk.ui.IPorteRealNameEventListener, Ky.N0> nVar) {
        kotlin.jvm.internal.K.p(nVar, "realNameHandler");
        realNameViewHandler = nVar;
    }

    public final void registerRiskEventListener(@D60.m com.mihoyo.platform.account.sdk.ui.IPorteRiskEventListener iPorteRiskEventListener) {
        riskEventListener = iPorteRiskEventListener;
    }

    public final void registerSelectDialogHandler(@D60.l lz.r<? super android.content.Context, ? super com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener, Ky.N0> rVar) {
        kotlin.jvm.internal.K.p(rVar, "dialogHandler");
        selectDialogHandler = rVar;
    }

    public final void registerSwitchAccountHandler(@D60.l kotlin.jvm.functions.Function2<? super com.mihoyo.platform.account.sdk.bean.Account, ? super com.mihoyo.platform.account.sdk.ui.ISwitchAccountMysCallback, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(function2, "handler");
        switchAccountHandler = function2;
    }

    public final void registerToastHandler(@D60.l kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, Ky.N0> function2) {
        kotlin.jvm.internal.K.p(function2, "toastHandler");
        toastHandler = function2;
    }

    public final void registerUnlockAccountHandler(@D60.l lz.q<? super android.content.Context, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> qVar) {
        kotlin.jvm.internal.K.p(qVar, "dialogHandler");
        unlockAccountDialogHandler = qVar;
    }

    public final void registerWebHandler(@D60.l lz.o<? super android.content.Context, ? super java.lang.String, ? super java.lang.Boolean, ? super com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> oVar) {
        kotlin.jvm.internal.K.p(oVar, "webHandler");
        webHandler = oVar;
    }

    public final void setConfirmDialogHandler$passport_sdk_release(@D60.m lz.r<? super android.content.Context, ? super com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> rVar) {
        confirmDialogHandler = rVar;
    }

    public final void setLoginRealNameEnable(boolean z) {
        isLoginRealNameEnable = z;
    }

    public final void setLogoutHandler$passport_sdk_release(@D60.m kotlin.jvm.functions.Function2<? super com.mihoyo.platform.account.sdk.constant.LogoutType, ? super com.mihoyo.platform.account.sdk.bean.Account, Ky.N0> function2) {
        logoutHandler = function2;
    }

    public final void setReactivateViewHandler$passport_sdk_release(@D60.m lz.r<? super android.app.Activity, ? super com.mihoyo.platform.account.sdk.constant.LoginType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteReactivateEventListener, Ky.N0> rVar) {
        reactivateViewHandler = rVar;
    }

    public final void setRealNameViewHandler$passport_sdk_release(@D60.m lz.n<? super android.app.Activity, ? super com.mihoyo.platform.account.sdk.constant.LoginType, ? super com.mihoyo.platform.account.sdk.ui.IPorteRealNameEventListener, Ky.N0> nVar) {
        realNameViewHandler = nVar;
    }

    public final void setSelectDialogHandler$passport_sdk_release(@D60.m lz.r<? super android.content.Context, ? super com.mihoyo.platform.account.sdk.ui.PorteCustomDialogType, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteSelectDialogEventListener, Ky.N0> rVar) {
        selectDialogHandler = rVar;
    }

    public final void setSwitchAccountHandler$passport_sdk_release(@D60.m kotlin.jvm.functions.Function2<? super com.mihoyo.platform.account.sdk.bean.Account, ? super com.mihoyo.platform.account.sdk.ui.ISwitchAccountMysCallback, Ky.N0> function2) {
        switchAccountHandler = function2;
    }

    public final void setToastHandler$passport_sdk_release(@D60.m kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, Ky.N0> function2) {
        toastHandler = function2;
    }

    public final void setUnlockAccountDialogHandler$passport_sdk_release(@D60.m lz.q<? super android.content.Context, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super com.mihoyo.platform.account.sdk.ui.IPorteDialogEventListener, Ky.N0> qVar) {
        unlockAccountDialogHandler = qVar;
    }

    public final void setWebHandler$passport_sdk_release(@D60.m lz.o<? super android.content.Context, ? super java.lang.String, ? super java.lang.Boolean, ? super com.mihoyo.platform.account.sdk.ui.IPorteWebEventListener, Ky.N0> oVar) {
        webHandler = oVar;
    }

    public final void showToast$passport_sdk_release(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
        kotlin.jvm.functions.Function2<? super android.content.Context, ? super java.lang.String, Ky.N0> function2 = toastHandler;
        if (function2 != null) {
            function2.invoke(context, str);
        }
    }

    public final void unRegisterConfirmDialogHandler() {
        confirmDialogHandler = null;
    }

    public final void unRegisterReactivateViewHandler() {
        reactivateViewHandler = null;
    }

    public final void unRegisterRealNameViewHandler() {
        realNameViewHandler = null;
    }

    public final void unRegisterRiskEventListener() {
        riskEventListener = null;
    }

    public final void unRegisterSelectDialogHandler() {
        selectDialogHandler = null;
    }

    public final void unRegisterToastHandler() {
        toastHandler = null;
    }

    public final void unRegisterUnlockAccountHandler() {
        unlockAccountDialogHandler = null;
    }

    public final void unRegisterWebHandler() {
        webHandler = null;
    }

    public final void unregisterLogoutHandler() {
        logoutHandler = null;
    }

    public final void unregisterSwitchAccountHandler() {
        switchAccountHandler = null;
    }
}
