package ms;

@x0.v(parameters = 1)
@kotlin.jvm.internal.r0({"SMAP\nVillaAvatarState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VillaAvatarState.kt\ncom/mihoyo/hyperion/villa/VillaAvatarStateInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {
    public static final int h = 0;

    @com.google.gson.annotations.SerializedName("status_id")
    @D60.l
    public final java.lang.String a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.lang.String c;
    public final long d;

    @com.google.gson.annotations.SerializedName("custom_name")
    @D60.l
    public final java.lang.String e;

    @com.google.gson.annotations.SerializedName("start_action_id")
    @D60.l
    public final java.lang.String f;

    @com.google.gson.annotations.SerializedName("status_action_id")
    @D60.l
    public final java.lang.String g;

    public e() {
        this(null, null, null, 0L, null, null, null, 127, null);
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

    public final long d() {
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
        if (!(obj instanceof ms.e)) {
            return false;
        }
        ms.e eVar = (ms.e) obj;
        return kotlin.jvm.internal.K.g(this.a, eVar.a) && kotlin.jvm.internal.K.g(this.b, eVar.b) && kotlin.jvm.internal.K.g(this.c, eVar.c) && this.d == eVar.d && kotlin.jvm.internal.K.g(this.e, eVar.e) && kotlin.jvm.internal.K.g(this.f, eVar.f) && kotlin.jvm.internal.K.g(this.g, eVar.g);
    }

    @D60.l
    public final java.lang.String f() {
        return this.f;
    }

    @D60.l
    public final java.lang.String g() {
        return this.g;
    }

    @D60.l
    public final ms.e h(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, long j, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6) {
        kotlin.jvm.internal.K.p(str, "id");
        kotlin.jvm.internal.K.p(str2, "name");
        kotlin.jvm.internal.K.p(str3, "icon");
        kotlin.jvm.internal.K.p(str4, "customName");
        kotlin.jvm.internal.K.p(str5, "startActionId");
        kotlin.jvm.internal.K.p(str6, "avatarActionId");
        return new ms.e(str, str2, str3, j, str4, str5, str6);
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + java.lang.Long.hashCode(this.d)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    @D60.l
    public final java.lang.String j() {
        return this.g;
    }

    @D60.l
    public final java.lang.String k() {
        return this.e;
    }

    @D60.l
    public final java.lang.String l() {
        return m(this.b, this.e);
    }

    @D60.l
    public final java.lang.String m(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(str2, "customName");
        return str2.length() == 0 ? str : str2;
    }

    public final long n() {
        return this.d;
    }

    @D60.l
    public final java.lang.String o() {
        return this.c;
    }

    @D60.l
    public final java.lang.String p() {
        return this.a;
    }

    @D60.l
    public final java.lang.String q() {
        return this.b;
    }

    @D60.l
    public final java.lang.String r() {
        return this.f;
    }

    public final boolean s() {
        return t(this.d);
    }

    public final boolean t(long j) {
        return j > java.lang.System.currentTimeMillis() / ((long) 1000);
    }

    @D60.l
    public java.lang.String toString() {
        return "VillaAvatarStateInfo(id=" + this.a + ", name=" + this.b + ", icon=" + this.c + ", expiration=" + this.d + ", customName=" + this.e + ", startActionId=" + this.f + ", avatarActionId=" + this.g + ")";
    }

    public e(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, long j, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6) {
        kotlin.jvm.internal.K.p(str, "id");
        kotlin.jvm.internal.K.p(str2, "name");
        kotlin.jvm.internal.K.p(str3, "icon");
        kotlin.jvm.internal.K.p(str4, "customName");
        kotlin.jvm.internal.K.p(str5, "startActionId");
        kotlin.jvm.internal.K.p(str6, "avatarActionId");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public /* synthetic */ e(java.lang.String str, java.lang.String str2, java.lang.String str3, long j, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) == 0 ? str6 : "");
    }
}
