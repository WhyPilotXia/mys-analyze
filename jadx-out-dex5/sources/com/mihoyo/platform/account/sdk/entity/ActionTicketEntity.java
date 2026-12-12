package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class ActionTicketEntity {

    @com.google.gson.annotations.SerializedName("action_ticket")
    @D60.m
    private final java.lang.String actionTicket;

    @com.google.gson.annotations.SerializedName("user_info")
    @D60.m
    private final com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity;

    @com.google.gson.annotations.SerializedName("verify_info")
    @D60.m
    private final java.lang.Object verifyInfoEntity;

    public ActionTicketEntity(@D60.m java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m java.lang.Object obj) {
        this.actionTicket = str;
        this.userInfoEntity = userInfoEntity;
        this.verifyInfoEntity = obj;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.ActionTicketEntity copy$default(com.mihoyo.platform.account.sdk.entity.ActionTicketEntity actionTicketEntity, java.lang.String str, com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, java.lang.Object obj, int i, java.lang.Object obj2) {
        if ((i & 1) != 0) {
            str = actionTicketEntity.actionTicket;
        }
        if ((i & 2) != 0) {
            userInfoEntity = actionTicketEntity.userInfoEntity;
        }
        if ((i & 4) != 0) {
            obj = actionTicketEntity.verifyInfoEntity;
        }
        return actionTicketEntity.copy(str, userInfoEntity, obj);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.actionTicket;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.UserInfoEntity component2() {
        return this.userInfoEntity;
    }

    @D60.m
    public final java.lang.Object component3() {
        return this.verifyInfoEntity;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.ActionTicketEntity copy(@D60.m java.lang.String str, @D60.m com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity, @D60.m java.lang.Object obj) {
        return new com.mihoyo.platform.account.sdk.entity.ActionTicketEntity(str, userInfoEntity, obj);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.ActionTicketEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.ActionTicketEntity actionTicketEntity = (com.mihoyo.platform.account.sdk.entity.ActionTicketEntity) obj;
        return kotlin.jvm.internal.K.g(this.actionTicket, actionTicketEntity.actionTicket) && kotlin.jvm.internal.K.g(this.userInfoEntity, actionTicketEntity.userInfoEntity) && kotlin.jvm.internal.K.g(this.verifyInfoEntity, actionTicketEntity.verifyInfoEntity);
    }

    @D60.m
    public final java.lang.String getActionTicket() {
        return this.actionTicket;
    }

    @D60.m
    public final com.mihoyo.platform.account.sdk.entity.UserInfoEntity getUserInfoEntity() {
        return this.userInfoEntity;
    }

    @D60.m
    public final java.lang.Object getVerifyInfoEntity() {
        return this.verifyInfoEntity;
    }

    public int hashCode() {
        java.lang.String str = this.actionTicket;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        com.mihoyo.platform.account.sdk.entity.UserInfoEntity userInfoEntity = this.userInfoEntity;
        int iHashCode2 = (iHashCode + (userInfoEntity == null ? 0 : userInfoEntity.hashCode())) * 31;
        java.lang.Object obj = this.verifyInfoEntity;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    @D60.l
    public java.lang.String toString() {
        return "ActionTicketEntity(actionTicket=" + this.actionTicket + ", userInfoEntity=" + this.userInfoEntity + ", verifyInfoEntity=" + this.verifyInfoEntity + ')';
    }
}
