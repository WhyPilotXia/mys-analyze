package com.mihoyo.platform.account.sdk.network;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RxExtendKt$progressSubscribe$onErrorStub$1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> $onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RxExtendKt$progressSubscribe$onErrorStub$1(kotlin.jvm.functions.Function1<? super java.lang.Throwable, Ky.N0> function1) {
        super(1);
        this.$onError = function1;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.Throwable) obj);
        return Ky.N0.a;
    }

    public final void invoke(@D60.l java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(th, "it");
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
        if (listener$passport_sdk_release != null) {
            listener$passport_sdk_release.onNetworkStop();
        }
        this.$onError.invoke(th);
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils porteLogUtils = com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE;
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = "progress subscribe onError";
        }
        porteLogUtils.i(message);
    }
}
