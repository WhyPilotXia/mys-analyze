package com.mihoyo.hyperion.video.view.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class LocalVideoInfoBean {
    public static final int $stable = 8;

    @D60.l
    private final java.lang.String createdAt;

    @D60.l
    private final java.lang.String gameId;

    @D60.m
    private final com.mihoyo.hyperion.instant.bean.InstantReferInfo instantReferInfo;

    @D60.m
    private com.bytedance.playerkit.player.source.MediaSource mediaSource;

    @D60.m
    private com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean;

    @D60.l
    private final java.lang.String postId;

    @D60.l
    private final java.lang.String postType;

    @D60.l
    private final java.lang.String reviewId;

    @D60.l
    private java.lang.String subject;

    @D60.l
    private com.mihoyo.hyperion.user.entities.CommonUserInfo user;

    @D60.l
    private final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean video;

    public LocalVideoInfoBean() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    @D60.l
    public final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean component1() {
        return this.video;
    }

    @D60.m
    public final com.mihoyo.hyperion.instant.bean.InstantReferInfo component10() {
        return this.instantReferInfo;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.gameId;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.postId;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.reviewId;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.postType;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.subject;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.createdAt;
    }

    @D60.l
    public final com.mihoyo.hyperion.user.entities.CommonUserInfo component8() {
        return this.user;
    }

    @D60.m
    public final com.mihoyo.hyperion.model.bean.common.PostCardBean component9() {
        return this.postCardBean;
    }

    @D60.l
    public final com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean copy(@D60.l com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfo, @D60.m com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean, @D60.m com.mihoyo.hyperion.instant.bean.InstantReferInfo instantReferInfo) {
        kotlin.jvm.internal.K.p(postCardVideoBean, "video");
        kotlin.jvm.internal.K.p(str, "gameId");
        kotlin.jvm.internal.K.p(str2, "postId");
        kotlin.jvm.internal.K.p(str3, "reviewId");
        kotlin.jvm.internal.K.p(str4, "postType");
        kotlin.jvm.internal.K.p(str5, "subject");
        kotlin.jvm.internal.K.p(str6, "createdAt");
        kotlin.jvm.internal.K.p(commonUserInfo, e60.C0802s.g);
        return new com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean(postCardVideoBean, str, str2, str3, str4, str5, str6, commonUserInfo, postCardBean, instantReferInfo);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean)) {
            return false;
        }
        com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean localVideoInfoBean = (com.mihoyo.hyperion.video.view.bean.LocalVideoInfoBean) obj;
        return kotlin.jvm.internal.K.g(this.video, localVideoInfoBean.video) && kotlin.jvm.internal.K.g(this.gameId, localVideoInfoBean.gameId) && kotlin.jvm.internal.K.g(this.postId, localVideoInfoBean.postId) && kotlin.jvm.internal.K.g(this.reviewId, localVideoInfoBean.reviewId) && kotlin.jvm.internal.K.g(this.postType, localVideoInfoBean.postType) && kotlin.jvm.internal.K.g(this.subject, localVideoInfoBean.subject) && kotlin.jvm.internal.K.g(this.createdAt, localVideoInfoBean.createdAt) && kotlin.jvm.internal.K.g(this.user, localVideoInfoBean.user) && kotlin.jvm.internal.K.g(this.postCardBean, localVideoInfoBean.postCardBean) && kotlin.jvm.internal.K.g(this.instantReferInfo, localVideoInfoBean.instantReferInfo);
    }

    @D60.l
    public final java.lang.String getCreatedAt() {
        return this.createdAt;
    }

    @D60.l
    public final java.lang.String getGameId() {
        return this.gameId;
    }

    @D60.m
    public final com.mihoyo.hyperion.instant.bean.InstantReferInfo getInstantReferInfo() {
        return this.instantReferInfo;
    }

    @D60.m
    public final com.bytedance.playerkit.player.source.MediaSource getMediaSource() {
        return this.mediaSource;
    }

    @D60.m
    public final com.mihoyo.hyperion.model.bean.common.PostCardBean getPostCardBean() {
        return this.postCardBean;
    }

    @D60.l
    public final java.lang.String getPostId() {
        return this.postId;
    }

    @D60.l
    public final java.lang.String getPostType() {
        return this.postType;
    }

    @D60.l
    public final java.lang.String getReviewId() {
        return this.reviewId;
    }

    @D60.l
    public final java.lang.String getSubject() {
        return this.subject;
    }

    @D60.l
    public final com.mihoyo.hyperion.user.entities.CommonUserInfo getUser() {
        return this.user;
    }

    @D60.l
    public final com.mihoyo.hyperion.model.bean.common.PostCardVideoBean getVideo() {
        return this.video;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.video.hashCode() * 31) + this.gameId.hashCode()) * 31) + this.postId.hashCode()) * 31) + this.reviewId.hashCode()) * 31) + this.postType.hashCode()) * 31) + this.subject.hashCode()) * 31) + this.createdAt.hashCode()) * 31) + this.user.hashCode()) * 31;
        com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean = this.postCardBean;
        int iHashCode2 = (iHashCode + (postCardBean == null ? 0 : postCardBean.hashCode())) * 31;
        com.mihoyo.hyperion.instant.bean.InstantReferInfo instantReferInfo = this.instantReferInfo;
        return iHashCode2 + (instantReferInfo != null ? instantReferInfo.hashCode() : 0);
    }

    public final boolean isReview() {
        return this.reviewId.length() > 0 && !kotlin.jvm.internal.K.g(this.reviewId, "0");
    }

    public final void setMediaSource(@D60.m com.bytedance.playerkit.player.source.MediaSource mediaSource) {
        this.mediaSource = mediaSource;
    }

    public final void setPostCardBean(@D60.m com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean) {
        this.postCardBean = postCardBean;
    }

    public final void setSubject(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.subject = str;
    }

    public final void setUser(@D60.l com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfo) {
        kotlin.jvm.internal.K.p(commonUserInfo, "<set-?>");
        this.user = commonUserInfo;
    }

    @D60.l
    public java.lang.String toString() {
        return "LocalVideoInfoBean(video=" + this.video + ", gameId=" + this.gameId + ", postId=" + this.postId + ", reviewId=" + this.reviewId + ", postType=" + this.postType + ", subject=" + this.subject + ", createdAt=" + this.createdAt + ", user=" + this.user + ", postCardBean=" + this.postCardBean + ", instantReferInfo=" + this.instantReferInfo + ")";
    }

    public LocalVideoInfoBean(@D60.l com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfo, @D60.m com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean, @D60.m com.mihoyo.hyperion.instant.bean.InstantReferInfo instantReferInfo) {
        kotlin.jvm.internal.K.p(postCardVideoBean, "video");
        kotlin.jvm.internal.K.p(str, "gameId");
        kotlin.jvm.internal.K.p(str2, "postId");
        kotlin.jvm.internal.K.p(str3, "reviewId");
        kotlin.jvm.internal.K.p(str4, "postType");
        kotlin.jvm.internal.K.p(str5, "subject");
        kotlin.jvm.internal.K.p(str6, "createdAt");
        kotlin.jvm.internal.K.p(commonUserInfo, e60.C0802s.g);
        this.video = postCardVideoBean;
        this.gameId = str;
        this.postId = str2;
        this.reviewId = str3;
        this.postType = str4;
        this.subject = str5;
        this.createdAt = str6;
        this.user = commonUserInfo;
        this.postCardBean = postCardBean;
        this.instantReferInfo = instantReferInfo;
    }

    public /* synthetic */ LocalVideoInfoBean(com.mihoyo.hyperion.model.bean.common.PostCardVideoBean postCardVideoBean, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfo, com.mihoyo.hyperion.model.bean.common.PostCardBean postCardBean, com.mihoyo.hyperion.instant.bean.InstantReferInfo instantReferInfo, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new com.mihoyo.hyperion.model.bean.common.PostCardVideoBean((java.lang.String) null, (java.lang.String) null, 0, 0L, 0, (java.util.ArrayList) null, 63, (kotlin.jvm.internal.DefaultConstructorMarker) null) : postCardVideoBean, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) == 0 ? str6 : "", (i & 128) != 0 ? new com.mihoyo.hyperion.user.entities.CommonUserInfo((java.lang.String) null, (java.lang.String) null, (com.mihoyo.hyperion.model.bean.Certification) null, 0, (java.lang.String) null, (com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean) null, (java.util.ArrayList) null, (java.lang.String) null, (java.lang.String) null, (com.mihoyo.hyperion.user.entities.Achieve) null, (com.mihoyo.hyperion.user.entities.CommunityInfo) null, false, false, (com.mihoyo.hyperion.user.entities.FollowRelation) null, false, false, (java.lang.String) null, false, false, (java.lang.String) null, (java.lang.String) null, false, (java.lang.String) null, false, false, (java.util.List) null, (com.mihoyo.hyperion.user.entities.RecommendUserShowText) null, (com.mihoyo.hyperion.user.entities.AvatarExt) null, false, (com.mihoyo.hyperion.user.entities.ReplyBubble) null, Y20.x.e, (kotlin.jvm.internal.DefaultConstructorMarker) null) : commonUserInfo, (i & 256) != 0 ? null : postCardBean, (i & 512) == 0 ? instantReferInfo : null);
    }
}
