package Jr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class j {
    public static final int c = 0;

    @D60.l
    public final java.lang.String a;

    @D60.l
    public final java.lang.String b;

    /* JADX WARN: Illegal instructions before constructor call */
    public j() {
        java.lang.String str = null;
        this(str, str, 3, str);
    }

    @D60.l
    public final java.lang.String a() {
        return this.b;
    }

    @D60.l
    public final java.lang.String b() {
        return this.a;
    }

    public j(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "url");
        kotlin.jvm.internal.K.p(str2, "title");
        this.a = str;
        this.b = str2;
    }

    public /* synthetic */ j(java.lang.String str, java.lang.String str2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
