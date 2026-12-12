package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class Payload {
    public static final int $stable = 8;

    @com.google.gson.annotations.SerializedName("action_id")
    private final int actionId;

    @D60.l
    private final java.lang.String actionTicket;

    @D60.l
    private final java.lang.String actionType;

    @D60.l
    private java.lang.String action_type;

    @D60.l
    private java.lang.String auth_appid;
    private int availableChannels;

    @D60.l
    private final java.lang.String body;

    @D60.l
    private java.util.List<com.mihoyo.hyperion.web2.bean.Buttons> buttons;

    @D60.l
    private final java.lang.String color;

    @D60.l
    private com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo;

    @D60.l
    private com.mihoyo.hyperion.web2.bean.JSShareInfoBean content;

    @D60.l
    private com.mihoyo.hyperion.web2.bean.CountBean count;

    @D60.l
    private java.lang.Object delta;
    private final int direction;
    private boolean enable;

    @D60.l
    private com.mihoyo.hyperion.web2.bean.EventInfo eventInfo;
    private boolean forceRefresh;

    @com.google.gson.annotations.SerializedName("forward_id")
    @D60.l
    private final java.lang.String forwardId;
    private final long gameCenterId;

    @D60.l
    private java.lang.String game_biz;
    private int game_uid;
    private final float height;

    @D60.l
    private java.lang.String html;
    private final int iconType;

    @D60.l
    private java.util.List<com.mihoyo.hyperion.web2.bean.ImageListItemBean> image_list;
    private int index;
    private boolean is_need_take_cookie;

    @D60.l
    private java.lang.String login_ticket;

    @D60.l
    private java.lang.String message;

    @D60.l
    private java.lang.String name;

    @com.google.gson.annotations.SerializedName("nicknames")
    @D60.l
    private final java.util.ArrayList<java.lang.String> nameList;

    @D60.m
    private com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar;

    @D60.l
    private java.lang.String open_url;

    @D60.l
    private java.lang.String page;

    @D60.l
    private com.mihoyo.hyperion.web2.bean.PageInfo pageInfo;

    @com.google.gson.annotations.SerializedName("authorizationTypes")
    @D60.l
    private final java.util.ArrayList<java.lang.String> permissionList;

    @D60.l
    private final java.lang.String plainText;

    @D60.l
    private final java.util.HashMap<java.lang.String, java.lang.String> query;

    @com.google.gson.annotations.SerializedName("redirectURL")
    @D60.l
    private final java.lang.String redirectUrl;

    @D60.l
    private java.lang.String region;

    @com.google.gson.annotations.SerializedName("room_id")
    @D60.l
    private final java.lang.String roomId;

    @D60.l
    private final java.lang.String sceneType;

    @com.google.gson.annotations.SerializedName("showQuestionnaire")
    @D60.m
    private final java.lang.Boolean showQuestionnaire;

    @D60.m
    private final com.mihoyo.hyperion.web2.bean.StatusBar statusBar;

    @D60.l
    private final java.lang.String strength;

    @D60.m
    private java.lang.String style;

    @D60.l
    private java.lang.String title;

    @D60.l
    private java.lang.String toast;

    @D60.l
    private final java.lang.String token;

    @D60.l
    private java.lang.String type;

    @D60.l
    private final java.lang.String url;

    @D60.l
    private com.mihoyo.hyperion.web2.bean.Validate validate;

    @D60.l
    private final java.lang.String value;

    @D60.l
    private java.lang.String videoID;

    @D60.l
    private java.lang.String videoURL;

    @com.google.gson.annotations.SerializedName("villa_id")
    @D60.l
    private final java.lang.String villaId;

    @com.google.gson.annotations.SerializedName("web_js_error_info")
    @D60.m
    private final java.lang.String webJsErrorInfo;

    @com.google.gson.annotations.SerializedName("web_tti_is_success")
    private final boolean webTTIIsSuccess;

    @com.google.gson.annotations.SerializedName("web_tti_timestamp")
    private final long webTTITimestamp;

    @D60.l
    private final java.lang.String widget;
    private final float width;

    public Payload() {
        this(null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, 0, false, null, null, null, 0, null, null, 0, null, null, null, null, null, null, 0, null, 0.0f, 0.0f, null, null, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, 0L, false, null, -1, 536870911, null);
    }

    public static /* synthetic */ com.mihoyo.hyperion.web2.bean.Payload copy$default(com.mihoyo.hyperion.web2.bean.Payload payload, java.lang.String str, java.lang.String str2, boolean z, java.lang.String str3, com.mihoyo.hyperion.web2.bean.JSShareInfoBean jSShareInfoBean, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.Object obj, java.lang.String str7, com.mihoyo.hyperion.web2.bean.CountBean countBean, com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo, java.lang.String str8, boolean z2, java.lang.String str9, java.lang.String str10, java.util.List list, int i, boolean z3, java.lang.String str11, com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar, com.mihoyo.hyperion.web2.bean.StatusBar statusBar, int i2, java.lang.String str12, java.lang.String str13, int i3, java.lang.String str14, java.lang.String str15, java.lang.String str16, java.util.List list2, com.mihoyo.hyperion.web2.bean.Validate validate, java.util.ArrayList arrayList, int i4, java.lang.String str17, float f, float f2, java.lang.String str18, java.util.HashMap map, java.lang.String str19, java.lang.String str20, int i5, int i6, java.util.ArrayList arrayList2, java.lang.String str21, long j, java.lang.Boolean bool, java.lang.String str22, java.lang.String str23, java.lang.String str24, java.lang.String str25, java.lang.String str26, java.lang.String str27, java.lang.String str28, java.lang.String str29, java.lang.String str30, java.lang.String str31, long j2, boolean z4, java.lang.String str32, int i7, int i8, java.lang.Object obj2) {
        java.lang.String str33 = (i7 & 1) != 0 ? payload.title : str;
        java.lang.String str34 = (i7 & 2) != 0 ? payload.page : str2;
        boolean z5 = (i7 & 4) != 0 ? payload.enable : z;
        java.lang.String str35 = (i7 & 8) != 0 ? payload.type : str3;
        com.mihoyo.hyperion.web2.bean.JSShareInfoBean jSShareInfoBean2 = (i7 & 16) != 0 ? payload.content : jSShareInfoBean;
        java.lang.String str36 = (i7 & 32) != 0 ? payload.toast : str4;
        java.lang.String str37 = (i7 & 64) != 0 ? payload.login_ticket : str5;
        java.lang.String str38 = (i7 & 128) != 0 ? payload.action_type : str6;
        java.lang.Object obj3 = (i7 & 256) != 0 ? payload.delta : obj;
        java.lang.String str39 = (i7 & 512) != 0 ? payload.html : str7;
        com.mihoyo.hyperion.web2.bean.CountBean countBean2 = (i7 & 1024) != 0 ? payload.count : countBean;
        com.mihoyo.hyperion.web2.bean.PageInfo pageInfo2 = (i7 & 2048) != 0 ? payload.pageInfo : pageInfo;
        com.mihoyo.hyperion.web2.bean.EventInfo eventInfo2 = (i7 & 4096) != 0 ? payload.eventInfo : eventInfo;
        com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo2 = (i7 & 8192) != 0 ? payload.commonInfo : commonInfo;
        java.lang.String str40 = (i7 & 16384) != 0 ? payload.open_url : str8;
        boolean z6 = (i7 & 32768) != 0 ? payload.is_need_take_cookie : z2;
        java.lang.String str41 = (i7 & 65536) != 0 ? payload.name : str9;
        java.lang.String str42 = (i7 & 131072) != 0 ? payload.message : str10;
        java.util.List list3 = (i7 & x60.c.s) != 0 ? payload.image_list : list;
        int i9 = (i7 & 524288) != 0 ? payload.index : i;
        boolean z7 = (i7 & 1048576) != 0 ? payload.forceRefresh : z3;
        java.lang.String str43 = (i7 & 2097152) != 0 ? payload.style : str11;
        com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar2 = (i7 & x60.c.w) != 0 ? payload.navigationBar : navigationBar;
        com.mihoyo.hyperion.web2.bean.StatusBar statusBar2 = (i7 & 8388608) != 0 ? payload.statusBar : statusBar;
        int i10 = (i7 & 16777216) != 0 ? payload.availableChannels : i2;
        java.lang.String str44 = (i7 & 33554432) != 0 ? payload.game_biz : str12;
        java.lang.String str45 = (i7 & x60.c.A) != 0 ? payload.region : str13;
        int i11 = (i7 & x60.c.B) != 0 ? payload.game_uid : i3;
        java.lang.String str46 = (i7 & x60.c.C) != 0 ? payload.auth_appid : str14;
        java.lang.String str47 = (i7 & 536870912) != 0 ? payload.videoID : str15;
        java.lang.String str48 = (i7 & 1073741824) != 0 ? payload.videoURL : str16;
        return payload.copy(str33, str34, z5, str35, jSShareInfoBean2, str36, str37, str38, obj3, str39, countBean2, pageInfo2, eventInfo2, commonInfo2, str40, z6, str41, str42, list3, i9, z7, str43, navigationBar2, statusBar2, i10, str44, str45, i11, str46, str47, str48, (i7 & Integer.MIN_VALUE) != 0 ? payload.buttons : list2, (i8 & 1) != 0 ? payload.validate : validate, (i8 & 2) != 0 ? payload.permissionList : arrayList, (i8 & 4) != 0 ? payload.iconType : i4, (i8 & 8) != 0 ? payload.url : str17, (i8 & 16) != 0 ? payload.width : f, (i8 & 32) != 0 ? payload.height : f2, (i8 & 64) != 0 ? payload.body : str18, (i8 & 128) != 0 ? payload.query : map, (i8 & 256) != 0 ? payload.redirectUrl : str19, (i8 & 512) != 0 ? payload.color : str20, (i8 & 1024) != 0 ? payload.actionId : i5, (i8 & 2048) != 0 ? payload.direction : i6, (i8 & 4096) != 0 ? payload.nameList : arrayList2, (i8 & 8192) != 0 ? payload.token : str21, (i8 & 16384) != 0 ? payload.gameCenterId : j, (i8 & 32768) != 0 ? payload.showQuestionnaire : bool, (i8 & 65536) != 0 ? payload.value : str22, (i8 & 131072) != 0 ? payload.widget : str23, (i8 & x60.c.s) != 0 ? payload.strength : str24, (i8 & 524288) != 0 ? payload.plainText : str25, (i8 & 1048576) != 0 ? payload.villaId : str26, (i8 & 2097152) != 0 ? payload.roomId : str27, (i8 & x60.c.w) != 0 ? payload.forwardId : str28, (i8 & 8388608) != 0 ? payload.actionType : str29, (i8 & 16777216) != 0 ? payload.sceneType : str30, (i8 & 33554432) != 0 ? payload.actionTicket : str31, (i8 & x60.c.A) != 0 ? payload.webTTITimestamp : j2, (i8 & x60.c.B) != 0 ? payload.webTTIIsSuccess : z4, (i8 & x60.c.C) != 0 ? payload.webJsErrorInfo : str32);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.title;
    }

    @D60.l
    public final java.lang.String component10() {
        return this.html;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.CountBean component11() {
        return this.count;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.PageInfo component12() {
        return this.pageInfo;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.EventInfo component13() {
        return this.eventInfo;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.CommonInfo component14() {
        return this.commonInfo;
    }

    @D60.l
    public final java.lang.String component15() {
        return this.open_url;
    }

    public final boolean component16() {
        return this.is_need_take_cookie;
    }

    @D60.l
    public final java.lang.String component17() {
        return this.name;
    }

    @D60.l
    public final java.lang.String component18() {
        return this.message;
    }

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.web2.bean.ImageListItemBean> component19() {
        return this.image_list;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.page;
    }

    public final int component20() {
        return this.index;
    }

    public final boolean component21() {
        return this.forceRefresh;
    }

    @D60.m
    public final java.lang.String component22() {
        return this.style;
    }

    @D60.m
    public final com.mihoyo.hyperion.web2.bean.NavigationBar component23() {
        return this.navigationBar;
    }

    @D60.m
    public final com.mihoyo.hyperion.web2.bean.StatusBar component24() {
        return this.statusBar;
    }

    public final int component25() {
        return this.availableChannels;
    }

    @D60.l
    public final java.lang.String component26() {
        return this.game_biz;
    }

    @D60.l
    public final java.lang.String component27() {
        return this.region;
    }

    public final int component28() {
        return this.game_uid;
    }

    @D60.l
    public final java.lang.String component29() {
        return this.auth_appid;
    }

    public final boolean component3() {
        return this.enable;
    }

    @D60.l
    public final java.lang.String component30() {
        return this.videoID;
    }

    @D60.l
    public final java.lang.String component31() {
        return this.videoURL;
    }

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.web2.bean.Buttons> component32() {
        return this.buttons;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.Validate component33() {
        return this.validate;
    }

    @D60.l
    public final java.util.ArrayList<java.lang.String> component34() {
        return this.permissionList;
    }

    public final int component35() {
        return this.iconType;
    }

    @D60.l
    public final java.lang.String component36() {
        return this.url;
    }

    public final float component37() {
        return this.width;
    }

    public final float component38() {
        return this.height;
    }

    @D60.l
    public final java.lang.String component39() {
        return this.body;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.type;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> component40() {
        return this.query;
    }

    @D60.l
    public final java.lang.String component41() {
        return this.redirectUrl;
    }

    @D60.l
    public final java.lang.String component42() {
        return this.color;
    }

    public final int component43() {
        return this.actionId;
    }

    public final int component44() {
        return this.direction;
    }

    @D60.l
    public final java.util.ArrayList<java.lang.String> component45() {
        return this.nameList;
    }

    @D60.l
    public final java.lang.String component46() {
        return this.token;
    }

    public final long component47() {
        return this.gameCenterId;
    }

    @D60.m
    public final java.lang.Boolean component48() {
        return this.showQuestionnaire;
    }

    @D60.l
    public final java.lang.String component49() {
        return this.value;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.JSShareInfoBean component5() {
        return this.content;
    }

    @D60.l
    public final java.lang.String component50() {
        return this.widget;
    }

    @D60.l
    public final java.lang.String component51() {
        return this.strength;
    }

    @D60.l
    public final java.lang.String component52() {
        return this.plainText;
    }

    @D60.l
    public final java.lang.String component53() {
        return this.villaId;
    }

    @D60.l
    public final java.lang.String component54() {
        return this.roomId;
    }

    @D60.l
    public final java.lang.String component55() {
        return this.forwardId;
    }

    @D60.l
    public final java.lang.String component56() {
        return this.actionType;
    }

    @D60.l
    public final java.lang.String component57() {
        return this.sceneType;
    }

    @D60.l
    public final java.lang.String component58() {
        return this.actionTicket;
    }

    public final long component59() {
        return this.webTTITimestamp;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.toast;
    }

    public final boolean component60() {
        return this.webTTIIsSuccess;
    }

    @D60.m
    public final java.lang.String component61() {
        return this.webJsErrorInfo;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.login_ticket;
    }

    @D60.l
    public final java.lang.String component8() {
        return this.action_type;
    }

    @D60.l
    public final java.lang.Object component9() {
        return this.delta;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.Payload copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, @D60.l java.lang.String str3, @D60.l com.mihoyo.hyperion.web2.bean.JSShareInfoBean jSShareInfoBean, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.Object obj, @D60.l java.lang.String str7, @D60.l com.mihoyo.hyperion.web2.bean.CountBean countBean, @D60.l com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, @D60.l com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, @D60.l com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo, @D60.l java.lang.String str8, boolean z2, @D60.l java.lang.String str9, @D60.l java.lang.String str10, @D60.l java.util.List<com.mihoyo.hyperion.web2.bean.ImageListItemBean> list, int i, boolean z3, @D60.m java.lang.String str11, @D60.m com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar, @D60.m com.mihoyo.hyperion.web2.bean.StatusBar statusBar, int i2, @D60.l java.lang.String str12, @D60.l java.lang.String str13, int i3, @D60.l java.lang.String str14, @D60.l java.lang.String str15, @D60.l java.lang.String str16, @D60.l java.util.List<com.mihoyo.hyperion.web2.bean.Buttons> list2, @D60.l com.mihoyo.hyperion.web2.bean.Validate validate, @D60.l java.util.ArrayList<java.lang.String> arrayList, int i4, @D60.l java.lang.String str17, float f, float f2, @D60.l java.lang.String str18, @D60.l java.util.HashMap<java.lang.String, java.lang.String> map, @D60.l java.lang.String str19, @D60.l java.lang.String str20, int i5, int i6, @D60.l java.util.ArrayList<java.lang.String> arrayList2, @D60.l java.lang.String str21, long j, @D60.m java.lang.Boolean bool, @D60.l java.lang.String str22, @D60.l java.lang.String str23, @D60.l java.lang.String str24, @D60.l java.lang.String str25, @D60.l java.lang.String str26, @D60.l java.lang.String str27, @D60.l java.lang.String str28, @D60.l java.lang.String str29, @D60.l java.lang.String str30, @D60.l java.lang.String str31, long j2, boolean z4, @D60.m java.lang.String str32) {
        kotlin.jvm.internal.K.p(str, "title");
        kotlin.jvm.internal.K.p(str2, "page");
        kotlin.jvm.internal.K.p(str3, "type");
        kotlin.jvm.internal.K.p(jSShareInfoBean, "content");
        kotlin.jvm.internal.K.p(str4, "toast");
        kotlin.jvm.internal.K.p(str5, "login_ticket");
        kotlin.jvm.internal.K.p(str6, "action_type");
        kotlin.jvm.internal.K.p(obj, "delta");
        kotlin.jvm.internal.K.p(str7, "html");
        kotlin.jvm.internal.K.p(countBean, "count");
        kotlin.jvm.internal.K.p(pageInfo, "pageInfo");
        kotlin.jvm.internal.K.p(eventInfo, "eventInfo");
        kotlin.jvm.internal.K.p(commonInfo, "commonInfo");
        kotlin.jvm.internal.K.p(str8, "open_url");
        kotlin.jvm.internal.K.p(str9, "name");
        kotlin.jvm.internal.K.p(str10, "message");
        kotlin.jvm.internal.K.p(list, "image_list");
        kotlin.jvm.internal.K.p(str12, "game_biz");
        kotlin.jvm.internal.K.p(str13, "region");
        kotlin.jvm.internal.K.p(str14, "auth_appid");
        kotlin.jvm.internal.K.p(str15, "videoID");
        kotlin.jvm.internal.K.p(str16, "videoURL");
        kotlin.jvm.internal.K.p(list2, "buttons");
        kotlin.jvm.internal.K.p(validate, "validate");
        kotlin.jvm.internal.K.p(arrayList, "permissionList");
        kotlin.jvm.internal.K.p(str17, "url");
        kotlin.jvm.internal.K.p(str18, "body");
        kotlin.jvm.internal.K.p(map, "query");
        kotlin.jvm.internal.K.p(str19, "redirectUrl");
        kotlin.jvm.internal.K.p(str20, "color");
        kotlin.jvm.internal.K.p(arrayList2, "nameList");
        kotlin.jvm.internal.K.p(str21, "token");
        kotlin.jvm.internal.K.p(str22, "value");
        kotlin.jvm.internal.K.p(str23, "widget");
        kotlin.jvm.internal.K.p(str24, "strength");
        kotlin.jvm.internal.K.p(str25, "plainText");
        kotlin.jvm.internal.K.p(str26, "villaId");
        kotlin.jvm.internal.K.p(str27, "roomId");
        kotlin.jvm.internal.K.p(str28, "forwardId");
        kotlin.jvm.internal.K.p(str29, "actionType");
        kotlin.jvm.internal.K.p(str30, "sceneType");
        kotlin.jvm.internal.K.p(str31, "actionTicket");
        return new com.mihoyo.hyperion.web2.bean.Payload(str, str2, z, str3, jSShareInfoBean, str4, str5, str6, obj, str7, countBean, pageInfo, eventInfo, commonInfo, str8, z2, str9, str10, list, i, z3, str11, navigationBar, statusBar, i2, str12, str13, i3, str14, str15, str16, list2, validate, arrayList, i4, str17, f, f2, str18, map, str19, str20, i5, i6, arrayList2, str21, j, bool, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, j2, z4, str32);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.Payload)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.Payload payload = (com.mihoyo.hyperion.web2.bean.Payload) obj;
        return kotlin.jvm.internal.K.g(this.title, payload.title) && kotlin.jvm.internal.K.g(this.page, payload.page) && this.enable == payload.enable && kotlin.jvm.internal.K.g(this.type, payload.type) && kotlin.jvm.internal.K.g(this.content, payload.content) && kotlin.jvm.internal.K.g(this.toast, payload.toast) && kotlin.jvm.internal.K.g(this.login_ticket, payload.login_ticket) && kotlin.jvm.internal.K.g(this.action_type, payload.action_type) && kotlin.jvm.internal.K.g(this.delta, payload.delta) && kotlin.jvm.internal.K.g(this.html, payload.html) && kotlin.jvm.internal.K.g(this.count, payload.count) && kotlin.jvm.internal.K.g(this.pageInfo, payload.pageInfo) && kotlin.jvm.internal.K.g(this.eventInfo, payload.eventInfo) && kotlin.jvm.internal.K.g(this.commonInfo, payload.commonInfo) && kotlin.jvm.internal.K.g(this.open_url, payload.open_url) && this.is_need_take_cookie == payload.is_need_take_cookie && kotlin.jvm.internal.K.g(this.name, payload.name) && kotlin.jvm.internal.K.g(this.message, payload.message) && kotlin.jvm.internal.K.g(this.image_list, payload.image_list) && this.index == payload.index && this.forceRefresh == payload.forceRefresh && kotlin.jvm.internal.K.g(this.style, payload.style) && kotlin.jvm.internal.K.g(this.navigationBar, payload.navigationBar) && kotlin.jvm.internal.K.g(this.statusBar, payload.statusBar) && this.availableChannels == payload.availableChannels && kotlin.jvm.internal.K.g(this.game_biz, payload.game_biz) && kotlin.jvm.internal.K.g(this.region, payload.region) && this.game_uid == payload.game_uid && kotlin.jvm.internal.K.g(this.auth_appid, payload.auth_appid) && kotlin.jvm.internal.K.g(this.videoID, payload.videoID) && kotlin.jvm.internal.K.g(this.videoURL, payload.videoURL) && kotlin.jvm.internal.K.g(this.buttons, payload.buttons) && kotlin.jvm.internal.K.g(this.validate, payload.validate) && kotlin.jvm.internal.K.g(this.permissionList, payload.permissionList) && this.iconType == payload.iconType && kotlin.jvm.internal.K.g(this.url, payload.url) && java.lang.Float.compare(this.width, payload.width) == 0 && java.lang.Float.compare(this.height, payload.height) == 0 && kotlin.jvm.internal.K.g(this.body, payload.body) && kotlin.jvm.internal.K.g(this.query, payload.query) && kotlin.jvm.internal.K.g(this.redirectUrl, payload.redirectUrl) && kotlin.jvm.internal.K.g(this.color, payload.color) && this.actionId == payload.actionId && this.direction == payload.direction && kotlin.jvm.internal.K.g(this.nameList, payload.nameList) && kotlin.jvm.internal.K.g(this.token, payload.token) && this.gameCenterId == payload.gameCenterId && kotlin.jvm.internal.K.g(this.showQuestionnaire, payload.showQuestionnaire) && kotlin.jvm.internal.K.g(this.value, payload.value) && kotlin.jvm.internal.K.g(this.widget, payload.widget) && kotlin.jvm.internal.K.g(this.strength, payload.strength) && kotlin.jvm.internal.K.g(this.plainText, payload.plainText) && kotlin.jvm.internal.K.g(this.villaId, payload.villaId) && kotlin.jvm.internal.K.g(this.roomId, payload.roomId) && kotlin.jvm.internal.K.g(this.forwardId, payload.forwardId) && kotlin.jvm.internal.K.g(this.actionType, payload.actionType) && kotlin.jvm.internal.K.g(this.sceneType, payload.sceneType) && kotlin.jvm.internal.K.g(this.actionTicket, payload.actionTicket) && this.webTTITimestamp == payload.webTTITimestamp && this.webTTIIsSuccess == payload.webTTIIsSuccess && kotlin.jvm.internal.K.g(this.webJsErrorInfo, payload.webJsErrorInfo);
    }

    public final int getActionId() {
        return this.actionId;
    }

    @D60.l
    public final java.lang.String getActionTicket() {
        return this.actionTicket;
    }

    @D60.l
    public final java.lang.String getActionType() {
        return this.actionType;
    }

    @D60.l
    public final java.lang.String getAction_type() {
        return this.action_type;
    }

    @D60.l
    public final java.lang.String getAuth_appid() {
        return this.auth_appid;
    }

    public final int getAvailableChannels() {
        return this.availableChannels;
    }

    @D60.l
    public final java.lang.String getBody() {
        return this.body;
    }

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.web2.bean.Buttons> getButtons() {
        return this.buttons;
    }

    @D60.l
    public final java.lang.String getColor() {
        return this.color;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.CommonInfo getCommonInfo() {
        return this.commonInfo;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.JSShareInfoBean getContent() {
        return this.content;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.CountBean getCount() {
        return this.count;
    }

    @D60.l
    public final java.lang.Object getDelta() {
        return this.delta;
    }

    public final int getDirection() {
        return this.direction;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.EventInfo getEventInfo() {
        return this.eventInfo;
    }

    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    @D60.l
    public final java.lang.String getForwardId() {
        return this.forwardId;
    }

    public final long getGameCenterId() {
        return this.gameCenterId;
    }

    @D60.l
    public final java.lang.String getGame_biz() {
        return this.game_biz;
    }

    public final int getGame_uid() {
        return this.game_uid;
    }

    public final float getHeight() {
        return this.height;
    }

    @D60.l
    public final java.lang.String getHtml() {
        return this.html;
    }

    public final int getIconType() {
        return this.iconType;
    }

    @D60.l
    public final java.util.List<com.mihoyo.hyperion.web2.bean.ImageListItemBean> getImage_list() {
        return this.image_list;
    }

    public final int getIndex() {
        return this.index;
    }

    @D60.l
    public final java.lang.String getLogin_ticket() {
        return this.login_ticket;
    }

    @D60.l
    public final java.lang.String getMessage() {
        return this.message;
    }

    @D60.l
    public final java.lang.String getName() {
        return this.name;
    }

    @D60.l
    public final java.util.ArrayList<java.lang.String> getNameList() {
        return this.nameList;
    }

    @D60.m
    public final com.mihoyo.hyperion.web2.bean.NavigationBar getNavigationBar() {
        return this.navigationBar;
    }

    @D60.l
    public final java.lang.String getOpen_url() {
        return this.open_url;
    }

    @D60.l
    public final java.lang.String getPage() {
        return this.page;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.PageInfo getPageInfo() {
        return this.pageInfo;
    }

    @D60.l
    public final java.util.ArrayList<java.lang.String> getPermissionList() {
        return this.permissionList;
    }

    @D60.l
    public final java.lang.String getPlainText() {
        return this.plainText;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> getQuery() {
        return this.query;
    }

    @D60.l
    public final java.lang.String getRedirectUrl() {
        return this.redirectUrl;
    }

    @D60.l
    public final java.lang.String getRegion() {
        return this.region;
    }

    @D60.l
    public final java.lang.String getRoomId() {
        return this.roomId;
    }

    @D60.l
    public final java.lang.String getSceneType() {
        return this.sceneType;
    }

    @D60.m
    public final java.lang.Boolean getShowQuestionnaire() {
        return this.showQuestionnaire;
    }

    @D60.m
    public final com.mihoyo.hyperion.web2.bean.StatusBar getStatusBar() {
        return this.statusBar;
    }

    @D60.l
    public final java.lang.String getStrength() {
        return this.strength;
    }

    @D60.m
    public final java.lang.String getStyle() {
        return this.style;
    }

    @D60.l
    public final java.lang.String getTitle() {
        return this.title;
    }

    @D60.l
    public final java.lang.String getToast() {
        return this.toast;
    }

    @D60.l
    public final java.lang.String getToken() {
        return this.token;
    }

    @D60.l
    public final java.lang.String getType() {
        return this.type;
    }

    @D60.l
    public final java.lang.String getUrl() {
        return this.url;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.Validate getValidate() {
        return this.validate;
    }

    @D60.l
    public final java.lang.String getValue() {
        return this.value;
    }

    @D60.l
    public final java.lang.String getVideoID() {
        return this.videoID;
    }

    @D60.l
    public final java.lang.String getVideoURL() {
        return this.videoURL;
    }

    @D60.l
    public final java.lang.String getVillaId() {
        return this.villaId;
    }

    @D60.m
    public final java.lang.String getWebJsErrorInfo() {
        return this.webJsErrorInfo;
    }

    public final boolean getWebTTIIsSuccess() {
        return this.webTTIIsSuccess;
    }

    public final long getWebTTITimestamp() {
        return this.webTTITimestamp;
    }

    @D60.l
    public final java.lang.String getWidget() {
        return this.widget;
    }

    public final float getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((this.title.hashCode() * 31) + this.page.hashCode()) * 31) + java.lang.Boolean.hashCode(this.enable)) * 31) + this.type.hashCode()) * 31) + this.content.hashCode()) * 31) + this.toast.hashCode()) * 31) + this.login_ticket.hashCode()) * 31) + this.action_type.hashCode()) * 31) + this.delta.hashCode()) * 31) + this.html.hashCode()) * 31) + this.count.hashCode()) * 31) + this.pageInfo.hashCode()) * 31) + this.eventInfo.hashCode()) * 31) + this.commonInfo.hashCode()) * 31) + this.open_url.hashCode()) * 31) + java.lang.Boolean.hashCode(this.is_need_take_cookie)) * 31) + this.name.hashCode()) * 31) + this.message.hashCode()) * 31) + this.image_list.hashCode()) * 31) + java.lang.Integer.hashCode(this.index)) * 31) + java.lang.Boolean.hashCode(this.forceRefresh)) * 31;
        java.lang.String str = this.style;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar = this.navigationBar;
        int iHashCode3 = (iHashCode2 + (navigationBar == null ? 0 : navigationBar.hashCode())) * 31;
        com.mihoyo.hyperion.web2.bean.StatusBar statusBar = this.statusBar;
        int iHashCode4 = (((((((((((((((((((((((((((((((((((((((((((((((iHashCode3 + (statusBar == null ? 0 : statusBar.hashCode())) * 31) + java.lang.Integer.hashCode(this.availableChannels)) * 31) + this.game_biz.hashCode()) * 31) + this.region.hashCode()) * 31) + java.lang.Integer.hashCode(this.game_uid)) * 31) + this.auth_appid.hashCode()) * 31) + this.videoID.hashCode()) * 31) + this.videoURL.hashCode()) * 31) + this.buttons.hashCode()) * 31) + this.validate.hashCode()) * 31) + this.permissionList.hashCode()) * 31) + java.lang.Integer.hashCode(this.iconType)) * 31) + this.url.hashCode()) * 31) + java.lang.Float.hashCode(this.width)) * 31) + java.lang.Float.hashCode(this.height)) * 31) + this.body.hashCode()) * 31) + this.query.hashCode()) * 31) + this.redirectUrl.hashCode()) * 31) + this.color.hashCode()) * 31) + java.lang.Integer.hashCode(this.actionId)) * 31) + java.lang.Integer.hashCode(this.direction)) * 31) + this.nameList.hashCode()) * 31) + this.token.hashCode()) * 31) + java.lang.Long.hashCode(this.gameCenterId)) * 31;
        java.lang.Boolean bool = this.showQuestionnaire;
        int iHashCode5 = (((((((((((((((((((((((((iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31) + this.value.hashCode()) * 31) + this.widget.hashCode()) * 31) + this.strength.hashCode()) * 31) + this.plainText.hashCode()) * 31) + this.villaId.hashCode()) * 31) + this.roomId.hashCode()) * 31) + this.forwardId.hashCode()) * 31) + this.actionType.hashCode()) * 31) + this.sceneType.hashCode()) * 31) + this.actionTicket.hashCode()) * 31) + java.lang.Long.hashCode(this.webTTITimestamp)) * 31) + java.lang.Boolean.hashCode(this.webTTIIsSuccess)) * 31;
        java.lang.String str2 = this.webJsErrorInfo;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean is_need_take_cookie() {
        return this.is_need_take_cookie;
    }

    public final void setAction_type(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.action_type = str;
    }

    public final void setAuth_appid(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.auth_appid = str;
    }

    public final void setAvailableChannels(int i) {
        this.availableChannels = i;
    }

    public final void setButtons(@D60.l java.util.List<com.mihoyo.hyperion.web2.bean.Buttons> list) {
        kotlin.jvm.internal.K.p(list, "<set-?>");
        this.buttons = list;
    }

    public final void setCommonInfo(@D60.l com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo) {
        kotlin.jvm.internal.K.p(commonInfo, "<set-?>");
        this.commonInfo = commonInfo;
    }

    public final void setContent(@D60.l com.mihoyo.hyperion.web2.bean.JSShareInfoBean jSShareInfoBean) {
        kotlin.jvm.internal.K.p(jSShareInfoBean, "<set-?>");
        this.content = jSShareInfoBean;
    }

    public final void setCount(@D60.l com.mihoyo.hyperion.web2.bean.CountBean countBean) {
        kotlin.jvm.internal.K.p(countBean, "<set-?>");
        this.count = countBean;
    }

    public final void setDelta(@D60.l java.lang.Object obj) {
        kotlin.jvm.internal.K.p(obj, "<set-?>");
        this.delta = obj;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEventInfo(@D60.l com.mihoyo.hyperion.web2.bean.EventInfo eventInfo) {
        kotlin.jvm.internal.K.p(eventInfo, "<set-?>");
        this.eventInfo = eventInfo;
    }

    public final void setForceRefresh(boolean z) {
        this.forceRefresh = z;
    }

    public final void setGame_biz(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.game_biz = str;
    }

    public final void setGame_uid(int i) {
        this.game_uid = i;
    }

    public final void setHtml(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.html = str;
    }

    public final void setImage_list(@D60.l java.util.List<com.mihoyo.hyperion.web2.bean.ImageListItemBean> list) {
        kotlin.jvm.internal.K.p(list, "<set-?>");
        this.image_list = list;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setLogin_ticket(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.login_ticket = str;
    }

    public final void setMessage(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.message = str;
    }

    public final void setName(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.name = str;
    }

    public final void setNavigationBar(@D60.m com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar) {
        this.navigationBar = navigationBar;
    }

    public final void setOpen_url(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.open_url = str;
    }

    public final void setPage(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.page = str;
    }

    public final void setPageInfo(@D60.l com.mihoyo.hyperion.web2.bean.PageInfo pageInfo) {
        kotlin.jvm.internal.K.p(pageInfo, "<set-?>");
        this.pageInfo = pageInfo;
    }

    public final void setRegion(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.region = str;
    }

    public final void setStyle(@D60.m java.lang.String str) {
        this.style = str;
    }

    public final void setTitle(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.title = str;
    }

    public final void setToast(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.toast = str;
    }

    public final void setType(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.type = str;
    }

    public final void setValidate(@D60.l com.mihoyo.hyperion.web2.bean.Validate validate) {
        kotlin.jvm.internal.K.p(validate, "<set-?>");
        this.validate = validate;
    }

    public final void setVideoID(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.videoID = str;
    }

    public final void setVideoURL(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.videoURL = str;
    }

    public final void set_need_take_cookie(boolean z) {
        this.is_need_take_cookie = z;
    }

    @D60.l
    public java.lang.String toString() {
        return "Payload(title=" + this.title + ", page=" + this.page + ", enable=" + this.enable + ", type=" + this.type + ", content=" + this.content + ", toast=" + this.toast + ", login_ticket=" + this.login_ticket + ", action_type=" + this.action_type + ", delta=" + this.delta + ", html=" + this.html + ", count=" + this.count + ", pageInfo=" + this.pageInfo + ", eventInfo=" + this.eventInfo + ", commonInfo=" + this.commonInfo + ", open_url=" + this.open_url + ", is_need_take_cookie=" + this.is_need_take_cookie + ", name=" + this.name + ", message=" + this.message + ", image_list=" + this.image_list + ", index=" + this.index + ", forceRefresh=" + this.forceRefresh + ", style=" + this.style + ", navigationBar=" + this.navigationBar + ", statusBar=" + this.statusBar + ", availableChannels=" + this.availableChannels + ", game_biz=" + this.game_biz + ", region=" + this.region + ", game_uid=" + this.game_uid + ", auth_appid=" + this.auth_appid + ", videoID=" + this.videoID + ", videoURL=" + this.videoURL + ", buttons=" + this.buttons + ", validate=" + this.validate + ", permissionList=" + this.permissionList + ", iconType=" + this.iconType + ", url=" + this.url + ", width=" + this.width + ", height=" + this.height + ", body=" + this.body + ", query=" + this.query + ", redirectUrl=" + this.redirectUrl + ", color=" + this.color + ", actionId=" + this.actionId + ", direction=" + this.direction + ", nameList=" + this.nameList + ", token=" + this.token + ", gameCenterId=" + this.gameCenterId + ", showQuestionnaire=" + this.showQuestionnaire + ", value=" + this.value + ", widget=" + this.widget + ", strength=" + this.strength + ", plainText=" + this.plainText + ", villaId=" + this.villaId + ", roomId=" + this.roomId + ", forwardId=" + this.forwardId + ", actionType=" + this.actionType + ", sceneType=" + this.sceneType + ", actionTicket=" + this.actionTicket + ", webTTITimestamp=" + this.webTTITimestamp + ", webTTIIsSuccess=" + this.webTTIIsSuccess + ", webJsErrorInfo=" + this.webJsErrorInfo + ")";
    }

    public Payload(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, @D60.l java.lang.String str3, @D60.l com.mihoyo.hyperion.web2.bean.JSShareInfoBean jSShareInfoBean, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.lang.Object obj, @D60.l java.lang.String str7, @D60.l com.mihoyo.hyperion.web2.bean.CountBean countBean, @D60.l com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, @D60.l com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, @D60.l com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo, @D60.l java.lang.String str8, boolean z2, @D60.l java.lang.String str9, @D60.l java.lang.String str10, @D60.l java.util.List<com.mihoyo.hyperion.web2.bean.ImageListItemBean> list, int i, boolean z3, @D60.m java.lang.String str11, @D60.m com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar, @D60.m com.mihoyo.hyperion.web2.bean.StatusBar statusBar, int i2, @D60.l java.lang.String str12, @D60.l java.lang.String str13, int i3, @D60.l java.lang.String str14, @D60.l java.lang.String str15, @D60.l java.lang.String str16, @D60.l java.util.List<com.mihoyo.hyperion.web2.bean.Buttons> list2, @D60.l com.mihoyo.hyperion.web2.bean.Validate validate, @D60.l java.util.ArrayList<java.lang.String> arrayList, int i4, @D60.l java.lang.String str17, float f, float f2, @D60.l java.lang.String str18, @D60.l java.util.HashMap<java.lang.String, java.lang.String> map, @D60.l java.lang.String str19, @D60.l java.lang.String str20, int i5, int i6, @D60.l java.util.ArrayList<java.lang.String> arrayList2, @D60.l java.lang.String str21, long j, @D60.m java.lang.Boolean bool, @D60.l java.lang.String str22, @D60.l java.lang.String str23, @D60.l java.lang.String str24, @D60.l java.lang.String str25, @D60.l java.lang.String str26, @D60.l java.lang.String str27, @D60.l java.lang.String str28, @D60.l java.lang.String str29, @D60.l java.lang.String str30, @D60.l java.lang.String str31, long j2, boolean z4, @D60.m java.lang.String str32) {
        kotlin.jvm.internal.K.p(str, "title");
        kotlin.jvm.internal.K.p(str2, "page");
        kotlin.jvm.internal.K.p(str3, "type");
        kotlin.jvm.internal.K.p(jSShareInfoBean, "content");
        kotlin.jvm.internal.K.p(str4, "toast");
        kotlin.jvm.internal.K.p(str5, "login_ticket");
        kotlin.jvm.internal.K.p(str6, "action_type");
        kotlin.jvm.internal.K.p(obj, "delta");
        kotlin.jvm.internal.K.p(str7, "html");
        kotlin.jvm.internal.K.p(countBean, "count");
        kotlin.jvm.internal.K.p(pageInfo, "pageInfo");
        kotlin.jvm.internal.K.p(eventInfo, "eventInfo");
        kotlin.jvm.internal.K.p(commonInfo, "commonInfo");
        kotlin.jvm.internal.K.p(str8, "open_url");
        kotlin.jvm.internal.K.p(str9, "name");
        kotlin.jvm.internal.K.p(str10, "message");
        kotlin.jvm.internal.K.p(list, "image_list");
        kotlin.jvm.internal.K.p(str12, "game_biz");
        kotlin.jvm.internal.K.p(str13, "region");
        kotlin.jvm.internal.K.p(str14, "auth_appid");
        kotlin.jvm.internal.K.p(str15, "videoID");
        kotlin.jvm.internal.K.p(str16, "videoURL");
        kotlin.jvm.internal.K.p(list2, "buttons");
        kotlin.jvm.internal.K.p(validate, "validate");
        kotlin.jvm.internal.K.p(arrayList, "permissionList");
        kotlin.jvm.internal.K.p(str17, "url");
        kotlin.jvm.internal.K.p(str18, "body");
        kotlin.jvm.internal.K.p(map, "query");
        kotlin.jvm.internal.K.p(str19, "redirectUrl");
        kotlin.jvm.internal.K.p(str20, "color");
        kotlin.jvm.internal.K.p(arrayList2, "nameList");
        kotlin.jvm.internal.K.p(str21, "token");
        kotlin.jvm.internal.K.p(str22, "value");
        kotlin.jvm.internal.K.p(str23, "widget");
        kotlin.jvm.internal.K.p(str24, "strength");
        kotlin.jvm.internal.K.p(str25, "plainText");
        kotlin.jvm.internal.K.p(str26, "villaId");
        kotlin.jvm.internal.K.p(str27, "roomId");
        kotlin.jvm.internal.K.p(str28, "forwardId");
        kotlin.jvm.internal.K.p(str29, "actionType");
        kotlin.jvm.internal.K.p(str30, "sceneType");
        kotlin.jvm.internal.K.p(str31, "actionTicket");
        this.title = str;
        this.page = str2;
        this.enable = z;
        this.type = str3;
        this.content = jSShareInfoBean;
        this.toast = str4;
        this.login_ticket = str5;
        this.action_type = str6;
        this.delta = obj;
        this.html = str7;
        this.count = countBean;
        this.pageInfo = pageInfo;
        this.eventInfo = eventInfo;
        this.commonInfo = commonInfo;
        this.open_url = str8;
        this.is_need_take_cookie = z2;
        this.name = str9;
        this.message = str10;
        this.image_list = list;
        this.index = i;
        this.forceRefresh = z3;
        this.style = str11;
        this.navigationBar = navigationBar;
        this.statusBar = statusBar;
        this.availableChannels = i2;
        this.game_biz = str12;
        this.region = str13;
        this.game_uid = i3;
        this.auth_appid = str14;
        this.videoID = str15;
        this.videoURL = str16;
        this.buttons = list2;
        this.validate = validate;
        this.permissionList = arrayList;
        this.iconType = i4;
        this.url = str17;
        this.width = f;
        this.height = f2;
        this.body = str18;
        this.query = map;
        this.redirectUrl = str19;
        this.color = str20;
        this.actionId = i5;
        this.direction = i6;
        this.nameList = arrayList2;
        this.token = str21;
        this.gameCenterId = j;
        this.showQuestionnaire = bool;
        this.value = str22;
        this.widget = str23;
        this.strength = str24;
        this.plainText = str25;
        this.villaId = str26;
        this.roomId = str27;
        this.forwardId = str28;
        this.actionType = str29;
        this.sceneType = str30;
        this.actionTicket = str31;
        this.webTTITimestamp = j2;
        this.webTTIIsSuccess = z4;
        this.webJsErrorInfo = str32;
    }

    public /* synthetic */ Payload(java.lang.String str, java.lang.String str2, boolean z, java.lang.String str3, com.mihoyo.hyperion.web2.bean.JSShareInfoBean jSShareInfoBean, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.Object obj, java.lang.String str7, com.mihoyo.hyperion.web2.bean.CountBean countBean, com.mihoyo.hyperion.web2.bean.PageInfo pageInfo, com.mihoyo.hyperion.web2.bean.EventInfo eventInfo, com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo, java.lang.String str8, boolean z2, java.lang.String str9, java.lang.String str10, java.util.List list, int i, boolean z3, java.lang.String str11, com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar, com.mihoyo.hyperion.web2.bean.StatusBar statusBar, int i2, java.lang.String str12, java.lang.String str13, int i3, java.lang.String str14, java.lang.String str15, java.lang.String str16, java.util.List list2, com.mihoyo.hyperion.web2.bean.Validate validate, java.util.ArrayList arrayList, int i4, java.lang.String str17, float f, float f2, java.lang.String str18, java.util.HashMap map, java.lang.String str19, java.lang.String str20, int i5, int i6, java.util.ArrayList arrayList2, java.lang.String str21, long j, java.lang.Boolean bool, java.lang.String str22, java.lang.String str23, java.lang.String str24, java.lang.String str25, java.lang.String str26, java.lang.String str27, java.lang.String str28, java.lang.String str29, java.lang.String str30, java.lang.String str31, long j2, boolean z4, java.lang.String str32, int i7, int i8, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        com.mihoyo.hyperion.web2.bean.PageInfo pageInfo2;
        com.mihoyo.hyperion.web2.bean.CommonInfo commonInfo2;
        java.lang.String str33 = (i7 & 1) != 0 ? "" : str;
        java.lang.String str34 = (i7 & 2) != 0 ? "" : str2;
        boolean z5 = (i7 & 4) != 0 ? false : z;
        java.lang.String str35 = (i7 & 8) != 0 ? "" : str3;
        com.mihoyo.hyperion.web2.bean.JSShareInfoBean jSShareInfoBean2 = (i7 & 16) != 0 ? new com.mihoyo.hyperion.web2.bean.JSShareInfoBean(null, null, null, null, null, false, false, null, 255, null) : jSShareInfoBean;
        java.lang.String str36 = (i7 & 32) != 0 ? "" : str4;
        java.lang.String str37 = (i7 & 64) != 0 ? "" : str5;
        java.lang.String str38 = (i7 & 128) != 0 ? "" : str6;
        java.lang.Object obj2 = (i7 & 256) != 0 ? new java.lang.Object() : obj;
        java.lang.String str39 = (i7 & 512) != 0 ? "" : str7;
        com.mihoyo.hyperion.web2.bean.CountBean countBean2 = (i7 & 1024) != 0 ? new com.mihoyo.hyperion.web2.bean.CountBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, null) : countBean;
        com.mihoyo.hyperion.web2.bean.PageInfo pageInfo3 = (i7 & 2048) != 0 ? new com.mihoyo.hyperion.web2.bean.PageInfo(null, null, null, null, null, null, null, null, null, null, 1023, null) : pageInfo;
        com.mihoyo.hyperion.web2.bean.EventInfo eventInfo2 = (i7 & 4096) != 0 ? new com.mihoyo.hyperion.web2.bean.EventInfo(0, null, null, null, null, null, null, null, 255, null) : eventInfo;
        if ((i7 & 8192) != 0) {
            pageInfo2 = pageInfo3;
            commonInfo2 = new com.mihoyo.hyperion.web2.bean.CommonInfo(null, 1, null);
        } else {
            pageInfo2 = pageInfo3;
            commonInfo2 = commonInfo;
        }
        this(str33, str34, z5, str35, jSShareInfoBean2, str36, str37, str38, obj2, str39, countBean2, pageInfo2, eventInfo2, commonInfo2, (i7 & 16384) != 0 ? "" : str8, (i7 & 32768) != 0 ? false : z2, (i7 & 65536) != 0 ? "" : str9, (i7 & 131072) != 0 ? "" : str10, (i7 & x60.c.s) != 0 ? new java.util.ArrayList() : list, (i7 & 524288) != 0 ? 0 : i, (i7 & 1048576) != 0 ? false : z3, (i7 & 2097152) != 0 ? null : str11, (i7 & x60.c.w) != 0 ? null : navigationBar, (i7 & 8388608) != 0 ? null : statusBar, (i7 & 16777216) != 0 ? 0 : i2, (i7 & 33554432) != 0 ? "" : str12, (i7 & x60.c.A) != 0 ? "" : str13, (i7 & x60.c.B) != 0 ? 0 : i3, (i7 & x60.c.C) != 0 ? "" : str14, (i7 & 536870912) != 0 ? "" : str15, (i7 & 1073741824) != 0 ? "" : str16, (i7 & Integer.MIN_VALUE) != 0 ? new java.util.ArrayList() : list2, (i8 & 1) != 0 ? new com.mihoyo.hyperion.web2.bean.Validate(false, false, false, 7, null) : validate, (i8 & 2) != 0 ? new java.util.ArrayList() : arrayList, (i8 & 4) != 0 ? 0 : i4, (i8 & 8) != 0 ? "" : str17, (i8 & 16) != 0 ? 0.0f : f, (i8 & 32) != 0 ? 0.0f : f2, (i8 & 64) != 0 ? "" : str18, (i8 & 128) != 0 ? new java.util.HashMap() : map, (i8 & 256) != 0 ? "" : str19, (i8 & 512) != 0 ? "" : str20, (i8 & 1024) != 0 ? -100 : i5, (i8 & 2048) != 0 ? 0 : i6, (i8 & 4096) != 0 ? new java.util.ArrayList() : arrayList2, (i8 & 8192) != 0 ? "" : str21, (i8 & 16384) != 0 ? 0L : j, (i8 & 32768) != 0 ? null : bool, (i8 & 65536) != 0 ? "" : str22, (i8 & 131072) != 0 ? "" : str23, (i8 & x60.c.s) != 0 ? "" : str24, (i8 & 524288) != 0 ? "" : str25, (i8 & 1048576) != 0 ? "" : str26, (i8 & 2097152) != 0 ? "" : str27, (i8 & x60.c.w) != 0 ? "" : str28, (i8 & 8388608) != 0 ? "" : str29, (i8 & 16777216) != 0 ? "" : str30, (i8 & 33554432) != 0 ? "" : str31, (i8 & x60.c.A) != 0 ? 0L : j2, (i8 & x60.c.B) != 0 ? false : z4, (i8 & x60.c.C) != 0 ? null : str32);
    }
}
