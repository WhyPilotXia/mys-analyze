package com.mihoyo.platform.account.sdk.login;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LoginManager$checkSwitchAccountMys$1 implements com.mihoyo.platform.account.sdk.ui.ISwitchAccountMysCallback {
    final /* synthetic */ kotlin.jvm.functions.Function0<Ky.N0> $failedProcess;
    final /* synthetic */ kotlin.jvm.functions.Function0<Ky.N0> $successProcess;

    public LoginManager$checkSwitchAccountMys$1(kotlin.jvm.functions.Function0<Ky.N0> function0, kotlin.jvm.functions.Function0<Ky.N0> function02) {
        this.$successProcess = function0;
        this.$failedProcess = function02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFailed$lambda$1(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$failedProcess");
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$0(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$successProcess");
        function0.invoke();
    }

    @Override // com.mihoyo.platform.account.sdk.ui.ISwitchAccountMysCallback
    public void onFailed() {
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
        final kotlin.jvm.functions.Function0<Ky.N0> function0 = this.$failedProcess;
        handler.post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.login.b
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.login.LoginManager$checkSwitchAccountMys$1.onFailed$lambda$1(function0);
            }
        });
    }

    @Override // com.mihoyo.platform.account.sdk.ui.ISwitchAccountMysCallback
    public void onSuccess() {
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
        final kotlin.jvm.functions.Function0<Ky.N0> function0 = this.$successProcess;
        handler.post(new java.lang.Runnable() { // from class: com.mihoyo.platform.account.sdk.login.a
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.account.sdk.login.LoginManager$checkSwitchAccountMys$1.onSuccess$lambda$0(function0);
            }
        });
    }
}
