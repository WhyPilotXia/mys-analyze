package com.mihoyo.platform.sdk.devicefp;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class FingerprintService$fetchFingerprint$1$2 implements com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<java.lang.String> {
    final /* synthetic */ com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<java.lang.String> $callback;
    final /* synthetic */ android.os.Handler $handler;

    public FingerprintService$fetchFingerprint$1$2(android.os.Handler handler, com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<java.lang.String> commonCallback) {
        this.$handler = handler;
        this.$callback = commonCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFailure$lambda$1(com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback commonCallback, java.lang.Exception exc) {
        kotlin.jvm.internal.K.p(commonCallback, "$callback");
        kotlin.jvm.internal.K.p(exc, "$exception");
        commonCallback.onFailure(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$0(com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback commonCallback, java.lang.String str) {
        kotlin.jvm.internal.K.p(commonCallback, "$callback");
        kotlin.jvm.internal.K.p(str, "$response");
        commonCallback.onSuccess(str);
    }

    @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback
    public void onFailure(@D60.l final java.lang.Exception exc) {
        kotlin.jvm.internal.K.p(exc, "exception");
        android.os.Handler handler = this.$handler;
        final com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<java.lang.String> commonCallback = this.$callback;
        handler.post(new java.lang.Runnable() { // from class: com.mihoyo.platform.sdk.devicefp.d
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.sdk.devicefp.FingerprintService$fetchFingerprint$1$2.onFailure$lambda$1(commonCallback, exc);
            }
        });
    }

    @Override // com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback
    public void onSuccess(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "response");
        android.os.Handler handler = this.$handler;
        final com.mihoyo.platform.sdk.devicefp.NetEngine.CommonCallback<java.lang.String> commonCallback = this.$callback;
        handler.post(new java.lang.Runnable() { // from class: com.mihoyo.platform.sdk.devicefp.c
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.platform.sdk.devicefp.FingerprintService$fetchFingerprint$1$2.onSuccess$lambda$0(commonCallback, str);
            }
        });
    }
}
