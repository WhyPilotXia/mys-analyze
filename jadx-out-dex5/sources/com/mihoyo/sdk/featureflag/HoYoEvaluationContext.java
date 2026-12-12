package com.mihoyo.sdk.featureflag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoEvaluationContext {

    @D60.l
    private final java.lang.String appVersion;

    @D60.l
    private final java.lang.String appVersionCode;

    @D60.l
    private final java.lang.String deviceBrand;

    @D60.l
    private final java.lang.String deviceModel;

    @D60.l
    private final java.lang.String did;

    @D60.l
    private final java.lang.String language;

    /* renamed from: os, reason: collision with root package name */
    @D60.l
    private final java.lang.String f133os;

    @D60.l
    private final java.lang.String osVersion;

    @D60.l
    private final java.lang.String region;

    public HoYoEvaluationContext(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9) {
        kotlin.jvm.internal.K.p(str, "did");
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.sdk.devicefp.SDKConstant.OS);
        kotlin.jvm.internal.K.p(str3, "appVersion");
        kotlin.jvm.internal.K.p(str4, "appVersionCode");
        kotlin.jvm.internal.K.p(str5, "osVersion");
        kotlin.jvm.internal.K.p(str6, "deviceBrand");
        kotlin.jvm.internal.K.p(str7, "deviceModel");
        kotlin.jvm.internal.K.p(str8, "language");
        kotlin.jvm.internal.K.p(str9, "region");
        this.did = str;
        this.f133os = str2;
        this.appVersion = str3;
        this.appVersionCode = str4;
        this.osVersion = str5;
        this.deviceBrand = str6;
        this.deviceModel = str7;
        this.language = str8;
        this.region = str9;
    }

    @D60.l
    public final java.lang.String component1() {
        return this.did;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.f133os;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.appVersion;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.appVersionCode;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.osVersion;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.deviceBrand;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.deviceModel;
    }

    @D60.l
    public final java.lang.String component8() {
        return this.language;
    }

    @D60.l
    public final java.lang.String component9() {
        return this.region;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoEvaluationContext copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9) {
        kotlin.jvm.internal.K.p(str, "did");
        kotlin.jvm.internal.K.p(str2, com.mihoyo.platform.sdk.devicefp.SDKConstant.OS);
        kotlin.jvm.internal.K.p(str3, "appVersion");
        kotlin.jvm.internal.K.p(str4, "appVersionCode");
        kotlin.jvm.internal.K.p(str5, "osVersion");
        kotlin.jvm.internal.K.p(str6, "deviceBrand");
        kotlin.jvm.internal.K.p(str7, "deviceModel");
        kotlin.jvm.internal.K.p(str8, "language");
        kotlin.jvm.internal.K.p(str9, "region");
        return new com.mihoyo.sdk.featureflag.HoYoEvaluationContext(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.HoYoEvaluationContext)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.HoYoEvaluationContext hoYoEvaluationContext = (com.mihoyo.sdk.featureflag.HoYoEvaluationContext) obj;
        return kotlin.jvm.internal.K.g(this.did, hoYoEvaluationContext.did) && kotlin.jvm.internal.K.g(this.f133os, hoYoEvaluationContext.f133os) && kotlin.jvm.internal.K.g(this.appVersion, hoYoEvaluationContext.appVersion) && kotlin.jvm.internal.K.g(this.appVersionCode, hoYoEvaluationContext.appVersionCode) && kotlin.jvm.internal.K.g(this.osVersion, hoYoEvaluationContext.osVersion) && kotlin.jvm.internal.K.g(this.deviceBrand, hoYoEvaluationContext.deviceBrand) && kotlin.jvm.internal.K.g(this.deviceModel, hoYoEvaluationContext.deviceModel) && kotlin.jvm.internal.K.g(this.language, hoYoEvaluationContext.language) && kotlin.jvm.internal.K.g(this.region, hoYoEvaluationContext.region);
    }

    @D60.l
    public final java.lang.String getAppVersion() {
        return this.appVersion;
    }

    @D60.l
    public final java.lang.String getAppVersionCode() {
        return this.appVersionCode;
    }

    @D60.l
    public final java.lang.String getDeviceBrand() {
        return this.deviceBrand;
    }

    @D60.l
    public final java.lang.String getDeviceModel() {
        return this.deviceModel;
    }

    @D60.l
    public final java.lang.String getDid() {
        return this.did;
    }

    @D60.l
    public final java.lang.String getLanguage() {
        return this.language;
    }

    @D60.l
    public final java.lang.String getOs() {
        return this.f133os;
    }

    @D60.l
    public final java.lang.String getOsVersion() {
        return this.osVersion;
    }

    @D60.l
    public final java.lang.String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return (((((((((((((((this.did.hashCode() * 31) + this.f133os.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.appVersionCode.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.deviceBrand.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.language.hashCode()) * 31) + this.region.hashCode();
    }

    @D60.l
    public final java.lang.String resolveBucketKey$hoyo_featureflag_release() {
        return this.did;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @D60.m
    public final java.lang.String resolveField$hoyo_featureflag_release(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "field");
        switch (str.hashCode()) {
            case -1613589672:
                if (str.equals("language")) {
                    return this.language;
                }
                return null;
            case -934795532:
                if (str.equals("region")) {
                    return this.region;
                }
                return null;
            case -901870406:
                if (str.equals("app_version")) {
                    return this.appVersion;
                }
                return null;
            case -601148322:
                if (str.equals("device_brand")) {
                    return this.deviceBrand;
                }
                return null;
            case -591076352:
                if (str.equals("device_model")) {
                    return this.deviceModel;
                }
                return null;
            case 99455:
                if (str.equals("did")) {
                    return this.did;
                }
                return null;
            case 365411922:
                if (str.equals("app_version_code")) {
                    return this.appVersionCode;
                }
                return null;
            case 672836989:
                if (str.equals("os_version")) {
                    return this.osVersion;
                }
                return null;
            default:
                return null;
        }
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoEvaluationContext(did=" + this.did + ", os=" + this.f133os + ", appVersion=" + this.appVersion + ", appVersionCode=" + this.appVersionCode + ", osVersion=" + this.osVersion + ", deviceBrand=" + this.deviceBrand + ", deviceModel=" + this.deviceModel + ", language=" + this.language + ", region=" + this.region + ')';
    }
}
