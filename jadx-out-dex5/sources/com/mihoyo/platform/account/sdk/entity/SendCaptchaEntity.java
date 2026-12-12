package com.mihoyo.platform.account.sdk.entity;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class SendCaptchaEntity {

    @com.google.gson.annotations.SerializedName("action_type")
    @D60.m
    private final java.lang.String actionType;

    @com.google.gson.annotations.SerializedName("countdown")
    private final int count;

    @com.google.gson.annotations.SerializedName("sent_new")
    private final boolean isNew;

    public SendCaptchaEntity(boolean z, int i, @D60.m java.lang.String str) {
        this.isNew = z;
        this.count = i;
        this.actionType = str;
    }

    public static /* synthetic */ com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity copy$default(com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity sendCaptchaEntity, boolean z, int i, java.lang.String str, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            z = sendCaptchaEntity.isNew;
        }
        if ((i2 & 2) != 0) {
            i = sendCaptchaEntity.count;
        }
        if ((i2 & 4) != 0) {
            str = sendCaptchaEntity.actionType;
        }
        return sendCaptchaEntity.copy(z, i, str);
    }

    public final boolean component1() {
        return this.isNew;
    }

    public final int component2() {
        return this.count;
    }

    @D60.m
    public final java.lang.String component3() {
        return this.actionType;
    }

    @D60.l
    public final com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity copy(boolean z, int i, @D60.m java.lang.String str) {
        return new com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity(z, i, str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity)) {
            return false;
        }
        com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity sendCaptchaEntity = (com.mihoyo.platform.account.sdk.entity.SendCaptchaEntity) obj;
        return this.isNew == sendCaptchaEntity.isNew && this.count == sendCaptchaEntity.count && kotlin.jvm.internal.K.g(this.actionType, sendCaptchaEntity.actionType);
    }

    @D60.m
    public final java.lang.String getActionType() {
        return this.actionType;
    }

    public final int getCount() {
        return this.count;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.isNew;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((r0 * 31) + java.lang.Integer.hashCode(this.count)) * 31;
        java.lang.String str = this.actionType;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @D60.l
    public java.lang.String toString() {
        return "SendCaptchaEntity(isNew=" + this.isNew + ", count=" + this.count + ", actionType=" + this.actionType + ')';
    }
}
