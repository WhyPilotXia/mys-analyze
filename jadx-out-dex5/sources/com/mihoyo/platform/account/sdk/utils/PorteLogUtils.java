package com.mihoyo.platform.account.sdk.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteLogUtils {
    private static boolean allowD;
    private static boolean allowV;

    @D60.m
    private static java.lang.String tag;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.utils.PorteLogUtils INSTANCE = new com.mihoyo.platform.account.sdk.utils.PorteLogUtils();
    private static boolean allowI = true;
    private static boolean allowW = true;
    private static boolean allowE = true;

    private PorteLogUtils() {
    }

    private final java.lang.String generateTag() {
        try {
            java.lang.StackTraceElement stackTraceElement = java.lang.Thread.currentThread().getStackTrace()[4];
            java.lang.String className = stackTraceElement.getClassName();
            kotlin.jvm.internal.K.o(className, "callerClazzName");
            kotlin.jvm.internal.K.o(className, "callerClazzName");
            java.lang.String strSubstring = className.substring(JA.P.Y3(className, ".", 0, false, 6, (java.lang.Object) null) + 1);
            kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String).substring(startIndex)");
            kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
            java.lang.String str = java.lang.String.format("%s.%s(L:%d)", java.util.Arrays.copyOf(new java.lang.Object[]{strSubstring, stackTraceElement.getMethodName(), java.lang.Integer.valueOf(stackTraceElement.getLineNumber())}, 3));
            kotlin.jvm.internal.K.o(str, "format(format, *args)");
            if (tag == null) {
                return str;
            }
            return tag + ' ' + str;
        } catch (java.lang.Exception e) {
            e.printStackTrace();
            return "PorteLog";
        }
    }

    public final void d(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowD) {
            android.util.Log.d(generateTag(), str);
        }
    }

    public final void e(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowE) {
            android.util.Log.e(generateTag(), str);
        }
    }

    public final boolean getAllowD() {
        return allowD;
    }

    public final boolean getAllowE() {
        return allowE;
    }

    public final boolean getAllowI() {
        return allowI;
    }

    public final boolean getAllowV() {
        return allowV;
    }

    public final boolean getAllowW() {
        return allowW;
    }

    public final void i(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowI) {
            android.util.Log.i(generateTag(), str);
        }
    }

    public final void init(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, e60.C0805v.i);
        tag = str;
    }

    public final void reportError(@D60.m java.lang.String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        java.lang.String strGenerateTag = generateTag();
        if (allowE) {
            android.util.Log.e(strGenerateTag, str);
        }
        kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
        java.lang.String str2 = java.lang.String.format("%s, %s", java.util.Arrays.copyOf(new java.lang.Object[]{strGenerateTag, str}, 2));
        kotlin.jvm.internal.K.o(str2, "format(format, *args)");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("porte", (16 & 2) != 0 ? null : "error", -1, str2, (16 & 16) != 0 ? null : null);
    }

    public final void reportWarning(@D60.m java.lang.String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        java.lang.String strGenerateTag = generateTag();
        if (allowW) {
            android.util.Log.w(strGenerateTag, str);
        }
        kotlin.jvm.internal.t0 t0Var = kotlin.jvm.internal.t0.a;
        java.lang.String str2 = java.lang.String.format("%s, %s", java.util.Arrays.copyOf(new java.lang.Object[]{strGenerateTag, str}, 2));
        kotlin.jvm.internal.K.o(str2, "format(format, *args)");
        com.mihoyo.platform.account.sdk.utils.PorteH5logUtils.INSTANCE.alarm("porte", (16 & 2) != 0 ? null : "warning", -1, str2, (16 & 16) != 0 ? null : null);
    }

    public final void setAllowD(boolean z) {
        allowD = z;
    }

    public final void setAllowE(boolean z) {
        allowE = z;
    }

    public final void setAllowI(boolean z) {
        allowI = z;
    }

    public final void setAllowV(boolean z) {
        allowV = z;
    }

    public final void setAllowW(boolean z) {
        allowW = z;
    }

    public final void v(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowV) {
            android.util.Log.v(generateTag(), str);
        }
    }

    public final void w(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowW) {
            android.util.Log.w(generateTag(), str);
        }
    }

    public final void d(@D60.l java.lang.String str, @D60.m java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowD) {
            android.util.Log.d(generateTag(), str, th);
        }
    }

    public final void e(@D60.l java.lang.String str, @D60.m java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowE) {
            android.util.Log.e(generateTag(), str, th);
        }
    }

    public final void i(@D60.l java.lang.String str, @D60.m java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowI) {
            android.util.Log.i(generateTag(), str, th);
        }
    }

    public final void v(@D60.l java.lang.String str, @D60.m java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowV) {
            android.util.Log.v(generateTag(), str, th);
        }
    }

    public final void w(@D60.l java.lang.String str, @D60.m java.lang.Throwable th) {
        kotlin.jvm.internal.K.p(str, "content");
        if (allowW) {
            android.util.Log.w(generateTag(), str, th);
        }
    }

    public final void w(@D60.m java.lang.Throwable th) {
        if (allowW) {
            android.util.Log.w(generateTag(), th);
        }
    }
}
