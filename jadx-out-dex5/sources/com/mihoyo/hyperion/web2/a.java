package com.mihoyo.hyperion.web2;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public interface a extends com.mihoyo.hyperion.manager.PicUploadCallBack {

    /* renamed from: com.mihoyo.hyperion.web2.a$a, reason: collision with other inner class name */
    public static final class C0098a {
        public static void a(@D60.l com.mihoyo.hyperion.web2.a aVar, @D60.l java.lang.String str, int i) {
            kotlin.jvm.internal.K.p(str, "imageId");
            com.mihoyo.hyperion.manager.PicUploadCallBack.DefaultImpls.imageUploadProgress(aVar, str, i);
        }

        public static /* synthetic */ void b(com.mihoyo.hyperion.web2.a aVar, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, int i, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadDraft");
            }
            aVar.s3(str, str2, str3, str4, str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7);
        }
    }

    void B1(@D60.l com.mihoyo.hyperion.model.bean.lottery.LotteryBean lotteryBean);

    void E1(@D60.l java.lang.String str, @D60.l java.lang.String str2);

    void E2(@D60.m com.mihoyo.hyperion.post.entities.SimpleForumInfo simpleForumInfo, @D60.l java.util.List<com.mihoyo.hyperion.model.bean.TopicBean> list);

    void E3(@D60.l java.lang.String str);

    void J2(@D60.l java.lang.String str, @D60.l java.lang.String str2, int i, int i2, long j);

    void J3(@D60.l java.lang.String str, @D60.l java.lang.String str2);

    void M2(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4);

    void M3(@D60.l com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean gameRoleBean);

    void O1(@D60.l java.lang.String str);

    void Q1(@D60.l java.lang.String str, @D60.l java.lang.String str2);

    void S1(@D60.l java.lang.String str, @D60.l java.lang.String str2, long j);

    void d2(@D60.l com.mihoyo.hyperion.web2.bean.JSParams jSParams);

    void d3(@D60.l java.lang.String str, @D60.l java.lang.String str2);

    void e2(@D60.l java.lang.String str, @D60.l java.lang.String str2);

    void h1(@D60.l java.lang.String str);

    void p0();

    void r1(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7, @D60.l java.lang.String str8, @D60.l java.lang.String str9);

    void r2(@D60.l java.lang.String str);

    void s1(@D60.l java.lang.String str);

    void s3(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.String str7);

    void setMixedCoverImage(@D60.l java.lang.String str);

    void setPlaceholder(@D60.l java.lang.String str);

    void t1(@D60.l kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.editor.post.bean.WebPostEditBean, Ky.N0> function1);

    void w2();
}
