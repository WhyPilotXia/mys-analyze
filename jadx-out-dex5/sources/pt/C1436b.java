package pt;

/* renamed from: pt.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1436b {

    @D60.l
    public final java.lang.String a;

    @D60.l
    public final java.lang.String b;

    public C1436b(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "originUrl");
        kotlin.jvm.internal.K.p(str2, "downgradeUrl");
        this.a = str;
        this.b = str2;
    }

    public static /* synthetic */ pt.C1436b d(pt.C1436b c1436b, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = c1436b.a;
        }
        if ((i & 2) != 0) {
            str2 = c1436b.b;
        }
        return c1436b.c(str, str2);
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
    public final pt.C1436b c(@D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(str, "originUrl");
        kotlin.jvm.internal.K.p(str2, "downgradeUrl");
        return new pt.C1436b(str, str2);
    }

    @D60.l
    public final java.lang.String e() {
        return this.b;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pt.C1436b)) {
            return false;
        }
        pt.C1436b c1436b = (pt.C1436b) obj;
        return kotlin.jvm.internal.K.g(this.a, c1436b.a) && kotlin.jvm.internal.K.g(this.b, c1436b.b);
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
        return "RouteDowngradeItem(originUrl=" + this.a + ", downgradeUrl=" + this.b + ')';
    }
}
