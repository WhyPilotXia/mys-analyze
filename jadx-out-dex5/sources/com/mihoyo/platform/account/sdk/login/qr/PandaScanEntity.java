package com.mihoyo.platform.account.sdk.login.qr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PandaScanEntity {

    @com.google.gson.annotations.SerializedName("passport_qr_url")
    @D60.m
    private final java.lang.String passportQRUrl;

    public PandaScanEntity(@D60.m java.lang.String str) {
        this.passportQRUrl = str;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity copy$default(com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity pandaScanEntity, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = pandaScanEntity.passportQRUrl;
        }
        return pandaScanEntity.copy(str);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.passportQRUrl;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity copy(@D60.m java.lang.String str) {
        return new com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity(str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity) && kotlin.jvm.internal.K.g(this.passportQRUrl, ((com.mihoyo.platform.account.sdk.login.qr.PandaScanEntity) obj).passportQRUrl);
    }

    @D60.m
    public final java.lang.String getPassportQRUrl() {
        return this.passportQRUrl;
    }

    public int hashCode() {
        java.lang.String str = this.passportQRUrl;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "PandaScanEntity(passportQRUrl=" + this.passportQRUrl + ')';
    }
}
