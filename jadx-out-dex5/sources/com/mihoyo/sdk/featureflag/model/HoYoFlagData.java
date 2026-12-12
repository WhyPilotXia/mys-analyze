package com.mihoyo.sdk.featureflag.model;

@s10.C
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class HoYoFlagData {

    @D60.l
    private final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> flags;

    @D60.m
    private final java.lang.String updatedAt;

    @D60.l
    public static final com.mihoyo.sdk.featureflag.model.HoYoFlagData.Companion Companion = new com.mihoyo.sdk.featureflag.model.HoYoFlagData.Companion(null);

    @kz.f
    @D60.l
    private static final s10.j<java.lang.Object>[] $childSerializers = {new w10.f<>(com.mihoyo.sdk.featureflag.model.HoYoFlagConfig.a.a), null};

    public static final class Companion {
        public Companion() {
        }

        @D60.l
        public final s10.j<com.mihoyo.sdk.featureflag.model.HoYoFlagData> serializer() {
            return com.mihoyo.sdk.featureflag.model.HoYoFlagData.a.a;
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HoYoFlagData() {
        this((java.util.List) null, (java.lang.String) (0 == true ? 1 : 0), 3, (kotlin.jvm.internal.DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.mihoyo.sdk.featureflag.model.HoYoFlagData copy$default(com.mihoyo.sdk.featureflag.model.HoYoFlagData hoYoFlagData, java.util.List list, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            list = hoYoFlagData.flags;
        }
        if ((i & 2) != 0) {
            str = hoYoFlagData.updatedAt;
        }
        return hoYoFlagData.copy(list, str);
    }

    @s10.B("updated_at")
    public static /* synthetic */ void getUpdatedAt$annotations() {
    }

    @kz.n
    public static final /* synthetic */ void write$Self$hoyo_featureflag_release(com.mihoyo.sdk.featureflag.model.HoYoFlagData hoYoFlagData, v10.e eVar, u10.f fVar) {
        s10.E[] eArr = $childSerializers;
        if (eVar.k(fVar, 0) || !kotlin.jvm.internal.K.g(hoYoFlagData.flags, Ny.H.H())) {
            eVar.w(fVar, 0, eArr[0], hoYoFlagData.flags);
        }
        if (!eVar.k(fVar, 1) && hoYoFlagData.updatedAt == null) {
            return;
        }
        eVar.A(fVar, 1, w10.d1.a, hoYoFlagData.updatedAt);
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> component1() {
        return this.flags;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.updatedAt;
    }

    @D60.l
    public final com.mihoyo.sdk.featureflag.model.HoYoFlagData copy(@D60.l java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> list, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(list, "flags");
        return new com.mihoyo.sdk.featureflag.model.HoYoFlagData(list, str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.featureflag.model.HoYoFlagData)) {
            return false;
        }
        com.mihoyo.sdk.featureflag.model.HoYoFlagData hoYoFlagData = (com.mihoyo.sdk.featureflag.model.HoYoFlagData) obj;
        return kotlin.jvm.internal.K.g(this.flags, hoYoFlagData.flags) && kotlin.jvm.internal.K.g(this.updatedAt, hoYoFlagData.updatedAt);
    }

    @D60.l
    public final java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> getFlags() {
        return this.flags;
    }

    @D60.m
    public final java.lang.String getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        int iHashCode = this.flags.hashCode() * 31;
        java.lang.String str = this.updatedAt;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoFlagData(flags=" + this.flags + ", updatedAt=" + this.updatedAt + ')';
    }

    public /* synthetic */ HoYoFlagData(int i, java.util.List list, java.lang.String str, w10.X0 x0) {
        this.flags = (i & 1) == 0 ? Ny.H.H() : list;
        if ((i & 2) == 0) {
            this.updatedAt = null;
        } else {
            this.updatedAt = str;
        }
    }

    public HoYoFlagData(@D60.l java.util.List<com.mihoyo.sdk.featureflag.model.HoYoFlagConfig> list, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(list, "flags");
        this.flags = list;
        this.updatedAt = str;
    }

    public /* synthetic */ HoYoFlagData(java.util.List list, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Ny.H.H() : list, (i & 2) != 0 ? null : str);
    }
}
