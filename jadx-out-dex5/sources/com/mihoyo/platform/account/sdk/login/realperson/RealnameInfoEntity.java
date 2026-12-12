package com.mihoyo.platform.account.sdk.login.realperson;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class RealnameInfoEntity {

    @com.google.gson.annotations.SerializedName("identity_card")
    @D60.m
    private final java.lang.String identityCard;

    @com.google.gson.annotations.SerializedName("name")
    @D60.m
    private final java.lang.String name;

    @com.google.gson.annotations.SerializedName("realname_modified")
    private final boolean realnameModified;

    @com.google.gson.annotations.SerializedName("realname_status")
    private final int realnameStatus;

    @com.google.gson.annotations.SerializedName("realp_status")
    private final int realpStatus;

    public RealnameInfoEntity(@D60.m java.lang.String str, @D60.m java.lang.String str2, int i, int i2, boolean z) {
        this.identityCard = str;
        this.name = str2;
        this.realnameStatus = i;
        this.realpStatus = i2;
        this.realnameModified = z;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity copy$default(com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity realnameInfoEntity, java.lang.String str, java.lang.String str2, int i, int i2, boolean z, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            str = realnameInfoEntity.identityCard;
        }
        if ((i3 & 2) != 0) {
            str2 = realnameInfoEntity.name;
        }
        java.lang.String str3 = str2;
        if ((i3 & 4) != 0) {
            i = realnameInfoEntity.realnameStatus;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = realnameInfoEntity.realpStatus;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            z = realnameInfoEntity.realnameModified;
        }
        return realnameInfoEntity.copy(str, str3, i4, i5, z);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.identityCard;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.name;
    }

    public final int component3() {
        return this.realnameStatus;
    }

    public final int component4() {
        return this.realpStatus;
    }

    public final boolean component5() {
        return this.realnameModified;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, int i, int i2, boolean z) {
        return new com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity(str, str2, i, i2, z);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity realnameInfoEntity = (com.mihoyo.platform.account.sdk.login.realperson.RealnameInfoEntity) obj;
        return kotlin.jvm.internal.K.g(this.identityCard, realnameInfoEntity.identityCard) && kotlin.jvm.internal.K.g(this.name, realnameInfoEntity.name) && this.realnameStatus == realnameInfoEntity.realnameStatus && this.realpStatus == realnameInfoEntity.realpStatus && this.realnameModified == realnameInfoEntity.realnameModified;
    }

    @D60.m
    public final java.lang.String getIdentityCard() {
        return this.identityCard;
    }

    @D60.m
    public final java.lang.String getName() {
        return this.name;
    }

    public final boolean getRealnameModified() {
        return this.realnameModified;
    }

    public final int getRealnameStatus() {
        return this.realnameStatus;
    }

    public final int getRealpStatus() {
        return this.realpStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        java.lang.String str = this.identityCard;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.name;
        int iHashCode2 = (((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + java.lang.Integer.hashCode(this.realnameStatus)) * 31) + java.lang.Integer.hashCode(this.realpStatus)) * 31;
        boolean z = this.realnameModified;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode2 + i;
    }

    @D60.l
    public java.lang.String toString() {
        return "RealnameInfoEntity(identityCard=" + this.identityCard + ", name=" + this.name + ", realnameStatus=" + this.realnameStatus + ", realpStatus=" + this.realpStatus + ", realnameModified=" + this.realnameModified + ')';
    }
}
