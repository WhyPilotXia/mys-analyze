package Xs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class e implements com.bumptech.glide.load.data.d<java.io.InputStream> {

    @D60.l
    public final com.bumptech.glide.load.data.d<java.io.InputStream> a;

    @D60.l
    public final Xs.h b;

    public static final class a implements com.bumptech.glide.load.data.d.a<java.io.InputStream> {
        public final /* synthetic */ com.bumptech.glide.load.data.d.a<? super java.io.InputStream> b;

        public a(com.bumptech.glide.load.data.d.a<? super java.io.InputStream> aVar) {
            this.b = aVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void d(java.io.InputStream inputStream) {
            Xs.e.this.f().s(true, null);
            this.b.d(inputStream);
        }

        public void e(java.lang.Exception exc) {
            kotlin.jvm.internal.K.p(exc, "e");
            Xs.e.this.f().s(false, exc);
            this.b.e(exc);
        }
    }

    public e(@D60.l com.bumptech.glide.load.data.d<java.io.InputStream> dVar, @D60.l Xs.h hVar) {
        kotlin.jvm.internal.K.p(dVar, "fetch");
        kotlin.jvm.internal.K.p(hVar, "RNImageUrl");
        this.a = dVar;
        this.b = hVar;
    }

    public static final Ky.N0 g(Xs.e eVar, Q10.G g) {
        kotlin.jvm.internal.K.p(g, "it");
        Xs.h hVar = eVar.b;
        java.lang.String str = (java.lang.String) Ny.S.J2(g.o0("Content-Type"));
        if (str == null) {
            str = "";
        }
        hVar.u(str);
        eVar.b.v(i(eVar, (java.lang.String) Ny.S.J2(g.o0("Content-Length")), 0L, 1, null));
        return Ky.N0.a;
    }

    public static /* synthetic */ long i(Xs.e eVar, java.lang.String str, long j, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        return eVar.h(str, j);
    }

    @D60.l
    public java.lang.Class<java.io.InputStream> a() {
        java.lang.Class<java.io.InputStream> clsA = this.a.a();
        kotlin.jvm.internal.K.o(clsA, "getDataClass(...)");
        return clsA;
    }

    public void b() {
        this.a.b();
    }

    public void c(@D60.l com.bumptech.glide.j jVar, @D60.l com.bumptech.glide.load.data.d.a<? super java.io.InputStream> aVar) {
        kotlin.jvm.internal.K.p(jVar, N30.i.a);
        kotlin.jvm.internal.K.p(aVar, Mt.a.b);
        this.a.c(jVar, new Xs.e.a(aVar));
        Xs.g gVar = this.a;
        Xs.g gVar2 = gVar instanceof Xs.g ? gVar : null;
        if (gVar2 != null) {
            gVar2.g(new kotlin.jvm.functions.Function1() { // from class: Xs.d
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return Xs.e.g(this.a, (Q10.G) obj);
                }
            });
        }
    }

    public void cancel() {
        this.a.cancel();
    }

    @D60.l
    public final com.bumptech.glide.load.data.d<java.io.InputStream> e() {
        return this.a;
    }

    @D60.l
    public final Xs.h f() {
        return this.b;
    }

    @D60.l
    public tc.a getDataSource() {
        tc.a dataSource = this.a.getDataSource();
        kotlin.jvm.internal.K.o(dataSource, "getDataSource(...)");
        return dataSource;
    }

    public final long h(@D60.m java.lang.String str, long j) {
        if (str == null) {
            return j;
        }
        try {
            return java.lang.Long.parseLong(str);
        } catch (java.lang.NumberFormatException unused) {
            return j;
        }
    }
}
