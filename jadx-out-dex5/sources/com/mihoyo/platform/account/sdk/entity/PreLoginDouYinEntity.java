package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PreLoginDouYinEntity {

    @D60.m
    private final java.lang.String mobile;

    public PreLoginDouYinEntity(@D60.m java.lang.String str) {
        this.mobile = str;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity copy$default(com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity preLoginDouYinEntity, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = preLoginDouYinEntity.mobile;
        }
        return preLoginDouYinEntity.copy(str);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.mobile;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity copy(@D60.m java.lang.String str) {
        return new com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity(str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity) && kotlin.jvm.internal.K.g(this.mobile, ((com.mihoyo.platform.account.sdk.entity.PreLoginDouYinEntity) obj).mobile);
    }

    @D60.m
    public final java.lang.String getMobile() {
        return this.mobile;
    }

    public int hashCode() {
        java.lang.String str = this.mobile;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "PreLoginDouYinEntity(mobile=" + this.mobile + ')';
    }
}
