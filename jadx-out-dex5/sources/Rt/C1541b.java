package rt;

/* renamed from: rt.b, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C1541b implements yt.l.a {

    @D60.l
    public final java.util.List<yt.l> a;
    public final int b;

    @D60.l
    public final android.content.Context c;

    @D60.l
    public final yt.d d;

    @D60.l
    public final yt.o e;

    /* JADX WARN: Multi-variable type inference failed */
    public C1541b(@D60.l java.util.List<? extends yt.l> list, int i, @D60.l android.content.Context context, @D60.l yt.d dVar, @D60.l yt.o oVar) {
        kotlin.jvm.internal.K.p(list, "interceptors");
        kotlin.jvm.internal.K.p(context, "context");
        kotlin.jvm.internal.K.p(dVar, "routeRequest");
        kotlin.jvm.internal.K.p(oVar, "routeMeta");
        this.a = list;
        this.b = i;
        this.c = context;
        this.d = dVar;
        this.e = oVar;
    }

    @Override // yt.l.a
    @D60.l
    public yt.d a() {
        return this.d;
    }

    @Override // yt.l.a
    @D60.l
    public yt.o b() {
        return this.e;
    }

    @Override // yt.l.a
    @D60.m
    public java.lang.Object c(@D60.l yt.d dVar, @D60.l Wy.f<? super yt.e> fVar) {
        return d().a(new rt.C1541b(this.a, this.b + 1, getContext(), dVar, b()), fVar);
    }

    public final yt.l d() {
        return this.a.get(this.b);
    }

    @Override // yt.l.a
    @D60.l
    public android.content.Context getContext() {
        return this.c;
    }
}
