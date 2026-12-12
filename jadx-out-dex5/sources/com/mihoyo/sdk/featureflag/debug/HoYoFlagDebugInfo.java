package com.mihoyo.sdk.featureflag.debug;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFlagDebugInfo {

    @D60.m
    private final java.lang.String abValue;
    private final int bucket;

    @D60.l
    private final java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> conditionResults;

    @D60.m
    private final java.lang.String currentValue;

    @D60.m
    private final java.lang.String flagId;

    @D60.m
    private final java.lang.Integer groupIndex;

    @D60.m
    private final java.lang.String groupKey;

    @D60.l
    private final java.util.List<Dt.n> groups;
    private final boolean hasOverride;
    private final boolean isHit;

    @D60.l
    private final java.lang.String key;

    @D60.l
    private final com.mihoyo.sdk.featureflag.HoYoMatchReason matchReason;

    @D60.m
    private final java.lang.String overrideValue;
    private final int percentage;

    @D60.l
    private final java.lang.String serverValue;

    @D60.l
    private final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus status;

    @D60.l
    private final com.mihoyo.sdk.featureflag.model.HoYoValueType type;

    public HoYoFlagDebugInfo(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.l com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType, @D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus, @D60.m java.lang.String str3, boolean z, @D60.l com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason, @D60.l java.lang.String str4, int i, int i2, @D60.m java.lang.String str5, @D60.m java.lang.Integer num, @D60.m java.lang.String str6, @D60.l java.util.List<Dt.n> list, boolean z2, @D60.m java.lang.String str7, @D60.l java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> list2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(hoYoValueType, "type");
        kotlin.jvm.internal.K.p(hoYoFlagStatus, "status");
        kotlin.jvm.internal.K.p(hoYoMatchReason, "matchReason");
        kotlin.jvm.internal.K.p(str4, "serverValue");
        kotlin.jvm.internal.K.p(list, "groups");
        kotlin.jvm.internal.K.p(list2, "conditionResults");
        this.key = str;
        this.flagId = str2;
        this.type = hoYoValueType;
        this.status = hoYoFlagStatus;
        this.currentValue = str3;
        this.isHit = z;
        this.matchReason = hoYoMatchReason;
        this.serverValue = str4;
        this.percentage = i;
        this.bucket = i2;
        this.groupKey = str5;
        this.groupIndex = num;
        this.abValue = str6;
        this.groups = list;
        this.hasOverride = z2;
        this.overrideValue = str7;
        this.conditionResults = list2;
    }

    @D60.l
    public final java.lang.String component1() {
        return this.key;
    }

    public final int component10() {
        return this.bucket;
    }

    @D60.m
    public final java.lang.String component11() {
        return this.groupKey;
    }

    @D60.m
    public final java.lang.Integer component12() {
        return this.groupIndex;
    }

    @D60.m
    public final java.lang.String component13() {
        return this.abValue;
    }

    @D60.l
    public final java.util.List<Dt.n> component14() {
        return this.groups;
    }

    public final boolean component15() {
        return this.hasOverride;
    }

    @D60.m
    public final java.lang.String component16() {
        return this.overrideValue;
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> component17() {
        return this.conditionResults;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.flagId;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoValueType component3() {
        return this.type;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus component4() {
        return this.status;
    }

    @D60.m
    public final java.lang.String component5() {
        return this.currentValue;
    }

    public final boolean component6() {
        return this.isHit;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoMatchReason component7() {
        return this.matchReason;
    }

    @D60.l
    public final java.lang.String component8() {
        return this.serverValue;
    }

    public final int component9() {
        return this.percentage;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo copy(@D60.l java.lang.String str, @D60.m java.lang.String str2, @D60.l com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType, @D60.l com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus, @D60.m java.lang.String str3, boolean z, @D60.l com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason, @D60.l java.lang.String str4, int i, int i2, @D60.m java.lang.String str5, @D60.m java.lang.Integer num, @D60.m java.lang.String str6, @D60.l java.util.List<Dt.n> list, boolean z2, @D60.m java.lang.String str7, @D60.l java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> list2) {
        kotlin.jvm.internal.K.p(str, "key");
        kotlin.jvm.internal.K.p(hoYoValueType, "type");
        kotlin.jvm.internal.K.p(hoYoFlagStatus, "status");
        kotlin.jvm.internal.K.p(hoYoMatchReason, "matchReason");
        kotlin.jvm.internal.K.p(str4, "serverValue");
        kotlin.jvm.internal.K.p(list, "groups");
        kotlin.jvm.internal.K.p(list2, "conditionResults");
        return new com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo(str, str2, hoYoValueType, hoYoFlagStatus, str3, z, hoYoMatchReason, str4, i, i2, str5, num, str6, list, z2, str7, list2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo hoYoFlagDebugInfo = (com.mihoyo.sdk.featureflag.debug.HoYoFlagDebugInfo) obj;
        return kotlin.jvm.internal.K.g(this.key, hoYoFlagDebugInfo.key) && kotlin.jvm.internal.K.g(this.flagId, hoYoFlagDebugInfo.flagId) && this.type == hoYoFlagDebugInfo.type && this.status == hoYoFlagDebugInfo.status && kotlin.jvm.internal.K.g(this.currentValue, hoYoFlagDebugInfo.currentValue) && this.isHit == hoYoFlagDebugInfo.isHit && this.matchReason == hoYoFlagDebugInfo.matchReason && kotlin.jvm.internal.K.g(this.serverValue, hoYoFlagDebugInfo.serverValue) && this.percentage == hoYoFlagDebugInfo.percentage && this.bucket == hoYoFlagDebugInfo.bucket && kotlin.jvm.internal.K.g(this.groupKey, hoYoFlagDebugInfo.groupKey) && kotlin.jvm.internal.K.g(this.groupIndex, hoYoFlagDebugInfo.groupIndex) && kotlin.jvm.internal.K.g(this.abValue, hoYoFlagDebugInfo.abValue) && kotlin.jvm.internal.K.g(this.groups, hoYoFlagDebugInfo.groups) && this.hasOverride == hoYoFlagDebugInfo.hasOverride && kotlin.jvm.internal.K.g(this.overrideValue, hoYoFlagDebugInfo.overrideValue) && kotlin.jvm.internal.K.g(this.conditionResults, hoYoFlagDebugInfo.conditionResults);
    }

    @D60.m
    public final java.lang.String getAbValue() {
        return this.abValue;
    }

    public final int getBucket() {
        return this.bucket;
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.debug.HoYoConditionMatchResult> getConditionResults() {
        return this.conditionResults;
    }

    @D60.m
    public final java.lang.String getCurrentValue() {
        return this.currentValue;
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
    public final java.util.List<Dt.n> getGroups() {
        return this.groups;
    }

    public final boolean getHasOverride() {
        return this.hasOverride;
    }

    @D60.l
    public final java.lang.String getKey() {
        return this.key;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.HoYoMatchReason getMatchReason() {
        return this.matchReason;
    }

    @D60.m
    public final java.lang.String getOverrideValue() {
        return this.overrideValue;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    @D60.l
    public final java.lang.String getServerValue() {
        return this.serverValue;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus getStatus() {
        return this.status;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoValueType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        java.lang.String str = this.flagId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.type.hashCode()) * 31) + this.status.hashCode()) * 31;
        java.lang.String str2 = this.currentValue;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + java.lang.Boolean.hashCode(this.isHit)) * 31) + this.matchReason.hashCode()) * 31) + this.serverValue.hashCode()) * 31) + java.lang.Integer.hashCode(this.percentage)) * 31) + java.lang.Integer.hashCode(this.bucket)) * 31;
        java.lang.String str3 = this.groupKey;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        java.lang.Integer num = this.groupIndex;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.String str4 = this.abValue;
        int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.groups.hashCode()) * 31) + java.lang.Boolean.hashCode(this.hasOverride)) * 31;
        java.lang.String str5 = this.overrideValue;
        return ((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.conditionResults.hashCode();
    }

    public final boolean isHit() {
        return this.isHit;
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoFlagDebugInfo(key=" + this.key + ", flagId=" + this.flagId + ", type=" + this.type + ", status=" + this.status + ", currentValue=" + this.currentValue + ", isHit=" + this.isHit + ", matchReason=" + this.matchReason + ", serverValue=" + this.serverValue + ", percentage=" + this.percentage + ", bucket=" + this.bucket + ", groupKey=" + this.groupKey + ", groupIndex=" + this.groupIndex + ", abValue=" + this.abValue + ", groups=" + this.groups + ", hasOverride=" + this.hasOverride + ", overrideValue=" + this.overrideValue + ", conditionResults=" + this.conditionResults + ')';
    }

    public /* synthetic */ HoYoFlagDebugInfo(java.lang.String str, java.lang.String str2, com.mihoyo.sdk.featureflag.model.HoYoValueType hoYoValueType, com.mihoyo.sdk.featureflag.model.HoYoFlagStatus hoYoFlagStatus, java.lang.String str3, boolean z, com.mihoyo.sdk.featureflag.HoYoMatchReason hoYoMatchReason, java.lang.String str4, int i, int i2, java.lang.String str5, java.lang.Integer num, java.lang.String str6, java.util.List list, boolean z2, java.lang.String str7, java.util.List list2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : str2, hoYoValueType, hoYoFlagStatus, str3, z, hoYoMatchReason, str4, i, i2, (i3 & 1024) != 0 ? null : str5, (i3 & 2048) != 0 ? null : num, (i3 & 4096) != 0 ? null : str6, (i3 & 8192) != 0 ? Ny.H.H() : list, z2, str7, (i3 & 65536) != 0 ? Ny.H.H() : list2);
    }
}
