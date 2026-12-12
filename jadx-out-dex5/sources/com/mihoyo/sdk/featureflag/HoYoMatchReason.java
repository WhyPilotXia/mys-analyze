package com.mihoyo.sdk.featureflag;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoMatchReason {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ com.mihoyo.sdk.featureflag.HoYoMatchReason[] $VALUES;
    public static final com.mihoyo.sdk.featureflag.HoYoMatchReason FULLLAUNCH = new com.mihoyo.sdk.featureflag.HoYoMatchReason("FULLLAUNCH", 0);
    public static final com.mihoyo.sdk.featureflag.HoYoMatchReason WHITELIST_HIT = new com.mihoyo.sdk.featureflag.HoYoMatchReason("WHITELIST_HIT", 1);
    public static final com.mihoyo.sdk.featureflag.HoYoMatchReason CONDITION_NOT_MET = new com.mihoyo.sdk.featureflag.HoYoMatchReason("CONDITION_NOT_MET", 2);
    public static final com.mihoyo.sdk.featureflag.HoYoMatchReason PERCENTAGE_HIT = new com.mihoyo.sdk.featureflag.HoYoMatchReason("PERCENTAGE_HIT", 3);
    public static final com.mihoyo.sdk.featureflag.HoYoMatchReason PERCENTAGE_MISS = new com.mihoyo.sdk.featureflag.HoYoMatchReason("PERCENTAGE_MISS", 4);
    public static final com.mihoyo.sdk.featureflag.HoYoMatchReason FLAG_NOT_FOUND = new com.mihoyo.sdk.featureflag.HoYoMatchReason("FLAG_NOT_FOUND", 5);
    public static final com.mihoyo.sdk.featureflag.HoYoMatchReason MANUAL_OVERRIDE = new com.mihoyo.sdk.featureflag.HoYoMatchReason("MANUAL_OVERRIDE", 6);

    private static final /* synthetic */ com.mihoyo.sdk.featureflag.HoYoMatchReason[] $values() {
        return new com.mihoyo.sdk.featureflag.HoYoMatchReason[]{FULLLAUNCH, WHITELIST_HIT, CONDITION_NOT_MET, PERCENTAGE_HIT, PERCENTAGE_MISS, FLAG_NOT_FOUND, MANUAL_OVERRIDE};
    }

    static {
        com.mihoyo.sdk.featureflag.HoYoMatchReason[] hoYoMatchReasonArr$values = $values();
        $VALUES = hoYoMatchReasonArr$values;
        $ENTRIES = az.b.c(hoYoMatchReasonArr$values);
    }

    private HoYoMatchReason(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<com.mihoyo.sdk.featureflag.HoYoMatchReason> getEntries() {
        return $ENTRIES;
    }

    public static com.mihoyo.sdk.featureflag.HoYoMatchReason valueOf(java.lang.String str) {
        return (com.mihoyo.sdk.featureflag.HoYoMatchReason) java.lang.Enum.valueOf(com.mihoyo.sdk.featureflag.HoYoMatchReason.class, str);
    }

    public static com.mihoyo.sdk.featureflag.HoYoMatchReason[] values() {
        return (com.mihoyo.sdk.featureflag.HoYoMatchReason[]) $VALUES.clone();
    }
}
