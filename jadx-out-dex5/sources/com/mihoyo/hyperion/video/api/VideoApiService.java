package com.mihoyo.hyperion.video.api;

@androidx.annotation.Keep
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface VideoApiService {

    public static final class a {
        public static /* synthetic */ Wx.B a(com.mihoyo.hyperion.video.api.VideoApiService videoApiService, java.lang.String str, int i, java.lang.String str2, int i2, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isVideoExist");
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return videoApiService.isVideoExist(str, i, str2);
        }
    }

    @a70.k({"urlname:API_BBS"})
    @D60.l
    @a70.f("/post/api/check/publishVideoPerm")
    Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<com.mihoyo.hyperion.model.bean.vo.PublishVideoPerm>> checkPublishVideoPerm();

    @a70.k({"urlname:API_BBS"})
    @D60.l
    @a70.f("user/api/getUserInfoForFollow")
    Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<com.mihoyo.hyperion.video.bean.VideoFollowBean>> fetchVideoFollowData(@a70.t("uid") @D60.l java.lang.String str);

    @a70.k({"urlname:API_BBS"})
    @D60.l
    @a70.f("/video/api/residualTimes")
    Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<com.mihoyo.hyperion.model.bean.vo.VideoResidualBean>> getVideoUploadCount();

    @a70.k({"urlname:API_BBS"})
    @D60.l
    @a70.f("/video/api/isExist")
    Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean>> isVideoExist(@a70.t("md5") @D60.l java.lang.String str, @a70.t("scene") int i, @a70.t("video_provider") @D60.l java.lang.String str2);

    @a70.k({"urlname:API_BBS"})
    @a70.o("/video/api/view")
    @D60.l
    Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<java.lang.Object>> reportVideoWatch(@D60.l @a70.a com.mihoyo.hyperion.model.bean.vo.ReportViewBody reportViewBody);

    @a70.k({"urlname:API_BBS"})
    @D60.l
    @a70.f("/video/api/getToken")
    Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean>> requestUploadToken(@a70.t("size") long j, @a70.t("duration") long j2, @a70.t("name") @D60.l java.lang.String str, @a70.t("md5") @D60.l java.lang.String str2, @a70.t("video_provider") @D60.l java.lang.String str3);

    @a70.k({"urlname:API_BBS"})
    @D60.l
    @a70.f("/video/api/getVideoID")
    Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<com.mihoyo.hyperion.model.bean.vo.VideoPreUploadBean>> requestVideoId(@a70.t("file_id") @D60.l java.lang.String str, @a70.t("md5") @D60.l java.lang.String str2, @a70.t("video_provider") @D60.l java.lang.String str3);

    @a70.k({"urlname:API_BBS"})
    @a70.o("/video/api/updateCover")
    @D60.l
    Wx.B<com.mihoyo.hyperion.net.model.bean.CommonResponseInfo<java.lang.Object>> updateVideoCover(@D60.l @a70.a com.mihoyo.hyperion.model.bean.vo.UpdateCoverBody updateCoverBody);
}
