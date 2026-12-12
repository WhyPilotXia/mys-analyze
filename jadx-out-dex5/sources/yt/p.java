package yt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class p {

    @D60.l
    public final java.lang.Class<?> a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.lang.String c;

    public p(@D60.l java.lang.Class<?> cls, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(cls, "instance");
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(str2, "desc");
        this.a = cls;
        this.b = str;
        this.c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ yt.p e(yt.p pVar, java.lang.Class cls, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            cls = pVar.a;
        }
        if ((i & 2) != 0) {
            str = pVar.b;
        }
        if ((i & 4) != 0) {
            str2 = pVar.c;
        }
        return pVar.d(cls, str, str2);
    }

    @D60.l
    public final java.lang.Class<?> a() {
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
    public final yt.p d(@D60.l java.lang.Class<?> cls, @D60.l java.lang.String str, @D60.l java.lang.String str2) {
        kotlin.jvm.internal.K.p(cls, "instance");
        kotlin.jvm.internal.K.p(str, "name");
        kotlin.jvm.internal.K.p(str2, "desc");
        return new yt.p(cls, str, str2);
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt.p)) {
            return false;
        }
        yt.p pVar = (yt.p) obj;
        return kotlin.jvm.internal.K.g(this.a, pVar.a) && kotlin.jvm.internal.K.g(this.b, pVar.b) && kotlin.jvm.internal.K.g(this.c, pVar.c);
    }

    @D60.l
    public final java.lang.String f() {
        return this.c;
    }

    @D60.l
    public final java.lang.Class<?> g() {
        return this.a;
    }

    @D60.l
    public final java.lang.String h() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "ServiceMeta(instance=" + this.a + ", name=" + this.b + ", desc=" + this.c + ')';
    }
}
