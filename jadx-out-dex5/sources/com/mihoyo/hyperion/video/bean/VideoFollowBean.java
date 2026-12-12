package com.mihoyo.hyperion.video.bean;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nVideoFollowBean.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFollowBean.kt\ncom/mihoyo/hyperion/video/bean/VideoFollowBean\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1#2:24\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class VideoFollowBean {
    public static final int $stable = 8;

    @com.google.gson.annotations.SerializedName("avatar")
    @D60.l
    private final java.lang.String avatarId;

    @com.google.gson.annotations.SerializedName("avatar_url")
    @D60.l
    private final java.lang.String avatarUrl;

    @D60.l
    private final com.mihoyo.hyperion.model.bean.Certification certification;

    @com.google.gson.annotations.SerializedName("followed_cnt")
    private int fansCount;

    @com.google.gson.annotations.SerializedName("is_followed")
    private final boolean isFollowed;

    @com.google.gson.annotations.SerializedName("is_following")
    private boolean isFollowing;

    @D60.l
    private final java.lang.String nickname;

    @D60.l
    private final java.lang.String uid;

    public VideoFollowBean() {
        this(null, null, null, 0, false, false, null, null, 255, null);
    }

    private final java.lang.String component1() {
        return this.avatarId;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.avatarUrl;
    }

    @D60.l
    public final com.mihoyo.hyperion.model.bean.Certification component3() {
        return this.certification;
    }

    public final int component4() {
        return this.fansCount;
    }

    public final boolean component5() {
        return this.isFollowed;
    }

    public final boolean component6() {
        return this.isFollowing;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.nickname;
    }

    @D60.l
    public final java.lang.String component8() {
        return this.uid;
    }

    @D60.l
    public final com.mihoyo.hyperion.video.bean.VideoFollowBean copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.hyperion.model.bean.Certification certification, int i, boolean z, boolean z2, @D60.l java.lang.String str3, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(str, "avatarId");
        kotlin.jvm.internal.K.p(str2, "avatarUrl");
        kotlin.jvm.internal.K.p(certification, "certification");
        kotlin.jvm.internal.K.p(str3, "nickname");
        kotlin.jvm.internal.K.p(str4, "uid");
        return new com.mihoyo.hyperion.video.bean.VideoFollowBean(str, str2, certification, i, z, z2, str3, str4);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.video.bean.VideoFollowBean)) {
            return false;
        }
        com.mihoyo.hyperion.video.bean.VideoFollowBean videoFollowBean = (com.mihoyo.hyperion.video.bean.VideoFollowBean) obj;
        return kotlin.jvm.internal.K.g(this.avatarId, videoFollowBean.avatarId) && kotlin.jvm.internal.K.g(this.avatarUrl, videoFollowBean.avatarUrl) && kotlin.jvm.internal.K.g(this.certification, videoFollowBean.certification) && this.fansCount == videoFollowBean.fansCount && this.isFollowed == videoFollowBean.isFollowed && this.isFollowing == videoFollowBean.isFollowing && kotlin.jvm.internal.K.g(this.nickname, videoFollowBean.nickname) && kotlin.jvm.internal.K.g(this.uid, videoFollowBean.uid);
    }

    @D60.l
    public final java.lang.String getAvatar() {
        java.lang.String str = this.avatarUrl;
        return str.length() == 0 ? this.avatarId : str;
    }

    @D60.l
    public final java.lang.String getAvatarUrl() {
        return this.avatarUrl;
    }

    @D60.l
    public final com.mihoyo.hyperion.model.bean.Certification getCertification() {
        return this.certification;
    }

    public final int getFansCount() {
        return this.fansCount;
    }

    @D60.l
    public final java.lang.String getNickname() {
        return this.nickname;
    }

    @D60.l
    public final java.lang.String getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((((((((((((this.avatarId.hashCode() * 31) + this.avatarUrl.hashCode()) * 31) + this.certification.hashCode()) * 31) + java.lang.Integer.hashCode(this.fansCount)) * 31) + java.lang.Boolean.hashCode(this.isFollowed)) * 31) + java.lang.Boolean.hashCode(this.isFollowing)) * 31) + this.nickname.hashCode()) * 31) + this.uid.hashCode();
    }

    public final boolean isFollowed() {
        return this.isFollowed;
    }

    public final boolean isFollowing() {
        return this.isFollowing;
    }

    public final void setFansCount(int i) {
        this.fansCount = i;
    }

    public final void setFollowing(boolean z) {
        this.isFollowing = z;
    }

    @D60.l
    public java.lang.String toString() {
        return "VideoFollowBean(avatarId=" + this.avatarId + ", avatarUrl=" + this.avatarUrl + ", certification=" + this.certification + ", fansCount=" + this.fansCount + ", isFollowed=" + this.isFollowed + ", isFollowing=" + this.isFollowing + ", nickname=" + this.nickname + ", uid=" + this.uid + ")";
    }

    public VideoFollowBean(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l com.mihoyo.hyperion.model.bean.Certification certification, int i, boolean z, boolean z2, @D60.l java.lang.String str3, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(str, "avatarId");
        kotlin.jvm.internal.K.p(str2, "avatarUrl");
        kotlin.jvm.internal.K.p(certification, "certification");
        kotlin.jvm.internal.K.p(str3, "nickname");
        kotlin.jvm.internal.K.p(str4, "uid");
        this.avatarId = str;
        this.avatarUrl = str2;
        this.certification = certification;
        this.fansCount = i;
        this.isFollowed = z;
        this.isFollowing = z2;
        this.nickname = str3;
        this.uid = str4;
    }

    public /* synthetic */ VideoFollowBean(java.lang.String str, java.lang.String str2, com.mihoyo.hyperion.model.bean.Certification certification, int i, boolean z, boolean z2, java.lang.String str3, java.lang.String str4, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? new com.mihoyo.hyperion.model.bean.Certification((java.lang.String) null, 0, 3, (kotlin.jvm.internal.DefaultConstructorMarker) null) : certification, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? false : z, (i2 & 32) == 0 ? z2 : false, (i2 & 64) != 0 ? "" : str3, (i2 & 128) == 0 ? str4 : "");
    }
}
