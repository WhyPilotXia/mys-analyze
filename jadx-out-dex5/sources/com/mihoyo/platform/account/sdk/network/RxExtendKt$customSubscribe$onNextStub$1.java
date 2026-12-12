package com.mihoyo.platform.account.sdk.network;

/* JADX INFO: Add missing generic type declarations: [T] */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RxExtendKt$customSubscribe$onNextStub$1<T> extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<T, Ky.N0> {
    final /* synthetic */ kotlin.jvm.functions.Function1<T, Ky.N0> $onNext;
    final /* synthetic */ boolean $showLoading;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RxExtendKt$customSubscribe$onNextStub$1(boolean z, kotlin.jvm.functions.Function1<? super T, Ky.N0> function1) {
        super(1);
        this.$showLoading = z;
        this.$onNext = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        m34invoke((com.mihoyo.platform.account.sdk.network.RxExtendKt$customSubscribe$onNextStub$1<T>) obj);
        return Ky.N0.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m34invoke(T t) {
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release;
        if (this.$showLoading && (listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release()) != null) {
            listener$passport_sdk_release.onNetworkStop();
        }
        this.$onNext.invoke(t);
    }
}
