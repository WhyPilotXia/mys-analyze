package Us;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class a {
    public static final int c = 8;

    @com.google.gson.annotations.SerializedName("user_push_system_v2")
    @D60.l
    public final Us.a.b a;

    @com.google.gson.annotations.SerializedName("list")
    @D60.l
    public final java.util.List<Us.a.C0072a> b;

    @x0.v(parameters = 0)
    /* renamed from: Us.a$a, reason: collision with other inner class name */
    public static final class C0072a {
        public static final int h = 8;

        @com.google.gson.annotations.SerializedName("game_id")
        @D60.l
        public final java.lang.String a;

        @com.google.gson.annotations.SerializedName("image")
        @D60.l
        public final java.lang.String b;

        @com.google.gson.annotations.SerializedName("main_title")
        @D60.l
        public final java.lang.String c;

        @com.google.gson.annotations.SerializedName("remain_time")
        @D60.l
        public final java.lang.String d;

        @com.google.gson.annotations.SerializedName("sub_title")
        @D60.l
        public final java.lang.String e;
        public int f;
        public boolean g;

        public C0072a() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ Us.a.C0072a g(Us.a.C0072a c0072a, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = c0072a.a;
            }
            if ((i & 2) != 0) {
                str2 = c0072a.b;
            }
            java.lang.String str6 = str2;
            if ((i & 4) != 0) {
                str3 = c0072a.c;
            }
            java.lang.String str7 = str3;
            if ((i & 8) != 0) {
                str4 = c0072a.d;
            }
            java.lang.String str8 = str4;
            if ((i & 16) != 0) {
                str5 = c0072a.e;
            }
            return c0072a.f(str, str6, str7, str8, str5);
        }

        @D60.l
        public final java.lang.String a() {
            return this.a;
        }

        @D60.l
        public final java.lang.String b() {
            return this.b;
        }

        @D60.l
        public final java.lang.String c() {
            return this.c;
        }

        @D60.l
        public final java.lang.String d() {
            return this.d;
        }

        @D60.l
        public final java.lang.String e() {
            return this.e;
        }

        public boolean equals(@D60.m java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Us.a.C0072a)) {
                return false;
            }
            Us.a.C0072a c0072a = (Us.a.C0072a) obj;
            return kotlin.jvm.internal.K.g(this.a, c0072a.a) && kotlin.jvm.internal.K.g(this.b, c0072a.b) && kotlin.jvm.internal.K.g(this.c, c0072a.c) && kotlin.jvm.internal.K.g(this.d, c0072a.d) && kotlin.jvm.internal.K.g(this.e, c0072a.e);
        }

        @D60.l
        public final Us.a.C0072a f(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5) {
            kotlin.jvm.internal.K.p(str, "gameId");
            kotlin.jvm.internal.K.p(str2, "image");
            kotlin.jvm.internal.K.p(str3, "mainTitle");
            kotlin.jvm.internal.K.p(str4, "remainTime");
            kotlin.jvm.internal.K.p(str5, "subTitle");
            return new Us.a.C0072a(str, str2, str3, str4, str5);
        }

        @D60.l
        public final java.lang.String h() {
            return this.a;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
        }

        @D60.l
        public final java.lang.String i() {
            return this.b;
        }

        public final int j() {
            return this.f;
        }

        @D60.l
        public final java.lang.String k() {
            return this.c;
        }

        @D60.l
        public final java.lang.String l() {
            return this.d;
        }

        @D60.l
        public final java.lang.Object m() {
            int i = this.f;
            return i != 0 ? java.lang.Integer.valueOf(i) : this.b;
        }

        @D60.l
        public final java.lang.String n() {
            return this.e;
        }

        public final boolean o() {
            return this.g;
        }

        public final void p(int i) {
            this.f = i;
        }

        public final void q(boolean z) {
            this.g = z;
        }

        @D60.l
        public java.lang.String toString() {
            return "PushSettingsItem(gameId=" + this.a + ", image=" + this.b + ", mainTitle=" + this.c + ", remainTime=" + this.d + ", subTitle=" + this.e + ")";
        }

        public C0072a(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5) {
            kotlin.jvm.internal.K.p(str, "gameId");
            kotlin.jvm.internal.K.p(str2, "image");
            kotlin.jvm.internal.K.p(str3, "mainTitle");
            kotlin.jvm.internal.K.p(str4, "remainTime");
            kotlin.jvm.internal.K.p(str5, "subTitle");
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
        }

        public /* synthetic */ C0072a(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES;
        private static final /* synthetic */ Us.a.b[] $VALUES;
        public static final Us.a.b OPTION_ALL = new Us.a.b("OPTION_ALL", 0);
        public static final Us.a.b OPTION_CLOSED = new Us.a.b("OPTION_CLOSED", 1);
        public static final Us.a.b OPTION_ONLY_IMPORTANT = new Us.a.b("OPTION_ONLY_IMPORTANT", 2);

        private static final /* synthetic */ Us.a.b[] $values() {
            return new Us.a.b[]{OPTION_ALL, OPTION_CLOSED, OPTION_ONLY_IMPORTANT};
        }

        static {
            Us.a.b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = az.b.c(bVarArr$values);
        }

        private b(java.lang.String str, int i) {
        }

        @D60.l
        public static kotlin.enums.EnumEntries<Us.a.b> getEntries() {
            return $ENTRIES;
        }

        public static Us.a.b valueOf(java.lang.String str) {
            return (Us.a.b) java.lang.Enum.valueOf(Us.a.b.class, str);
        }

        public static Us.a.b[] values() {
            return (Us.a.b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Us.a d(Us.a aVar, Us.a.b bVar, java.util.List list, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            bVar = aVar.a;
        }
        if ((i & 2) != 0) {
            list = aVar.b;
        }
        return aVar.c(bVar, list);
    }

    @D60.l
    public final Us.a.b a() {
        return this.a;
    }

    @D60.l
    public final java.util.List<Us.a.C0072a> b() {
        return this.b;
    }

    @D60.l
    public final Us.a c(@D60.l Us.a.b bVar, @D60.l java.util.List<Us.a.C0072a> list) {
        kotlin.jvm.internal.K.p(bVar, "userPushSystemV2");
        kotlin.jvm.internal.K.p(list, "pushSettingsList");
        return new Us.a(bVar, list);
    }

    @D60.l
    public final java.util.List<Us.a.C0072a> e() {
        return this.b;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Us.a)) {
            return false;
        }
        Us.a aVar = (Us.a) obj;
        return this.a == aVar.a && kotlin.jvm.internal.K.g(this.b, aVar.b);
    }

    @D60.l
    public final Us.a.b f() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "PushSettingsInfo(userPushSystemV2=" + this.a + ", pushSettingsList=" + this.b + ")";
    }

    public a(@D60.l Us.a.b bVar, @D60.l java.util.List<Us.a.C0072a> list) {
        kotlin.jvm.internal.K.p(bVar, "userPushSystemV2");
        kotlin.jvm.internal.K.p(list, "pushSettingsList");
        this.a = bVar;
        this.b = list;
    }

    public /* synthetic */ a(Us.a.b bVar, java.util.List list, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Us.a.b.OPTION_ALL : bVar, (i & 2) != 0 ? Ny.H.H() : list);
    }
}
