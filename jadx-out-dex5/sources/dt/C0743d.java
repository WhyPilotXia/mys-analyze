package dt;

@kotlin.jvm.internal.r0({"SMAP\nMHYReactBundleDownLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MHYReactBundleDownLoader.kt\ncom/mihoyo/reactlibrary/http/MHYReactBundleDownLoaderKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,606:1\n314#2,11:607\n*S KotlinDebug\n*F\n+ 1 MHYReactBundleDownLoader.kt\ncom/mihoyo/reactlibrary/http/MHYReactBundleDownLoaderKt\n*L\n590#1:607,11\n*E\n"})
/* renamed from: dt.d, reason: case insensitive filesystem */
/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class C0743d {

    /* renamed from: dt.d$a */
    public static final class a implements Q10.f {
        public final /* synthetic */ W00.n<Q10.G> a;

        /* renamed from: dt.d$a$a, reason: collision with other inner class name */
        public static final class C0124a implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
            public static final dt.C0743d.a.C0124a a = new dt.C0743d.a.C0124a();

            public final void a(java.lang.Throwable th) {
                kotlin.jvm.internal.K.p(th, "it");
            }

            public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
                a((java.lang.Throwable) obj);
                return Ky.N0.a;
            }
        }

        public a(W00.n<? super Q10.G> nVar) {
            this.a = nVar;
        }

        public void onFailure(Q10.e eVar, java.io.IOException iOException) {
            kotlin.jvm.internal.K.p(eVar, "call");
            kotlin.jvm.internal.K.p(iOException, "e");
            W00.n<Q10.G> nVar = this.a;
            Ky.e0.a aVar = Ky.e0.b;
            nVar.resumeWith(Ky.e0.b(Ky.f0.a(iOException)));
        }

        public void onResponse(Q10.e eVar, Q10.G g) {
            kotlin.jvm.internal.K.p(eVar, "call");
            kotlin.jvm.internal.K.p(g, "response");
            this.a.F(g, dt.C0743d.a.C0124a.a);
        }
    }

    /* renamed from: dt.d$b */
    public static final class b implements kotlin.jvm.functions.Function1<java.lang.Throwable, Ky.N0> {
        public final /* synthetic */ Q10.e a;

        public b(Q10.e eVar) {
            this.a = eVar;
        }

        public final void a(java.lang.Throwable th) {
            this.a.cancel();
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            a((java.lang.Throwable) obj);
            return Ky.N0.a;
        }
    }

    @D60.m
    public static final java.lang.Object a(@D60.l Q10.e eVar, @D60.l Wy.f<? super Q10.G> fVar) {
        W00.p pVar = new W00.p(Yy.c.e(fVar), 1);
        pVar.e0();
        eVar.enqueue(new dt.C0743d.a(pVar));
        pVar.c0(new dt.C0743d.b(eVar));
        java.lang.Object objU = pVar.u();
        if (objU == Yy.d.l()) {
            Zy.h.c(fVar);
        }
        return objU;
    }
}
