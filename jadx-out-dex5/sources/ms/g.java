package ms;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g extends com.mihoyo.hyperion.emoticon.entities.EmoticonInfo implements gp.a, ms.h {
    public static final int b = 0;

    @com.google.gson.annotations.SerializedName("sort_order")
    public final int a;

    public g() {
        this(null, null, null, null, 0L, 0, 63, null);
    }

    public final int a() {
        return this.a;
    }

    @D60.l
    public java.lang.String getLabel() {
        return getDescribeText();
    }

    public /* synthetic */ g(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) == 0 ? str4 : "", (i2 & 16) != 0 ? 0L : j, (i2 & 32) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.m java.lang.String str4, long j, int i) {
        super(str, str3, str2, str4, j, false, (java.lang.String) null, (com.mihoyo.hyperion.emoticon.entities.CustomEmoticonExtInfo) null, 0L, (java.util.ArrayList) null, false, 0, (java.lang.String) null, (java.lang.String) null, (java.lang.String) null, 32736, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        kotlin.jvm.internal.K.p(str, "id");
        kotlin.jvm.internal.K.p(str2, "name");
        kotlin.jvm.internal.K.p(str3, "icon");
        this.a = i;
    }
}
