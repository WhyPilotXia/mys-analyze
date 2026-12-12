package com.mihoyo.platform.oaidkit;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class OAIDErrorCode {
    public static final int ERROR_DIRECTLY_CALL = 1008009;
    public static final int ERROR_INIT_CER = 1008004;
    public static final int ERROR_INIT_SDK = 1008006;
    public static final int ERROR_LIMIT = 1008010;
    public static final int ERROR_LOAD_SO = 1008002;
    public static final int ERROR_NOT_SUPPORT = 1008005;
    public static final int ERROR_NO_CLASS_DEF = 1008001;
    public static final int ERROR_OS_VERSION = 1008003;
    public static final int ERROR_TIMEOUT = 1008007;
    public static final int ERROR_UNKNOWN = 1008008;

    @D60.l
    public static final com.mihoyo.platform.oaidkit.OAIDErrorCode INSTANCE = new com.mihoyo.platform.oaidkit.OAIDErrorCode();

    private OAIDErrorCode() {
    }

    public final boolean usable(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "id");
        if (kotlin.jvm.internal.K.g(str, "error_1008010")) {
            return true;
        }
        return str.length() > 0 && !JA.K.J2(str, "error_", false, 2, (java.lang.Object) null);
    }
}
