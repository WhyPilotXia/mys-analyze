package com.mihoyo.platform.account.miyosummer.view.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserCenter {

    @D60.l
    public static final com.mihoyo.platform.account.miyosummer.view.login.UserCenter INSTANCE = new com.mihoyo.platform.account.miyosummer.view.login.UserCenter();

    private UserCenter() {
    }

    public final void openUserCenter(@D60.l final android.app.Activity activity, @D60.m final com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback, @D60.m java.lang.String str, boolean z) {
        kotlin.jvm.internal.K.p(activity, "activity");
        com.mihoyo.platform.account.sdk.Porte.INSTANCE.openUserCenter(activity, new com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback() { // from class: com.mihoyo.platform.account.miyosummer.view.login.UserCenter.openUserCenter.1

            /* renamed from: com.mihoyo.platform.account.miyosummer.view.login.UserCenter$openUserCenter$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.values().length];
                    try {
                        iArr[com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.FAILED.ordinal()] = 1;
                    } catch (java.lang.NoSuchFieldError unused) {
                    }
                    try {
                        iArr[com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.CHANGE_PWD.ordinal()] = 2;
                    } catch (java.lang.NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType.ACCOUNT_INVALID.ordinal()] = 3;
                    } catch (java.lang.NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback
            public void onResult(@D60.l com.mihoyo.platform.account.sdk.usercenter.UserCenterCallbackType userCenterCallbackType, @D60.m java.lang.Integer num, @D60.l java.lang.String str2) {
                kotlin.jvm.internal.K.p(userCenterCallbackType, "type");
                kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_MSG);
                int i = com.mihoyo.platform.account.miyosummer.view.login.UserCenter.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[userCenterCallbackType.ordinal()];
                if (i == 1) {
                    com.mihoyo.platform.account.miyosummer.utils.ToastUtils toastUtils = com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE;
                    java.lang.String str3 = toastUtils.toastMessage(num, str2);
                    if (str3.length() == 0) {
                        str3 = com.mihoyo.platform.account.sdk.constant.Tips.USER_CENTER_REQUEST_FAILED;
                    }
                    android.content.Context applicationContext = activity.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext, "activity.applicationContext");
                    toastUtils.showToast(applicationContext, str3);
                } else if (i == 2) {
                    com.mihoyo.platform.account.miyosummer.utils.ToastUtils toastUtils2 = com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE;
                    android.content.Context applicationContext2 = activity.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext2, "activity.applicationContext");
                    toastUtils2.showToast(applicationContext2, com.mihoyo.platform.account.sdk.constant.Tips.USER_CENTER_CHANGE_PWD_SUCCEED);
                } else if (i == 3) {
                    com.mihoyo.platform.account.miyosummer.utils.ToastUtils toastUtils3 = com.mihoyo.platform.account.miyosummer.utils.ToastUtils.INSTANCE;
                    java.lang.String str4 = toastUtils3.toastMessage(num, str2);
                    android.content.Context applicationContext3 = activity.getApplicationContext();
                    kotlin.jvm.internal.K.o(applicationContext3, "activity.applicationContext");
                    toastUtils3.showToast(applicationContext3, str4);
                }
                com.mihoyo.platform.account.sdk.usercenter.IUserCenterCallback iUserCenterCallback2 = iUserCenterCallback;
                if (iUserCenterCallback2 != null) {
                    iUserCenterCallback2.onResult(userCenterCallbackType, num, str2);
                }
            }
        }, str, z);
    }
}
