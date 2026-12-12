package com.mihoyo.platform.account.sdk.network;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RxExtendKt {
    @D60.m
    public static final <T> cy.c customSubscribe(@D60.l Wx.B<T> b, int i, boolean z, @D60.l kotlin.jvm.functions.Function1<? super T, Ky.N0> function1, @D60.l kotlin.jvm.functions.Function1<? super java.lang.Throwable, Ky.N0> function12) {
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release;
        kotlin.jvm.internal.K.p(b, "<this>");
        kotlin.jvm.internal.K.p(function1, "onNext");
        kotlin.jvm.internal.K.p(function12, "onError");
        final com.mihoyo.platform.account.sdk.network.RxExtendKt$customSubscribe$onNextStub$1 rxExtendKt$customSubscribe$onNextStub$1 = new com.mihoyo.platform.account.sdk.network.RxExtendKt$customSubscribe$onNextStub$1(z, function1);
        final com.mihoyo.platform.account.sdk.network.RxExtendKt$customSubscribe$onErrorStub$1 rxExtendKt$customSubscribe$onErrorStub$1 = new com.mihoyo.platform.account.sdk.network.RxExtendKt$customSubscribe$onErrorStub$1(z, function12);
        final com.mihoyo.platform.account.sdk.network.RxExtendKt$customSubscribe$onCompleteStub$1 rxExtendKt$customSubscribe$onCompleteStub$1 = com.mihoyo.platform.account.sdk.network.RxExtendKt$customSubscribe$onCompleteStub$1.INSTANCE;
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.d("http onStart");
        if (z && (listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release()) != null) {
            listener$passport_sdk_release.onNetworkStart(i);
        }
        return b.G5(new fy.g() { // from class: com.mihoyo.platform.account.sdk.network.a
            public final void accept(java.lang.Object obj) {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe$lambda$0(rxExtendKt$customSubscribe$onNextStub$1, obj);
            }
        }, new fy.g() { // from class: com.mihoyo.platform.account.sdk.network.b
            public final void accept(java.lang.Object obj) {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe$lambda$1(rxExtendKt$customSubscribe$onErrorStub$1, obj);
            }
        }, new fy.a() { // from class: com.mihoyo.platform.account.sdk.network.c
            public final void run() {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.customSubscribe$lambda$2(rxExtendKt$customSubscribe$onCompleteStub$1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void customSubscribe$lambda$0(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void customSubscribe$lambda$1(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void customSubscribe$lambda$2(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$tmp0");
        function0.invoke();
    }

    @D60.l
    public static final <T> Wx.B<T> dispatchDefault(@D60.l Wx.B<T> b) {
        kotlin.jvm.internal.K.p(b, "<this>");
        Wx.B<T> bB4 = b.J5(Ay.b.d()).b4(Zx.a.c());
        kotlin.jvm.internal.K.o(bB4, "dispatchDefault");
        return bB4;
    }

    @D60.m
    public static final <T> cy.c progressSubscribe(@D60.l Wx.B<T> b, int i, @D60.l kotlin.jvm.functions.Function1<? super T, Ky.N0> function1, @D60.l kotlin.jvm.functions.Function1<? super java.lang.Throwable, Ky.N0> function12) {
        kotlin.jvm.internal.K.p(b, "<this>");
        kotlin.jvm.internal.K.p(function1, "onNext");
        kotlin.jvm.internal.K.p(function12, "onError");
        final com.mihoyo.platform.account.sdk.network.RxExtendKt$progressSubscribe$onNextStub$1 rxExtendKt$progressSubscribe$onNextStub$1 = new com.mihoyo.platform.account.sdk.network.RxExtendKt$progressSubscribe$onNextStub$1(function1);
        final com.mihoyo.platform.account.sdk.network.RxExtendKt$progressSubscribe$onErrorStub$1 rxExtendKt$progressSubscribe$onErrorStub$1 = new com.mihoyo.platform.account.sdk.network.RxExtendKt$progressSubscribe$onErrorStub$1(function12);
        final com.mihoyo.platform.account.sdk.network.RxExtendKt$progressSubscribe$onCompleteStub$1 rxExtendKt$progressSubscribe$onCompleteStub$1 = com.mihoyo.platform.account.sdk.network.RxExtendKt$progressSubscribe$onCompleteStub$1.INSTANCE;
        com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.d("http onStart");
        com.mihoyo.platform.account.sdk.network.INetworkProgressListener listener$passport_sdk_release = com.mihoyo.platform.account.sdk.network.NetworkProgress.INSTANCE.getListener$passport_sdk_release();
        if (listener$passport_sdk_release != null) {
            listener$passport_sdk_release.onNetworkStart(i);
        }
        return b.G5(new fy.g() { // from class: com.mihoyo.platform.account.sdk.network.g
            public final void accept(java.lang.Object obj) {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe$lambda$3(rxExtendKt$progressSubscribe$onNextStub$1, obj);
            }
        }, new fy.g() { // from class: com.mihoyo.platform.account.sdk.network.h
            public final void accept(java.lang.Object obj) {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe$lambda$4(rxExtendKt$progressSubscribe$onErrorStub$1, obj);
            }
        }, new fy.a() { // from class: com.mihoyo.platform.account.sdk.network.i
            public final void run() {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.progressSubscribe$lambda$5(rxExtendKt$progressSubscribe$onCompleteStub$1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void progressSubscribe$lambda$3(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void progressSubscribe$lambda$4(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void progressSubscribe$lambda$5(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$tmp0");
        function0.invoke();
    }

    @D60.m
    public static final <T> cy.c simpleSubscribe(@D60.l Wx.B<T> b, @D60.l final kotlin.jvm.functions.Function1<? super T, Ky.N0> function1, @D60.l kotlin.jvm.functions.Function1<? super java.lang.Throwable, Ky.N0> function12) {
        kotlin.jvm.internal.K.p(b, "<this>");
        kotlin.jvm.internal.K.p(function1, "onNext");
        kotlin.jvm.internal.K.p(function12, "onError");
        final com.mihoyo.platform.account.sdk.network.RxExtendKt$simpleSubscribe$onErrorStub$1 rxExtendKt$simpleSubscribe$onErrorStub$1 = new com.mihoyo.platform.account.sdk.network.RxExtendKt$simpleSubscribe$onErrorStub$1(function12);
        final com.mihoyo.platform.account.sdk.network.RxExtendKt$simpleSubscribe$onCompleteStub$1 rxExtendKt$simpleSubscribe$onCompleteStub$1 = com.mihoyo.platform.account.sdk.network.RxExtendKt$simpleSubscribe$onCompleteStub$1.INSTANCE;
        return b.G5(new fy.g() { // from class: com.mihoyo.platform.account.sdk.network.d
            public final void accept(java.lang.Object obj) {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe$lambda$6(function1, obj);
            }
        }, new fy.g() { // from class: com.mihoyo.platform.account.sdk.network.e
            public final void accept(java.lang.Object obj) {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe$lambda$7(rxExtendKt$simpleSubscribe$onErrorStub$1, obj);
            }
        }, new fy.a() { // from class: com.mihoyo.platform.account.sdk.network.f
            public final void run() {
                com.mihoyo.platform.account.sdk.network.RxExtendKt.simpleSubscribe$lambda$8(rxExtendKt$simpleSubscribe$onCompleteStub$1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void simpleSubscribe$lambda$6(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void simpleSubscribe$lambda$7(kotlin.jvm.functions.Function1 function1, java.lang.Object obj) {
        kotlin.jvm.internal.K.p(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void simpleSubscribe$lambda$8(kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.K.p(function0, "$tmp0");
        function0.invoke();
    }
}
