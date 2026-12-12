package com.mihoyo.platform.account.sdk.network;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CommonResponse<T> {

    @D60.l
    public static final com.mihoyo.platform.account.sdk.network.CommonResponse.Companion Companion = new com.mihoyo.platform.account.sdk.network.CommonResponse.Companion(null);
    public static final int RET_ACCOUNT_LOCK = -4400;
    public static final int RET_AIGIS_FAILED = -3102;
    public static final int RET_BAN = -3201;
    public static final int RET_CHECK_BAN = -3260;
    public static final int RET_LOGIN_FORCE_LIMIT = -3257;
    public static final int RET_LOGIN_LIMIT = -3219;
    public static final int RET_NEED_AIGIS = -3101;
    public static final int RET_NEED_RISK_VERIFY = -3235;
    public static final int RET_PROTECT_BAN = -3254;
    public static final int RET_QR_URL_EXPIRED = -3501;
    public static final int RET_SKIP_BIND_PHONE = -100002;
    public static final int RET_SUCCESS = 0;
    public static final int RET_TOKEN_INVALID = -100;

    @com.google.gson.annotations.SerializedName("data")
    @D60.m
    private final T data;

    @com.google.gson.annotations.SerializedName("message")
    @D60.m
    private final java.lang.String message;

    @com.google.gson.annotations.SerializedName("retcode")
    @D60.m
    private final java.lang.Integer retCode;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int clientNetErrCode(@D60.m java.lang.Throwable th) {
            return th instanceof X60.j ? ((X60.j) th).a() : th instanceof java.net.UnknownHostException ? com.mihoyo.platform.account.sdk.constant.ErrorCode.CLIENT_UNKNOWN_HOST_ERROR : th instanceof java.net.SocketTimeoutException ? com.mihoyo.platform.account.sdk.constant.ErrorCode.CLIENT_TIMEOUT_ERROR : th instanceof java.net.ConnectException ? com.mihoyo.platform.account.sdk.constant.ErrorCode.CLIENT_CONNECT_ERROR : com.mihoyo.platform.account.sdk.constant.ErrorCode.LOGIN_CLIENT_NET_ERROR;
        }

        private Companion() {
        }
    }

    public CommonResponse(@D60.m java.lang.Integer num, @D60.m java.lang.String str, @D60.m T t) {
        this.retCode = num;
        this.message = str;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.platform.account.sdk.network.CommonResponse copy$default(com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse, java.lang.Integer num, java.lang.String str, java.lang.Object obj, int i, java.lang.Object obj2) {
        if ((i & 1) != 0) {
            num = commonResponse.retCode;
        }
        if ((i & 2) != 0) {
            str = commonResponse.message;
        }
        if ((i & 4) != 0) {
            obj = commonResponse.data;
        }
        return commonResponse.copy(num, str, obj);
    }

    @D60.m
    public final java.lang.Integer component1() {
        return this.retCode;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.message;
    }

    @D60.m
    public final T component3() {
        return this.data;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.network.CommonResponse<T> copy(@D60.m java.lang.Integer num, @D60.m java.lang.String str, @D60.m T t) {
        return new com.mihoyo.platform.account.sdk.network.CommonResponse<>(num, str, t);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.network.CommonResponse)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.network.CommonResponse commonResponse = (com.mihoyo.platform.account.sdk.network.CommonResponse) obj;
        return kotlin.jvm.internal.K.g(this.retCode, commonResponse.retCode) && kotlin.jvm.internal.K.g(this.message, commonResponse.message) && kotlin.jvm.internal.K.g(this.data, commonResponse.data);
    }

    @D60.m
    public final T getData() {
        return this.data;
    }

    @D60.m
    public final java.lang.String getMessage() {
        return this.message;
    }

    @D60.m
    public final java.lang.Integer getRetCode() {
        return this.retCode;
    }

    public int hashCode() {
        java.lang.Integer num = this.retCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        java.lang.String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t = this.data;
        return iHashCode2 + (t != null ? t.hashCode() : 0);
    }

    public final boolean isAccountLock$passport_sdk_release() {
        java.lang.Integer num = this.retCode;
        return num != null && num.intValue() == -4400;
    }

    public final boolean isAigisFailed$passport_sdk_release() {
        java.lang.Integer num = this.retCode;
        return num != null && num.intValue() == -3102;
    }

    public final boolean isBan$passport_sdk_release() {
        java.lang.Integer num = this.retCode;
        return num != null && num.intValue() == -3201;
    }

    public final boolean isNeedAigis$passport_sdk_release() {
        java.lang.Integer num = this.retCode;
        return num != null && num.intValue() == -3101;
    }

    public final boolean isNeedRiskVerify$passport_sdk_release() {
        java.lang.Integer num = this.retCode;
        return num != null && num.intValue() == -3235;
    }

    public final boolean isProtectiveBan$passport_sdk_release() {
        java.lang.Integer num = this.retCode;
        return num != null && num.intValue() == -3254;
    }

    public final boolean isQRUrlExpired$passport_sdk_release() {
        java.lang.Integer num = this.retCode;
        return num != null && num.intValue() == -3501;
    }

    public final boolean isSuccess$passport_sdk_release() {
        java.lang.Integer num = this.retCode;
        return num != null && num.intValue() == 0;
    }

    public final boolean isTokenInvalid$passport_sdk_release() {
        java.lang.Integer num;
        java.lang.Integer num2 = this.retCode;
        return (num2 != null && num2.intValue() == -100) || ((num = this.retCode) != null && num.intValue() == -3260);
    }

    @D60.l
    public java.lang.String toString() {
        return "CommonResponse(retCode=" + this.retCode + ", message=" + this.message + ", data=" + this.data + ')';
    }
}
