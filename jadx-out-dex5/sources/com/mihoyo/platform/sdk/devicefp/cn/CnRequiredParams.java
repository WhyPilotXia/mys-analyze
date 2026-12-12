package com.mihoyo.platform.sdk.devicefp.cn;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CnRequiredParams extends com.mihoyo.platform.sdk.devicefp.CommonRequiredParams {

    @D60.l
    public static final com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams INSTANCE = new com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams();

    /* renamed from: com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams$initParams$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass1 INSTANCE = new com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.oaidkit.OAIDInitializer.getOAID();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams$initParams$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass2 INSTANCE = new com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.oaidkit.OAIDInitializer.getVAID();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams$initParams$3, reason: invalid class name */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass3 INSTANCE = new com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass3();

        public AnonymousClass3() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.oaidkit.OAIDInitializer.getAAID();
        }
    }

    private CnRequiredParams() {
    }

    @Override // com.mihoyo.platform.sdk.devicefp.CommonRequiredParams
    public void initParams() {
        super.initParams();
        getParams().put(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_OAID, com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass1.INSTANCE);
        getParams().put(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_VAID, com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass2.INSTANCE);
        getParams().put(com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_AAID, com.mihoyo.platform.sdk.devicefp.cn.CnRequiredParams.AnonymousClass3.INSTANCE);
    }
}
