package Sr;

@x0.v(parameters = 1)
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class d {
    public static final int h = 0;
    public final boolean a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.lang.String c;

    @D60.l
    public final java.lang.String d;

    @D60.l
    public final java.lang.String e;

    @D60.l
    public final java.lang.String f;

    @D60.l
    public final java.lang.String g;

    public d(boolean z, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6) {
        kotlin.jvm.internal.K.p(str, "appVersion");
        kotlin.jvm.internal.K.p(str2, "appId");
        kotlin.jvm.internal.K.p(str3, "appName");
        kotlin.jvm.internal.K.p(str4, "licenseUri");
        kotlin.jvm.internal.K.p(str5, "appChannel");
        kotlin.jvm.internal.K.p(str6, "userId");
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public static /* synthetic */ Sr.d i(Sr.d dVar, boolean z, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = dVar.a;
        }
        if ((i & 2) != 0) {
            str = dVar.b;
        }
        java.lang.String str7 = str;
        if ((i & 4) != 0) {
            str2 = dVar.c;
        }
        java.lang.String str8 = str2;
        if ((i & 8) != 0) {
            str3 = dVar.d;
        }
        java.lang.String str9 = str3;
        if ((i & 16) != 0) {
            str4 = dVar.e;
        }
        java.lang.String str10 = str4;
        if ((i & 32) != 0) {
            str5 = dVar.f;
        }
        java.lang.String str11 = str5;
        if ((i & 64) != 0) {
            str6 = dVar.g;
        }
        return dVar.h(z, str7, str8, str9, str10, str11, str6);
    }

    public final boolean a() {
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
        if (!(obj instanceof Sr.d)) {
            return false;
        }
        Sr.d dVar = (Sr.d) obj;
        return this.a == dVar.a && kotlin.jvm.internal.K.g(this.b, dVar.b) && kotlin.jvm.internal.K.g(this.c, dVar.c) && kotlin.jvm.internal.K.g(this.d, dVar.d) && kotlin.jvm.internal.K.g(this.e, dVar.e) && kotlin.jvm.internal.K.g(this.f, dVar.f) && kotlin.jvm.internal.K.g(this.g, dVar.g);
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
    public final Sr.d h(boolean z, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, @D60.l java.lang.String str4, @D60.l java.lang.String str5, @D60.l java.lang.String str6) {
        kotlin.jvm.internal.K.p(str, "appVersion");
        kotlin.jvm.internal.K.p(str2, "appId");
        kotlin.jvm.internal.K.p(str3, "appName");
        kotlin.jvm.internal.K.p(str4, "licenseUri");
        kotlin.jvm.internal.K.p(str5, "appChannel");
        kotlin.jvm.internal.K.p(str6, "userId");
        return new Sr.d(z, str, str2, str3, str4, str5, str6);
    }

    public int hashCode() {
        return (((((((((((java.lang.Boolean.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    @D60.l
    public final java.lang.String j() {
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
    public final java.lang.String m() {
        return this.b;
    }

    @D60.l
    public final java.lang.String n() {
        return this.e;
    }

    @D60.l
    public final java.lang.String o() {
        return this.g;
    }

    public final boolean p() {
        return this.a;
    }

    @D60.l
    public java.lang.String toString() {
        return "PlayerInitParams(isDebug=" + this.a + ", appVersion=" + this.b + ", appId=" + this.c + ", appName=" + this.d + ", licenseUri=" + this.e + ", appChannel=" + this.f + ", userId=" + this.g + ")";
    }
}
