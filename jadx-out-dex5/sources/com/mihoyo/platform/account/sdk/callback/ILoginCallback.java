package com.mihoyo.platform.account.sdk.callback;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface ILoginCallback {

    public static final class DefaultImpls {
        public static void onAuthLoginEnd(@D60.l com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, @D60.m com.mihoyo.platform.account.sdk.bean.Account account) {
        }

        public static void onClose(@D60.l com.mihoyo.platform.account.sdk.callback.ILoginCallback iLoginCallback, int i) {
        }
    }

    void onAuthLoginEnd(@D60.m com.mihoyo.platform.account.sdk.bean.Account account);

    void onCancel(int i);

    void onClose(int i);

    void onFailed(int i, @D60.l java.lang.String str);

    void onSuccess(@D60.m com.mihoyo.platform.account.sdk.bean.Account account);
}
