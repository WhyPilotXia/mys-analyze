package com.mihoyo.sdk.featureflag;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoEvaluationDetail {

    @D60.m
    private final java.lang.String abValue;
    private final int bucket;

    @D60.l
    private final java.lang.String bucketKey;

    @D60.m
    private final java.lang.String flagId;

    @D60.m
    private final java.lang.Integer groupIndex;

    @D60.m
    private final java.lang.String groupKey;

    @D60.l
    private final java.lang.String key;

    @D60.l
    private final com.mihoyo.sdk.featureflag.HoYoMatchReason matchReason;
    private final int percentage;

    @D60.m
    private final java.lang.String value;

    public HoYoEvaluationDetail(@D60.l java.lang.String str, @D60.m java.lang.String str2, int i, @D60.l java.lang.String str3, @D60.l com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason, int i2, @D60.m java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.Integer num, @D60.m java.lang.String str6) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str3, "bucketKey");
        kotlin.jvm.internal.K.p(hoYoMatchReason, "matchReason");
        this.key = str;
        this.value = str2;
        this.bucket = i;
        this.bucketKey = str3;
        this.matchReason = hoYoMatchReason;
        this.percentage = i2;
        this.flagId = str4;
        this.groupKey = str5;
        this.groupIndex = num;
        this.abValue = str6;
    }

    @D60.l
    public final java.lang.String component1() {
        return this.key;
    }

    @D60.m
    public final java.lang.String component10() {
        return this.abValue;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.value;
    }

    public final int component3() {
        return this.bucket;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.bucketKey;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoMatchReason component5() {
        return this.matchReason;
    }

    public final int component6() {
        return this.percentage;
    }

    @D60.m
    public final java.lang.String component7() {
        return this.flagId;
    }

    @D60.m
    public final java.lang.String component8() {
        return this.groupKey;
    }

    @D60.m
    public final java.lang.Integer component9() {
        return this.groupIndex;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoEvaluationDetail copy(@D60.l java.lang.String str, @D60.m java.lang.String str2, int i, @D60.l java.lang.String str3, @D60.l com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason, int i2, @D60.m java.lang.String str4, @D60.m java.lang.String str5, @D60.m java.lang.Integer num, @D60.m java.lang.String str6) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(str3, "bucketKey");
        kotlin.jvm.internal.K.p(hoYoMatchReason, "matchReason");
        return new com.mihoyo.sdk.featureflag.HoYoEvaluationDetail(str, str2, i, str3, hoYoMatchReason, i2, str4, str5, num, str6);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.HoYoEvaluationDetail)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.HoYoEvaluationDetail hoYoEvaluationDetail = (com.mihoyo.sdk.featureflag.HoYoEvaluationDetail) obj;
        return kotlin.jvm.internal.K.g(this.key, hoYoEvaluationDetail.key) && kotlin.jvm.internal.K.g(this.value, hoYoEvaluationDetail.value) && this.bucket == hoYoEvaluationDetail.bucket && kotlin.jvm.internal.K.g(this.bucketKey, hoYoEvaluationDetail.bucketKey) && this.matchReason == hoYoEvaluationDetail.matchReason && this.percentage == hoYoEvaluationDetail.percentage && kotlin.jvm.internal.K.g(this.flagId, hoYoEvaluationDetail.flagId) && kotlin.jvm.internal.K.g(this.groupKey, hoYoEvaluationDetail.groupKey) && kotlin.jvm.internal.K.g(this.groupIndex, hoYoEvaluationDetail.groupIndex) && kotlin.jvm.internal.K.g(this.abValue, hoYoEvaluationDetail.abValue);
    }

    @D60.m
    public final java.lang.String getAbValue() {
        return this.abValue;
    }

    public final int getBucket() {
        return this.bucket;
    }

    @D60.l
    public final java.lang.String getBucketKey() {
        return this.bucketKey;
    }

    @D60.m
    public final java.lang.String getFlagId() {
        return this.flagId;
    }

    @D60.m
    public final java.lang.Integer getGroupIndex() {
        return this.groupIndex;
    }

    @D60.m
    public final java.lang.String getGroupKey() {
        return this.groupKey;
    }

    @D60.l
    public final java.lang.String getKey() {
        return this.key;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoMatchReason getMatchReason() {
        return this.matchReason;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    @D60.m
    public final java.lang.String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        java.lang.String str = this.value;
        int iHashCode2 = (((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + java.lang.Integer.hashCode(this.bucket)) * 31) + this.bucketKey.hashCode()) * 31) + this.matchReason.hashCode()) * 31) + java.lang.Integer.hashCode(this.percentage)) * 31;
        java.lang.String str2 = this.flagId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.groupKey;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.Integer num = this.groupIndex;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.String str4 = this.abValue;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoEvaluationDetail(key=" + this.key + ", value=" + this.value + ", bucket=" + this.bucket + ", bucketKey=" + this.bucketKey + ", matchReason=" + this.matchReason + ", percentage=" + this.percentage + ", flagId=" + this.flagId + ", groupKey=" + this.groupKey + ", groupIndex=" + this.groupIndex + ", abValue=" + this.abValue + ')';
    }

    public /* synthetic */ HoYoEvaluationDetail(java.lang.String str, java.lang.String str2, int i, java.lang.String str3, com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason, int i2, java.lang.String str4, java.lang.String str5, java.lang.Integer num, java.lang.String str6, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, str3, hoYoMatchReason, i2, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? null : str5, (i3 & 256) != 0 ? null : num, (i3 & 512) != 0 ? null : str6);
    }
}
