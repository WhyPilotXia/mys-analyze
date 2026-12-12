package com.mihoyo.sdk.featureflag;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFlagSource {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ com.mihoyo.sdk.featureflag.HoYoFlagSource[] $VALUES;
    public static final com.mihoyo.sdk.featureflag.HoYoFlagSource EVALUATED = new com.mihoyo.sdk.featureflag.HoYoFlagSource("EVALUATED", 0);
    public static final com.mihoyo.sdk.featureflag.HoYoFlagSource CACHED = new com.mihoyo.sdk.featureflag.HoYoFlagSource("CACHED", 1);
    public static final com.mihoyo.sdk.featureflag.HoYoFlagSource DEFAULT = new com.mihoyo.sdk.featureflag.HoYoFlagSource("DEFAULT", 2);
    public static final com.mihoyo.sdk.featureflag.HoYoFlagSource STICKY = new com.mihoyo.sdk.featureflag.HoYoFlagSource("STICKY", 3);

    private static final /* synthetic */ com.mihoyo.sdk.featureflag.HoYoFlagSource[] $values() {
        return new com.mihoyo.sdk.featureflag.HoYoFlagSource[]{EVALUATED, CACHED, DEFAULT, STICKY};
    }

    static {
        com.mihoyo.sdk.featureflag.HoYoFlagSource[] hoYoFlagSourceArr$values = $values();
        $VALUES = hoYoFlagSourceArr$values;
        $ENTRIES = az.b.c(hoYoFlagSourceArr$values);
    }

    private HoYoFlagSource(java.lang.String str, int i) {
    }

    @D60.l
    public static kotlin.enums.EnumEntries<com.mihoyo.sdk.featureflag.HoYoFlagSource> getEntries() {
        return $ENTRIES;
    }

    public static com.mihoyo.sdk.featureflag.HoYoFlagSource valueOf(java.lang.String str) {
        return (com.mihoyo.sdk.featureflag.HoYoFlagSource) java.lang.Enum.valueOf(com.mihoyo.sdk.featureflag.HoYoFlagSource.class, str);
    }

    public static com.mihoyo.sdk.featureflag.HoYoFlagSource[] values() {
        return (com.mihoyo.sdk.featureflag.HoYoFlagSource[]) $VALUES.clone();
    }
}
