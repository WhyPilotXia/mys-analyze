package com.mihoyo.hyperion.web2;

@x0.v(parameters = 0)
@kotlin.jvm.internal.r0({"SMAP\nMihoyoWebViewWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MihoyoWebViewWrapper.kt\ncom/mihoyo/hyperion/web2/MihoyoWebViewWrapper\n+ 2 GsonExtensions.kt\ncom/mihoyo/commlib/net/converter/GsonExtensionsKt\n*L\n1#1,675:1\n64#2:676\n*S KotlinDebug\n*F\n+ 1 MihoyoWebViewWrapper.kt\ncom/mihoyo/hyperion/web2/MihoyoWebViewWrapper\n*L\n437#1:676\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class MihoyoWebViewWrapper extends android.widget.FrameLayout implements yu.f, com.mihoyo.hyperion.web2.a {
    public static final int f = 8;

    @D60.m
    public com.mihoyo.sora.web.core.WebViewContainer a;

    @D60.m
    public android.view.ActionMode b;

    @D60.m
    public zu.b c;

    @D60.m
    public qs.C1473d d;

    @D60.l
    public com.mihoyo.hyperion.editor.post.bean.WebPostEditBean e;

    @x0.v(parameters = 1)
    @androidx.annotation.Keep
    public static final class GameUidCardUserInfo {
        public static final int $stable = 0;

        @com.google.gson.annotations.SerializedName("game_biz")
        @D60.l
        private final java.lang.String game_biz;

        @com.google.gson.annotations.SerializedName("game_name")
        @D60.l
        private final java.lang.String game_name;

        @com.google.gson.annotations.SerializedName("game_uid")
        @D60.l
        private final java.lang.String game_uid;

        @com.google.gson.annotations.SerializedName("level")
        private final int level;

        @com.google.gson.annotations.SerializedName("nickname")
        @D60.l
        private final java.lang.String nickname;

        @com.google.gson.annotations.SerializedName("region_name")
        @D60.l
        private final java.lang.String region_name;

        public GameUidCardUserInfo(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, int i) {
            kotlin.jvm.internal.K.p(str, "game_uid");
            kotlin.jvm.internal.K.p(str2, "game_biz");
            kotlin.jvm.internal.K.p(str3, "game_name");
            kotlin.jvm.internal.K.p(str4, "nickname");
            kotlin.jvm.internal.K.p(str5, "region_name");
            this.game_uid = str;
            this.game_biz = str2;
            this.game_name = str3;
            this.nickname = str4;
            this.region_name = str5;
            this.level = i;
        }

        @D60.l
        public final java.lang.String getGame_biz() {
            return this.game_biz;
        }

        @D60.l
        public final java.lang.String getGame_name() {
            return this.game_name;
        }

        @D60.l
        public final java.lang.String getGame_uid() {
            return this.game_uid;
        }

        public final int getLevel() {
            return this.level;
        }

        @D60.l
        public final java.lang.String getNickname() {
            return this.nickname;
        }

        @D60.l
        public final java.lang.String getRegion_name() {
            return this.region_name;
        }
    }

    public static final class a extends com.google.gson.reflect.TypeToken<com.mihoyo.hyperion.editor.post.bean.WebPostEditBean> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MihoyoWebViewWrapper(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.K.p(context, "context");
        this.e = new com.mihoyo.hyperion.editor.post.bean.WebPostEditBean((java.lang.String) null, (com.mihoyo.hyperion.post.entities.SimpleForumInfo) null, (java.util.ArrayList) null, (com.mihoyo.hyperion.editor.post.bean.Count) null, (com.google.gson.JsonArray) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (com.mihoyo.hyperion.editor.post.bean.Validate) null, 1023, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        D();
        com.mihoyo.sora.web.core.WebViewContainer webViewContainer = this.a;
        if (webViewContainer != null) {
            addView((android.view.View) webViewContainer, -1, -1);
        }
        if (getLayoutParams() == null) {
            setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, -1));
        }
    }

    public static final Ky.N0 E(com.mihoyo.hyperion.web2.MihoyoWebViewWrapper mihoyoWebViewWrapper, com.mihoyo.hyperion.web2.bean.JSParams jSParams, final java.util.Map map) {
        kotlin.jvm.internal.K.p(map, "it");
        As.q.a.o(mihoyoWebViewWrapper, jSParams.getCallback(), new kotlin.jvm.functions.Function1() { // from class: qs.v0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.F(map, (com.mihoyo.hyperion.web2.bean.JsCallbackBean) obj);
            }
        });
        return Ky.N0.a;
    }

    public static final Ky.N0 F(java.util.Map map, com.mihoyo.hyperion.web2.bean.JsCallbackBean jsCallbackBean) {
        kotlin.jvm.internal.K.p(jsCallbackBean, "$this$callbackTo");
        jsCallbackBean.getData().put("users", map);
        return Ky.N0.a;
    }

    public static final void H(final com.mihoyo.hyperion.web2.MihoyoWebViewWrapper mihoyoWebViewWrapper, final kotlin.jvm.functions.Function1 function1) {
        mihoyoWebViewWrapper.evaluateJavascript("javascript:mhyWebBridge(\"getRichText\")", new kotlin.jvm.functions.Function1() { // from class: qs.n0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.I(this.a, function1, (java.lang.String) obj);
            }
        });
    }

    public static final Ky.N0 I(com.mihoyo.hyperion.web2.MihoyoWebViewWrapper mihoyoWebViewWrapper, kotlin.jvm.functions.Function1 function1, java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        if (!JA.P.O3(str) && !kotlin.jvm.internal.K.g(str, "null")) {
            com.mihoyo.hyperion.editor.post.bean.WebPostEditBean webPostEditBean = (com.mihoyo.hyperion.editor.post.bean.WebPostEditBean) Me.e.b().fromJson(str, new com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.a().getType());
            if (webPostEditBean == null) {
                webPostEditBean = new com.mihoyo.hyperion.editor.post.bean.WebPostEditBean((java.lang.String) null, (com.mihoyo.hyperion.post.entities.SimpleForumInfo) null, (java.util.ArrayList) null, (com.mihoyo.hyperion.editor.post.bean.Count) null, (com.google.gson.JsonArray) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, (com.mihoyo.hyperion.editor.post.bean.Validate) null, 1023, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            }
            mihoyoWebViewWrapper.setPostEditData(webPostEditBean);
            function1.invoke(mihoyoWebViewWrapper.getPostEditData());
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 J(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("image_id", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 K(java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("image_id", str);
        jSONObject.put("image_url", str2);
        return Ky.N0.a;
    }

    public static final Ky.N0 N(java.lang.String str, java.lang.String str2, int i, int i2, long j, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("url", str);
        jSONObject.put("id", str2);
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        jSONObject2.put("width", i);
        jSONObject2.put("height", i2);
        jSONObject2.put("file_size", j);
        jSONObject.put("size", jSONObject2);
        return Ky.N0.a;
    }

    public static final Ky.N0 O(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("type", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 P(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("emoticon", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 Q(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("image_id", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 R(java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("link", str);
        jSONObject.put("text", str2);
        return Ky.N0.a;
    }

    public static final Ky.N0 S(com.mihoyo.hyperion.model.bean.lottery.LotteryBean lotteryBean, java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("id", lotteryBean.getId());
        jSONObject.put("toast", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 T(com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean gameRoleBean, com.mihoyo.hyperion.web2.MihoyoWebViewWrapper mihoyoWebViewWrapper, org.json.JSONObject jSONObject) {
        java.lang.String name;
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        com.mihoyo.hyperion.post.uidcard.UidCardUIConfig uidCardUIConfigB = vo.b.a.b(gameRoleBean.getGameBiz());
        com.mihoyo.hyperion.main.entities.MiHoYoGameInfoBean miHoYoGameInfoBeanP = al.e1.a.p(gameRoleBean.getGameBiz());
        if (miHoYoGameInfoBeanP == null || (name = miHoYoGameInfoBeanP.getName()) == null) {
            name = "";
        }
        java.lang.String str = name;
        try {
            Ky.e0.a aVar = Ky.e0.b;
            jSONObject.put("game_card_conf", mihoyoWebViewWrapper.G(new org.json.JSONObject(Me.e.b().toJson(uidCardUIConfigB))));
            Ky.e0.b(jSONObject.put("game_user_info", new org.json.JSONObject(Me.e.b().toJson(new com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.GameUidCardUserInfo(gameRoleBean.getGameUid(), gameRoleBean.getGameBiz(), str, gameRoleBean.getNickname(), gameRoleBean.getRegionName(), gameRoleBean.getLevel())))));
        } catch (java.lang.Throwable th) {
            Ky.e0.a aVar2 = Ky.e0.b;
            Ky.e0.b(Ky.f0.a(th));
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 U(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("avid", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 V(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("villaId", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 W(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, java.lang.String str9, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("forward_id", str);
        jSONObject.put("villa_id", str2);
        jSONObject.put("room_id", str3);
        jSONObject.put("villa_name", str4);
        jSONObject.put("room_name", str5);
        jSONObject.put("villa_avatar_url", str6);
        jSONObject.put("message_snapshot_url", str7);
        jSONObject.put("room_type", str8);
        jSONObject.put("is_available", true);
        try {
            Ky.e0.a aVar = Ky.e0.b;
            org.json.JSONObject jSONObject2 = new org.json.JSONObject(str9);
            jSONObject.put("active_member_num", jSONObject2.opt("active_member_num"));
            Ky.e0.b(jSONObject.put("active_user_avatar", jSONObject2.opt("active_user_avatar")));
        } catch (java.lang.Throwable th) {
            Ky.e0.a aVar2 = Ky.e0.b;
            Ky.e0.b(Ky.f0.a(th));
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 X(java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("villa_id", str);
        jSONObject.put("room_id", str2);
        return Ky.N0.a;
    }

    public static final Ky.N0 Y(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("name", str);
        jSONObject.put("villa_id", str2);
        jSONObject.put("room_type", str3);
        jSONObject.put("room_id", str4);
        return Ky.N0.a;
    }

    public static final Ky.N0 Z(java.lang.String str, java.lang.String str2, long j, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("videoID", str);
        jSONObject.put("coverImageURL", str2);
        jSONObject.put("duration", j);
        return Ky.N0.a;
    }

    public static final Ky.N0 a0(java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("vote_id", str);
        jSONObject.put("user_id", str2);
        return Ky.N0.a;
    }

    public static final Ky.N0 b0(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, com.mihoyo.hyperion.web2.MihoyoWebViewWrapper mihoyoWebViewWrapper, org.json.JSONObject jSONObject) throws org.json.JSONException {
        org.json.JSONObject jSONObjectOptJSONObject;
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        try {
            jSONObject.put("delta", new org.json.JSONArray(str));
        } catch (java.lang.Throwable unused) {
            jSONObject.put("delta", str);
        }
        if (!JA.P.O3(str) && !kotlin.jvm.internal.K.g(str, "null")) {
            jSONObject.put("html", str2);
        }
        if (!JA.P.O3(str3)) {
            jSONObject.put("title", str3);
        }
        if (!JA.P.O3(str4)) {
            jSONObject.put("forumInfo", str4);
        }
        if (!JA.P.O3(str5)) {
            jSONObject.put("topicsInfo", str5);
        }
        if (str6.length() > 0) {
            jSONObject.put("cover", str6);
            jSONObject.put("originalCover", str7);
        }
        java.util.List listA = vo.b.a.a();
        if (!listA.isEmpty()) {
            try {
                java.lang.String json = Me.e.b().toJson(listA);
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("loadDraft uidCardConfig->" + json);
                org.json.JSONArray jSONArray = new org.json.JSONArray(json);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    org.json.JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("game_card_conf")) != null) {
                        mihoyoWebViewWrapper.G(jSONObjectOptJSONObject);
                    }
                }
                jSONObject.put("uidCardConfig", jSONArray);
            } catch (java.lang.Throwable th) {
                com.mihoyo.commlib.utils.LogUtils.INSTANCE.e("loadDraft", "uidCardConfig error: " + th);
            }
        }
        return Ky.N0.a;
    }

    public static final Ky.N0 c0(java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("nickname", str);
        jSONObject.put("uid", str2);
        return Ky.N0.a;
    }

    public static final Ky.N0 d0(java.lang.String str, java.util.List list, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("forumInfo", str);
        jSONObject.put("topicsInfo", Me.e.b().toJson(list));
        return Ky.N0.a;
    }

    public static final Ky.N0 f0(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("color", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 g0(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("cover", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 h0(java.lang.String str, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("placeholder", str);
        return Ky.N0.a;
    }

    public static final Ky.N0 i0(java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.K.p(jSONObject, "$this$callbackJsonTo");
        jSONObject.put("videoID", str);
        jSONObject.put("coverImageURL", str2);
        return Ky.N0.a;
    }

    public static final Ky.N0 k0(java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "it");
        return Ky.N0.a;
    }

    private final void setPostEditData(com.mihoyo.hyperion.editor.post.bean.WebPostEditBean webPostEditBean) {
        this.e = webPostEditBean;
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void B1(@D60.l final com.mihoyo.hyperion.model.bean.lottery.LotteryBean lotteryBean) {
        kotlin.jvm.internal.K.p(lotteryBean, "lottery");
        final java.lang.String str = lotteryBean.getParticipantWay() == com.mihoyo.hyperion.model.bean.lottery.LotteryBean.ParticipantWay.Forward ? "转发抽奖" : "评论抽奖";
        As.q.a.l(this, "insertLottery", new kotlin.jvm.functions.Function1() { // from class: qs.C0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.S(lotteryBean, str, (org.json.JSONObject) obj);
            }
        });
    }

    public final void C() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.a();
        }
    }

    public final void D() {
        android.content.Context context = getContext();
        kotlin.jvm.internal.K.o(context, "getContext(...)");
        com.mihoyo.sora.web.core.WebViewContainer webViewContainer = new com.mihoyo.sora.web.core.WebViewContainer(context, (android.util.AttributeSet) null, 0, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        this.a = webViewContainer;
        Du.d.a.c(webViewContainer);
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void E1(@D60.l final java.lang.String str, @D60.l final java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "videoID");
        kotlin.jvm.internal.K.p(str2, "coverImageURL");
        As.q.a.l(this, "setVodCoverImage", new kotlin.jvm.functions.Function1() { // from class: qs.A0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.i0(str, str2, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void E2(@D60.m com.mihoyo.hyperion.post.entities.SimpleForumInfo simpleForumInfo, @D60.l final java.util.List<com.mihoyo.hyperion.model.bean.TopicBean> list) {
        kotlin.jvm.internal.K.p(list, "topicsInfo");
        final java.lang.String json = (simpleForumInfo == null || JA.P.O3(simpleForumInfo.getName())) ? null : Me.e.b().toJson(simpleForumInfo);
        As.q.a.l(this, "refreshForumAndTopicsView", new kotlin.jvm.functions.Function1() { // from class: qs.q0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.d0(json, list, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void E3(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "hexColor");
        As.q.a.l(this, "setTextColor", new kotlin.jvm.functions.Function1() { // from class: qs.k0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.f0(str, (org.json.JSONObject) obj);
            }
        });
    }

    public final org.json.JSONObject G(org.json.JSONObject jSONObject) {
        if (!Rn.b.a.d()) {
            jSONObject.remove("game_logo_url");
        }
        return jSONObject;
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void J2(@D60.l final java.lang.String str, @D60.l final java.lang.String str2, final int i, final int i2, final long j) {
        kotlin.jvm.internal.K.p(str, "emoticonId");
        kotlin.jvm.internal.K.p(str2, "url");
        As.q.a.l(this, "insertCustomEmoticon", new kotlin.jvm.functions.Function1() { // from class: qs.j0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.N(str2, str, i, i2, j, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void J3(@D60.l final java.lang.String str, @D60.l final java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "nickname");
        kotlin.jvm.internal.K.p(str2, "uid");
        As.q.a.l(this, "insertMention", new kotlin.jvm.functions.Function1() { // from class: qs.l0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.c0(str, str2, (org.json.JSONObject) obj);
            }
        });
    }

    public final void L(@D60.l zu.b.b bVar, @D60.m zu.f fVar) {
        kotlin.jvm.internal.K.p(bVar, "hostProvider");
        M(bVar, fVar);
    }

    public final void M(zu.b.b bVar, zu.f fVar) {
        android.view.View host;
        com.mihoyo.sora.web.core.WebViewContainer webViewContainer = this.a;
        if (webViewContainer == null) {
            return;
        }
        this.c = Du.d.a.a(bVar, webViewContainer, fVar);
        yu.f webViewImpl = webViewContainer.getWebViewImpl();
        if (webViewImpl != null && (host = webViewImpl.getHost()) != null) {
            host.setFocusable(1);
            host.setOverScrollMode(0);
            host.setScrollBarStyle(16777216);
            host.setHorizontalScrollBarEnabled(false);
            host.setVerticalScrollBarEnabled(true);
        }
        this.d = new qs.C1473d(webViewContainer);
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void M2(@D60.l final java.lang.String str, @D60.l final java.lang.String str2, @D60.l final java.lang.String str3, @D60.l final java.lang.String str4) {
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(str2, "villaId");
        kotlin.jvm.internal.K.p(str3, "roomId");
        kotlin.jvm.internal.K.p(str4, "roomTypeKey");
        As.q.a.l(this, "insertVillaRoomLink", new kotlin.jvm.functions.Function1() { // from class: qs.m0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.Y(str, str2, str4, str3, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void M3(@D60.l final com.mihoyo.hyperion.model.bean.game.center.bean.GameRoleBean gameRoleBean) {
        kotlin.jvm.internal.K.p(gameRoleBean, "gameRoleBean");
        As.q.a.l(this, "insertUIDCard", new kotlin.jvm.functions.Function1() { // from class: qs.u0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.T(gameRoleBean, this, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void O1(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "avid");
        As.q.a.l(this, "insertVideo", new kotlin.jvm.functions.Function1() { // from class: qs.p0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.U(str, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void Q1(@D60.l final java.lang.String str, @D60.l final java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "villaId");
        kotlin.jvm.internal.K.p(str2, "roomId");
        As.q.a.l(this, "insertVillaRoomCard", new kotlin.jvm.functions.Function1() { // from class: qs.f0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.X(str, str2, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void S1(@D60.l final java.lang.String str, @D60.l final java.lang.String str2, final long j) {
        kotlin.jvm.internal.K.p(str, "videoID");
        kotlin.jvm.internal.K.p(str2, "coverImageURL");
        As.q.a.l(this, "insertVod", new kotlin.jvm.functions.Function1() { // from class: qs.y0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.Z(str, str2, j, (org.json.JSONObject) obj);
            }
        });
    }

    public void addJavascriptInterface(@D60.l java.lang.Object obj, @D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(obj, "obj");
        kotlin.jvm.internal.K.p(str, "interfaceName");
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.addJavascriptInterface(obj, str);
        }
    }

    public boolean canGoBack() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            return c1473d.canGoBack();
        }
        return false;
    }

    public boolean canGoForward() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            return c1473d.canGoForward();
        }
        return false;
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void d2(@D60.l final com.mihoyo.hyperion.web2.bean.JSParams jSParams) {
        java.util.List listH;
        kotlin.jvm.internal.K.p(jSParams, "webData");
        oh.c cVar = new oh.c();
        com.mihoyo.hyperion.web2.bean.Payload payload = (com.mihoyo.hyperion.web2.bean.Payload) jSParams.getPayload();
        if (payload == null || (listH = payload.getNameList()) == null) {
            listH = Ny.H.H();
        }
        cVar.d(listH, new kotlin.jvm.functions.Function1() { // from class: qs.E0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.E(this.a, jSParams, (java.util.Map) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void d3(@D60.l final java.lang.String str, @D60.l final java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "link");
        kotlin.jvm.internal.K.p(str2, "text");
        As.q.a.l(this, "insertLink", new kotlin.jvm.functions.Function1() { // from class: qs.s0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.R(str, str2, (org.json.JSONObject) obj);
            }
        });
    }

    public void destroy() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.destroy();
        }
    }

    public final void e0() {
        android.view.ActionMode actionMode = this.b;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.b = null;
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void e2(@D60.l final java.lang.String str, @D60.l final java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "voteId");
        kotlin.jvm.internal.K.p(str2, "userId");
        As.q.a.l(this, "insertVote", new kotlin.jvm.functions.Function1() { // from class: qs.o0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.a0(str, str2, (org.json.JSONObject) obj);
            }
        });
    }

    public void evaluateJavascript(@D60.l java.lang.String str, @D60.l kotlin.jvm.functions.Function1<? super java.lang.String, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(str, "js");
        kotlin.jvm.internal.K.p(function1, Mt.a.b);
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.evaluateJavascript(str, function1);
        }
    }

    @D60.m
    public final zu.b getBridgeWrapper() {
        return this.c;
    }

    @D60.l
    public android.view.View getHost() {
        android.view.View host;
        qs.C1473d c1473d = this.d;
        return (c1473d == null || (host = c1473d.getHost()) == null) ? this : host;
    }

    @D60.l
    public final java.lang.String getOriginalUrl() {
        java.lang.String strC;
        qs.C1473d c1473d = this.d;
        return (c1473d == null || (strC = c1473d.c()) == null) ? "" : strC;
    }

    @D60.l
    public final com.mihoyo.hyperion.editor.post.bean.WebPostEditBean getPostEditData() {
        return this.e;
    }

    public boolean getScreenshot(@D60.l yu.i iVar) {
        kotlin.jvm.internal.K.p(iVar, Mt.a.b);
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            return c1473d.getScreenshot(iVar);
        }
        return false;
    }

    @D60.m
    public java.lang.String getUrl() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            return c1473d.getUrl();
        }
        return null;
    }

    @D60.m
    public final android.webkit.WebChromeClient getWebChromeClient() {
        return getWebView().getWebChromeClient();
    }

    @D60.l
    public final android.webkit.WebView getWebView() {
        qs.C1473d c1473d = this.d;
        kotlin.jvm.internal.K.m(c1473d);
        android.webkit.WebView webViewD = c1473d.d();
        kotlin.jvm.internal.K.m(webViewD);
        return webViewD;
    }

    @D60.l
    public final android.webkit.WebViewClient getWebViewClient() {
        android.webkit.WebViewClient webViewClient = getWebView().getWebViewClient();
        kotlin.jvm.internal.K.o(webViewClient, "getWebViewClient(...)");
        return webViewClient;
    }

    public void goBack() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.goBack();
        }
    }

    public void goForward() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.goForward();
        }
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void h1(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "type");
        As.q.a.l(this, "insertDivider", new kotlin.jvm.functions.Function1() { // from class: qs.h0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.O(str, (org.json.JSONObject) obj);
            }
        });
    }

    public void imageUploadFailed(@D60.l java.lang.String str, @D60.l final java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "md5");
        kotlin.jvm.internal.K.p(str2, "id");
        As.q.a.l(this, "imageUploaded", new kotlin.jvm.functions.Function1() { // from class: qs.w0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.J(str2, (org.json.JSONObject) obj);
            }
        });
    }

    public void imageUploadProgress(@D60.l java.lang.String str, int i) {
        com.mihoyo.hyperion.web2.a.C0098a.a(this, str, i);
    }

    public void imageUploaded(@D60.l final java.lang.String str, @D60.l java.lang.String str2, @D60.l final java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, "md5");
        kotlin.jvm.internal.K.p(str3, "id");
        As.q.a.l(this, "imageUploaded", new kotlin.jvm.functions.Function1() { // from class: qs.B0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.K(str3, str, (org.json.JSONObject) obj);
            }
        });
    }

    public void insertImage(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "id");
        As.q.a.l(this, "insertImage", new kotlin.jvm.functions.Function1() { // from class: qs.D0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.Q(str, (org.json.JSONObject) obj);
            }
        });
    }

    public boolean isX5Web() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            return c1473d.isX5Web();
        }
        return false;
    }

    public final void j0() {
        if (com.mihoyo.commlib.utils.SPUtils.INSTANCE.getInstance(com.mihoyo.commlib.utils.SPUtils.a.SP_TABLE_COMMON).getBoolean("is_open_vconsole_key", false)) {
            evaluateJavascript(com.mihoyo.commlib.utils.b.a.h(getContext(), "vconsole_open.js"), new kotlin.jvm.functions.Function1() { // from class: qs.i0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.k0((java.lang.String) obj);
                }
            });
        }
    }

    public void loadUrl(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "url");
        java.util.Map mapI = mf.t.a.i();
        if (mapI != null) {
            com.mihoyo.sora.web.core.WebViewContainer webViewContainer = this.a;
            if (webViewContainer != null) {
                webViewContainer.loadUrl(str, mapI);
                return;
            }
            return;
        }
        com.mihoyo.sora.web.core.WebViewContainer webViewContainer2 = this.a;
        if (webViewContainer2 != null) {
            webViewContainer2.loadUrl(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void p0() {
        As.q.p(As.q.a, this, "deleteBackward", null, 2, null);
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void r1(@D60.l final java.lang.String str, @D60.l final java.lang.String str2, @D60.l final java.lang.String str3, @D60.l final java.lang.String str4, @D60.l final java.lang.String str5, @D60.l final java.lang.String str6, @D60.l final java.lang.String str7, @D60.l final java.lang.String str8, @D60.l final java.lang.String str9) {
        kotlin.jvm.internal.K.p(str, "forwardId");
        kotlin.jvm.internal.K.p(str2, "villaId");
        kotlin.jvm.internal.K.p(str3, "roomId");
        kotlin.jvm.internal.K.p(str4, "villaName");
        kotlin.jvm.internal.K.p(str5, "roomName");
        kotlin.jvm.internal.K.p(str6, "villaAvatarUrl");
        kotlin.jvm.internal.K.p(str7, "messageShotUrl");
        kotlin.jvm.internal.K.p(str8, "roomTypeKey");
        kotlin.jvm.internal.K.p(str9, "forwardRoomActiveInfoJson");
        As.q.a.l(this, "insertVillaForwardCard", new kotlin.jvm.functions.Function1() { // from class: qs.t0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.W(str, str2, str3, str4, str5, str6, str7, str8, str9, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void r2(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "emojy");
        As.q.a.l(this, "insertEmoticon", new kotlin.jvm.functions.Function1() { // from class: qs.g0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.P(str, (org.json.JSONObject) obj);
            }
        });
    }

    public void reload() {
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.reload();
        }
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void s1(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "villaId");
        As.q.a.l(this, "insertVillaCard", new kotlin.jvm.functions.Function1() { // from class: qs.G0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.V(str, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void s3(@D60.l final java.lang.String str, @D60.l final java.lang.String str2, @D60.l final java.lang.String str3, @D60.l final java.lang.String str4, @D60.l final java.lang.String str5, @D60.l final java.lang.String str6, @D60.l final java.lang.String str7) {
        kotlin.jvm.internal.K.p(str, "content");
        kotlin.jvm.internal.K.p(str2, "html");
        kotlin.jvm.internal.K.p(str3, "title");
        kotlin.jvm.internal.K.p(str4, "forumInfo");
        kotlin.jvm.internal.K.p(str5, "topicsInfo");
        kotlin.jvm.internal.K.p(str6, "cover");
        kotlin.jvm.internal.K.p(str7, "originalCover");
        com.mihoyo.commlib.utils.LogUtils.INSTANCE.d("loadDraft delta->" + str);
        As.q.a.l(this, "loadDraft", new kotlin.jvm.functions.Function1() { // from class: qs.F0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.b0(str, str2, str3, str4, str5, str6, str7, this, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void setMixedCoverImage(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "cover");
        As.q.a.l(this, "cropperPostCover", new kotlin.jvm.functions.Function1() { // from class: qs.x0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.g0(str, (org.json.JSONObject) obj);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void setPlaceholder(@D60.l final java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "placeholder");
        As.q.a.l(this, "setPlaceholder", new kotlin.jvm.functions.Function1() { // from class: qs.z0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.h0(str, (org.json.JSONObject) obj);
            }
        });
    }

    public final void setWebChromeClient(@D60.m android.webkit.WebChromeClient webChromeClient) {
        getWebView().setWebChromeClient(webChromeClient);
    }

    public void setWebClientListener(@D60.l yu.e eVar) {
        kotlin.jvm.internal.K.p(eVar, "listener");
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.setWebClientListener(eVar);
        }
    }

    public final void setWebViewClient(@D60.l android.webkit.WebViewClient webViewClient) {
        kotlin.jvm.internal.K.p(webViewClient, "value");
        getWebView().setWebViewClient(webViewClient);
    }

    @Override // android.view.View
    @D60.l
    public android.view.ActionMode startActionMode(@D60.m android.view.ActionMode.Callback callback) {
        android.view.ActionMode actionModeStartActionMode = super.startActionMode(callback);
        this.b = actionModeStartActionMode;
        kotlin.jvm.internal.K.m(actionModeStartActionMode);
        return actionModeStartActionMode;
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void t1(@D60.l final kotlin.jvm.functions.Function1<? super com.mihoyo.hyperion.editor.post.bean.WebPostEditBean, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, Mt.a.b);
        post(new java.lang.Runnable() { // from class: qs.r0
            @Override // java.lang.Runnable
            public final void run() {
                com.mihoyo.hyperion.web2.MihoyoWebViewWrapper.H(this.a, function1);
            }
        });
    }

    @Override // com.mihoyo.hyperion.web2.a
    public void w2() {
        As.q.p(As.q.a, this, "focus", null, 2, null);
    }

    @Override // android.view.View
    @D60.l
    public android.view.ActionMode startActionMode(@D60.m android.view.ActionMode.Callback callback, int i) {
        android.view.ActionMode actionModeStartActionMode = super.startActionMode(callback, i);
        this.b = actionModeStartActionMode;
        kotlin.jvm.internal.K.m(actionModeStartActionMode);
        return actionModeStartActionMode;
    }

    public void loadUrl(@D60.l java.lang.String str, @D60.l java.util.Map<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(map, "headers");
        qs.C1473d c1473d = this.d;
        if (c1473d != null) {
            c1473d.loadUrl(str, map);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MihoyoWebViewWrapper(@D60.l android.content.Context context, @D60.m android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.K.p(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MihoyoWebViewWrapper(@D60.l android.content.Context context) {
        this(context, null);
        kotlin.jvm.internal.K.p(context, "context");
    }
}
