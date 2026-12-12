package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class Buttons {
    public static final int $stable = 0;

    @D60.l
    private final java.lang.String style;

    @D60.l
    private final java.lang.String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public Buttons() {
        java.lang.String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ com.mihoyo.hyperion.web2.bean.Buttons copy$default(com.mihoyo.hyperion.web2.bean.Buttons buttons, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = buttons.title;
        }
        if ((i & 2) != 0) {
            str2 = buttons.style;
        }
        return buttons.copy(str, str2);
    }

    @D60.l
    public final java.lang.String component1() {
        return this.title;
    }

    @D60.l
    public final java.lang.String component2() {
        return this.style;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.Buttons copy(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "title");
        kotlin.jvm.internal.K.p(str2, "style");
        return new com.mihoyo.hyperion.web2.bean.Buttons(str, str2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.Buttons)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.Buttons buttons = (com.mihoyo.hyperion.web2.bean.Buttons) obj;
        return kotlin.jvm.internal.K.g(this.title, buttons.title) && kotlin.jvm.internal.K.g(this.style, buttons.style);
    }

    @D60.l
    public final java.lang.String getStyle() {
        return this.style;
    }

    @D60.l
    public final java.lang.String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.style.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "Buttons(title=" + this.title + ", style=" + this.style + ")";
    }

    public Buttons(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "title");
        kotlin.jvm.internal.K.p(str2, "style");
        this.title = str;
        this.style = str2;
    }

    public /* synthetic */ Buttons(java.lang.String str, java.lang.String str2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
