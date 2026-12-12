package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class CountBean {
    public static final int $stable = 8;
    private final int allImg;
    private final int divider;
    private int emoticon;
    private final int fold;
    private int img;
    private final int lottery;
    private final int mention;
    private final int receptionCard;
    private int text;
    private final int uidCard;
    private int video;
    private final int villaCard;
    private final int villaForwardCard;
    private final int villaRoomCard;
    private int vod;
    private int vote;

    public CountBean() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, null);
    }

    public final int component1() {
        return this.text;
    }

    public final int component10() {
        return this.lottery;
    }

    public final int component11() {
        return this.fold;
    }

    public final int component12() {
        return this.villaCard;
    }

    public final int component13() {
        return this.villaRoomCard;
    }

    public final int component14() {
        return this.villaForwardCard;
    }

    public final int component15() {
        return this.receptionCard;
    }

    public final int component16() {
        return this.uidCard;
    }

    public final int component2() {
        return this.img;
    }

    public final int component3() {
        return this.vote;
    }

    public final int component4() {
        return this.video;
    }

    public final int component5() {
        return this.allImg;
    }

    public final int component6() {
        return this.emoticon;
    }

    public final int component7() {
        return this.divider;
    }

    public final int component8() {
        return this.vod;
    }

    public final int component9() {
        return this.mention;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.CountBean copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        return new com.mihoyo.hyperion.web2.bean.CountBean(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.CountBean)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.CountBean countBean = (com.mihoyo.hyperion.web2.bean.CountBean) obj;
        return this.text == countBean.text && this.img == countBean.img && this.vote == countBean.vote && this.video == countBean.video && this.allImg == countBean.allImg && this.emoticon == countBean.emoticon && this.divider == countBean.divider && this.vod == countBean.vod && this.mention == countBean.mention && this.lottery == countBean.lottery && this.fold == countBean.fold && this.villaCard == countBean.villaCard && this.villaRoomCard == countBean.villaRoomCard && this.villaForwardCard == countBean.villaForwardCard && this.receptionCard == countBean.receptionCard && this.uidCard == countBean.uidCard;
    }

    public final int getAllImg() {
        return this.allImg;
    }

    public final int getDivider() {
        return this.divider;
    }

    public final int getEmoticon() {
        return this.emoticon;
    }

    public final int getFold() {
        return this.fold;
    }

    public final int getImg() {
        return this.img;
    }

    public final int getLottery() {
        return this.lottery;
    }

    public final int getMention() {
        return this.mention;
    }

    public final int getReceptionCard() {
        return this.receptionCard;
    }

    public final int getText() {
        return this.text;
    }

    public final int getTotalNum() {
        return this.text + this.img + this.emoticon + this.fold + this.villaForwardCard + (this.receptionCard * 6) + this.uidCard;
    }

    public final int getUidCard() {
        return this.uidCard;
    }

    public final int getVideo() {
        return this.video;
    }

    public final int getVillaCard() {
        return this.villaCard;
    }

    public final int getVillaForwardCard() {
        return this.villaForwardCard;
    }

    public final int getVillaRoomCard() {
        return this.villaRoomCard;
    }

    public final int getVod() {
        return this.vod;
    }

    public final int getVote() {
        return this.vote;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((java.lang.Integer.hashCode(this.text) * 31) + java.lang.Integer.hashCode(this.img)) * 31) + java.lang.Integer.hashCode(this.vote)) * 31) + java.lang.Integer.hashCode(this.video)) * 31) + java.lang.Integer.hashCode(this.allImg)) * 31) + java.lang.Integer.hashCode(this.emoticon)) * 31) + java.lang.Integer.hashCode(this.divider)) * 31) + java.lang.Integer.hashCode(this.vod)) * 31) + java.lang.Integer.hashCode(this.mention)) * 31) + java.lang.Integer.hashCode(this.lottery)) * 31) + java.lang.Integer.hashCode(this.fold)) * 31) + java.lang.Integer.hashCode(this.villaCard)) * 31) + java.lang.Integer.hashCode(this.villaRoomCard)) * 31) + java.lang.Integer.hashCode(this.villaForwardCard)) * 31) + java.lang.Integer.hashCode(this.receptionCard)) * 31) + java.lang.Integer.hashCode(this.uidCard);
    }

    public final void setEmoticon(int i) {
        this.emoticon = i;
    }

    public final void setImg(int i) {
        this.img = i;
    }

    public final void setText(int i) {
        this.text = i;
    }

    public final void setVideo(int i) {
        this.video = i;
    }

    public final void setVod(int i) {
        this.vod = i;
    }

    public final void setVote(int i) {
        this.vote = i;
    }

    @D60.l
    public java.lang.String toString() {
        return "CountBean(text=" + this.text + ", img=" + this.img + ", vote=" + this.vote + ", video=" + this.video + ", allImg=" + this.allImg + ", emoticon=" + this.emoticon + ", divider=" + this.divider + ", vod=" + this.vod + ", mention=" + this.mention + ", lottery=" + this.lottery + ", fold=" + this.fold + ", villaCard=" + this.villaCard + ", villaRoomCard=" + this.villaRoomCard + ", villaForwardCard=" + this.villaForwardCard + ", receptionCard=" + this.receptionCard + ", uidCard=" + this.uidCard + ")";
    }

    public CountBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.text = i;
        this.img = i2;
        this.vote = i3;
        this.video = i4;
        this.allImg = i5;
        this.emoticon = i6;
        this.divider = i7;
        this.vod = i8;
        this.mention = i9;
        this.lottery = i10;
        this.fold = i11;
        this.villaCard = i12;
        this.villaRoomCard = i13;
        this.villaForwardCard = i14;
        this.receptionCard = i15;
        this.uidCard = i16;
    }

    public /* synthetic */ CountBean(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i17 & 1) != 0 ? 0 : i, (i17 & 2) != 0 ? 0 : i2, (i17 & 4) != 0 ? 0 : i3, (i17 & 8) != 0 ? 0 : i4, (i17 & 16) != 0 ? 0 : i5, (i17 & 32) != 0 ? 0 : i6, (i17 & 64) != 0 ? 0 : i7, (i17 & 128) != 0 ? 0 : i8, (i17 & 256) != 0 ? 0 : i9, (i17 & 512) != 0 ? 0 : i10, (i17 & 1024) != 0 ? 0 : i11, (i17 & 2048) != 0 ? 0 : i12, (i17 & 4096) != 0 ? 0 : i13, (i17 & 8192) != 0 ? 0 : i14, (i17 & 16384) != 0 ? 0 : i15, (i17 & 32768) != 0 ? 0 : i16);
    }
}
