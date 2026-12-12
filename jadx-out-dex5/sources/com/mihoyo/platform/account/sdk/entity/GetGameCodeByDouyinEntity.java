package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class GetGameCodeByDouyinEntity {

    @com.google.gson.annotations.SerializedName("douyin_sdk_open_id")
    @D60.m
    private final java.lang.String douyinOpenId;

    @com.google.gson.annotations.SerializedName("game_code")
    @D60.m
    private final java.lang.String gameCode;

    @com.google.gson.annotations.SerializedName("oauth_douyin_open_id")
    @D60.m
    private final java.lang.String mihoyoOpenId;

    public GetGameCodeByDouyinEntity(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        this.gameCode = str;
        this.mihoyoOpenId = str2;
        this.douyinOpenId = str3;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity copy$default(com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity getGameCodeByDouyinEntity, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = getGameCodeByDouyinEntity.gameCode;
        }
        if ((i & 2) != 0) {
            str2 = getGameCodeByDouyinEntity.mihoyoOpenId;
        }
        if ((i & 4) != 0) {
            str3 = getGameCodeByDouyinEntity.douyinOpenId;
        }
        return getGameCodeByDouyinEntity.copy(str, str2, str3);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.gameCode;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.mihoyoOpenId;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.douyinOpenId;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.String str3) {
        return new com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity(str, str2, str3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity getGameCodeByDouyinEntity = (com.mihoyo.platform.account.sdk.entity.GetGameCodeByDouyinEntity) obj;
        return kotlin.jvm.internal.K.g(this.gameCode, getGameCodeByDouyinEntity.gameCode) && kotlin.jvm.internal.K.g(this.mihoyoOpenId, getGameCodeByDouyinEntity.mihoyoOpenId) && kotlin.jvm.internal.K.g(this.douyinOpenId, getGameCodeByDouyinEntity.douyinOpenId);
    }

    @D60.m
    public final java.lang.String getDouyinOpenId() {
        return this.douyinOpenId;
    }

    @D60.m
    public final java.lang.String getGameCode() {
        return this.gameCode;
    }

    @D60.m
    public final java.lang.String getMihoyoOpenId() {
        return this.mihoyoOpenId;
    }

    public int hashCode() {
        java.lang.String str = this.gameCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.mihoyoOpenId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.String str3 = this.douyinOpenId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "GetGameCodeByDouyinEntity(gameCode=" + this.gameCode + ", mihoyoOpenId=" + this.mihoyoOpenId + ", douyinOpenId=" + this.douyinOpenId + ')';
    }
}
