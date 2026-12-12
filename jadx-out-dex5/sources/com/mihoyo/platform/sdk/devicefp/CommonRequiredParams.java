package com.mihoyo.platform.sdk.devicefp;

@kotlin.jvm.internal.r0({"SMAP\nCommonRequiredParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonRequiredParams.kt\ncom/mihoyo/platform/sdk/devicefp/CommonRequiredParams\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,258:1\n1855#2,2:259\n*S KotlinDebug\n*F\n+ 1 CommonRequiredParams.kt\ncom/mihoyo/platform/sdk/devicefp/CommonRequiredParams\n*L\n27#1:259,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public abstract class CommonRequiredParams {

    @D60.l
    private final java.util.HashMap<java.lang.String, kotlin.jvm.functions.Function1<android.content.Context, java.lang.Object>> params = new java.util.HashMap<>();

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass1 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "context");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getAndroidID(context, true);
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$10, reason: invalid class name */
    public static final class AnonymousClass10 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass10 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass10();

        public AnonymousClass10() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceManufacturer();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$11, reason: invalid class name */
    public static final class AnonymousClass11 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass11 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass11();

        public AnonymousClass11() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getProductName();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$12, reason: invalid class name */
    public static final class AnonymousClass12 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass12 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass12();

        public AnonymousClass12() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceModel();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$13, reason: invalid class name */
    public static final class AnonymousClass13 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass13 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass13();

        public AnonymousClass13() {
            super(1);
        }

        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            java.lang.String str = android.os.Build.FINGERPRINT;
            kotlin.jvm.internal.K.o(str, "FINGERPRINT");
            return str;
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$14, reason: invalid class name */
    public static final class AnonymousClass14 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass14 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass14();

        public AnonymousClass14() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.String.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getAPILevel());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$15, reason: invalid class name */
    public static final class AnonymousClass15 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass15 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass15();

        public AnonymousClass15() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceVersion();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$16, reason: invalid class name */
    public static final class AnonymousClass16 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass16 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass16();

        public AnonymousClass16() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getVersionCodeName();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$17, reason: invalid class name */
    public static final class AnonymousClass17 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass17 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass17();

        public AnonymousClass17() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getBuildTags();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$18, reason: invalid class name */
    public static final class AnonymousClass18 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass18 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass18();

        public AnonymousClass18() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getBuildType();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$19, reason: invalid class name */
    public static final class AnonymousClass19 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass19 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass19();

        public AnonymousClass19() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getBuildUser();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass2 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getSerial();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$20, reason: invalid class name */
    public static final class AnonymousClass20 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass20 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass20();

        public AnonymousClass20() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getBuildTime();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$21, reason: invalid class name */
    public static final class AnonymousClass21 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass21 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass21();

        public AnonymousClass21() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            java.lang.Object systemService = context.getSystemService(e60.C0802s.x1);
            kotlin.jvm.internal.K.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            android.view.Display defaultDisplay = ((android.view.WindowManager) systemService).getDefaultDisplay();
            android.util.DisplayMetrics displayMetrics = new android.util.DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(i);
            sb.append('x');
            sb.append(i2);
            return sb.toString();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$22, reason: invalid class name */
    public static final class AnonymousClass22 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass22 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass22();

        public AnonymousClass22() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getNetworkType(context);
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$23, reason: invalid class name */
    public static final class AnonymousClass23 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass23 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass23();

        public AnonymousClass23() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getOperatorType(context);
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$24, reason: invalid class name */
    public static final class AnonymousClass24 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public AnonymousClass24() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.this.bytesToMegabytes(java.lang.Runtime.getRuntime().maxMemory());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$25, reason: invalid class name */
    public static final class AnonymousClass25 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public AnonymousClass25() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            com.mihoyo.platform.sdk.devicefp.CommonRequiredParams commonRequiredParams = com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.this;
            return commonRequiredParams.bytesToMegabytes(commonRequiredParams.getFreeMemorySize());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$26, reason: invalid class name */
    public static final class AnonymousClass26 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public AnonymousClass26() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.this.bytesToMegabytes(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getTotalRomSpace());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$27, reason: invalid class name */
    public static final class AnonymousClass27 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public AnonymousClass27() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.this.bytesToMegabytes(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getRomSpaceRemaining());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$28, reason: invalid class name */
    public static final class AnonymousClass28 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public AnonymousClass28() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.this.bytesToMegabytes(java.lang.Runtime.getRuntime().maxMemory());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$29, reason: invalid class name */
    public static final class AnonymousClass29 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public AnonymousClass29() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.this.syncGetSensorValues(context, 1);
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$3, reason: invalid class name */
    public static final class AnonymousClass3 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass3 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass3();

        public AnonymousClass3() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getBoard();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$30, reason: invalid class name */
    public static final class AnonymousClass30 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public AnonymousClass30() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.this.syncGetSensorValues(context, 2);
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$31, reason: invalid class name */
    public static final class AnonymousClass31 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public AnonymousClass31() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.this.syncGetSensorValues(context, 4);
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$32, reason: invalid class name */
    public static final class AnonymousClass32 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass32 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass32();

        public AnonymousClass32() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.isRooted(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$33, reason: invalid class name */
    public static final class AnonymousClass33 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass33 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass33();

        public AnonymousClass33() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.hasOpenDebugMode(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$34, reason: invalid class name */
    public static final class AnonymousClass34 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass34 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass34();

        public AnonymousClass34() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.isProxy());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$35, reason: invalid class name */
    public static final class AnonymousClass35 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass35 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass35();

        public AnonymousClass35() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.isEmulator(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$36, reason: invalid class name */
    public static final class AnonymousClass36 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass36 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass36();

        public AnonymousClass36() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.isTabletDevice(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$37, reason: invalid class name */
    public static final class AnonymousClass37 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass37 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass37();

        public AnonymousClass37() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getSimCardState(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$38, reason: invalid class name */
    public static final class AnonymousClass38 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass38 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass38();

        public AnonymousClass38() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getUiModeType(context);
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$39, reason: invalid class name */
    public static final class AnonymousClass39 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Long> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass39 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass39();

        public AnonymousClass39() {
            super(1);
        }

        @D60.l
        public final java.lang.Long invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Long.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getSDCardTotalSize());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$4, reason: invalid class name */
    public static final class AnonymousClass4 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass4 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass4();

        public AnonymousClass4() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceBrand();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$40, reason: invalid class name */
    public static final class AnonymousClass40 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Long> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass40 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass40();

        public AnonymousClass40() {
            super(1);
        }

        @D60.l
        public final java.lang.Long invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Long.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getSDCardAvailableSize());
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$41, reason: invalid class name */
    public static final class AnonymousClass41 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass41 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass41();

        public AnonymousClass41() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.hasPhysicalButtons(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$42, reason: invalid class name */
    public static final class AnonymousClass42 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass42 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass42();

        public AnonymousClass42() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.isMockLocationEnabled(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$43, reason: invalid class name */
    public static final class AnonymousClass43 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass43 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass43();

        public AnonymousClass43() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getPhoneRingMode(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$44, reason: invalid class name */
    public static final class AnonymousClass44 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass44 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass44();

        public AnonymousClass44() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.isAirplaneModeOn(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$45, reason: invalid class name */
    public static final class AnonymousClass45 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass45 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass45();

        public AnonymousClass45() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getBatteryStatus(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$46, reason: invalid class name */
    public static final class AnonymousClass46 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Integer> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass46 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass46();

        public AnonymousClass46() {
            super(1);
        }

        @D60.l
        public final java.lang.Integer invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Integer.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getBatteryChargingStatus(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$47, reason: invalid class name */
    public static final class AnonymousClass47 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Long> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass47 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass47();

        public AnonymousClass47() {
            super(1);
        }

        @D60.l
        public final java.lang.Long invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Long.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getAppInstallTimeDiff(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$48, reason: invalid class name */
    public static final class AnonymousClass48 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.Long> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass48 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass48();

        public AnonymousClass48() {
            super(1);
        }

        @D60.l
        public final java.lang.Long invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return java.lang.Long.valueOf(com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getAppUpdateTimeDiff(context));
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$49, reason: invalid class name */
    public static final class AnonymousClass49 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass49 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass49();

        public AnonymousClass49() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceName(context);
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$5, reason: invalid class name */
    public static final class AnonymousClass5 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass5 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass5();

        public AnonymousClass5() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getHardware();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$50, reason: invalid class name */
    public static final class AnonymousClass50 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass50 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass50();

        public AnonymousClass50() {
            super(1);
        }

        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            java.lang.String packageName = context.getPackageName();
            kotlin.jvm.internal.K.o(packageName, "it.packageName");
            return packageName;
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$51, reason: invalid class name */
    public static final class AnonymousClass51 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass51 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass51();

        public AnonymousClass51() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.sdk.devicefp.FingerprintService.INSTANCE.getPACKAGE_SDK_VERSION();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$6, reason: invalid class name */
    public static final class AnonymousClass6 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass6 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass6();

        public AnonymousClass6() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getCPUType();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$7, reason: invalid class name */
    public static final class AnonymousClass7 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass7 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass7();

        public AnonymousClass7() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceType();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$8, reason: invalid class name */
    public static final class AnonymousClass8 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass8 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass8();

        public AnonymousClass8() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getDeviceInternalVersion();
        }
    }

    /* renamed from: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$initParams$9, reason: invalid class name */
    public static final class AnonymousClass9 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<android.content.Context, java.lang.String> {
        public static final com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass9 INSTANCE = new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass9();

        public AnonymousClass9() {
            super(1);
        }

        @D60.l
        public final java.lang.String invoke(@D60.l android.content.Context context) {
            kotlin.jvm.internal.K.p(context, "it");
            return com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE.getBuildHost();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String bytesToMegabytes(long j) {
        if (j <= 0) {
            return "unknown";
        }
        long j2 = 1024;
        return java.lang.String.valueOf((j / j2) / j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getFreeMemorySize() {
        java.lang.Runtime runtime = java.lang.Runtime.getRuntime();
        return runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String syncGetSensorValues(android.content.Context context, int i) {
        android.hardware.SensorManager sensorManager;
        android.hardware.Sensor defaultSensor;
        final kotlin.jvm.internal.k0.h hVar = new kotlin.jvm.internal.k0.h();
        hVar.a = "";
        try {
            java.lang.Object systemService = context.getSystemService("sensor");
            kotlin.jvm.internal.K.n(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            sensorManager = (android.hardware.SensorManager) systemService;
            defaultSensor = sensorManager.getDefaultSensor(i);
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
            if (logger != null) {
                java.lang.String str = "get_sensor_" + i;
                java.lang.String message = e.getMessage();
                logger.log(str, Mt.f.c, message != null ? message : "");
            }
            e.printStackTrace();
        }
        if (defaultSensor == null) {
            com.mihoyo.platform.sdk.devicefp.IDeviceFingerLogger logger2 = com.mihoyo.platform.sdk.devicefp.EventReport.INSTANCE.getLogger();
            if (logger2 != null) {
                logger2.log("get_sensor_" + i, Mt.f.c, "sensor null");
            }
            return (java.lang.String) hVar.a;
        }
        final java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
        final java.util.concurrent.locks.Condition conditionNewCondition = reentrantLock.newCondition();
        android.hardware.SensorEventListener sensorEventListener = new android.hardware.SensorEventListener() { // from class: com.mihoyo.platform.sdk.devicefp.CommonRequiredParams$syncGetSensorValues$listener$1
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(@D60.m android.hardware.Sensor sensor, int i2) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(@D60.m android.hardware.SensorEvent sensorEvent) {
                if (sensorEvent == null) {
                    return;
                }
                kotlin.jvm.internal.k0.h<java.lang.String> hVar2 = hVar;
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append(sensorEvent.values[0]);
                sb.append('x');
                sb.append(sensorEvent.values[1]);
                sb.append('x');
                sb.append(sensorEvent.values[2]);
                hVar2.a = sb.toString();
                java.util.concurrent.locks.ReentrantLock reentrantLock2 = reentrantLock;
                java.util.concurrent.locks.Condition condition = conditionNewCondition;
                reentrantLock2.lock();
                try {
                    condition.signal();
                    Ky.N0 n0 = Ky.N0.a;
                } finally {
                    reentrantLock2.unlock();
                }
            }
        };
        if (sensorManager.registerListener(sensorEventListener, defaultSensor, 3)) {
            reentrantLock.lock();
            try {
                conditionNewCondition.await(5L, java.util.concurrent.TimeUnit.SECONDS);
                reentrantLock.unlock();
            } catch (java.lang.Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        sensorManager.unregisterListener(sensorEventListener, defaultSensor);
        return (java.lang.String) hVar.a;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, kotlin.jvm.functions.Function1<android.content.Context, java.lang.Object>> getParams() {
        return this.params;
    }

    @android.annotation.SuppressLint({"HardwareIds"})
    public void initParams() {
        this.params.put("androidId", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass1.INSTANCE);
        this.params.put("serialNumber", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass2.INSTANCE);
        this.params.put("board", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass3.INSTANCE);
        this.params.put("brand", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass4.INSTANCE);
        this.params.put("hardware", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass5.INSTANCE);
        this.params.put("cpuType", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass6.INSTANCE);
        this.params.put("deviceType", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass7.INSTANCE);
        this.params.put("display", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass8.INSTANCE);
        this.params.put("hostname", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass9.INSTANCE);
        this.params.put("manufacturer", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass10.INSTANCE);
        this.params.put("productName", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass11.INSTANCE);
        this.params.put("model", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass12.INSTANCE);
        this.params.put("deviceInfo", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass13.INSTANCE);
        this.params.put("sdkVersion", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass14.INSTANCE);
        this.params.put("osVersion", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass15.INSTANCE);
        this.params.put("devId", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass16.INSTANCE);
        this.params.put("buildTags", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass17.INSTANCE);
        this.params.put("buildType", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass18.INSTANCE);
        this.params.put("buildUser", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass19.INSTANCE);
        this.params.put("buildTime", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass20.INSTANCE);
        this.params.put("screenSize", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass21.INSTANCE);
        this.params.put("networkType", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass22.INSTANCE);
        this.params.put("vendor", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass23.INSTANCE);
        this.params.put("romCapacity", new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass24());
        this.params.put("romRemain", new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass25());
        this.params.put("ramCapacity", new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass26());
        this.params.put("ramRemain", new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass27());
        this.params.put("appMemory", new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass28());
        this.params.put("accelerometer", new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass29());
        this.params.put("magnetometer", new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass30());
        this.params.put("gyroscope", new com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass31());
        this.params.put("isRoot", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass32.INSTANCE);
        this.params.put("debugStatus", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass33.INSTANCE);
        this.params.put("proxyStatus", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass34.INSTANCE);
        this.params.put("emulatorStatus", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass35.INSTANCE);
        this.params.put("isTablet", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass36.INSTANCE);
        this.params.put("simState", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass37.INSTANCE);
        this.params.put("ui_mode", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass38.INSTANCE);
        this.params.put("sdCapacity", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass39.INSTANCE);
        this.params.put("sdRemain", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass40.INSTANCE);
        this.params.put("hasKeyboard", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass41.INSTANCE);
        this.params.put("isMockLocation", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass42.INSTANCE);
        this.params.put("ringMode", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass43.INSTANCE);
        this.params.put("isAirMode", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass44.INSTANCE);
        this.params.put("batteryStatus", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass45.INSTANCE);
        this.params.put("chargeStatus", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass46.INSTANCE);
        this.params.put("appInstallTimeDiff", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass47.INSTANCE);
        this.params.put("appUpdateTimeDiff", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass48.INSTANCE);
        this.params.put("deviceName", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass49.INSTANCE);
        this.params.put("packageName", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass50.INSTANCE);
        this.params.put("packageVersion", com.mihoyo.platform.sdk.devicefp.CommonRequiredParams.AnonymousClass51.INSTANCE);
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.Object> processExtensionParams(@D60.l android.content.Context context, @D60.l java.util.ArrayList<java.lang.String> arrayList) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(arrayList, "propertiesList");
        initParams();
        java.util.HashMap<java.lang.String, java.lang.Object> map = new java.util.HashMap<>();
        for (java.lang.String str : arrayList) {
            kotlin.jvm.functions.Function1<android.content.Context, java.lang.Object> function1 = this.params.get(str);
            if (function1 != null) {
                map.put(str, function1.invoke(context));
            }
        }
        return map;
    }
}
