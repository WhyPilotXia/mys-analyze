package Xs;

/* loaded from: E:\git包\mys-analyze\apk-unzipped\classes5.dex */
public final class g extends rc.a {

    @D60.l
    public kotlin.jvm.functions.Function1<? super Q10.G, Ky.N0> h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@D60.l Q10.e.a aVar, @D60.l Ac.g gVar) {
        super(aVar, gVar);
        kotlin.jvm.internal.K.p(aVar, "client");
        kotlin.jvm.internal.K.p(gVar, "model");
        this.h = new kotlin.jvm.functions.Function1() { // from class: Xs.f
            public final java.lang.Object invoke(java.lang.Object obj) {
                return Xs.g.f((Q10.G) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ky.N0 f(Q10.G g) {
        kotlin.jvm.internal.K.p(g, "it");
        return Ky.N0.a;
    }

    @D60.l
    public final kotlin.jvm.functions.Function1<Q10.G, Ky.N0> e() {
        return this.h;
    }

    public final void g(@D60.l kotlin.jvm.functions.Function1<? super Q10.G, Ky.N0> function1) {
        kotlin.jvm.internal.K.p(function1, "<set-?>");
        this.h = function1;
    }

    public void onResponse(@D60.l Q10.e eVar, @D60.l Q10.G g) {
        kotlin.jvm.internal.K.p(eVar, "call");
        kotlin.jvm.internal.K.p(g, "response");
        super.onResponse(eVar, g);
        this.h.invoke(g);
    }
}
