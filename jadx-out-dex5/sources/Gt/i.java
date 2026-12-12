package Gt;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class i {
    @D60.l
    public static final Pw.c d() {
        return Pw.p.d(Tw.a.a, new kotlin.jvm.functions.Function1() { // from class: Gt.f
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Gt.i.e((Pw.j) obj);
            }
        });
    }

    public static final Ky.N0 e(Pw.j jVar) {
        kotlin.jvm.internal.K.p(jVar, "$this$HttpClient");
        jVar.h(new kotlin.jvm.functions.Function1() { // from class: Gt.g
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Gt.i.f((Tw.g) obj);
            }
        });
        return Ky.N0.a;
    }

    public static final Ky.N0 f(Tw.g gVar) {
        kotlin.jvm.internal.K.p(gVar, "$this$engine");
        gVar.n(new Q10.w() { // from class: Gt.h
            public final Q10.G intercept(Q10.w.a aVar) {
                return Gt.i.g(aVar);
            }
        });
        return Ky.N0.a;
    }

    public static final Q10.G g(Q10.w.a aVar) {
        kotlin.jvm.internal.K.p(aVar, "chain");
        return aVar.proceed(aVar.request().n().c(new Q10.d.a().d(0, java.util.concurrent.TimeUnit.SECONDS).a()).b());
    }
}
