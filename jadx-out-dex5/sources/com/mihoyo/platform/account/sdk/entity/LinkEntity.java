package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LinkEntity {

    @com.google.gson.annotations.SerializedName("nickname")
    @D60.m
    private final java.lang.String nickname;

    @com.google.gson.annotations.SerializedName("thirdparty")
    @D60.m
    private final java.lang.String thirdparty;

    @com.google.gson.annotations.SerializedName("union_id")
    @D60.m
    private final java.lang.String unionId;

    public LinkEntity(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        this.nickname = str;
        this.thirdparty = str2;
        this.unionId = str3;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.LinkEntity copy$default(com.mihoyo.platform.account.sdk.entity.LinkEntity linkEntity, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = linkEntity.nickname;
        }
        if ((i & 2) != 0) {
            str2 = linkEntity.thirdparty;
        }
        if ((i & 4) != 0) {
            str3 = linkEntity.unionId;
        }
        return linkEntity.copy(str, str2, str3);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.nickname;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.thirdparty;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.unionId;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.LinkEntity copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        return new com.mihoyo.platform.account.sdk.entity.LinkEntity(str, str2, str3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.LinkEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.LinkEntity linkEntity = (com.mihoyo.platform.account.sdk.entity.LinkEntity) obj;
        return kotlin.jvm.internal.K.g(this.nickname, linkEntity.nickname) && kotlin.jvm.internal.K.g(this.thirdparty, linkEntity.thirdparty) && kotlin.jvm.internal.K.g(this.unionId, linkEntity.unionId);
    }

    @D60.m
    public final java.lang.String getNickname() {
        return this.nickname;
    }

    @D60.m
    public final java.lang.String getThirdparty() {
        return this.thirdparty;
    }

    @D60.m
    public final java.lang.String getUnionId() {
        return this.unionId;
    }

    public int hashCode() {
        java.lang.String str = this.nickname;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.thirdparty;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.unionId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "LinkEntity(nickname=" + this.nickname + ", thirdparty=" + this.thirdparty + ", unionId=" + this.unionId + ')';
    }
}
