package com.mihoyo.sdk.thirdpay.bean;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class PayChannelBean {

    @D60.l
    private final Ut.a channel;

    @D60.m
    private final java.lang.String payInitInfo;

    public PayChannelBean(@D60.l Ut.a aVar, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(aVar, "channel");
        this.channel = aVar;
        this.payInitInfo = str;
    }

    public static /* synthetic */ com.mihoyo.sdk.thirdpay.bean.PayChannelBean copy$default(com.mihoyo.sdk.thirdpay.bean.PayChannelBean payChannelBean, Ut.a aVar, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            aVar = payChannelBean.channel;
        }
        if ((i & 2) != 0) {
            str = payChannelBean.payInitInfo;
        }
        return payChannelBean.copy(aVar, str);
    }

    @D60.l
    public final Ut.a component1() {
        return this.channel;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.payInitInfo;
    }

    @D60.l
    public final com.mihoyo.sdk.thirdpay.bean.PayChannelBean copy(@D60.l Ut.a aVar, @D60.m java.lang.String str) {
        kotlin.jvm.internal.K.p(aVar, "channel");
        return new com.mihoyo.sdk.thirdpay.bean.PayChannelBean(aVar, str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.sdk.thirdpay.bean.PayChannelBean)) {
            return false;
        }
        com.mihoyo.sdk.thirdpay.bean.PayChannelBean payChannelBean = (com.mihoyo.sdk.thirdpay.bean.PayChannelBean) obj;
        return this.channel == payChannelBean.channel && kotlin.jvm.internal.K.g(this.payInitInfo, payChannelBean.payInitInfo);
    }

    @D60.l
    public final Ut.a getChannel() {
        return this.channel;
    }

    @D60.m
    public final java.lang.String getPayInitInfo() {
        return this.payInitInfo;
    }

    public int hashCode() {
        int iHashCode = this.channel.hashCode() * 31;
        java.lang.String str = this.payInitInfo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @D60.l
    public java.lang.String toString() {
        return "PayChannelBean(channel=" + this.channel + ", payInitInfo=" + ((java.lang.Object) this.payInitInfo) + ')';
    }
}
