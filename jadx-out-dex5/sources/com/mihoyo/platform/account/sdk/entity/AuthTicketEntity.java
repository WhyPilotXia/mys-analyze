package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class AuthTicketEntity {

    @com.google.gson.annotations.SerializedName("ticket")
    @D60.m
    private final java.lang.String ticket;

    public AuthTicketEntity(@D60.m java.lang.String str) {
        this.ticket = str;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.AuthTicketEntity copy$default(com.mihoyo.platform.account.sdk.entity.AuthTicketEntity authTicketEntity, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = authTicketEntity.ticket;
        }
        return authTicketEntity.copy(str);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.ticket;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.AuthTicketEntity copy(@D60.m java.lang.String str) {
        return new com.mihoyo.platform.account.sdk.entity.AuthTicketEntity(str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.platform.account.sdk.entity.AuthTicketEntity) && kotlin.jvm.internal.K.g(this.ticket, ((com.mihoyo.platform.account.sdk.entity.AuthTicketEntity) obj).ticket);
    }

    @D60.m
    public final java.lang.String getTicket() {
        return this.ticket;
    }

    public int hashCode() {
        java.lang.String str = this.ticket;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "AuthTicketEntity(ticket=" + this.ticket + ')';
    }
}
