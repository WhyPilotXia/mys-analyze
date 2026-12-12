package com.mihoyo.platform.utilities.permissions;

@kotlin.jvm.internal.r0({"SMAP\nXPermissionV2Utils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XPermissionV2Utils.kt\ncom/mihoyo/platform/utilities/permissions/XPermissionV2Utils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,341:1\n37#2,2:342\n*S KotlinDebug\n*F\n+ 1 XPermissionV2Utils.kt\ncom/mihoyo/platform/utilities/permissions/XPermissionV2Utils\n*L\n194#1:342,2\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class XPermissionV2Utils {

    @D60.m
    private static kotlin.jvm.functions.Function2<? super android.app.Activity, ? super com.mihoyo.platform.utilities.permissions.PermissionV2Request, ? extends android.view.ViewGroup> newWithPermissionTip;

    @D60.l
    public static final com.mihoyo.platform.utilities.permissions.XPermissionV2Utils INSTANCE = new com.mihoyo.platform.utilities.permissions.XPermissionV2Utils();

    @D60.l
    private static final java.util.Map<java.lang.Integer, com.mihoyo.platform.utilities.permissions.PermissionV2Request> requestMap = new java.util.LinkedHashMap();
    private static int requestCode = 10000;

    @D60.l
    private static java.lang.String SP_NAME = "SDK_PERMISSION";

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.values().length];
            try {
                iArr[com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_GRANTED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_DENIED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_REJECT_REQUEST.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult.PERMISSION_FAILED.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: com.mihoyo.platform.utilities.permissions.XPermissionV2Utils$getMultiPermissionRejectDescriptionKey$1, reason: invalid class name */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.M implements kotlin.jvm.functions.Function1<java.lang.String, java.lang.CharSequence> {
        public static final com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.AnonymousClass1 INSTANCE = new com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @D60.l
        public final java.lang.CharSequence invoke(@D60.l java.lang.String str) {
            kotlin.jvm.internal.K.p(str, "it");
            return str;
        }
    }

    private XPermissionV2Utils() {
    }

    private final boolean hasRequest(android.content.Context context, java.lang.String str) {
        return com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.getBoolean(context, SP_NAME, str);
    }

    private final void setHasRequest(android.content.Context context, java.lang.String str) {
        com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.saveBoolean(context, SP_NAME, str, true);
    }

    public final boolean checkOrRequestPermission(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo, @D60.l com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback iRequestPermissionV2ResultCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "permission");
        kotlin.jvm.internal.K.p(permissionV2ShowInfo, "permissionV2ShowInfo");
        kotlin.jvm.internal.K.p(iRequestPermissionV2ResultCallback, Mt.a.b);
        if (!com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.isRuntimePermission(activity) || d2.d.checkSelfPermission(activity, str) == 0) {
            return true;
        }
        requestPermissions(activity, new java.lang.String[]{str}, permissionV2ShowInfo, iRequestPermissionV2ResultCallback);
        return false;
    }

    public final boolean checkOrRequestPermissions(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo, @D60.l java.lang.String[] strArr, @D60.l com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback iRequestPermissionV2ResultCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(permissionV2ShowInfo, "permissionV2ShowInfo");
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(iRequestPermissionV2ResultCallback, Mt.a.b);
        if (!com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.isRuntimePermission(activity)) {
            return true;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (d2.d.checkSelfPermission(activity, strArr[i]) != 0) {
                arrayList.add(strArr[i]);
            }
        }
        if (arrayList.size() < 1) {
            return true;
        }
        requestPermissions(activity, (java.lang.String[]) arrayList.toArray(new java.lang.String[0]), permissionV2ShowInfo, iRequestPermissionV2ResultCallback);
        return false;
    }

    @D60.m
    public final java.lang.String[] compatForMultiMediaPermissionCN(@D60.l android.content.Context context, @D60.m java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(context, "context");
        return com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.compatForMultiMediaPermissionCN(context, strArr);
    }

    @D60.l
    public final java.lang.String compatForSingleMediaPermissionCN(@D60.l android.content.Context context, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(str, "permission");
        return com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.compatForSingleMediaPermissionCN(context, str);
    }

    @D60.l
    public final java.lang.String getMultiPermissionRejectDescriptionKey(@D60.l java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        if (strArr.length == 1) {
            return getPermissionRejectDescriptionKey(strArr[0]);
        }
        java.util.Map mapW = Ny.o0.W(new Ky.V[]{Ky.r0.a("android.permission.READ_MEDIA_IMAGES", "images"), Ky.r0.a("android.permission.READ_MEDIA_VIDEO", "video"), Ky.r0.a("android.permission.READ_MEDIA_AUDIO", "audio")});
        java.util.List<java.lang.String> listO = Ny.H.O(new java.lang.String[]{"images", "video", "audio"});
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : listO) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (kotlin.jvm.internal.K.g(mapW.get(strArr[i]), str)) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        return "permission_" + Ny.S.p3(arrayList, "_", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.AnonymousClass1.INSTANCE, 30, (java.lang.Object) null) + "_reject_description";
    }

    @D60.l
    public final java.lang.String getMultiPermissionRequestDescriptionKey(@D60.l java.lang.String[] strArr) {
        kotlin.jvm.internal.K.p(strArr, "permissions");
        if (strArr.length == 1) {
            return getPermissionRequestDescriptionKey(strArr[0]);
        }
        java.util.Map mapW = Ny.o0.W(new Ky.V[]{Ky.r0.a("android.permission.READ_MEDIA_IMAGES", "images"), Ky.r0.a("android.permission.READ_MEDIA_VIDEO", "video"), Ky.r0.a("android.permission.READ_MEDIA_AUDIO", "audio")});
        java.util.List<java.lang.String> listO = Ny.H.O(new java.lang.String[]{"images", "video", "audio"});
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : listO) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (kotlin.jvm.internal.K.g(mapW.get(strArr[i]), str)) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        return "permission_" + Ny.S.p3(arrayList, "_", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null) + "_request_description";
    }

    @D60.l
    public final java.lang.String getPermissionRejectDescriptionKey(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "permission");
        java.lang.String lowerCase = JA.P.Q5(str, ".", (java.lang.String) null, 2, (java.lang.Object) null).toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return "permission_" + lowerCase + "_reject_description";
    }

    @D60.l
    public final java.lang.String getPermissionRequestDescriptionKey(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "permission");
        java.lang.String lowerCase = JA.P.Q5(str, ".", (java.lang.String) null, 2, (java.lang.Object) null).toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.K.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return "permission_" + lowerCase + "_request_description";
    }

    public final void onPermissionCallBack(int i, @D60.l com.mihoyo.platform.utilities.permissions.inner.PermissionRequestResult permissionRequestResult) {
        kotlin.jvm.internal.K.p(permissionRequestResult, com.mihoyo.platform.oaidkit.OAIDLoadService.KEY_RESULT);
        java.util.Map<java.lang.Integer, com.mihoyo.platform.utilities.permissions.PermissionV2Request> map = requestMap;
        com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request = map.get(java.lang.Integer.valueOf(i));
        com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback callback = permissionV2Request != null ? permissionV2Request.getCallback() : null;
        int i2 = com.mihoyo.platform.utilities.permissions.XPermissionV2Utils.WhenMappings.$EnumSwitchMapping$0[permissionRequestResult.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4 && callback != null) {
                        callback.onFailure();
                    }
                } else if (callback != null) {
                    callback.onPermissionRejectRequest();
                }
            } else if (callback != null) {
                callback.onPermissionDenied();
            }
        } else if (callback != null) {
            callback.onPermissionGranted();
        }
        map.remove(java.lang.Integer.valueOf(i));
    }

    @D60.m
    public final com.mihoyo.platform.utilities.permissions.PermissionV2Request queryRequestByRequestCode(int i) {
        return requestMap.get(java.lang.Integer.valueOf(i));
    }

    public final void registerGlobalNewWithPermissionTip(@D60.l kotlin.jvm.functions.Function2<? super android.app.Activity, ? super com.mihoyo.platform.utilities.permissions.PermissionV2Request, ? extends android.view.ViewGroup> function2) {
        kotlin.jvm.internal.K.p(function2, "newWithPermissionTip");
        newWithPermissionTip = function2;
    }

    public final void requestPermission(@D60.l android.app.Activity activity, @D60.l java.lang.String str, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo, @D60.l com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback iRequestPermissionV2ResultCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(str, "permission");
        kotlin.jvm.internal.K.p(permissionV2ShowInfo, "requestInfo");
        kotlin.jvm.internal.K.p(iRequestPermissionV2ResultCallback, Mt.a.b);
        requestPermissions(activity, new com.mihoyo.platform.utilities.permissions.PermissionV2Request(new java.lang.String[]{str}, permissionV2ShowInfo, iRequestPermissionV2ResultCallback));
    }

    public final void requestPermissions(@D60.l android.app.Activity activity, @D60.l java.lang.String[] strArr, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2ShowInfo permissionV2ShowInfo, @D60.l com.mihoyo.platform.utilities.permissions.IRequestPermissionV2ResultCallback iRequestPermissionV2ResultCallback) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(strArr, "permissions");
        kotlin.jvm.internal.K.p(permissionV2ShowInfo, "requestInfo");
        kotlin.jvm.internal.K.p(iRequestPermissionV2ResultCallback, Mt.a.b);
        requestPermissions(activity, new com.mihoyo.platform.utilities.permissions.PermissionV2Request(strArr, permissionV2ShowInfo, iRequestPermissionV2ResultCallback));
    }

    public final void requestPermissions(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.permissions.PermissionV2Request permissionV2Request) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(permissionV2Request, "request");
        if (permissionV2Request.getShowInfo().getRequestDescription().length() == 0) {
            permissionV2Request.getCallback().onFailure();
            return;
        }
        if (permissionV2Request.getShowInfo().getPermissionTipsView() == null) {
            permissionV2Request.getShowInfo().setPermissionTipsView(newWithPermissionTip);
        }
        if (permissionV2Request.getPermissions().length == 1 && kotlin.jvm.internal.K.g(permissionV2Request.getPermissions()[0], "android.permission.POST_NOTIFICATIONS")) {
            if (hasRequest(activity, permissionV2Request.getPermissions()[0]) && permissionV2Request.getShowInfo().getSlice() && !com.mihoyo.platform.utilities.permissions.XPermissionUtils.INSTANCE.shouldShowRequestPermissionRationale(activity, permissionV2Request.getPermissions()[0])) {
                permissionV2Request.getCallback().onPermissionRejectRequest();
                return;
            }
            setHasRequest(activity, permissionV2Request.getPermissions()[0]);
        }
        java.util.Map<java.lang.Integer, com.mihoyo.platform.utilities.permissions.PermissionV2Request> map = requestMap;
        int i = requestCode + 1;
        requestCode = i;
        map.put(java.lang.Integer.valueOf(i), permissionV2Request);
        android.content.Intent intent = new android.content.Intent(activity, (java.lang.Class<?>) com.mihoyo.platform.utilities.permissions.inner.PermissionActivity.class);
        intent.putExtra("request_code", requestCode);
        activity.overridePendingTransition(0, 0);
        activity.startActivity(intent);
    }
}
