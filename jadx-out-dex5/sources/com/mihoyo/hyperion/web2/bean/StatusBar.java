package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class StatusBar {
    public static final int $stable = 0;

    @D60.l
    private final java.lang.String style;

    /* JADX WARN: Illegal instructions before constructor call */
    public StatusBar() {
        java.lang.String str = null;
        this(str, 1, str);
    }

    private final java.lang.String component1() {
        return this.style;
    }

    public static /* synthetic */ com.mihoyo.hyperion.web2.bean.StatusBar copy$default(com.mihoyo.hyperion.web2.bean.StatusBar statusBar, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = statusBar.style;
        }
        return statusBar.copy(str);
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.StatusBar copy(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "style");
        return new com.mihoyo.hyperion.web2.bean.StatusBar(str);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.mihoyo.hyperion.web2.bean.StatusBar) && kotlin.jvm.internal.K.g(this.style, ((com.mihoyo.hyperion.web2.bean.StatusBar) obj).style);
    }

    public int hashCode() {
        return this.style.hashCode();
    }

    public final boolean isDark() {
        return kotlin.jvm.internal.K.g(this.style, "dark");
    }

    public final boolean isLight() {
        return kotlin.jvm.internal.K.g(this.style, "light");
    }

    @D60.l
    public java.lang.String toString() {
        return "StatusBar(style=" + this.style + ")";
    }

    public StatusBar(@D60.l java.lang.String str) {
        kotlin.jvm.internal.K.p(str, "style");
        this.style = str;
    }

    public /* synthetic */ StatusBar(java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }
}
