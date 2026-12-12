package tt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e {

    @D60.l
    public final java.util.Set<tt.f> a;

    @D60.l
    public final yt.o b;

    public e(@D60.l java.util.Set<tt.f> set, @D60.l yt.o oVar) {
        kotlin.jvm.internal.K.p(set, "segmentNodes");
        kotlin.jvm.internal.K.p(oVar, "routeMeta");
        this.a = set;
        this.b = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ tt.e d(tt.e eVar, java.util.Set set, yt.o oVar, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            set = eVar.a;
        }
        if ((i & 2) != 0) {
            oVar = eVar.b;
        }
        return eVar.c(set, oVar);
    }

    @D60.l
    public final java.util.Set<tt.f> a() {
        return this.a;
    }

    @D60.l
    public final yt.o b() {
        return this.b;
    }

    @D60.l
    public final tt.e c(@D60.l java.util.Set<tt.f> set, @D60.l yt.o oVar) {
        kotlin.jvm.internal.K.p(set, "segmentNodes");
        kotlin.jvm.internal.K.p(oVar, "routeMeta");
        return new tt.e(set, oVar);
    }

    @D60.l
    public final yt.o e() {
        return this.b;
    }

    public boolean equals(@D60.m java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt.e)) {
            return false;
        }
        tt.e eVar = (tt.e) obj;
        return kotlin.jvm.internal.K.g(this.a, eVar.a) && kotlin.jvm.internal.K.g(this.b, eVar.b);
    }

    @D60.l
    public final java.util.Set<tt.f> f() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @D60.l
    public java.lang.String toString() {
        return "RouteRule(segmentNodes=" + this.a + ", routeMeta=" + this.b + ')';
    }
}
