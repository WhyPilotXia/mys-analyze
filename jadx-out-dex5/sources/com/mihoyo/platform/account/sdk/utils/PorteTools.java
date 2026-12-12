package com.mihoyo.platform.account.sdk.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PorteTools {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.utils.PorteTools INSTANCE = new com.mihoyo.platform.account.sdk.utils.PorteTools();

    private PorteTools() {
    }

    @D60.m
    public final android.app.Activity findActivity(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        android.app.Activity activityFindActivity = null;
        try {
            if (context instanceof android.app.Activity) {
                activityFindActivity = (android.app.Activity) context;
            } else if (context instanceof android.content.ContextWrapper) {
                android.content.Context baseContext = ((android.content.ContextWrapper) context).getBaseContext();
                kotlin.jvm.internal.K.o(baseContext, "context.baseContext");
                activityFindActivity = findActivity(baseContext);
            }
        } catch (java.lang.Exception e) {
            com.mihoyo.platform.account.sdk.utils.PorteLogUtils.INSTANCE.reportWarning(Ky.q.i(e));
        }
        return activityFindActivity;
    }

    @D60.l
    public final java.lang.String getAsteriskPhone(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "phoneNumber");
        if (!isPhone(str)) {
            return "";
        }
        java.lang.String strSubstring = str.substring(0, 3);
        kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        java.lang.String strSubstring2 = str.substring(7, 11);
        kotlin.jvm.internal.K.o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring + "****" + strSubstring2;
    }

    @D60.l
    public final java.lang.String getOperatorName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "type");
        int iHashCode = str.hashCode();
        if (iHashCode != 2072138) {
            if (iHashCode != 2078865) {
                if (iHashCode == 2079826 && str.equals("CUCC")) {
                    return "中国联通";
                }
            } else if (str.equals("CTCC")) {
                return "中国电信";
            }
        } else if (str.equals("CMCC")) {
            return "中国移动";
        }
        return "";
    }

    public final boolean isPhone(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "phoneNumber");
        if (str.length() == 0) {
            return false;
        }
        return java.util.regex.Pattern.compile("^[0-9]{11}+$", 2).matcher(str).find();
    }
}
