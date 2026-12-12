package ms;

@x0.v(parameters = 0)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class k {
    public static final int f = 8;

    @com.google.gson.annotations.SerializedName("host_origin")
    @D60.l
    public final java.lang.String a;

    @com.google.gson.annotations.SerializedName("url_regexp")
    @D60.l
    public final java.lang.String b;

    @com.google.gson.annotations.SerializedName("is_not_parsed")
    public final boolean c;

    @com.google.gson.annotations.SerializedName("is_internal_link")
    public final boolean d;

    @D60.m
    public java.util.regex.Pattern e;

    public k(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, boolean z2) {
        kotlin.jvm.internal.K.p(str, "hostOrigin");
        kotlin.jvm.internal.K.p(str2, "urlRegexp");
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
    }

    public static /* synthetic */ ms.k f(ms.k kVar, java.lang.String str, java.lang.String str2, boolean z, boolean z2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = kVar.a;
        }
        if ((i & 2) != 0) {
            str2 = kVar.b;
        }
        if ((i & 4) != 0) {
            z = kVar.c;
        }
        if ((i & 8) != 0) {
            z2 = kVar.d;
        }
        return kVar.e(str, str2, z, z2);
    }

    @D60.l
    public final java.lang.String a() {
        return this.a;
    }

    @D60.l
    public final java.lang.String b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    @D60.l
    public final ms.k e(@D60.l java.lang.String str, @D60.l java.lang.String str2, boolean z, boolean z2) {
        kotlin.jvm.internal.K.p(str, "hostOrigin");
        kotlin.jvm.internal.K.p(str2, "urlRegexp");
        return new ms.k(str, str2, z, z2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ms.k)) {
            return false;
        }
        ms.k kVar = (ms.k) obj;
        return kotlin.jvm.internal.K.g(this.a, kVar.a) && kotlin.jvm.internal.K.g(this.b, kVar.b) && this.c == kVar.c && this.d == kVar.d;
    }

    @D60.l
    public final java.lang.String g() {
        return this.a;
    }

    @D60.m
    public final java.util.regex.Pattern h() {
        return this.e;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + java.lang.Boolean.hashCode(this.c)) * 31) + java.lang.Boolean.hashCode(this.d);
    }

    @D60.l
    public final java.lang.String i() {
        return this.b;
    }

    public final boolean j() {
        return this.d;
    }

    public final boolean k() {
        return this.c;
    }

    public final void l(@D60.m java.util.regex.Pattern pattern) {
        this.e = pattern;
    }

    @D60.l
    public java.lang.String toString() {
        return "WhiteListBean(hostOrigin=" + this.a + ", urlRegexp=" + this.b + ", isNotParsed=" + this.c + ", isInternalLink=" + this.d + ")";
    }

    public /* synthetic */ k(java.lang.String str, java.lang.String str2, boolean z, boolean z2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, (i & 8) != 0 ? false : z2);
    }
}
