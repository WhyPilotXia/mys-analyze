package js;

@x0.v(parameters = 0)
/* renamed from: js.f, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1066f {
    public static final int e = com.mihoyo.hyperion.user.entities.CommonUserInfo.$stable;

    @D60.l
    public final com.mihoyo.hyperion.user.entities.CommonUserInfo a;

    @D60.l
    public final java.lang.String b;
    public final boolean c;

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> d;

    public C1066f(@D60.l com.mihoyo.hyperion.user.entities.CommonUserInfo commonUserInfo, @D60.l java.lang.String str, boolean z, @D60.l kotlin.jvm.functions.Function0<Ky.N0> function0) {
        kotlin.jvm.internal.K.p(commonUserInfo, "userInfo");
        kotlin.jvm.internal.K.p(str, "postStatusStr");
        kotlin.jvm.internal.K.p(function0, "userInfoClickCallback");
        this.a = commonUserInfo;
        this.b = str;
        this.c = z;
        this.d = function0;
    }

    @D60.l
    public final java.lang.String a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    @D60.l
    public final com.mihoyo.hyperion.user.entities.CommonUserInfo c() {
        return this.a;
    }

    @D60.l
    public final kotlin.jvm.functions.Function0<Ky.N0> d() {
        return this.d;
    }
}
