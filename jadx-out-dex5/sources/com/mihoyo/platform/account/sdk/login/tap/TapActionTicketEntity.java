package com.mihoyo.platform.account.sdk.login.tap;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class TapActionTicketEntity {

    @com.google.gson.annotations.SerializedName("action_ticket")
    @D60.m
    private final java.lang.String actionTicket;

    public TapActionTicketEntity(@D60.m java.lang.String str) {
        this.actionTicket = str;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity copy$default(com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity tapActionTicketEntity, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = tapActionTicketEntity.actionTicket;
        }
        return tapActionTicketEntity.copy(str);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.actionTicket;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity copy(@D60.m java.lang.String str) {
        return new com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity(str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity) && kotlin.jvm.internal.K.g(this.actionTicket, ((com.mihoyo.platform.account.sdk.login.tap.TapActionTicketEntity) obj).actionTicket);
    }

    @D60.m
    public final java.lang.String getActionTicket() {
        return this.actionTicket;
    }

    public int hashCode() {
        java.lang.String str = this.actionTicket;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "TapActionTicketEntity(actionTicket=" + this.actionTicket + ')';
    }
}
