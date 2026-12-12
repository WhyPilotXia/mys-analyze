package Bt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class b {

    @D60.l
    public final java.lang.String a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.lang.String c;
    public final int d;

    @D60.l
    public final java.lang.String e;

    public b(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, int i, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(str, "flagKey");
        kotlin.jvm.internal.K.p(str2, "flagId");
        kotlin.jvm.internal.K.p(str3, "groupKey");
        kotlin.jvm.internal.K.p(str4, "abValue");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = str4;
    }

    public static /* synthetic */ Bt.b g(Bt.b bVar, java.lang.String str, java.lang.String str2, java.lang.String str3, int i, java.lang.String str4, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = bVar.a;
        }
        if ((i2 & 2) != 0) {
            str2 = bVar.b;
        }
        java.lang.String str5 = str2;
        if ((i2 & 4) != 0) {
            str3 = bVar.c;
        }
        java.lang.String str6 = str3;
        if ((i2 & 8) != 0) {
            i = bVar.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str4 = bVar.e;
        }
        return bVar.f(str, str5, str6, i3, str4);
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

    public final int d() {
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
        if (!(obj instanceof Bt.b)) {
            return false;
        }
        Bt.b bVar = (Bt.b) obj;
        return kotlin.jvm.internal.K.g(this.a, bVar.a) && kotlin.jvm.internal.K.g(this.b, bVar.b) && kotlin.jvm.internal.K.g(this.c, bVar.c) && this.d == bVar.d && kotlin.jvm.internal.K.g(this.e, bVar.e);
    }

    @D60.l
    public final Bt.b f(@D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.String str3, int i, @D60.l java.lang.String str4) {
        kotlin.jvm.internal.K.p(str, "flagKey");
        kotlin.jvm.internal.K.p(str2, "flagId");
        kotlin.jvm.internal.K.p(str3, "groupKey");
        kotlin.jvm.internal.K.p(str4, "abValue");
        return new Bt.b(str, str2, str3, i, str4);
    }

    @D60.l
    public final java.lang.String h() {
        return this.e;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + java.lang.Integer.hashCode(this.d)) * 31) + this.e.hashCode();
    }

    @D60.l
    public final java.lang.String i() {
        return this.b;
    }

    @D60.l
    public final java.lang.String j() {
        return this.a;
    }

    public final int k() {
        return this.d;
    }

    @D60.l
    public final java.lang.String l() {
        return this.c;
    }

    @D60.l
    public java.lang.String toString() {
        return "HoYoGroupAssignment(flagKey=" + this.a + ", flagId=" + this.b + ", groupKey=" + this.c + ", groupIndex=" + this.d + ", abValue=" + this.e + ')';
    }
}
