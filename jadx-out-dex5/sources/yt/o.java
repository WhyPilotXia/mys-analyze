package yt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class o {

    @D60.l
    public final java.util.List<java.lang.String> a;

    @D60.l
    public final java.lang.String b;

    @D60.l
    public final java.lang.String c;

    @D60.l
    public final java.lang.Class<?> d;

    @D60.l
    public final java.util.List<yt.l> e;

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> f;

    @D60.l
    public final yt.i g;

    /* JADX WARN: Multi-variable type inference failed */
    public o(@D60.l java.util.List<java.lang.String> list, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.Class<?> cls, @D60.l java.util.List<? extends yt.l> list2, @D60.l java.util.HashMap<java.lang.String, java.lang.String> map, @D60.l yt.i iVar) {
        kotlin.jvm.internal.K.p(list, "routePaths");
        kotlin.jvm.internal.K.p(str, "routeName");
        kotlin.jvm.internal.K.p(str2, "desc");
        kotlin.jvm.internal.K.p(cls, "instance");
        kotlin.jvm.internal.K.p(list2, "interceptors");
        kotlin.jvm.internal.K.p(map, "extra");
        kotlin.jvm.internal.K.p(iVar, "downgradeParamsResolver");
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = cls;
        this.e = list2;
        this.f = map;
        this.g = iVar;
    }

    public static /* synthetic */ yt.o i(yt.o oVar, java.util.List list, java.lang.String str, java.lang.String str2, java.lang.Class cls, java.util.List list2, java.util.HashMap map, yt.i iVar, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            list = oVar.a;
        }
        if ((i & 2) != 0) {
            str = oVar.b;
        }
        java.lang.String str3 = str;
        if ((i & 4) != 0) {
            str2 = oVar.c;
        }
        java.lang.String str4 = str2;
        if ((i & 8) != 0) {
            cls = oVar.d;
        }
        java.lang.Class cls2 = cls;
        if ((i & 16) != 0) {
            list2 = oVar.e;
        }
        java.util.List list3 = list2;
        if ((i & 32) != 0) {
            map = oVar.f;
        }
        java.util.HashMap map2 = map;
        if ((i & 64) != 0) {
            iVar = oVar.g;
        }
        return oVar.h(list, str3, str4, cls2, list3, map2, iVar);
    }

    @D60.l
    public final java.util.List<java.lang.String> a() {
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
    public final java.lang.Class<?> d() {
        return this.d;
    }

    @D60.l
    public final java.util.List<yt.l> e() {
        return this.e;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt.o)) {
            return false;
        }
        yt.o oVar = (yt.o) obj;
        return kotlin.jvm.internal.K.g(this.a, oVar.a) && kotlin.jvm.internal.K.g(this.b, oVar.b) && kotlin.jvm.internal.K.g(this.c, oVar.c) && kotlin.jvm.internal.K.g(this.d, oVar.d) && kotlin.jvm.internal.K.g(this.e, oVar.e) && kotlin.jvm.internal.K.g(this.f, oVar.f) && kotlin.jvm.internal.K.g(this.g, oVar.g);
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> f() {
        return this.f;
    }

    @D60.l
    public final yt.i g() {
        return this.g;
    }

    @D60.l
    public final yt.o h(@D60.l java.util.List<java.lang.String> list, @D60.l java.lang.String str, @D60.l java.lang.String str2, @D60.l java.lang.Class<?> cls, @D60.l java.util.List<? extends yt.l> list2, @D60.l java.util.HashMap<java.lang.String, java.lang.String> map, @D60.l yt.i iVar) {
        kotlin.jvm.internal.K.p(list, "routePaths");
        kotlin.jvm.internal.K.p(str, "routeName");
        kotlin.jvm.internal.K.p(str2, "desc");
        kotlin.jvm.internal.K.p(cls, "instance");
        kotlin.jvm.internal.K.p(list2, "interceptors");
        kotlin.jvm.internal.K.p(map, "extra");
        kotlin.jvm.internal.K.p(iVar, "downgradeParamsResolver");
        return new yt.o(list, str, str2, cls, list2, map, iVar);
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    @D60.l
    public final java.lang.String j() {
        return this.c;
    }

    @D60.l
    public final yt.i k() {
        return this.g;
    }

    @D60.l
    public final java.util.HashMap<java.lang.String, java.lang.String> l() {
        return this.f;
    }

    @D60.l
    public final java.lang.Class<?> m() {
        return this.d;
    }

    @D60.l
    public final java.util.List<yt.l> n() {
        return this.e;
    }

    @D60.l
    public final java.lang.String o() {
        return this.b;
    }

    @D60.l
    public final java.util.List<java.lang.String> p() {
        return this.a;
    }

    @D60.l
    public java.lang.String toString() {
        return "RouteMeta(routePaths=" + this.a + ", routeName=" + this.b + ", desc=" + this.c + ", instance=" + this.d + ", interceptors=" + this.e + ", extra=" + this.f + ", downgradeParamsResolver=" + this.g + ')';
    }
}
