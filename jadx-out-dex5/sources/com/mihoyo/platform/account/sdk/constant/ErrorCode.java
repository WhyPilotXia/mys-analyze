package com.mihoyo.platform.account.sdk.constant;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ErrorCode {
    public static final int ACCOUNT_UNLOCK_CANCEL = -20082;
    public static final int ACCOUNT_UNLOCK_FINISH = -20083;
    public static final int AUTH_LOGIN_MYS_NOT_SUPPORT = -20071;
    public static final int AUTH_LOGIN_OPEN_MYS_FAILED = -20072;
    public static final int CLIENT_CONNECT_ERROR = -20017;
    public static final int CLIENT_TIMEOUT_ERROR = -20016;
    public static final int CLIENT_UNKNOWN_HOST_ERROR = -20015;
    public static final int GEETEST_FAILED_ERROR = -20052;

    @D60.l
    public static final com.mihoyo.platform.account.sdk.constant.ErrorCode INSTANCE = new com.mihoyo.platform.account.sdk.constant.ErrorCode();
    public static final int LOGIN_CANCEL_ALEADY_LOGGED = -20031;
    public static final int LOGIN_CANCEL_GEE_VERIFY = -20032;
    public static final int LOGIN_CANCEL_QR_CONFIRM = -20035;
    public static final int LOGIN_CANCEL_QR_INVALID = -20036;
    public static final int LOGIN_CANCEL_REACTIVATE = -20033;
    public static final int LOGIN_CANCEL_REALNAME = -20038;
    public static final int LOGIN_CANCEL_REBIND_REALNAME = -20039;
    public static final int LOGIN_CANCEL_RESET_PASSWORD = -20037;
    public static final int LOGIN_CANCEL_RISK_VERIFY = -20034;
    public static final int LOGIN_CLIENT_NET_ERROR = -20018;
    public static final int LOGIN_RESPONSE_RET_ERROR = -20010;
    public static final int MYS_SWITCH_ACCOUNT_ERROR = -20080;
    public static final int NO_ACCOUNT_ERROR = -20002;
    public static final int ONEKEY_LOGIN_GET_PHONE_ERROR = -20063;
    public static final int ONEKEY_LOGIN_GET_TOKEN_ERROR = -20064;
    public static final int ONEKEY_LOGIN_INIT_ERROR = -20062;
    public static final int ONEKEY_LOGIN_LOGGED_ERROR = -20061;
    public static final int ONEKEY_LOGIN_OPERATE_DOWNGRADE = -20065;
    public static final int SDK_NOT_INIT_ERROR = -20001;
    public static final int SDK_PARAM_PARSE_ERROR = -20003;
    public static final int TOKEN_STAT_DISABLE_ERROR = -100;
    public static final int TOKEN_STAT_REALNAME_ERROR = -20023;
    public static final int TOKEN_STAT_REBIND_REALNAME_ERROR = -20024;
    public static final int TOKEN_STAT_RESET_PASSWORD_ERROR = -20022;
    public static final int UKNOWN_ERROR = -20000;
    public static final int USER_CLOSE_WEB_ERROR = -20041;

    private ErrorCode() {
    }

    public final boolean isNetWorkError(int i) {
        if (400 > i || i >= 600) {
            return Ny.z0.u(new java.lang.Integer[]{java.lang.Integer.valueOf(LOGIN_CLIENT_NET_ERROR), java.lang.Integer.valueOf(CLIENT_UNKNOWN_HOST_ERROR), java.lang.Integer.valueOf(CLIENT_TIMEOUT_ERROR), java.lang.Integer.valueOf(CLIENT_CONNECT_ERROR), java.lang.Integer.valueOf(LOGIN_RESPONSE_RET_ERROR)}).contains(java.lang.Integer.valueOf(i));
        }
        return true;
    }

    public final boolean isTokenInvalid(int i) {
        return i == -100 || i == -3260;
    }

    public final boolean needRealName(int i) {
        return i == -20023;
    }

    public final boolean needRebindRealName(int i) {
        return i == -20024;
    }
}
