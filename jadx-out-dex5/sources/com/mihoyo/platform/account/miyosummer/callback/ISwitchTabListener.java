package com.mihoyo.platform.account.miyosummer.callback;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface ISwitchTabListener {
    void onAccountListLogin();

    void onAccountLogin();

    void onGetCaptcha(@D60.l java.lang.String str, boolean z, int i);

    void onGetPhoneInfo();

    void onOneKeyLogin(@D60.l com.mihoyo.platform.account.sdk.bean.OneKeyLoginInfo oneKeyLoginInfo);

    void onPhonelogin();
}
