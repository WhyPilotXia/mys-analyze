package is;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class l {
    public static final int f = com.mihoyo.hyperion.user.entities.CommonUserInfo.$stable;

    @D60.l
    public final com.mihoyo.hyperion.user.entities.CommonUserInfo a;

    @D60.l
    public final java.lang.String b;
    public final boolean c;

    @D60.l
    public final java.lang.String d;

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> e;

    public l(@D60.l com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfo, @D60.l java.lang.String str, boolean z, @D60.l java.lang.String str2, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(commonUserInfo, "userInfo");
        kotlin.jvm.internal.K.p(str, "postStatusStr");
        kotlin.jvm.internal.K.p(str2, "timeText");
        kotlin.jvm.internal.K.p(function0, "userInfoClickCallback");
        this.a = commonUserInfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = function0;
    }

    @D60.l
    public final java.lang.String a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    @D60.l
    public final java.lang.String c() {
        return this.d;
    }

    @D60.l
    public final com.mihoyo.hyperion.user.entities.CommonUserInfo d() {
        return this.a;
    }

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> e() {
        return this.e;
    }
}
