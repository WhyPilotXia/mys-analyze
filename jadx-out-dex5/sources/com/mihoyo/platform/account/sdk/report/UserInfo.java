package com.mihoyo.platform.account.sdk.report;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class UserInfo {
    private int accountType;
    private int channelId;
    private int userId;

    @D60.l
    private java.lang.String accountId = "";

    @D60.l
    private java.lang.String mid = "";

    @D60.l
    public final java.lang.String getAccountId() {
        return this.accountId;
    }

    public final int getAccountType() {
        return this.accountType;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    @D60.l
    public final java.lang.String getMid() {
        return this.mid;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final void setAccountId(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.accountId = str;
    }

    public final void setAccountType(int i) {
        this.accountType = i;
    }

    public final void setChannelId(int i) {
        this.channelId = i;
    }

    public final void setMid(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.mid = str;
    }

    public final void setUserId(int i) {
        this.userId = i;
    }
}
