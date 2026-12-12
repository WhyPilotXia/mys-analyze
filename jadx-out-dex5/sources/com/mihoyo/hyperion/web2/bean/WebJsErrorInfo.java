package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class WebJsErrorInfo {
    public static final int $stable = 0;

    @D60.l
    private final java.lang.String message;

    @D60.l
    private final java.lang.String stack;

    @D60.l
    private final java.lang.String type;

    public WebJsErrorInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ com.mihoyo.hyperion.web2.bean.WebJsErrorInfo copy$default(com.mihoyo.hyperion.web2.bean.WebJsErrorInfo webJsErrorInfo, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = webJsErrorInfo.message;
        }
        if ((i & 2) != 0) {
            str2 = webJsErrorInfo.stack;
        }
        if ((i & 4) != 0) {
            str3 = webJsErrorInfo.type;
        }
        return webJsErrorInfo.copy(str, str2, str3);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.message;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.stack;
    }

    @D60.l
    public final java.lang.String component3() {
        return this.type;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.WebJsErrorInfo copy(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "message");
        kotlin.jvm.internal.K.p(str2, "stack");
        kotlin.jvm.internal.K.p(str3, "type");
        return new com.mihoyo.hyperion.web2.bean.WebJsErrorInfo(str, str2, str3);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.WebJsErrorInfo)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.WebJsErrorInfo webJsErrorInfo = (com.mihoyo.hyperion.web2.bean.WebJsErrorInfo) obj;
        return kotlin.jvm.internal.K.g(this.message, webJsErrorInfo.message) && kotlin.jvm.internal.K.g(this.stack, webJsErrorInfo.stack) && kotlin.jvm.internal.K.g(this.type, webJsErrorInfo.type);
    }

    @D60.l
    public final java.lang.String getMessage() {
        return this.message;
    }

    @D60.l
    public final java.lang.String getStack() {
        return this.stack;
    }

    @D60.l
    public final java.lang.String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.message.hashCode() * 31) + this.stack.hashCode()) * 31) + this.type.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "WebJsErrorInfo(message=" + this.message + ", stack=" + this.stack + ", type=" + this.type + ")";
    }

    public WebJsErrorInfo(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3) {
        kotlin.jvm.internal.K.p(str, "message");
        kotlin.jvm.internal.K.p(str2, "stack");
        kotlin.jvm.internal.K.p(str3, "type");
        this.message = str;
        this.stack = str2;
        this.type = str3;
    }

    public /* synthetic */ WebJsErrorInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
