package com.mihoyo.platform.utilities.ui;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LiuHaiScreenUtils {

    @D60.l
    public static final com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils INSTANCE = new com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils();

    public enum DisplayOrientation {
        PORTRAIT_0,
        PORTRAIT_180,
        LANDSCAPE_90,
        LANDSCAPE_270
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.values().length];
            try {
                iArr[com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.PORTRAIT_0.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.LANDSCAPE_90.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.PORTRAIT_180.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.LANDSCAPE_270.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private LiuHaiScreenUtils() {
    }

    private final android.graphics.Rect width2Rect(android.app.Activity activity, int i, int i2, com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation displayOrientation) {
        android.graphics.Rect rect = new android.graphics.Rect();
        if (displayOrientation == null) {
            displayOrientation = getDisplayRotation(activity);
        }
        int i3 = com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.WhenMappings.$EnumSwitchMapping$0[displayOrientation.ordinal()];
        if (i3 == 1) {
            com.mihoyo.platform.utilities.ui.ScreenTools screenTools = com.mihoyo.platform.utilities.ui.ScreenTools.INSTANCE;
            int i4 = i / 2;
            rect.left = (screenTools.getScreenWidth(activity) / 2) - i4;
            rect.right = (screenTools.getScreenWidth(activity) / 2) + i4;
            rect.top = 0;
            rect.bottom = i2;
        } else if (i3 == 2) {
            rect.left = 0;
            rect.right = i2;
            com.mihoyo.platform.utilities.ui.ScreenTools screenTools2 = com.mihoyo.platform.utilities.ui.ScreenTools.INSTANCE;
            int i5 = i / 2;
            rect.top = (screenTools2.getScreenHeight(activity) / 2) - i5;
            rect.bottom = (screenTools2.getScreenHeight(activity) / 2) + i5;
        } else if (i3 == 3) {
            com.mihoyo.platform.utilities.ui.ScreenTools screenTools3 = com.mihoyo.platform.utilities.ui.ScreenTools.INSTANCE;
            int i6 = i / 2;
            rect.left = (screenTools3.getScreenWidth(activity) / 2) - i6;
            rect.right = (screenTools3.getScreenWidth(activity) / 2) + i6;
            rect.top = screenTools3.getScreenHeight(activity) - i2;
            rect.bottom = screenTools3.getScreenHeight(activity);
        } else if (i3 == 4) {
            com.mihoyo.platform.utilities.ui.ScreenTools screenTools4 = com.mihoyo.platform.utilities.ui.ScreenTools.INSTANCE;
            rect.left = screenTools4.getScreenWidth(activity) - i2;
            rect.right = screenTools4.getScreenWidth(activity);
            int i7 = i / 2;
            rect.top = (screenTools4.getScreenHeight(activity) / 2) - i7;
            rect.bottom = (screenTools4.getScreenHeight(activity) / 2) + i7;
        }
        return rect;
    }

    @D60.l
    public final com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation getDisplayRotation(@D60.m android.app.Activity activity) {
        int rotation;
        if (activity != null && (rotation = activity.getWindowManager().getDefaultDisplay().getRotation()) != 0) {
            return rotation != 1 ? rotation != 2 ? rotation != 3 ? com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.PORTRAIT_0 : com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.LANDSCAPE_270 : com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.PORTRAIT_180 : com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.LANDSCAPE_90;
        }
        return com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation.PORTRAIT_0;
    }

    @D60.m
    public final android.graphics.Rect getHuaweiNotchSize(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation displayOrientation) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(displayOrientation, "displayOritation");
        int[] iArr = {0, 0};
        try {
            java.lang.Class<?> clsLoadClass = activity.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            java.lang.Object objInvoke = clsLoadClass.getMethod("getNotchSize", null).invoke(clsLoadClass, null);
            kotlin.jvm.internal.K.n(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
            int[] iArr2 = (int[]) objInvoke;
            try {
                return width2Rect(activity, iArr2[0], iArr2[1], displayOrientation);
            } catch (java.lang.ClassNotFoundException unused) {
                iArr = iArr2;
                android.util.Log.e("HoYoLink", "getNotchSize ClassNotFoundException");
                return width2Rect(activity, iArr[0], iArr[1], displayOrientation);
            } catch (java.lang.NoSuchMethodException unused2) {
                iArr = iArr2;
                android.util.Log.e("HoYoLink", "getNotchSize NoSuchMethodException");
                return width2Rect(activity, iArr[0], iArr[1], displayOrientation);
            } catch (java.lang.Exception unused3) {
                iArr = iArr2;
                android.util.Log.e("HoYoLink", "getNotchSize Exception");
                return width2Rect(activity, iArr[0], iArr[1], displayOrientation);
            }
        } catch (java.lang.ClassNotFoundException unused4) {
        } catch (java.lang.NoSuchMethodException unused5) {
        } catch (java.lang.Exception unused6) {
        }
    }

    @D60.m
    public final android.graphics.Rect getNotchRect(@D60.l android.app.Activity activity) {
        kotlin.jvm.internal.K.p(activity, "activity");
        android.view.WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
        android.view.DisplayCutout displayCutout = rootWindowInsets != null ? rootWindowInsets.getDisplayCutout() : null;
        if (displayCutout != null) {
            java.util.List<android.graphics.Rect> boundingRects = displayCutout.getBoundingRects();
            kotlin.jvm.internal.K.o(boundingRects, "displayCutout.boundingRects");
            if (boundingRects.size() > 0) {
                return boundingRects.get(0);
            }
        }
        return null;
    }

    public final boolean huaweiHasNotchInScreen(@D60.m android.content.Context context) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        boolean zBooleanValue = false;
        if (context == null) {
            return false;
        }
        try {
            java.lang.Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            java.lang.Object objInvoke = clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null);
            kotlin.jvm.internal.K.n(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((java.lang.Boolean) objInvoke).booleanValue();
            android.util.Log.i("HoYoLink", "huawei hasNotchInScreen:" + zBooleanValue);
        } catch (java.lang.ClassNotFoundException unused) {
            android.util.Log.e("HoYoLink", "huawei hasNotchInScreen ClassNotFoundException");
        } catch (java.lang.NoSuchMethodException unused2) {
            android.util.Log.e("HoYoLink", "huawei hasNotchInScreen NoSuchMethodException");
        } catch (java.lang.Exception unused3) {
            android.util.Log.e("HoYoLink", "huawei hasNotchInScreen Exception");
        }
        android.util.Log.i("HoYoLink", "is huawei ret:" + zBooleanValue);
        return zBooleanValue;
    }

    public final boolean oppoHasNotchInScreen(@D60.m android.content.Context context) {
        boolean zHasSystemFeature = false;
        if (context == null) {
            return false;
        }
        try {
            zHasSystemFeature = context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
            android.util.Log.i("HoYoLink", "oppo hasNotchInScreen:" + zHasSystemFeature);
        } catch (java.lang.Exception unused) {
            android.util.Log.e("HoYoLink", "oppo hasNotchInScreen Exception");
        }
        android.util.Log.e("HoYoLink", "is oppo ret:" + zHasSystemFeature);
        return zHasSystemFeature;
    }

    @D60.l
    public final android.graphics.Rect oppoNotchSize(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation displayOrientation) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(displayOrientation, "displayOritation");
        return width2Rect(activity, 324, 80, displayOrientation);
    }

    public final boolean vivoHasNotchInScreen(@D60.m android.content.Context context) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        boolean zBooleanValue = false;
        if (context == null) {
            return false;
        }
        try {
            java.lang.Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            java.lang.Object objInvoke = clsLoadClass.getMethod("isFeatureSupport", java.lang.Integer.TYPE).invoke(clsLoadClass, 32);
            kotlin.jvm.internal.K.n(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((java.lang.Boolean) objInvoke).booleanValue();
            android.util.Log.i("HoYoLink", "vivo hasNotchInScreen:" + zBooleanValue);
        } catch (java.lang.ClassNotFoundException unused) {
            android.util.Log.e("HoYoLink", "vivo hasNotchInScreen ClassNotFoundException");
        } catch (java.lang.NoSuchMethodException unused2) {
            android.util.Log.e("HoYoLink", "vivo hasNotchInScreen NoSuchMethodException");
        } catch (java.lang.Exception unused3) {
            android.util.Log.e("HoYoLink", "vivo hasNotchInScreen Exception");
        }
        android.util.Log.i("HoYoLink", "is vivo ret:" + zBooleanValue);
        return zBooleanValue;
    }

    @D60.l
    public final android.graphics.Rect vivoNotchSize(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation displayOrientation) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(displayOrientation, "displayOritation");
        com.mihoyo.platform.utilities.ui.ScreenTools screenTools = com.mihoyo.platform.utilities.ui.ScreenTools.INSTANCE;
        return width2Rect(activity, screenTools.getDp2px(100), screenTools.getDp2px(27), displayOrientation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean xiaomiHasNotchInScreen(@D60.m android.app.Activity activity) throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        int iIntValue;
        if (activity == null) {
            return false;
        }
        try {
            java.lang.Class<?> clsLoadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
            java.lang.Object objInvoke = clsLoadClass.getMethod("getInt", java.lang.String.class, java.lang.Integer.TYPE).invoke(clsLoadClass, "ro.miui.notch", 0);
            kotlin.jvm.internal.K.n(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            iIntValue = ((java.lang.Integer) objInvoke).intValue();
        } catch (java.lang.Exception e) {
            e = e;
            iIntValue = 0;
        }
        try {
            android.util.Log.i("HoYoLink", "xiaomi hasNotchInScreen:" + iIntValue);
        } catch (java.lang.Exception e2) {
            e = e2;
            android.util.Log.e("HoYoLink", "xiaomi hasNotchInScreen Exception：" + e);
            android.util.Log.i("HoYoLink", "is xiaomi ret:" + iIntValue);
            if (iIntValue != 1) {
            }
        }
        android.util.Log.i("HoYoLink", "is xiaomi ret:" + iIntValue);
        return iIntValue != 1;
    }

    @D60.m
    public final android.graphics.Rect xiaomiNotchSize(@D60.l android.app.Activity activity, @D60.l com.mihoyo.platform.utilities.ui.LiuHaiScreenUtils.DisplayOrientation displayOrientation) {
        kotlin.jvm.internal.K.p(activity, "activity");
        kotlin.jvm.internal.K.p(displayOrientation, "displayOritation");
        try {
            int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
            int identifier2 = activity.getResources().getIdentifier("notch_width", "dimen", "android");
            return width2Rect(activity, identifier2 > 0 ? activity.getResources().getDimensionPixelSize(identifier2) : 0, dimensionPixelSize, displayOrientation);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }
}
