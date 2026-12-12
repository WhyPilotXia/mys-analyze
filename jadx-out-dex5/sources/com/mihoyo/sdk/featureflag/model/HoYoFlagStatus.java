package com.mihoyo.sdk.featureflag.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@s10.C
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFlagStatus {
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
    private static final /* synthetic */ com.mihoyo.sdk.featureflag.model.HoYoFlagStatus[] $VALUES;

    @D60.l
    private static final kotlin.Lazy<s10.j<java.lang.Object>> $cachedSerializer$delegate;

    @D60.l
    public static final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.Companion Companion;

    @s10.B("active")
    public static final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus ACTIVE = new com.mihoyo.sdk.featureflag.model.HoYoFlagStatus("ACTIVE", 0);

    @s10.B("fulllaunch")
    public static final com.mihoyo.sdk.featureflag.model.HoYoFlagStatus FULLLAUNCH = new com.mihoyo.sdk.featureflag.model.HoYoFlagStatus("FULLLAUNCH", 1);

    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ s10.j a() {
            return (s10.j) com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.$cachedSerializer$delegate.getValue();
        }

        @D60.l
        public final s10.j<com.mihoyo.sdk.featureflag.model.HoYoFlagStatus> serializer() {
            return a();
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ com.mihoyo.sdk.featureflag.model.HoYoFlagStatus[] $values() {
        return new com.mihoyo.sdk.featureflag.model.HoYoFlagStatus[]{ACTIVE, FULLLAUNCH};
    }

    static {
        com.mihoyo.sdk.featureflag.model.HoYoFlagStatus[] hoYoFlagStatusArr$values = $values();
        $VALUES = hoYoFlagStatusArr$values;
        $ENTRIES = az.b.c(hoYoFlagStatusArr$values);
        Companion = new com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.Companion(null);
        $cachedSerializer$delegate = Ky.G.a(Ky.I.PUBLICATION, new kotlin.jvm.functions.Function0() { // from class: Ft.a
            public final java.lang.Object invoke() {
                return com.mihoyo.sdk.featureflag.model.HoYoFlagStatus._init_$_anonymous_();
            }
        });
    }

    private HoYoFlagStatus(java.lang.String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ s10.j _init_$_anonymous_() {
        return w10.L.a("com.mihoyo.sdk.featureflag.model.HoYoFlagStatus", values(), new java.lang.String[]{"active", "fulllaunch"}, new java.lang.annotation.Annotation[][]{null, null}, (java.lang.annotation.Annotation[]) null);
    }

    @D60.l
    public static kotlin.enums.EnumEntries<com.mihoyo.sdk.featureflag.model.HoYoFlagStatus> getEntries() {
        return $ENTRIES;
    }

    public static com.mihoyo.sdk.featureflag.model.HoYoFlagStatus valueOf(java.lang.String str) {
        return (com.mihoyo.sdk.featureflag.model.HoYoFlagStatus) java.lang.Enum.valueOf(com.mihoyo.sdk.featureflag.model.HoYoFlagStatus.class, str);
    }

    public static com.mihoyo.sdk.featureflag.model.HoYoFlagStatus[] values() {
        return (com.mihoyo.sdk.featureflag.model.HoYoFlagStatus[]) $VALUES.clone();
    }
}
