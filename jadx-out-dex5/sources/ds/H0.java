package ds;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class H0 {
    public static final int c = com.mihoyo.hyperion.user.entities.AvatarExt.$stable;

    @D60.l
    public final java.lang.String a;

    @D60.l
    public final com.mihoyo.hyperion.user.entities.AvatarExt b;

    /* JADX WARN: Illegal instructions before constructor call */
    public H0() {
        java.lang.String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ ds.H0 d(ds.H0 h0, java.lang.String str, com.mihoyo.hyperion.user.entities.AvatarExt avatarExt, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = h0.a;
        }
        if ((i & 2) != 0) {
            avatarExt = h0.b;
        }
        return h0.c(str, avatarExt);
    }

    @D60.l
    public final java.lang.String a() {
        return this.a;
    }

    @D60.l
    public final com.mihoyo.hyperion.user.entities.AvatarExt b() {
        return this.b;
    }

    @D60.l
    public final ds.H0 c(@D60.l java.lang.String str, @D60.l com.mihoyo.hyperion.user.entities.AvatarExt avatarExt) {
        kotlin.jvm.internal.K.p(str, "staticAvatarUrl");
        kotlin.jvm.internal.K.p(avatarExt, "avatarInfo");
        return new ds.H0(str, avatarExt);
    }

    @D60.l
    public final com.mihoyo.hyperion.user.entities.AvatarExt e() {
        return this.b;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ds.H0)) {
            return false;
        }
        ds.H0 h0 = (ds.H0) obj;
        return kotlin.jvm.internal.K.g(this.a, h0.a) && kotlin.jvm.internal.K.g(this.b, h0.b);
    }

    @D60.l
    public final java.lang.String f() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "UserAvatarUrlDataBean(staticAvatarUrl=" + this.a + ", avatarInfo=" + this.b + ")";
    }

    public H0(@D60.l java.lang.String str, @D60.l com.mihoyo.hyperion.user.entities.AvatarExt avatarExt) {
        kotlin.jvm.internal.K.p(str, "staticAvatarUrl");
        kotlin.jvm.internal.K.p(avatarExt, "avatarInfo");
        this.a = str;
        this.b = avatarExt;
    }

    public /* synthetic */ H0(java.lang.String str, com.mihoyo.hyperion.user.entities.AvatarExt avatarExt, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new com.mihoyo.hyperion.user.entities.AvatarExt((java.lang.String) null, 0, (java.util.List) null, (java.util.List) null, 15, (kotlin.jvm.internal.DefaultConstructorMarker) null) : avatarExt);
    }
}
