package Kr;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface a {

    /* renamed from: Kr.a$a, reason: collision with other inner class name */
    public static final class C0046a {
        public static /* synthetic */ Wx.B a(Kr.a aVar, java.lang.String str, java.lang.String str2, int i, java.lang.String str3, java.lang.String str4, int i2, int i3, java.lang.String str5, int i4, int i5, int i6, java.lang.Object obj) {
            if (obj == null) {
                return aVar.c(str, str2, (i6 & 4) != 0 ? 0 : i, (i6 & 8) != 0 ? "mp4" : str3, (i6 & 16) != 0 ? "json" : str4, (i6 & 32) != 0 ? 0 : i2, (i6 & 64) != 0 ? 1 : i3, (i6 & 128) != 0 ? "html5" : str5, (i6 & 256) != 0 ? 1 : i4, (i6 & 512) != 0 ? 1 : i5);
            }
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestBiliMp4");
        }

        public static /* synthetic */ Wx.B b(Kr.a aVar, java.lang.String str, java.lang.String str2, int i, java.lang.String str3, java.lang.String str4, int i2, int i3, java.lang.String str5, int i4, int i5, int i6, java.lang.Object obj) {
            if (obj == null) {
                return aVar.a(str, str2, (i6 & 4) != 0 ? 0 : i, (i6 & 8) != 0 ? "mp4" : str3, (i6 & 16) != 0 ? "json" : str4, (i6 & 32) != 0 ? 0 : i2, (i6 & 64) != 0 ? 1 : i3, (i6 & 128) != 0 ? "html5" : str5, (i6 & 256) != 0 ? 1 : i4, (i6 & 512) != 0 ? 1 : i5);
            }
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestBiliMp4Bvid");
        }
    }

    @a70.k({"urlname:API_BILIBILI", "otherUrl:true"})
    @D60.l
    @a70.f(Kr.b.b)
    Wx.B<com.mihoyo.hyperion.model.bean.vo.BilibiliMp4Bean> a(@a70.t("bvid") @D60.l java.lang.String str, @a70.t("cid") @D60.l java.lang.String str2, @a70.t("qn") int i, @a70.t("type") @D60.l java.lang.String str3, @a70.t("otype") @D60.l java.lang.String str4, @a70.t("fnver") int i2, @a70.t("fnval") int i3, @a70.t("platform") @D60.l java.lang.String str5, @a70.t("html5") int i4, @a70.t("high_quality") int i5);

    @a70.k({"urlname:API_BILIBILI", "otherUrl:true"})
    @D60.l
    @a70.f(Kr.b.a)
    Wx.B<com.mihoyo.hyperion.model.bean.BilibiliCidBean> b(@a70.t(com.mihoyo.platform.account.sdk.db.AccountDbEntry.COLUMN_AID) @D60.l java.lang.String str);

    @a70.k({"urlname:API_BILIBILI", "otherUrl:true"})
    @D60.l
    @a70.f(Kr.b.b)
    Wx.B<com.mihoyo.hyperion.model.bean.vo.BilibiliMp4Bean> c(@a70.t("avid") @D60.l java.lang.String str, @a70.t("cid") @D60.l java.lang.String str2, @a70.t("qn") int i, @a70.t("type") @D60.l java.lang.String str3, @a70.t("otype") @D60.l java.lang.String str4, @a70.t("fnver") int i2, @a70.t("fnval") int i3, @a70.t("platform") @D60.l java.lang.String str5, @a70.t("html5") int i4, @a70.t("high_quality") int i5);

    @a70.k({"urlname:API_BILIBILI", "otherUrl:true"})
    @D60.l
    @a70.f(Kr.b.a)
    Wx.B<com.mihoyo.hyperion.model.bean.BilibiliCidBean> d(@a70.t("bvid") @D60.l java.lang.String str);
}
