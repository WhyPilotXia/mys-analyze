package com.mihoyo.sdk.featureflag.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@s10.C
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoValueType {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ com.mihoyo.sdk.featureflag.model.HoYoValueType[] $VALUES;

    @D60.l
    private static final kotlin.Lazy<s10.j<java.lang.Object>> $cachedSerializer$delegate;

    @D60.l
    public static final com.mihoyo.sdk.featureflag.model.HoYoValueType.Companion Companion;

    @s10.B("boolean")
    public static final com.mihoyo.sdk.featureflag.model.HoYoValueType BOOLEAN = new com.mihoyo.sdk.featureflag.model.HoYoValueType("BOOLEAN", 0);

    @s10.B("string")
    public static final com.mihoyo.sdk.featureflag.model.HoYoValueType STRING = new com.mihoyo.sdk.featureflag.model.HoYoValueType("STRING", 1);

    @s10.B("number")
    public static final com.mihoyo.sdk.featureflag.model.HoYoValueType NUMBER = new com.mihoyo.sdk.featureflag.model.HoYoValueType("NUMBER", 2);

    @s10.B("json")
    public static final com.mihoyo.sdk.featureflag.model.HoYoValueType JSON = new com.mihoyo.sdk.featureflag.model.HoYoValueType("JSON", 3);

    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ s10.j a() {
            return (s10.j) com.mihoyo.sdk.featureflag.model.HoYoValueType.$cachedSerializer$delegate.getValue();
        }

        @D60.l
        public final s10.j<com.mihoyo.sdk.featureflag.model.HoYoValueType> serializer() {
            return a();
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ com.mihoyo.sdk.featureflag.model.HoYoValueType[] $values() {
        return new com.mihoyo.sdk.featureflag.model.HoYoValueType[]{BOOLEAN, STRING, NUMBER, JSON};
    }

    static {
        com.mihoyo.sdk.featureflag.model.HoYoValueType[] hoYoValueTypeArr$values = $values();
        $VALUES = hoYoValueTypeArr$values;
        $ENTRIES = az.b.c(hoYoValueTypeArr$values);
        Companion = new com.mihoyo.sdk.featureflag.model.HoYoValueType.Companion(null);
        $cachedSerializer$delegate = Ky.G.a(Ky.I.PUBLICATION, new kotlin.jvm.functions.Function0() { // from class: Ft.b
            public final java.lang.Object invoke() {
                return com.mihoyo.sdk.featureflag.model.HoYoValueType._init_$_anonymous_();
            }
        });
    }

    private HoYoValueType(java.lang.String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ s10.j _init_$_anonymous_() {
        return w10.L.a("com.mihoyo.sdk.featureflag.model.HoYoValueType", values(), new java.lang.String[]{"boolean", "string", "number", "json"}, new java.lang.annotation.Annotation[][]{null, null, null, null}, (java.lang.annotation.Annotation[]) null);
    }

    @D60.l
    public static kotlin.enums.EnumEntries<com.mihoyo.sdk.featureflag.model.HoYoValueType> getEntries() {
        return $ENTRIES;
    }

    public static com.mihoyo.sdk.featureflag.model.HoYoValueType valueOf(java.lang.String str) {
        return (com.mihoyo.sdk.featureflag.model.HoYoValueType) java.lang.Enum.valueOf(com.mihoyo.sdk.featureflag.model.HoYoValueType.class, str);
    }

    public static com.mihoyo.sdk.featureflag.model.HoYoValueType[] values() {
        return (com.mihoyo.sdk.featureflag.model.HoYoValueType[]) $VALUES.clone();
    }
}
