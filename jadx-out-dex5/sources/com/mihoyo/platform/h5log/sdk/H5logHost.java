package com.mihoyo.platform.h5log.sdk;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class H5logHost {

    @D60.l
    private final java.lang.String H5LOG_CHINA;

    @D60.l
    private final java.lang.String H5LOG_DEV;

    @D60.l
    private final java.lang.String H5LOG_DEV_OS;

    @D60.l
    private final java.lang.String H5LOG_OS;
    private java.lang.String host;
    private java.lang.String topic;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.mihoyo.platform.h5log.sdk.H5LogEnv.values().length];
            try {
                iArr[com.mihoyo.platform.h5log.sdk.H5LogEnv.PRODUCT_CN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.mihoyo.platform.h5log.sdk.H5LogEnv.DEV_CN.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.mihoyo.platform.h5log.sdk.H5LogEnv.PRODUCT_OS.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.mihoyo.platform.h5log.sdk.H5LogEnv.DEV_OS.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public H5logHost() {
        this.H5LOG_CHINA = "https://h5log-api-dualstack.mihoyo.com/";
        this.H5LOG_DEV = "https://testing-h5log-api-dualstack.mihoyo.com/";
        this.H5LOG_OS = "https://minor-api-os.hoyoverse.com/";
        this.H5LOG_DEV_OS = "https://devapi-os-takumi.hoyoverse.com/";
    }

    @D60.l
    public final java.lang.String getUrl() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String str = this.host;
        java.lang.String str2 = null;
        if (str == null) {
            kotlin.jvm.internal.K.S("host");
            str = null;
        }
        sb.append(str);
        sb.append("common/h5log/log/batch?topic=");
        java.lang.String str3 = this.topic;
        if (str3 == null) {
            kotlin.jvm.internal.K.S("topic");
        } else {
            str2 = str3;
        }
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: Ky.J */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public H5logHost(@D60.l com.mihoyo.platform.h5log.sdk.H5LogEnv h5LogEnv, @D60.l com.mihoyo.platform.h5log.sdk.H5LogTopic h5LogTopic) throws Ky.J {
        java.lang.String str;
        this();
        kotlin.jvm.internal.K.p(h5LogEnv, "env");
        kotlin.jvm.internal.K.p(h5LogTopic, "groupTopic");
        int i = com.mihoyo.platform.h5log.sdk.H5logHost.WhenMappings.$EnumSwitchMapping$0[h5LogEnv.ordinal()];
        if (i == 1) {
            str = this.H5LOG_CHINA;
        } else if (i == 2) {
            str = this.H5LOG_DEV;
        } else if (i == 3) {
            str = this.H5LOG_OS;
        } else {
            if (i != 4) {
                throw new Ky.J();
            }
            str = this.H5LOG_DEV_OS;
        }
        this.host = str;
        this.topic = h5LogTopic.getValue();
    }
}
