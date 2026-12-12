package com.mihoyo.platform.utilities.permissions;

@kotlin.jvm.internal.r0({"SMAP\nXPermissionUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XPermissionUtils.kt\ncom/mihoyo/platform/utilities/permissions/XPermissionUtils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,635:1\n37#2,2:636\n37#2,2:638\n37#2,2:640\n37#2,2:642\n*S KotlinDebug\n*F\n+ 1 XPermissionUtils.kt\ncom/mihoyo/platform/utilities/permissions/XPermissionUtils\n*L\n163#1:636,2\n333#1:638,2\n378#1:640,2\n519#1:642,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class XPermissionUtils {
    public static final int CODE_CAMERA = 105;
    public static final int CODE_READ_PHONE_STATE = 102;
    public static final int CODE_WRITE_EXTERNAL_STORAGE = 103;

    @D60.m
    private static lz.r<? super android.app.Activity, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function0<Ky.N0>, ? super kotlin.jvm.functions.Function0<Ky.N0>, Ky.N0> goSettingDialogHandler;

    @D60.m
    private static lz.r<? super android.app.Activity, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function0<Ky.N0>, ? super kotlin.jvm.functions.Function0<Ky.N0>, Ky.N0> tipsDialogHandler;

    @D60.l
    public static final com.mihoyo.platform.utilities.permissions.XPermissionUtils INSTANCE = new com.mihoyo.platform.utilities.permissions.XPermissionUtils();

    @D60.l
    private static final java.util.concurrent.ConcurrentMap<java.lang.Integer, com.mihoyo.platform.utilities.permissions.RequestPermissionParam> requestsMap = new java.util.concurrent.ConcurrentHashMap();

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionUtils$gotoSetting$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ int $requestCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(android.app.Activity activity, int i) {
            super(0);
            this.$activity = activity;
            this.$requestCode = i;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m53invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m53invoke() {
            android.content.Intent intent = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.addFlags(536870912);
            intent.setData(android.net.Uri.fromParts("package", this.$activity.getPackageName(), null));
            this.$activity.startActivityForResult(intent, this.$requestCode);
        }
    }

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionUtils$gotoSetting$2, reason: invalid class name */
    public static final class AnonymousClass2 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ int $requestCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i) {
            super(0);
            this.$requestCode = i;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m54invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m54invoke() {
            com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.onFailure(this.$requestCode);
        }
    }

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionUtils$gotoSettingForPermissionV2$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06691 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function0<Ky.N0> $success;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06691(kotlin.jvm.functions.Function0<Ky.N0> function0) {
            super(0);
            this.$success = function0;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m55invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m55invoke() {
            this.$success.invoke();
        }
    }

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionUtils$gotoSettingForPermissionV2$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06702 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ kotlin.jvm.functions.Function0<Ky.N0> $failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06702(kotlin.jvm.functions.Function0<Ky.N0> function0) {
            super(0);
            this.$failure = function0;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m56invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m56invoke() {
            this.$failure.invoke();
        }
    }

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionUtils$requestCompatPermissions$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06711 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.utilities.permissions.RequestPermissionParam $param;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06711(android.app.Activity activity, com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam) {
            super(0);
            this.$activity = activity;
            this.$param = requestPermissionParam;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m57invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m57invoke() {
            com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.requestSelfPermissions(this.$activity, this.$param.getCompatPermission(), this.$param.getRequestCode());
        }
    }

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionUtils$requestCompatPermissions$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06722 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.utilities.permissions.RequestPermissionParam $param;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06722(com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam) {
            super(0);
            this.$param = requestPermissionParam;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m58invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m58invoke() {
            com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.onFailure(this.$param.getRequestCode());
        }
    }

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionUtils$requestOriginalPermission$1, reason: invalid class name and case insensitive filesystem */
    public static final class C06731 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ android.app.Activity $activity;
        final /* synthetic */ com.mihoyo.platform.utilities.permissions.RequestPermissionParam $param;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06731(android.app.Activity activity, com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam) {
            super(0);
            this.$activity = activity;
            this.$param = requestPermissionParam;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m59invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m59invoke() {
            com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.requestSelfPermissions(this.$activity, Ny.H.s(new java.lang.String[]{this.$param.getPermission()}), this.$param.getRequestCode());
        }
    }

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionUtils$requestOriginalPermission$2, reason: invalid class name and case insensitive filesystem */
    public static final class C06742 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function0<Ky.N0> {
        final /* synthetic */ com.mihoyo.platform.utilities.permissions.RequestPermissionParam $param;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06742(com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam) {
            super(0);
            this.$param = requestPermissionParam;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m60invoke();
            return Ky.N0.a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m60invoke() {
            com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.onFailure(this.$param.getRequestCode());
        }
    }

    private XPermissionUtils() {
    }

    private final void gotoSetting(android.app.Activity activity, int i) {
        lz.r<? super android.app.Activity, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function0<Ky.N0>, ? super kotlin.jvm.functions.Function0<Ky.N0>, Ky.N0> rVar;
        com.mihoyo.platform.utilities.permissions.GotoSettingUIParam gotoSettingUIParam;
        java.lang.String confirmButtonText;
        com.mihoyo.platform.utilities.permissions.GotoSettingUIParam gotoSettingUIParam2;
        java.lang.String cancelButtonText;
        com.mihoyo.platform.utilities.permissions.GotoSettingUIParam gotoSettingUIParam3;
        java.lang.String tipsText;
        com.mihoyo.platform.utilities.permissions.GotoSettingUIParam gotoSettingUIParam4;
        java.util.concurrent.ConcurrentMap<java.lang.Integer, com.mihoyo.platform.utilities.permissions.RequestPermissionParam> concurrentMap = requestsMap;
        if (concurrentMap.get(java.lang.Integer.valueOf(i)) == null || (rVar = goSettingDialogHandler) == null) {
            return;
        }
        com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam = concurrentMap.get(java.lang.Integer.valueOf(i));
        java.lang.String titleText = (requestPermissionParam == null || (gotoSettingUIParam4 = requestPermissionParam.getGotoSettingUIParam()) == null) ? null : gotoSettingUIParam4.getTitleText();
        com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam2 = concurrentMap.get(java.lang.Integer.valueOf(i));
        java.lang.String str = (requestPermissionParam2 == null || (gotoSettingUIParam3 = requestPermissionParam2.getGotoSettingUIParam()) == null || (tipsText = gotoSettingUIParam3.getTipsText()) == null) ? "" : tipsText;
        com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam3 = concurrentMap.get(java.lang.Integer.valueOf(i));
        java.lang.String str2 = (requestPermissionParam3 == null || (gotoSettingUIParam2 = requestPermissionParam3.getGotoSettingUIParam()) == null || (cancelButtonText = gotoSettingUIParam2.getCancelButtonText()) == null) ? "" : cancelButtonText;
        com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam4 = concurrentMap.get(java.lang.Integer.valueOf(i));
        rVar.invoke(activity, titleText, str, str2, (requestPermissionParam4 == null || (gotoSettingUIParam = requestPermissionParam4.getGotoSettingUIParam()) == null || (confirmButtonText = gotoSettingUIParam.getConfirmButtonText()) == null) ? "" : confirmButtonText, new com.mihoyo.platform.utilities.permissions.XPermissionUtils.AnonymousClass1(activity, i), new com.mihoyo.platform.utilities.permissions.XPermissionUtils.AnonymousClass2(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFailure(int i) {
        com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback callback;
        java.util.concurrent.ConcurrentMap<java.lang.Integer, com.mihoyo.platform.utilities.permissions.RequestPermissionParam> concurrentMap = requestsMap;
        com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam = concurrentMap.get(java.lang.Integer.valueOf(i));
        if (requestPermissionParam != null && (callback = requestPermissionParam.getCallback()) != null) {
            callback.onFailure();
        }
        concurrentMap.remove(java.lang.Integer.valueOf(i));
    }

    private final void onSuccess(int i) {
        com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback callback;
        java.util.concurrent.ConcurrentMap<java.lang.Integer, com.mihoyo.platform.utilities.permissions.RequestPermissionParam> concurrentMap = requestsMap;
        com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam = concurrentMap.get(java.lang.Integer.valueOf(i));
        if (requestPermissionParam != null && (callback = requestPermissionParam.getCallback()) != null) {
            callback.onSuccess();
        }
        concurrentMap.remove(java.lang.Integer.valueOf(i));
    }

    private final void requestCompatPermissions(android.app.Activity activity, com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam) {
        com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback callback;
        java.lang.String confirmButtonText;
        java.lang.String tipsText;
        if (activity != null) {
            if ((requestPermissionParam != null ? requestPermissionParam.getCompatPermission() : null) != null && !requestPermissionParam.getCompatPermission().isEmpty()) {
                if (checkMultiPermission(activity, requestPermissionParam.getCompatPermission())) {
                    com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback callback2 = requestPermissionParam.getCallback();
                    if (callback2 != null) {
                        callback2.onSuccess();
                        return;
                    }
                    return;
                }
                requestsMap.put(java.lang.Integer.valueOf(requestPermissionParam.getRequestCode()), requestPermissionParam);
                lz.r<? super android.app.Activity, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function0<Ky.N0>, ? super kotlin.jvm.functions.Function0<Ky.N0>, Ky.N0> rVar = tipsDialogHandler;
                if (rVar != null) {
                    com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam = requestPermissionParam.getTipsUIParam();
                    java.lang.String titleText = tipsUIParam != null ? tipsUIParam.getTitleText() : null;
                    com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam2 = requestPermissionParam.getTipsUIParam();
                    java.lang.String str = (tipsUIParam2 == null || (tipsText = tipsUIParam2.getTipsText()) == null) ? "" : tipsText;
                    com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam3 = requestPermissionParam.getTipsUIParam();
                    java.lang.String cancelButtonText = tipsUIParam3 != null ? tipsUIParam3.getCancelButtonText() : null;
                    com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam4 = requestPermissionParam.getTipsUIParam();
                    rVar.invoke(activity, titleText, str, cancelButtonText, (tipsUIParam4 == null || (confirmButtonText = tipsUIParam4.getConfirmButtonText()) == null) ? "" : confirmButtonText, new com.mihoyo.platform.utilities.permissions.XPermissionUtils.C06711(activity, requestPermissionParam), new com.mihoyo.platform.utilities.permissions.XPermissionUtils.C06722(requestPermissionParam));
                    return;
                }
                return;
            }
        }
        if (requestPermissionParam == null || (callback = requestPermissionParam.getCallback()) == null) {
            return;
        }
        callback.onFailure();
    }

    private final void requestOriginalPermission(android.app.Activity activity, com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam) {
        com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback callback;
        java.lang.String confirmButtonText;
        java.lang.String tipsText;
        if (activity != null) {
            if ((requestPermissionParam != null ? requestPermissionParam.getPermission() : null) != null) {
                if (checkSelfPermission(activity, requestPermissionParam.getPermission())) {
                    com.mihoyo.platform.utilities.permissions.IRequestPermissionResultCallback callback2 = requestPermissionParam.getCallback();
                    if (callback2 != null) {
                        callback2.onSuccess();
                        return;
                    }
                    return;
                }
                requestsMap.put(java.lang.Integer.valueOf(requestPermissionParam.getRequestCode()), requestPermissionParam);
                com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam = requestPermissionParam.getTipsUIParam();
                if (tipsUIParam != null && !tipsUIParam.getNeedShowTipDialog()) {
                    requestSelfPermissions(activity, Ny.H.s(new java.lang.String[]{requestPermissionParam.getPermission()}), requestPermissionParam.getRequestCode());
                    return;
                }
                lz.r<? super android.app.Activity, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function0<Ky.N0>, ? super kotlin.jvm.functions.Function0<Ky.N0>, Ky.N0> rVar = tipsDialogHandler;
                if (rVar != null) {
                    com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam2 = requestPermissionParam.getTipsUIParam();
                    java.lang.String titleText = tipsUIParam2 != null ? tipsUIParam2.getTitleText() : null;
                    com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam3 = requestPermissionParam.getTipsUIParam();
                    java.lang.String str = (tipsUIParam3 == null || (tipsText = tipsUIParam3.getTipsText()) == null) ? "" : tipsText;
                    com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam4 = requestPermissionParam.getTipsUIParam();
                    java.lang.String cancelButtonText = tipsUIParam4 != null ? tipsUIParam4.getCancelButtonText() : null;
                    com.mihoyo.platform.utilities.permissions.TipsUIParam tipsUIParam5 = requestPermissionParam.getTipsUIParam();
                    rVar.invoke(activity, titleText, str, cancelButtonText, (tipsUIParam5 == null || (confirmButtonText = tipsUIParam5.getConfirmButtonText()) == null) ? "" : confirmButtonText, new com.mihoyo.platform.utilities.permissions.XPermissionUtils.C06731(activity, requestPermissionParam), new com.mihoyo.platform.utilities.permissions.XPermissionUtils.C06742(requestPermissionParam));
                    return;
                }
                return;
            }
        }
        if (requestPermissionParam == null || (callback = requestPermissionParam.getCallback()) == null) {
            return;
        }
        callback.onFailure();
    }

    public final boolean checkCameraPermission(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        return checkOrRequestPermission(activity, CODE_CAMERA, "android.permission.CAMERA");
    }

    public final boolean checkMultiPermission(@D60.m android.app.Activity activity, @D60.m java.util.List<java.lang.String> list) {
        java.util.List<java.lang.String> list2;
        if (activity == null || (list2 = list) == null || list2.isEmpty()) {
            return false;
        }
        java.util.Iterator<java.lang.String> it = list.iterator();
        while (it.hasNext()) {
            if (activity.checkSelfPermission(it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean checkOrRequestPermission(@D60.l android.app.Activity activity, int i, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "permission");
        if (!isRuntimePermission(activity) || d2.d.checkSelfPermission(activity, str) == 0) {
            return true;
        }
        b2.b.m(activity, new java.lang.String[]{str}, i);
        return false;
    }

    public final boolean checkOrRequestPermissions(@D60.l android.app.Activity activity, int i, @D60.l java.lang.String... strArr) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(strArr, "permissions");
        if (!isRuntimePermission(activity)) {
            return true;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (d2.d.checkSelfPermission(activity, strArr[i2]) != 0) {
                arrayList.add(strArr[i2]);
            }
        }
        if (arrayList.size() < 1) {
            return true;
        }
        b2.b.m(activity, (java.lang.String[]) arrayList.toArray(new java.lang.String[0]), i);
        return false;
    }

    public final boolean checkPermission(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "permission");
        return !isRuntimePermission(context) || d2.d.checkSelfPermission(context, str) == 0;
    }

    public final boolean checkReadPhoneState(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        if (!isRuntimePermission(activity) || d2.d.checkSelfPermission(activity, "android.permission.READ_PHONE_STATE") == 0) {
            return true;
        }
        b2.b.m(activity, new java.lang.String[]{"android.permission.READ_PHONE_STATE"}, 102);
        return false;
    }

    public final boolean checkSelfPermission(@D60.m android.app.Activity activity, @D60.m java.lang.String str) {
        return (activity == null || str == null || activity.checkSelfPermission(str) != 0) ? false : true;
    }

    public final boolean checkWriteExternalStorage(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        if (!isRuntimePermission(activity) || d2.d.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            return true;
        }
        b2.b.m(activity, new java.lang.String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 103);
        return false;
    }

    @D60.m
    public final java.lang.String[] compatForMultiMediaPermissionCN(@D60.l android.content.Context context, @D60.m java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(context, "context");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (android.os.Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 33) {
            if (strArr != null) {
                java.util.Iterator itA = kotlin.jvm.internal.i.a(strArr);
                boolean z = false;
                while (itA.hasNext()) {
                    java.lang.String str = (java.lang.String) itA.next();
                    if (android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_IMAGES") || android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_VIDEO") || android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_AUDIO")) {
                        z = true;
                    } else {
                        arrayList.add(str);
                    }
                }
                if (z) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            }
        } else if (strArr != null) {
            java.util.Iterator itA2 = kotlin.jvm.internal.i.a(strArr);
            boolean z2 = false;
            while (itA2.hasNext()) {
                java.lang.String str2 = (java.lang.String) itA2.next();
                if (android.text.TextUtils.equals(str2, "android.permission.WRITE_EXTERNAL_STORAGE") || android.text.TextUtils.equals(str2, "android.permission.READ_EXTERNAL_STORAGE")) {
                    z2 = true;
                } else {
                    arrayList.add(str2);
                }
            }
            if (z2) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
            }
        }
        return !arrayList.isEmpty() ? (java.lang.String[]) arrayList.toArray(new java.lang.String[0]) : strArr;
    }

    @D60.m
    public final java.lang.String[] compatForMultiMediaPermissionOS(@D60.l android.content.Context context, @D60.m java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(context, "context");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (android.os.Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 33) {
            if (strArr != null) {
                java.util.Iterator itA = kotlin.jvm.internal.i.a(strArr);
                boolean z = false;
                while (itA.hasNext()) {
                    java.lang.String str = (java.lang.String) itA.next();
                    if (android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_IMAGES") || android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_VIDEO") || android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_AUDIO")) {
                        z = true;
                    } else {
                        arrayList.add(str);
                    }
                }
                if (z) {
                    arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            }
        } else if (strArr != null) {
            java.util.Iterator itA2 = kotlin.jvm.internal.i.a(strArr);
            boolean z2 = false;
            while (itA2.hasNext()) {
                java.lang.String str2 = (java.lang.String) itA2.next();
                if (android.text.TextUtils.equals(str2, "android.permission.WRITE_EXTERNAL_STORAGE") || android.text.TextUtils.equals(str2, "android.permission.READ_EXTERNAL_STORAGE")) {
                    z2 = true;
                } else {
                    arrayList.add(str2);
                }
            }
            if (z2) {
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            }
        }
        return !arrayList.isEmpty() ? (java.lang.String[]) arrayList.toArray(new java.lang.String[0]) : strArr;
    }

    @D60.l
    public final java.lang.String compatForSingleMediaPermissionCN(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "permission");
        return (android.os.Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 33) ? (android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_IMAGES") || android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_VIDEO") || android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_AUDIO")) ? "android.permission.WRITE_EXTERNAL_STORAGE" : str : (android.text.TextUtils.equals(str, "android.permission.WRITE_EXTERNAL_STORAGE") || android.text.TextUtils.equals(str, "android.permission.READ_EXTERNAL_STORAGE")) ? "android.permission.READ_MEDIA_IMAGES" : str;
    }

    @D60.l
    public final java.lang.String compatForSingleMediaPermissionOS(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "permission");
        return (android.os.Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 33) ? (android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_IMAGES") || android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_VIDEO") || android.text.TextUtils.equals(str, "android.permission.READ_MEDIA_AUDIO")) ? "android.permission.WRITE_EXTERNAL_STORAGE" : str : (android.text.TextUtils.equals(str, "android.permission.WRITE_EXTERNAL_STORAGE") || android.text.TextUtils.equals(str, "android.permission.READ_EXTERNAL_STORAGE")) ? "android.permission.READ_MEDIA_AUDIO" : str;
    }

    public final void gotoSettingForPermissionV2(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function02) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(permissionV2Request, "request");
        kotlin.jvm.internal.K.p(function0, Mt.f.b);
        kotlin.jvm.internal.K.p(function02, "failure");
        lz.r<? super android.app.Activity, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function0<Ky.N0>, ? super kotlin.jvm.functions.Function0<Ky.N0>, Ky.N0> rVar = goSettingDialogHandler;
        if (rVar != null) {
            rVar.invoke(activity, permissionV2Request.getShowInfo().getRejectPopTitle(), permissionV2Request.getShowInfo().getRejectPopDescription(), permissionV2Request.getShowInfo().getRejectPopRejectButtonText(), permissionV2Request.getShowInfo().getRejectPopConfirmButtonText(), new com.mihoyo.platform.utilities.permissions.XPermissionUtils.C06691(function0), new com.mihoyo.platform.utilities.permissions.XPermissionUtils.C06702(function02));
        } else {
            function02.invoke();
        }
    }

    public final boolean hasAlarmPermission(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        if (android.os.Build.VERSION.SDK_INT < 31) {
            return true;
        }
        android.app.AlarmManager alarmManager = (android.app.AlarmManager) context.getSystemService("alarm");
        if (alarmManager == null) {
            return false;
        }
        return alarmManager.canScheduleExactAlarms();
    }

    public final boolean isRuntimePermission(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        return context.getApplicationInfo().targetSdkVersion >= 23;
    }

    public final void onActivityResult(@D60.m android.app.Activity activity, int i, int i2, @D60.m android.content.Intent intent) {
        java.util.concurrent.ConcurrentMap<java.lang.Integer, com.mihoyo.platform.utilities.permissions.RequestPermissionParam> concurrentMap = requestsMap;
        if (concurrentMap.get(java.lang.Integer.valueOf(i)) == null) {
            return;
        }
        if (activity != null) {
            com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam = concurrentMap.get(java.lang.Integer.valueOf(i));
            if (checkSelfPermission(activity, requestPermissionParam != null ? requestPermissionParam.getPermission() : null)) {
                onSuccess(i);
                return;
            }
        }
        onFailure(i);
    }

    public final void onRequestPermissionsResult(@D60.m android.app.Activity activity, int i, @D60.m java.lang.String[] strArr, @D60.m int[] iArr) {
        if (requestsMap.get(java.lang.Integer.valueOf(i)) == null) {
            return;
        }
        if (iArr == null || strArr == null || strArr.length == 0 || activity == null) {
            onFailure(i);
            return;
        }
        if (iArr[0] == 0) {
            onSuccess(i);
        } else if (b2.b.s(activity, strArr[0])) {
            onFailure(i);
        } else {
            gotoSetting(activity, i);
        }
    }

    public final boolean permissionInWhiteListOS(@D60.l android.content.Context context, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        java.lang.String strValueOf = java.lang.String.valueOf(str);
        if (kotlin.jvm.internal.K.g(strValueOf, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (android.os.Build.VERSION.SDK_INT >= 33 && context.getApplicationInfo().targetSdkVersion >= 33) {
                return true;
            }
        } else if (kotlin.jvm.internal.K.g(strValueOf, "android.permission.READ_EXTERNAL_STORAGE") && android.os.Build.VERSION.SDK_INT >= 33 && context.getApplicationInfo().targetSdkVersion >= 33) {
            return true;
        }
        return false;
    }

    public final void registerTipsDialogHandler(@D60.l lz.r<? super android.app.Activity, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function0<Ky.N0>, ? super kotlin.jvm.functions.Function0<Ky.N0>, Ky.N0> rVar) {
        kotlin.jvm.internal.K.p(rVar, "handler");
        tipsDialogHandler = rVar;
    }

    public final void registergoSettingDialogHandler(@D60.l lz.r<? super android.app.Activity, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super java.lang.String, ? super kotlin.jvm.functions.Function0<Ky.N0>, ? super kotlin.jvm.functions.Function0<Ky.N0>, Ky.N0> rVar) {
        kotlin.jvm.internal.K.p(rVar, "handler");
        goSettingDialogHandler = rVar;
    }

    public final void requestPermission(@D60.m android.app.Activity activity, @D60.m com.mihoyo.platform.utilities.permissions.RequestPermissionParam requestPermissionParam) {
        if ((requestPermissionParam != null ? requestPermissionParam.getCompatPermission() : null) == null || requestPermissionParam.getCompatPermission().isEmpty()) {
            requestOriginalPermission(activity, requestPermissionParam);
        } else {
            requestCompatPermissions(activity, requestPermissionParam);
        }
    }

    public final void requestSelfPermissions(@D60.m android.app.Activity activity, @D60.m java.util.List<java.lang.String> list, int i) {
        if (activity == null || list == null || list.isEmpty()) {
            return;
        }
        activity.requestPermissions((java.lang.String[]) list.toArray(new java.lang.String[0]), i);
    }

    public final boolean shouldShowRequestPermissionRationale(@D60.l android.app.Activity activity, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "permission");
        return b2.b.s(activity, str);
    }
}
