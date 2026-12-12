package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class EventInfo {
    public static final int $stable = 8;
    private int action_id;

    @D60.l
    private java.lang.String btn_id;

    @D60.l
    private java.lang.String btn_name;

    @D60.l
    private final java.util.HashMap<java.lang.String, java.lang.String> extra_info;

    @D60.l
    private java.lang.String index;

    @D60.l
    private java.lang.String module_id;

    @D60.l
    private java.lang.String module_name;

    @D60.l
    private java.lang.String time;

    public EventInfo() {
        this(0, null, null, null, null, null, null, null, 255, null);
    }

    public final int component1() {
        return this.action_id;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.btn_name;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.btn_id;
    }

    @D60.l
    public final java.lang.String component4() {
        return this.index;
    }

    @D60.l
    public final java.lang.String component5() {
        return this.module_id;
    }

    @D60.l
    public final java.lang.String component6() {
        return this.module_name;
    }

    @D60.l
    public final java.lang.String component7() {
        return this.time;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> component8() {
        return this.extra_info;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.EventInfo copy(int i, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.util.HashMap<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(str, "btn_name");
        kotlin.jvm.internal.K.p(str2, "btn_id");
        kotlin.jvm.internal.K.p(str3, e60.C0802s.B1);
        kotlin.jvm.internal.K.p(str4, "module_id");
        kotlin.jvm.internal.K.p(str5, "module_name");
        kotlin.jvm.internal.K.p(str6, "time");
        kotlin.jvm.internal.K.p(map, "extra_info");
        return new com.mihoyo.hyperion.web2.bean.EventInfo(i, str, str2, str3, str4, str5, str6, map);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.EventInfo)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.EventInfo eventInfo = (com.mihoyo.hyperion.web2.bean.EventInfo) obj;
        return this.action_id == eventInfo.action_id && kotlin.jvm.internal.K.g(this.btn_name, eventInfo.btn_name) && kotlin.jvm.internal.K.g(this.btn_id, eventInfo.btn_id) && kotlin.jvm.internal.K.g(this.index, eventInfo.index) && kotlin.jvm.internal.K.g(this.module_id, eventInfo.module_id) && kotlin.jvm.internal.K.g(this.module_name, eventInfo.module_name) && kotlin.jvm.internal.K.g(this.time, eventInfo.time) && kotlin.jvm.internal.K.g(this.extra_info, eventInfo.extra_info);
    }

    public final int getAction_id() {
        return this.action_id;
    }

    @D60.l
    public final java.lang.String getBtn_id() {
        return this.btn_id;
    }

    @D60.l
    public final java.lang.String getBtn_name() {
        return this.btn_name;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> getExtra_info() {
        return this.extra_info;
    }

    @D60.l
    public final java.lang.String getIndex() {
        return this.index;
    }

    @D60.l
    public final java.lang.String getModule_id() {
        return this.module_id;
    }

    @D60.l
    public final java.lang.String getModule_name() {
        return this.module_name;
    }

    @D60.l
    public final java.lang.String getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((((((((((((java.lang.Integer.hashCode(this.action_id) * 31) + this.btn_name.hashCode()) * 31) + this.btn_id.hashCode()) * 31) + this.index.hashCode()) * 31) + this.module_id.hashCode()) * 31) + this.module_name.hashCode()) * 31) + this.time.hashCode()) * 31) + this.extra_info.hashCode();
    }

    public final void setAction_id(int i) {
        this.action_id = i;
    }

    public final void setBtn_id(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.btn_id = str;
    }

    public final void setBtn_name(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.btn_name = str;
    }

    public final void setIndex(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.index = str;
    }

    public final void setModule_id(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.module_id = str;
    }

    public final void setModule_name(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.module_name = str;
    }

    public final void setTime(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "<set-?>");
        this.time = str;
    }

    @D60.l
    public java.lang.String toString() {
        return "EventInfo(action_id=" + this.action_id + ", btn_name=" + this.btn_name + ", btn_id=" + this.btn_id + ", index=" + this.index + ", module_id=" + this.module_id + ", module_name=" + this.module_name + ", time=" + this.time + ", extra_info=" + this.extra_info + ")";
    }

    public EventInfo(int i, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6, @D60.l java.util.HashMap<java.lang.String, java.lang.String> map) {
        kotlin.jvm.internal.K.p(str, "btn_name");
        kotlin.jvm.internal.K.p(str2, "btn_id");
        kotlin.jvm.internal.K.p(str3, e60.C0802s.B1);
        kotlin.jvm.internal.K.p(str4, "module_id");
        kotlin.jvm.internal.K.p(str5, "module_name");
        kotlin.jvm.internal.K.p(str6, "time");
        kotlin.jvm.internal.K.p(map, "extra_info");
        this.action_id = i;
        this.btn_name = str;
        this.btn_id = str2;
        this.index = str3;
        this.module_id = str4;
        this.module_name = str5;
        this.time = str6;
        this.extra_info = map;
    }

    public /* synthetic */ EventInfo(int i, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.util.HashMap map, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) == 0 ? str6 : "", (i2 & 128) != 0 ? new java.util.HashMap() : map);
    }
}
