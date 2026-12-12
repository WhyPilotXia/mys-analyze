package com.mihoyo.platform.utilities;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LifecycleIdHelper {

    @D60.l
    public static final com.mihoyo.platform.utilities.LifecycleIdHelper INSTANCE = new com.mihoyo.platform.utilities.LifecycleIdHelper();

    @D60.l
    private static java.lang.String loginLifecycleId = "";

    public enum AREA {
        CN,
        OS
    }

    private LifecycleIdHelper() {
    }

    private final java.lang.String generateLifecycleId(com.mihoyo.platform.utilities.LifecycleIdHelper.AREA area, java.lang.String str) {
        java.lang.String str2 = area == com.mihoyo.platform.utilities.LifecycleIdHelper.AREA.CN ? "acn" : "aos";
        java.lang.String string = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.K.o(string, "randomUUID().toString()");
        return str2 + java.lang.System.currentTimeMillis() + trim8$utilities_release(str) + trim8$utilities_release(string);
    }

    @D60.l
    public final java.lang.String getLoginLifecycleId() {
        return loginLifecycleId;
    }

    public final void initLoginLifecycleId(@D60.l com.mihoyo.platform.utilities.LifecycleIdHelper.AREA area, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(area, "area");
        kotlin.jvm.internal.K.p(str, "deviceId");
        loginLifecycleId = generateLifecycleId(area, str);
    }

    public final void reset() {
        loginLifecycleId = "";
    }

    public final void setLoginLifecycleId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "lifecycleId");
        loginLifecycleId = str;
    }

    @D60.l
    public final java.lang.String trim8$utilities_release(@D60.m java.lang.String str) {
        if (str == null) {
            return "00000000";
        }
        int length = str.length();
        if (length == 8) {
            return str;
        }
        if (length > 8) {
            java.lang.String strSubstring = str.substring(0, 8);
            kotlin.jvm.internal.K.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        return str + JA.K.v2("0", 8 - length);
    }
}
