package com.mihoyo.hyperion.web2.bean;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class NavigationBar {
    public static final int $stable = 8;

    @D60.m
    private java.lang.String backgroundColor;

    @D60.m
    private java.lang.Boolean showBorder;

    @D60.m
    private java.lang.String tintColor;

    public NavigationBar() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ com.mihoyo.hyperion.web2.bean.NavigationBar copy$default(com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar, java.lang.String str, java.lang.String str2, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = navigationBar.backgroundColor;
        }
        if ((i & 2) != 0) {
            str2 = navigationBar.tintColor;
        }
        if ((i & 4) != 0) {
            bool = navigationBar.showBorder;
        }
        return navigationBar.copy(str, str2, bool);
    }

    @D60.m
    public final java.lang.String component1() {
        return this.backgroundColor;
    }

    @D60.m
    public final java.lang.String component2() {
        return this.tintColor;
    }

    @D60.m
    public final java.lang.Boolean component3() {
        return this.showBorder;
    }

    @D60.l
    public final com.mihoyo.hyperion.web2.bean.NavigationBar copy(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.Boolean bool) {
        return new com.mihoyo.hyperion.web2.bean.NavigationBar(str, str2, bool);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.mihoyo.hyperion.web2.bean.NavigationBar)) {
            return false;
        }
        com.mihoyo.hyperion.web2.bean.NavigationBar navigationBar = (com.mihoyo.hyperion.web2.bean.NavigationBar) obj;
        return kotlin.jvm.internal.K.g(this.backgroundColor, navigationBar.backgroundColor) && kotlin.jvm.internal.K.g(this.tintColor, navigationBar.tintColor) && kotlin.jvm.internal.K.g(this.showBorder, navigationBar.showBorder);
    }

    @D60.m
    public final java.lang.String getBackgroundColor() {
        return this.backgroundColor;
    }

    @D60.m
    public final java.lang.Boolean getShowBorder() {
        return this.showBorder;
    }

    @D60.m
    public final java.lang.String getTintColor() {
        return this.tintColor;
    }

    public int hashCode() {
        java.lang.String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.tintColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.Boolean bool = this.showBorder;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setBackgroundColor(@D60.m java.lang.String str) {
        this.backgroundColor = str;
    }

    public final void setShowBorder(@D60.m java.lang.Boolean bool) {
        this.showBorder = bool;
    }

    public final void setTintColor(@D60.m java.lang.String str) {
        this.tintColor = str;
    }

    @D60.l
    public java.lang.String toString() {
        return "NavigationBar(backgroundColor=" + this.backgroundColor + ", tintColor=" + this.tintColor + ", showBorder=" + this.showBorder + ")";
    }

    public NavigationBar(@D60.m java.lang.String str, @D60.m java.lang.String str2, @D60.m java.lang.Boolean bool) {
        this.backgroundColor = str;
        this.tintColor = str2;
        this.showBorder = bool;
    }

    public /* synthetic */ NavigationBar(java.lang.String str, java.lang.String str2, java.lang.Boolean bool, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool);
    }
}
