package com.mihoyo.platform.account.sdk.utils;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class DeviceUtils {

    @D60.l
    public static final java.lang.String DEVICE_ID_KEY = "device_id";

    @D60.l
    public static final com.mihoyo.platform.account.sdk.utils.DeviceUtils INSTANCE = new com.mihoyo.platform.account.sdk.utils.DeviceUtils();

    @D60.l
    private static final java.lang.String SP_NAME = "porte_sdk_common";

    private DeviceUtils() {
    }

    private final boolean androidIdCheck(java.lang.String str) {
        return (android.text.TextUtils.isEmpty(str) || kotlin.jvm.internal.K.g("0000000000000000", str)) ? false : true;
    }

    public final void clearSharedPreferences(@D60.l android.content.Context context) {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE.clear(context, SP_NAME);
    }

    @D60.l
    public final java.lang.String getDeviceID(@D60.l android.content.Context context) throws java.io.UnsupportedEncodingException {
        kotlin.jvm.internal.K.p(context, "context");
        com.mihoyo.platform.utilities.PreferenceUtils preferenceUtils = com.mihoyo.platform.utilities.PreferenceUtils.INSTANCE;
        java.lang.String string = preferenceUtils.getString(context, SP_NAME, DEVICE_ID_KEY);
        if (android.text.TextUtils.isEmpty(string)) {
            com.mihoyo.platform.utilities.XDeviceUtils xDeviceUtils = com.mihoyo.platform.utilities.XDeviceUtils.INSTANCE;
            java.lang.String androidID = xDeviceUtils.getAndroidID(context, true);
            if (androidIdCheck(androidID)) {
                string = androidID;
            } else {
                string = xDeviceUtils.getDeviceModel() + xDeviceUtils.getDeviceVersion() + java.lang.System.currentTimeMillis();
            }
            preferenceUtils.saveString(context, SP_NAME, DEVICE_ID_KEY, string);
        }
        if (string == null || string.length() == 0) {
            return "";
        }
        java.lang.String strEncode = java.net.URLEncoder.encode(string, "utf-8");
        kotlin.jvm.internal.K.o(strEncode, "{\n            URLEncoder…roidId,\"utf-8\")\n        }");
        return strEncode;
    }
}
