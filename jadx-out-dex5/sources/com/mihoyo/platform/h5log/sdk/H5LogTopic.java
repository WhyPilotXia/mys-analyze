package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public enum H5LogTopic {
    H5LOG_SDK("plat_explog_sdk_v2"),
    H5LOG_ACCOUNT_SDK("plat_account_sdk");


    @D60.l
    private final java.lang.String value;

    H5LogTopic(java.lang.String str) {
        this.value = str;
    }

    @D60.l
    public final java.lang.String getValue() {
        return this.value;
    }
}
